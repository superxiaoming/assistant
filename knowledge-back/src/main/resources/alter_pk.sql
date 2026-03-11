USE knowledge_db;

-- 删除knowledge_user表的外键约束（如果存在）
ALTER TABLE knowledge_user_role DROP FOREIGN KEY IF EXISTS knowledge_user_role_ibfk_1;
ALTER TABLE knowledge_user_role DROP FOREIGN KEY IF EXISTS knowledge_user_role_ibfk_2;

-- 修改knowledge_user表，将user_id设为主键，删除自增的id（如果需要保留id作为外键引用则跳过）
-- 这里保留id作为业务主键，将user_id改为唯一标识
ALTER TABLE knowledge_user MODIFY COLUMN user_id VARCHAR(50) NOT NULL COMMENT '用户ID';
ALTER TABLE knowledge_user DROP PRIMARY KEY;
ALTER TABLE knowledge_user ADD PRIMARY KEY (user_id);

-- 修改knowledge_role表，将role_id设为主键
ALTER TABLE knowledge_role MODIFY COLUMN role_id VARCHAR(50) NOT NULL COMMENT '角色ID';
ALTER TABLE knowledge_role DROP PRIMARY KEY;
ALTER TABLE knowledge_role ADD PRIMARY KEY (role_id);

-- 修改knowledge_user_role表的外键
ALTER TABLE knowledge_user_role MODIFY COLUMN user_id VARCHAR(50) NOT NULL COMMENT '用户ID';
ALTER TABLE knowledge_user_role MODIFY COLUMN role_id VARCHAR(50) NOT NULL COMMENT '角色ID';
