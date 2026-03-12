-- MySQL dump 10.13  Distrib 8.0.43, for Win64 (x86_64)
--
-- Host: localhost    Database: knowledge_db
-- ------------------------------------------------------
-- Server version	8.0.43

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `knowledge_model`
--

DROP TABLE IF EXISTS `knowledge_model`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `knowledge_model` (
  `name` varchar(100) NOT NULL COMMENT '模型名称',
  `size` bigint DEFAULT NULL COMMENT '模型大小(字节)',
  `modified_at` datetime DEFAULT NULL COMMENT '修改时间',
  `digest` varchar(100) DEFAULT NULL COMMENT '模型摘要',
  `model_info` varchar(1000) DEFAULT NULL COMMENT '模型其他信息',
  `enable` tinyint(1) DEFAULT '1' COMMENT '是否启用',
  `isdelete` tinyint(1) DEFAULT '0' COMMENT '是否删除',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='模型表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `knowledge_model`
--

LOCK TABLES `knowledge_model` WRITE;
/*!40000 ALTER TABLE `knowledge_model` DISABLE KEYS */;
INSERT INTO `knowledge_model` VALUES ('qwen3:4b',2497293931,'2026-03-12 17:22:10','359d7dd4bcdab3d86b87d73ac27966f4dbb9f5efdfcc75d34a8764a09474fae7',NULL,1,0,'2026-03-12 16:06:05','2026-03-12 17:22:10');
/*!40000 ALTER TABLE `knowledge_model` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `knowledge_role`
--

DROP TABLE IF EXISTS `knowledge_role`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `knowledge_role` (
  `id` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `rolename` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '角色名称',
  `enable` tinyint(1) NOT NULL DEFAULT '1' COMMENT '是否启用',
  `isdelete` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否删除',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='角色表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `knowledge_role`
--

LOCK TABLES `knowledge_role` WRITE;
/*!40000 ALTER TABLE `knowledge_role` DISABLE KEYS */;
INSERT INTO `knowledge_role` VALUES ('admin','管理员',1,0,'2026-03-11 17:00:28','2026-03-11 17:00:28'),('user','普通用户',1,0,'2026-03-11 17:00:32','2026-03-11 17:00:32');
/*!40000 ALTER TABLE `knowledge_role` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `knowledge_user`
--

DROP TABLE IF EXISTS `knowledge_user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `knowledge_user` (
  `id` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `username` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `email` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '邮箱',
  `iphone` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `enable` tinyint(1) NOT NULL DEFAULT '1' COMMENT '是否启用',
  `isdelete` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否删除',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `password` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '密码',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `knowledge_user`
--

LOCK TABLES `knowledge_user` WRITE;
/*!40000 ALTER TABLE `knowledge_user` DISABLE KEYS */;
INSERT INTO `knowledge_user` VALUES ('92c3ded585ca46448605bb07a09f0d36','test02','123@123',NULL,1,0,'2026-03-12 15:09:09','2026-03-12 15:09:09','test@123'),('admin123456789012345678901234567890','admin','admin@example.com',NULL,1,0,'2026-03-11 17:00:56','2026-03-11 17:00:56','admin@123');
/*!40000 ALTER TABLE `knowledge_user` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `knowledge_user_role`
--

DROP TABLE IF EXISTS `knowledge_user_role`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `knowledge_user_role` (
  `user_id` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `role_id` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`user_id`,`role_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_role_id` (`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户角色关联表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `knowledge_user_role`
--

LOCK TABLES `knowledge_user_role` WRITE;
/*!40000 ALTER TABLE `knowledge_user_role` DISABLE KEYS */;
INSERT INTO `knowledge_user_role` VALUES ('92c3ded585ca46448605bb07a09f0d36','user','2026-03-12 15:13:40'),('admin123456789012345678901234567890','admin','2026-03-11 16:40:14');
/*!40000 ALTER TABLE `knowledge_user_role` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping routines for database 'knowledge_db'
--
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-03-12 20:07:52
