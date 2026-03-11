USE knowledge_db;

-- 删除外键约束
ALTER TABLE knowledge_user_role DROP FOREIGN KEY IF EXISTS knowledge_user_role_ibfk_1;
ALTER TABLE knowledge_user_role DROP FOREIGN KEY IF EXISTS knowledge_user_role_ibfk_2;

-- 修改knowledge_user表：删除user_id字段，id改为主键string类型
ALTER TABLE knowledge_user DROP COLUMN user_id;
ALTER TABLE knowledge_user MODIFY COLUMN id VARCHAR(50) NOT NULL COMMENT '主键ID';
ALTER TABLE knowledge_user DROP PRIMARY KEY;
ALTER TABLE knowledge_user ADD PRIMARY KEY (id);

-- 修改knowledge_role表：删除role_id字段，id改为主键string类型
ALTER TABLE knowledge_role DROP COLUMN role_id;
ALTER TABLE knowledge_role MODIFY COLUMN id VARCHAR(50) NOT NULL COMMENT '主键ID';
ALTER TABLE knowledge_role DROP PRIMARY KEY;
ALTER TABLE knowledge_role ADD PRIMARY KEY (id);

-- 修改knowledge_user_role表的外键
ALTER TABLE knowledge_user_role MODIFY COLUMN user_id VARCHAR(50) NOT NULL COMMENT '用户ID';
ALTER TABLE knowledge_user_role MODIFY COLUMN role_id VARCHAR(50) NOT NULL COMMENT '角色ID';

-- 插入角色数据
DELETE FROM knowledge_role WHERE id = 'admin' OR id = 'user';
INSERT INTO knowledge_role (id, rolename, enable, isdelete) VALUES ('admin', '管理员', 1, 0);
INSERT INTO knowledge_role (id, rolename, enable, isdelete) VALUES ('user', '普通用户', 1, 0);

-- 插入管理员用户（手动指定32位ID）
DELETE FROM knowledge_user WHERE username = 'admin';
INSERT INTO knowledge_user (id, username, password, email, enable, isdelete) 
VALUES ('admin123456789012345678901234567890', 'admin', 'admin@123', 'admin@example.com', 1, 0);

-- 关联管理员和角色
DELETE FROM knowledge_user_role;
INSERT INTO knowledge_user_role (user_id, role_id) 
SELECT u.id, r.id FROM knowledge_user u, knowledge_role r WHERE u.username = 'admin' AND r.id = 'admin';
