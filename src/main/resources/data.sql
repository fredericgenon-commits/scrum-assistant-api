-- Sample data for Scrum Assistant

-- Developers (insert first since Team references Developer as scrum master)
INSERT INTO developers (id, name, display_name, jira_key, team_id) VALUES (1, 'jdoe', 'John Doe', 'JDOE', NULL);
INSERT INTO developers (id, name, display_name, jira_key, team_id) VALUES (2, 'asmith', 'Alice Smith', 'ASMITH', NULL);
INSERT INTO developers (id, name, display_name, jira_key, team_id) VALUES (3, 'bwilson', 'Bob Wilson', 'BWILSON', NULL);
INSERT INTO developers (id, name, display_name, jira_key, team_id) VALUES (4, 'cjones', 'Clara Jones', 'CJONES', NULL);
INSERT INTO developers (id, name, display_name, jira_key, team_id) VALUES (5, 'dlee', 'David Lee', 'DLEE', NULL);

-- Team
INSERT INTO teams (id, name, scrum_master_id, time_log_threshold) VALUES (1, 'Team Alpha', 1, 360);

-- Assign developers to team
UPDATE developers SET team_id = 1 WHERE id IN (1, 2, 3, 4, 5);

-- Sprints
INSERT INTO sprints (id, name, start_date, end_date) VALUES (1, 'Sprint 2026-07', '2026-03-25', '2026-04-07');
INSERT INTO sprints (id, name, start_date, end_date) VALUES (2, 'Sprint 2026-08', '2026-04-08', '2026-04-21');

-- Jira Tickets
INSERT INTO jira_tickets (id, ticket_key, summary, requirement, delivery_method, project) VALUES (1, 'PROJ-101', 'Implement user authentication', 'REQ-AUTH', 'PROJECT', 'Portal');
INSERT INTO jira_tickets (id, ticket_key, summary, requirement, delivery_method, project) VALUES (2, 'PROJ-102', 'Add dashboard charts', 'REQ-DASH', 'PROJECT', 'Portal');
INSERT INTO jira_tickets (id, ticket_key, summary, requirement, delivery_method, project) VALUES (3, 'IMP-201', 'Refactor logging framework', 'REQ-LOG', 'IMPROVEMENT', 'Platform');
INSERT INTO jira_tickets (id, ticket_key, summary, requirement, delivery_method, project) VALUES (4, 'IT-301', 'Upgrade CI/CD pipeline', NULL, 'IT', 'Infrastructure');
INSERT INTO jira_tickets (id, ticket_key, summary, requirement, delivery_method, project) VALUES (5, 'PROJ-103', 'API rate limiting', 'REQ-API', 'PROJECT', 'Portal');
INSERT INTO jira_tickets (id, ticket_key, summary, requirement, delivery_method, project) VALUES (6, 'IMP-202', 'Database query optimization', 'REQ-PERF', 'IMPROVEMENT', 'Platform');
INSERT INTO jira_tickets (id, ticket_key, summary, requirement, delivery_method, project) VALUES (7, 'IT-302', 'Setup monitoring alerts', NULL, 'IT', 'Infrastructure');

-- Time Logs (for current sprint)
INSERT INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) VALUES (1, 1, 1, 480);
INSERT INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) VALUES (2, 1, 2, 240);
INSERT INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) VALUES (3, 2, 1, 360);
INSERT INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) VALUES (4, 2, 3, 180);
INSERT INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) VALUES (5, 3, 2, 300);
INSERT INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) VALUES (6, 3, 4, 120);
INSERT INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) VALUES (7, 3, 5, 240);
INSERT INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) VALUES (8, 4, 5, 420);
INSERT INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) VALUES (9, 4, 6, 300);
INSERT INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) VALUES (10, 5, 4, 180);
INSERT INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) VALUES (11, 5, 7, 360);
INSERT INTO time_logs (id, developer_id, jira_ticket_id, time_spent_minutes) VALUES (12, 5, 6, 120);
