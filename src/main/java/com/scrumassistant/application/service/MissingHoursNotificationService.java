package com.scrumassistant.application.service;

import com.scrumassistant.domain.exception.EntityNotFoundException;
import com.scrumassistant.domain.model.Developer;
import com.scrumassistant.domain.model.Sprint;
import com.scrumassistant.domain.model.Team;
import com.scrumassistant.domain.model.TimeLog;
import com.scrumassistant.domain.port.in.MissingHoursNotificationUseCase;
import com.scrumassistant.domain.port.out.EmailSenderPort;
import com.scrumassistant.domain.port.out.SprintRepositoryPort;
import com.scrumassistant.domain.port.out.TeamRepositoryPort;
import com.scrumassistant.domain.port.out.TimeLogRepositoryPort;
import com.scrumassistant.infrastructure.adapter.out.email.EmailTemplateRenderer;
import com.scrumassistant.infrastructure.config.NotificationProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class MissingHoursNotificationService implements MissingHoursNotificationUseCase {

    private static final long MINUTES_PER_HOUR = 60L;

    private final TeamRepositoryPort teamRepository;
    private final SprintRepositoryPort sprintRepository;
    private final TimeLogRepositoryPort timeLogRepository;
    private final EmailSenderPort emailSender;
    private final EmailTemplateRenderer templateRenderer;
    private final NotificationProperties properties;

    @Override
    public int notifyAllTeams() {
        int sent = 0;
        for (Team team : teamRepository.findAll()) {
            if (processTeam(team)) {
                sent++;
            }
        }
        log.info("Missing-hours notification run: {} email(s) sent", sent);
        return sent;
    }

    @Override
    public boolean notifyTeam(Long teamId) {
        var team = teamRepository.findById(teamId)
                .orElseThrow(() -> new EntityNotFoundException("Team", teamId));
        return processTeam(team);
    }

    private boolean processTeam(Team team) {
        if (team.getScrumMaster() == null) {
            log.warn("Skipping team '{}' (id={}): no scrum master assigned", team.getName(), team.getId());
            return false;
        }

        var currentSprintOpt = sprintRepository.findByDate(LocalDateTime.now());
        if (currentSprintOpt.isEmpty()) {
            log.warn("Skipping team '{}' (id={}): no current sprint", team.getName(), team.getId());
            return false;
        }
        Sprint sprint = currentSprintOpt.get();

        List<LocalDate> workingDays = pastWorkingDays(sprint.getStartDate().toLocalDate(), LocalDate.now());
        if (workingDays.isEmpty()) {
            log.info("Skipping team '{}' (id={}): no past working days in current sprint yet", team.getName(), team.getId());
            return false;
        }

        List<TimeLog> teamLogs = timeLogRepository.findByTeamIdAndSprintDates(
                team.getId(), sprint.getStartDate(), sprint.getEndDate());

        int toleranceHours = team.getTimeLogThreshold() != null ? team.getTimeLogThreshold() : 0;
        int baseHours = properties.getBaseDailyHours();

        List<DeveloperShortfall> shortfalls = computeShortfalls(teamLogs, workingDays, baseHours, toleranceHours);
        if (shortfalls.isEmpty()) {
            log.info("Team '{}' (id={}): no developer below daily threshold", team.getName(), team.getId());
            return false;
        }

        List<String> recipients = collectRecipients(shortfalls, team.getScrumMaster());
        if (recipients.isEmpty()) {
            log.warn("Team '{}' (id={}): {} shortfall(s) detected but no recipient with valid email",
                    team.getName(), team.getId(), shortfalls.size());
            return false;
        }

        Map<String, Object> ctx = buildTemplateContext(team, sprint, baseHours, toleranceHours, shortfalls);
        String html = templateRenderer.renderHtml("email/missing-hours", ctx);
        String text = templateRenderer.renderText("email/missing-hours", ctx);
        String subject = "Missing time logs for sprint " + sprint.getName() + " - " + team.getName();

        emailSender.send(new EmailSenderPort.EmailMessage(
                properties.getFrom(), recipients, subject, html, text));

        log.info("Team '{}' (id={}): notification sent to {} recipient(s)", team.getName(), team.getId(), recipients.size());
        return true;
    }

    private List<LocalDate> pastWorkingDays(LocalDate sprintStart, LocalDate today) {
        List<LocalDate> days = new ArrayList<>();
        LocalDate cursor = sprintStart;
        while (cursor.isBefore(today)) {
            DayOfWeek dow = cursor.getDayOfWeek();
            if (dow != DayOfWeek.SATURDAY && dow != DayOfWeek.SUNDAY) {
                days.add(cursor);
            }
            cursor = cursor.plusDays(1);
        }
        return days;
    }

    private List<DeveloperShortfall> computeShortfalls(
            List<TimeLog> logs,
            List<LocalDate> workingDays,
            int baseHours,
            int toleranceHours) {

        Map<Long, Developer> developersById = new HashMap<>();
        Map<Long, Map<LocalDate, Long>> minutesByDevByDay = new HashMap<>();

        for (TimeLog log : logs) {
            Developer dev = log.getDeveloper();
            developersById.putIfAbsent(dev.getId(), dev);
            minutesByDevByDay
                    .computeIfAbsent(dev.getId(), k -> new HashMap<>())
                    .merge(log.getLoggedDate(), log.getTimeSpentMinutes(), Long::sum);
        }

        List<DeveloperShortfall> result = new ArrayList<>();
        for (Developer dev : developersById.values()) {
            BigDecimal occupation = dev.getOccupation() != null ? dev.getOccupation() : BigDecimal.ONE;
            BigDecimal thresholdHours = BigDecimal.valueOf(baseHours - toleranceHours)
                    .multiply(occupation)
                    .setScale(2, RoundingMode.HALF_UP);
            long thresholdMinutes = thresholdHours.multiply(BigDecimal.valueOf(MINUTES_PER_HOUR)).longValue();

            Map<LocalDate, Long> dayMinutes = minutesByDevByDay.getOrDefault(dev.getId(), Map.of());
            List<DayShortfall> daysShort = new ArrayList<>();
            for (LocalDate day : workingDays) {
                long booked = dayMinutes.getOrDefault(day, 0L);
                if (booked < thresholdMinutes) {
                    daysShort.add(new DayShortfall(day, booked));
                }
            }
            if (!daysShort.isEmpty()) {
                daysShort.sort(Comparator.comparing(DayShortfall::date));
                result.add(new DeveloperShortfall(dev, thresholdHours, daysShort));
            }
        }

        result.sort(Comparator.comparing(s -> displayName(s.developer())));
        return result;
    }

    private List<String> collectRecipients(List<DeveloperShortfall> shortfalls, Developer scrumMaster) {
        List<String> recipients = new ArrayList<>();
        for (DeveloperShortfall s : shortfalls) {
            String email = s.developer().getEmail();
            if (email != null && !email.isBlank() && !recipients.contains(email)) {
                recipients.add(email);
            }
        }
        String smEmail = scrumMaster.getEmail();
        if (smEmail != null && !smEmail.isBlank() && !recipients.contains(smEmail)) {
            recipients.add(smEmail);
        }
        return recipients;
    }

    private Map<String, Object> buildTemplateContext(
            Team team,
            Sprint sprint,
            int baseHours,
            int toleranceHours,
            List<DeveloperShortfall> shortfalls) {

        List<Map<String, Object>> devEntries = new ArrayList<>();
        for (DeveloperShortfall s : shortfalls) {
            List<Map<String, Object>> days = new ArrayList<>();
            for (DayShortfall d : s.days()) {
                BigDecimal hours = BigDecimal.valueOf(d.bookedMinutes())
                        .divide(BigDecimal.valueOf(MINUTES_PER_HOUR), 2, RoundingMode.HALF_UP);
                days.add(Map.of(
                        "date", d.date(),
                        "bookedHours", hours
                ));
            }
            devEntries.add(Map.of(
                    "name", displayName(s.developer()),
                    "thresholdHours", s.thresholdHours(),
                    "days", days
            ));
        }

        Map<String, Object> ctx = new HashMap<>();
        ctx.put("teamName", team.getName());
        ctx.put("sprintName", sprint.getName());
        ctx.put("baseHours", baseHours);
        ctx.put("toleranceHours", toleranceHours);
        ctx.put("developers", devEntries);
        ctx.put("scrumMasterName", displayName(team.getScrumMaster()));
        return ctx;
    }

    private static String displayName(Developer dev) {
        return dev.getDisplayName() != null && !dev.getDisplayName().isBlank()
                ? dev.getDisplayName()
                : dev.getName();
    }

    private record DeveloperShortfall(Developer developer, BigDecimal thresholdHours, List<DayShortfall> days) {}

    private record DayShortfall(LocalDate date, long bookedMinutes) {}
}
