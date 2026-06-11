-- Sample data for Scrum Assistant
-- Uses MERGE INTO (H2 upsert) so this script is idempotent and safe to run on every startup.

-- Developers (insert first since Team references Developer as scrum master)
MERGE INTO developers (id, name, display_name, jira_key, occupation, team_id) KEY(id) VALUES (6, 'fgenon', 'Frederic Genon', 'fgenon', 1.0, NULL);
MERGE INTO developers (id, name, display_name, jira_key, occupation, team_id) KEY(id) VALUES (7, 'rmulhauser', 'Remy Mulhauser', 'rmulhauser', 0.8, NULL);
MERGE INTO developers (id, name, display_name, jira_key, occupation, team_id) KEY(id) VALUES (1, 'jdoe', 'John Doe', 'JDOE', 1.0, NULL);
MERGE INTO developers (id, name, display_name, jira_key, occupation, team_id) KEY(id) VALUES (2, 'asmith', 'Alice Smith', 'ASMITH', 0.7, NULL);
MERGE INTO developers (id, name, display_name, jira_key, occupation, team_id) KEY(id) VALUES (3, 'bwilson', 'Bob Wilson', 'BWILSON', 1.0, NULL);
MERGE INTO developers (id, name, display_name, jira_key, occupation, team_id) KEY(id) VALUES (4, 'cjones', 'Clara Jones', 'CJONES', 0.5, NULL);
MERGE INTO developers (id, name, display_name, jira_key, occupation, team_id) KEY(id) VALUES (5, 'dlee', 'David Lee', 'DLEE', 0.9, NULL);

-- Team
MERGE INTO teams (id, name, scrum_master_id, time_log_threshold, start_hour) KEY(id) VALUES (1, 'Core', 1, 60, TIME '10:00:00');
MERGE INTO teams (id, name, scrum_master_id, time_log_threshold, start_hour) KEY(id) VALUES (2, 'Portal', 1, 60, TIME '10:00:00');

-- Assign developers to team
UPDATE developers SET team_id = 1 WHERE id IN (2, 4, 6);
UPDATE developers SET team_id = 1 WHERE id IN (1, 3, 5, 7);

-- Sprints (PIP1 for Core team, year 2026) -- contiguous: endDate of sprint N = startDate of sprint N+1
MERGE INTO sprints (id, name, start_date, end_date, velocity, team_id) KEY(id) VALUES (1, 'Core_26_PIP1_Sprint1', TIMESTAMP '2026-01-05 10:00:00', TIMESTAMP '2026-01-19 10:00:00', 70, 1);
MERGE INTO sprints (id, name, start_date, end_date, velocity, team_id) KEY(id) VALUES (2, 'Core_26_PIP1_Sprint2', TIMESTAMP '2026-01-19 10:00:00', TIMESTAMP '2026-02-02 10:00:00', 70, 1);
MERGE INTO sprints (id, name, start_date, end_date, velocity, team_id) KEY(id) VALUES (3, 'Core_26_PIP1_Sprint3', TIMESTAMP '2026-02-02 10:00:00', TIMESTAMP '2026-02-16 10:00:00', 70, 1);
MERGE INTO sprints (id, name, start_date, end_date, velocity, team_id) KEY(id) VALUES (4, 'Core_26_PIP1_Sprint4', TIMESTAMP '2026-02-16 10:00:00', TIMESTAMP '2026-02-23 10:00:00', 70, 1);

-- Sprints for Core PIP2 (current period - April 2026)
MERGE INTO sprints (id, name, start_date, end_date, velocity, team_id) KEY(id) VALUES (9, 'Core_26_PIP2_Sprint1', TIMESTAMP '2026-03-23 10:00:00', TIMESTAMP '2026-04-06 10:00:00', 70, 1);
MERGE INTO sprints (id, name, start_date, end_date, velocity, team_id) KEY(id) VALUES (10, 'Core_26_PIP2_Sprint2', TIMESTAMP '2026-04-06 10:00:00', TIMESTAMP '2026-04-20 10:00:00', 70, 1);

MERGE INTO sprints (id, name, start_date, end_date, velocity, team_id) KEY(id) VALUES (5, 'Portal_26_PIP1_Sprint1', TIMESTAMP '2026-01-05 10:00:00', TIMESTAMP '2026-01-19 10:00:00', 70, 2);
MERGE INTO sprints (id, name, start_date, end_date, velocity, team_id) KEY(id) VALUES (6, 'Portal_26_PIP1_Sprint2', TIMESTAMP '2026-01-19 10:00:00', TIMESTAMP '2026-02-02 10:00:00', 70, 2);
MERGE INTO sprints (id, name, start_date, end_date, velocity, team_id) KEY(id) VALUES (7, 'Portal_26_PIP1_Sprint3', TIMESTAMP '2026-02-02 10:00:00', TIMESTAMP '2026-02-16 10:00:00', 70, 2);
MERGE INTO sprints (id, name, start_date, end_date, velocity, team_id) KEY(id) VALUES (8, 'Portal_26_PIP1_Sprint4', TIMESTAMP '2026-02-16 10:00:00', TIMESTAMP '2026-02-23 10:00:00', 70, 2);

