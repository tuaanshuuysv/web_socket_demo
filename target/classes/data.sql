INSERT INTO users (id, username, password, display_name, role) VALUES
  (1, 'alice', '{noop}password', 'Alice (Customer)', 'CUSTOMER')
ON DUPLICATE KEY UPDATE username=VALUES(username);

INSERT INTO users (id, username, password, display_name, role) VALUES
  (2, 'bob', '{noop}password', 'Bob (Agent)', 'AGENT')
ON DUPLICATE KEY UPDATE username=VALUES(username);
