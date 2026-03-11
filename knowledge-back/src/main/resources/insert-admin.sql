USE knowledge_db;

INSERT INTO knowledge_user (user_id, username, password, email, enable, isdelete)
VALUES ('admin', 'admin', 'admin@123', 'admin@example.com', 1, 0);

INSERT INTO knowledge_user_role (user_id, role_id)
SELECT u.id, r.id
FROM knowledge_user u, knowledge_role r
WHERE u.username = 'admin' AND r.role_id = 'admin';