-- Jira Tickets
MERGE INTO jira_tickets (id, ticket_key, summary, requirement, delivery_method, project) KEY(id) VALUES (1, 'PROJ-101', 'Implement user authentication', 'REQ-2050', 'PROJECT', 'TCM-1519');
MERGE INTO jira_tickets (id, ticket_key, summary, requirement, delivery_method, project) KEY(id) VALUES (2, 'PROJ-102', 'Add dashboard charts', 'REQ-2050', 'PROJECT', 'TCM-1519');
MERGE INTO jira_tickets (id, ticket_key, summary, requirement, delivery_method, project) KEY(id) VALUES (3, 'IMP-201', 'Refactor logging framework', NULL, 'IMPROVEMENT', NULL);
MERGE INTO jira_tickets (id, ticket_key, summary, requirement, delivery_method, project) KEY(id) VALUES (4, 'IT-301', 'Upgrade CI/CD pipeline', NULL, 'IT', NULL);
MERGE INTO jira_tickets (id, ticket_key, summary, requirement, delivery_method, project) KEY(id) VALUES (5, 'PROJ-103', 'API rate limiting', 'REQ-2052', 'PROJECT', 'TCM-1519');
MERGE INTO jira_tickets (id, ticket_key, summary, requirement, delivery_method, project) KEY(id) VALUES (6, 'IMP-202', 'Database query optimization', NULL, 'IMPROVEMENT', NULL);
MERGE INTO jira_tickets (id, ticket_key, summary, requirement, delivery_method, project) KEY(id) VALUES (7, 'IT-302', 'Setup monitoring alerts', NULL, 'IT', NULL);
MERGE INTO jira_tickets (id, ticket_key, summary, requirement, delivery_method, project) KEY(id) VALUES (8, 'PROJ-104', 'User profile page', 'REQ-2053', 'PROJECT', 'TCM-1555');
MERGE INTO jira_tickets (id, ticket_key, summary, requirement, delivery_method, project) KEY(id) VALUES (9, 'PROJ-105', 'Payment integration', 'REQ-2052', 'PROJECT', 'TCM-1519');

-- Time Logs for sprint 9 (Core_26_PIP2_Sprint1: 2026-03-23 to 2026-04-06)
-- Developer 1 (John Doe)
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (1, 1, 1, DATE '2026-03-23', 120);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (2, 1, 1, DATE '2026-03-24', 360);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (3, 1, 2, DATE '2026-03-24', 60);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (4, 1, 1, DATE '2026-03-25', 210);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (5, 1, 2, DATE '2026-03-25', 180);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (6, 1, 5, DATE '2026-03-26', 240);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (7, 1, 3, DATE '2026-03-26', 120);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (8, 1, 5, DATE '2026-03-27', 300);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (9, 1, 2, DATE '2026-03-30', 180);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (10, 1, 8, DATE '2026-03-30', 240);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (11, 1, 8, DATE '2026-03-31', 360);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (12, 1, 3, DATE '2026-03-31', 60);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (13, 1, 4, DATE '2026-04-01', 150);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (14, 1, 8, DATE '2026-04-01', 240);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (15, 1, 9, DATE '2026-04-02', 300);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (16, 1, 6, DATE '2026-04-02', 120);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (17, 1, 9, DATE '2026-04-03', 360);

-- Developer 2 (Alice Smith)
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (18, 2, 1, DATE '2026-03-23', 240);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (19, 2, 1, DATE '2026-03-24', 180);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (20, 2, 3, DATE '2026-03-24', 120);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (21, 2, 2, DATE '2026-03-25', 300);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (22, 2, 5, DATE '2026-03-26', 180);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (23, 2, 4, DATE '2026-03-27', 240);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (24, 2, 7, DATE '2026-03-30', 120);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (25, 2, 8, DATE '2026-03-31', 300);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (26, 2, 6, DATE '2026-04-01', 180);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (27, 2, 9, DATE '2026-04-02', 240);

-- Developer 3 (Bob Wilson)
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (28, 3, 2, DATE '2026-03-23', 300);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (29, 3, 5, DATE '2026-03-24', 240);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (30, 3, 4, DATE '2026-03-25', 120);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (31, 3, 5, DATE '2026-03-26', 360);
MERGE INTO time_logs (id, developer_id, jira_ticket_id, logged_date, time_spent_minutes) KEY(id) VALUES (32, 3, 7, DATE '2026-03-27', 240);

-- Reset sequences to avoid primary key conflicts on new inserts
ALTER TABLE developers ALTER COLUMN id RESTART WITH 8;
ALTER TABLE teams ALTER COLUMN id RESTART WITH 3;
ALTER TABLE sprints ALTER COLUMN id RESTART WITH 11;
ALTER TABLE jira_tickets ALTER COLUMN id RESTART WITH 10;
ALTER TABLE time_logs ALTER COLUMN id RESTART WITH 33;
