USE knowledge_db;

-- 修改knowledge_user_role表：删除自增id，设置user_id和role_id为主键
ALTER TABLE knowledge_user_role DROP COLUMN id;
ALTER TABLE knowledge_user_role MODIFY COLUMN user_id VARCHAR(50) NOT NULL COMMENT '用户ID';
ALTER TABLE knowledge_user_role MODIFY COLUMN role_id VARCHAR(50) NOT NULL COMMENT '角色ID';
ALTER TABLE knowledge_user_role ADD PRIMARY KEY (user_id, role_id);
