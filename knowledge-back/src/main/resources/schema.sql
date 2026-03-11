DELIMITER ;

-- 创建数据库
CREATE DATABASE IF NOT EXISTS knowledge_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE knowledge_db;

DROP TABLE IF EXISTS knowledge_user_role;
DROP TABLE IF EXISTS knowledge_role;
DROP TABLE IF EXISTS knowledge_user;

CREATE TABLE knowledge_user (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '自增主键',
    user_id VARCHAR(50) NOT NULL COMMENT '用户ID',
    username VARCHAR(50) NOT NULL COMMENT '用户名',
    email VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    iphone VARCHAR(20) DEFAULT NULL COMMENT '手机号',
    enable TINYINT(1) NOT NULL DEFAULT 1 COMMENT '是否启用',
    isdelete TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否删除',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_user_id (user_id),
    UNIQUE KEY uk_username (username)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

CREATE TABLE knowledge_role (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '自增主键',
    role_id VARCHAR(50) NOT NULL COMMENT '角色ID',
    rolename VARCHAR(50) NOT NULL COMMENT '角色名称',
    enable TINYINT(1) NOT NULL DEFAULT 1 COMMENT '是否启用',
    isdelete TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否删除',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_role_id (role_id)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='角色表';

CREATE TABLE knowledge_user_role (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '自增主键',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    role_id BIGINT NOT NULL COMMENT '角色ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id),
    KEY idx_user_id (user_id),
    KEY idx_role_id (role_id)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户角色关联表';

INSERT INTO knowledge_role (role_id, rolename, enable) VALUES ('admin', '管理员', 1);
INSERT INTO knowledge_role (role_id, rolename, enable) VALUES ('user', '普通用户', 1);

DELIMITER ;
