-- Sample data for Scrum Assistant
-- Uses MERGE INTO (H2 upsert) so this script is idempotent and safe to run on every startup.

-- Developers (insert first since Team references Developer as scrum master)
MERGE INTO developers (id, name, display_name, jira_key, team_id) KEY(id) VALUES (1, 'jdoe', 'John Doe', 'JDOE', NULL);
MERGE INTO developers (id, name, display_name, jira_key, team_id) KEY(id) VALUES (2, 'asmith', 'Alice Smith', 'ASMITH', NULL);
MERGE INTO developers (id, name, display_name, jira_key, team_id) KEY(id) VALUES (3, 'bwilson', 'Bob Wilson', 'BWILSON', NULL);
MERGE INTO developers (id, name, display_name, jira_key, team_id) KEY(id) VALUES (4, 'cjones', 'Clara Jones', 'CJONES', NULL);
MERGE INTO developers (id, name, display_name, jira_key, team_id) KEY(id) VALUES (5, 'dlee', 'David Lee', 'DLEE', NULL);

-- Team
MERGE INTO teams (id, name, scrum_master_id, time_log_threshold, start_hour) KEY(id) VALUES (1, 'Core', 1, 360, TIME '09:30:00');

-- Assign developers to team
UPDATE developers SET team_id = 1 WHERE id IN (1, 2, 3, 4, 5);

-- Sprints (PIP1 for Core team, year 2026) — contiguous: endDate of sprint N = startDate of sprint N+1
-- Sprint 1: 2 weeks (Mar 9 -> Mar 23)
MERGE INTO sprints (id, name, start_date, end_date, velocity, team_id) KEY(id) VALUES (1, 'Core_26_PIP1_Sprint1', TIMESTAMP '2026-03-09 09:30:00', TIMESTAMP '2026-03-23 09:30:00', 85, 1);
-- Sprint 2: 2 weeks (Mar 23 -> Apr 6)
MERGE INTO sprints (id, name, start_date, end_date, velocity, team_id) KEY(id) VALUES (2, 'Core_26_PIP1_Sprint2', TIMESTAMP '2026-03-23 09:30:00', TIMESTAMP '2026-04-06 09:30:00', 80, 1);
-- Sprint 3: 2 weeks (Apr 6 -> Apr 20)
MERGE INTO sprints (id, name, start_date, end_date, velocity, team_id) KEY(id) VALUES (3, 'Core_26_PIP1_Sprint3', TIMESTAMP '2026-04-06 09:30:00', TIMESTAMP '2026-04-20 09:30:00', NULL, 1);
-- Sprint 4: 1 week (Apr 20 -> Apr 27)
MERGE INTO sprints (id, name, start_date, end_date, velocity, team_id) KEY(id) VALUES (4, 'Core_26_PIP1_Sprint4', TIMESTAMP '2026-04-20 09:30:00', TIMESTAMP '2026-04-27 09:30:00', NULL, 1);

-- Jira Tickets
MERGE INTO jira_tickets (id, ticket_key, summary, requirement, delivery_method, project) KEY(id) VALUES (1, 'PROJ-101', 'Implement user authentication', 'REQ-AUTH', 'PROJECT', 'Portal');
MERGE INTO jira_tickets (id, ticket_key, summary, requirement, delivery_method, project) KEY(id) VALUES (2, 'PROJ-102', 'Add dashboard charts', 'REQ-DASH', 'PROJECT', 'Portal');
MERGE INTO jira_tickets (id, ticket_key, summary, requirement, delivery_method, project) KEY(id) VALUES (3, 'IMP-201', 'Refactor logging framework', 'REQ-LOG', 'IMPROVEMENT', 'Platform');
MERGE INTO jira_tickets (id, ticket_key, summary, requirement, delivery_method, project) KEY(id) VALUES (4, 'IT-301', 'Upgrade CI/CD pipeline', NULL, 'IT', 'Infrastructure');
MERGE INTO jira_tickets (id, ticket_key, summary, requirement, delivery_method, project) KEY(id) VALUES (5, 'PROJ-103', 'API rate limiting', 'REQ-API', 'PROJECT', 'Portal');
MERGE INTO jira_tickets (id, ticket_key, summary, requirement, delivery_method, project) KEY(id) VALUES (6, 'IMP-202', 'Database query optimization', 'REQ-PERF', 'IMPROVEMENT', 'Platform');
MERGE INTO jira_tickets (id, ticket_key, summary, requirement, delivery_method, project) KEY(id) VALUES (7, 'IT-302', 'Setup monitoring alerts', NULL, 'IT', 'Infrastructure');

-- Time Logs (for sprint 2 - current sprint)
MERGE INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) KEY(id) VALUES (1, 1, 1, 480);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) KEY(id) VALUES (2, 1, 2, 240);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) KEY(id) VALUES (3, 2, 1, 360);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) KEY(id) VALUES (4, 2, 3, 180);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) KEY(id) VALUES (5, 3, 2, 300);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) KEY(id) VALUES (6, 3, 4, 120);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) KEY(id) VALUES (7, 3, 5, 240);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) KEY(id) VALUES (8, 4, 5, 420);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) KEY(id) VALUES (9, 4, 6, 300);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) KEY(id) VALUES (10, 5, 4, 180);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) KEY(id) VALUES (11, 5, 7, 360);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) KEY(id) VALUES (12, 5, 6, 120);

-- Reset sequences to avoid primary key conflicts on new inserts
ALTER TABLE developers ALTER COLUMN id RESTART WITH 6;
ALTER TABLE teams ALTER COLUMN id RESTART WITH 2;
ALTER TABLE sprints ALTER COLUMN id RESTART WITH 5;
ALTER TABLE jira_tickets ALTER COLUMN id RESTART WITH 8;
ALTER TABLE time_logs ALTER COLUMN id RESTART WITH 13;
