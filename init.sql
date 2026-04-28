/*
SQLyog Ultimate v12.09 (64 bit)
MySQL - 5.7.19 : Database - first
*********************************************************************
*/


/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`first` /*!40100 DEFAULT CHARACTER SET utf8 */;

USE `first`;

/*Table structure for table `oj_accepted` */

CREATE TABLE `oj_accepted` (
  `user_id` bigint(20) unsigned NOT NULL,
  `topic_id` int(10) unsigned NOT NULL,
  PRIMARY KEY (`user_id`,`topic_id`) USING BTREE,
  KEY `topic_id` (`topic_id`) USING BTREE,
  CONSTRAINT `oj_accepted_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `oj_account` (`user_id`),
  CONSTRAINT `oj_accepted_ibfk_2` FOREIGN KEY (`topic_id`) REFERENCES `oj_topic` (`topic_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;

/*Data for the table `oj_accepted` */

/*Table structure for table `oj_account` */

CREATE TABLE `oj_account` (
  `user_id` bigint(20) unsigned NOT NULL AUTO_INCREMENT COMMENT '用户id',
  `role_id` int(10) unsigned NOT NULL DEFAULT '2' COMMENT '身份id',
  `course_id` bigint(20) DEFAULT NULL,
  `nickname` varchar(32) NOT NULL COMMENT '昵称',
  `avatar` varchar(128) DEFAULT NULL COMMENT '头像',
  `student_id` varchar(20) DEFAULT NULL COMMENT '学号',
  `username` varchar(32) DEFAULT NULL COMMENT '姓名',
  `password` varchar(128) NOT NULL COMMENT '密码',
  `gender` enum('男','女') DEFAULT NULL COMMENT '性别',
  `email` varchar(32) NOT NULL COMMENT '邮箱',
  `specialty` varchar(20) DEFAULT '计算机' COMMENT '专业',
  `qq` varchar(20) DEFAULT NULL COMMENT 'QQ号',
  `blog_address` varchar(128) DEFAULT NULL COMMENT '博客地址',
  `github_address` varchar(128) DEFAULT NULL COMMENT 'GitHub地址',
  `enabled` tinyint(1) NOT NULL DEFAULT '1' COMMENT '是否启用',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`user_id`) USING BTREE,
  UNIQUE KEY `user_id` (`user_id`) USING BTREE,
  UNIQUE KEY `email` (`email`) USING BTREE,
  KEY `role_id` (`role_id`) USING BTREE,
  CONSTRAINT `oj_account_ibfk_1` FOREIGN KEY (`role_id`) REFERENCES `oj_role` (`role_id`)
) ENGINE=InnoDB AUTO_INCREMENT=44 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;

/*Data for the table `oj_account` */

insert  into `oj_account`(`user_id`,`role_id`,`course_id`,`nickname`,`avatar`,`student_id`,`username`,`password`,`gender`,`email`,`specialty`,`qq`,`blog_address`,`github_address`,`enabled`,`create_time`) values (1,2,NULL,'fishDev','null','2100301830','木樵鱼','$2a$10$o2mE/0xhKrSQtEdtbgYpjeKvY4RC9jq/Z3UnZgpIW7OA3M76yWJB2','男','12345@qq.com','计算机','1234567','test.com','github@test.com',1,'2023-10-29 17:22:56');
insert  into `oj_account`(`user_id`,`role_id`,`course_id`,`nickname`,`avatar`,`student_id`,`username`,`password`,`gender`,`email`,`specialty`,`qq`,`blog_address`,`github_address`,`enabled`,`create_time`) values (2,2,NULL,'BridgeFish2',NULL,NULL,NULL,'12345678','男','123@qq.com',NULL,NULL,NULL,NULL,1,'2023-11-16 19:40:21');
insert  into `oj_account`(`user_id`,`role_id`,`course_id`,`nickname`,`avatar`,`student_id`,`username`,`password`,`gender`,`email`,`specialty`,`qq`,`blog_address`,`github_address`,`enabled`,`create_time`) values (3,2,NULL,'BridgeFish3',NULL,NULL,NULL,'$2a$10$adCrkUipZFhOngSUjyKEP.7HcEuoDW2pLBhFsE/X3d1h.lOq4nZJi','男','1234@qq.com',NULL,NULL,NULL,NULL,1,'2023-11-16 19:43:36');
insert  into `oj_account`(`user_id`,`role_id`,`course_id`,`nickname`,`avatar`,`student_id`,`username`,`password`,`gender`,`email`,`specialty`,`qq`,`blog_address`,`github_address`,`enabled`,`create_time`) values (4,2,NULL,'testAccount',NULL,NULL,NULL,'$2a$10$ynWbmmm5et8ep2xO/OGiX.B2jFaLwlQAEaBuXAHllKsUkfi0VUi16','男','testAccount1@test.com',NULL,NULL,NULL,NULL,1,'2023-11-17 18:00:18');
insert  into `oj_account`(`user_id`,`role_id`,`course_id`,`nickname`,`avatar`,`student_id`,`username`,`password`,`gender`,`email`,`specialty`,`qq`,`blog_address`,`github_address`,`enabled`,`create_time`) values (5,2,NULL,'string',NULL,NULL,NULL,'$2a$10$VKdb15Qs6HnGebuRT9fFf.RXjjkK3/ssAqjSG8A405BI4pmKPfcjK',NULL,'string@qq.com','计算机',NULL,NULL,NULL,1,'2024-07-11 23:31:56');
insert  into `oj_account`(`user_id`,`role_id`,`course_id`,`nickname`,`avatar`,`student_id`,`username`,`password`,`gender`,`email`,`specialty`,`qq`,`blog_address`,`github_address`,`enabled`,`create_time`) values (8,2,NULL,'ktve','D:\\koj_like\\avatar\\b6b7074c-d688-45b9-8fee-36c7462e8f87.jpg','23003102777','小灰灰的父亲','$2a$10$rxrhawhF1LJH6aqw76BRc.cozZi4NGcyIW7.mEl/Pw9OAPxLgEQDO','男','123456777@qq.com','计算机','','7.com','77777@git.com',1,'2024-07-25 21:38:52');
insert  into `oj_account`(`user_id`,`role_id`,`course_id`,`nickname`,`avatar`,`student_id`,`username`,`password`,`gender`,`email`,`specialty`,`qq`,`blog_address`,`github_address`,`enabled`,`create_time`) values (30,2,NULL,'小灰灰','D:\\koj_like\\avatar\\f96f95ec-6d7f-4518-a9fc-ec26ab67366d.jpeg','7777777',NULL,'$2a$10$7wBUszLKdmprkYyb7Sy2e.2H8Oero7kD7h8ICAKZ/6UUeM1s8Ebta','男','7@qq.com','计算机','','haha.com','haha@github.com',1,'2024-07-27 15:04:50');
insert  into `oj_account`(`user_id`,`role_id`,`course_id`,`nickname`,`avatar`,`student_id`,`username`,`password`,`gender`,`email`,`specialty`,`qq`,`blog_address`,`github_address`,`enabled`,`create_time`) values (31,2,1,'测试用户','D:\\koj_like\\avatar\\e7b78666-ac0c-40fb-9662-62ccd9ca970f.png','2400300101',NULL,'$2a$10$O5BM.jcFMG0.YQ3TxcsyOezDgEQS1EWRo6L51zV2Vji8lcxW6JvTS',NULL,'1@qq.com','计算机',NULL,NULL,NULL,1,'2024-08-11 22:58:11');
insert  into `oj_account`(`user_id`,`role_id`,`course_id`,`nickname`,`avatar`,`student_id`,`username`,`password`,`gender`,`email`,`specialty`,`qq`,`blog_address`,`github_address`,`enabled`,`create_time`) values (32,2,1,'111',NULL,'2400300102',NULL,'$2a$10$750U14bdvScXoDRFW.UyJ.wZm89ZiQrq3wQM22JkYd9gwe7wBAGbq',NULL,'77@q.com','计算机',NULL,NULL,NULL,1,'2024-09-12 19:26:40');
insert  into `oj_account`(`user_id`,`role_id`,`course_id`,`nickname`,`avatar`,`student_id`,`username`,`password`,`gender`,`email`,`specialty`,`qq`,`blog_address`,`github_address`,`enabled`,`create_time`) values (36,1,NULL,'dsz',NULL,'2400100103',NULL,'$2a$10$F70S3/cFj7FItLbJRDa35ee5g74eSeGo/GknGZX2HaeYAl5Kc8xfS',NULL,'dsz@qq.com','计算机',NULL,NULL,NULL,1,'2025-07-22 16:48:08');
insert  into `oj_account`(`user_id`,`role_id`,`course_id`,`nickname`,`avatar`,`student_id`,`username`,`password`,`gender`,`email`,`specialty`,`qq`,`blog_address`,`github_address`,`enabled`,`create_time`) values (41,2,1,'aaa',NULL,'2400300103',NULL,'$2a$10$1BEleu1.pMXt4qiHWrjM1uVMrc2sBunbIcQrD30ADGiJ2dUVN1r5a',NULL,'321@qq.com','计算机',NULL,NULL,NULL,1,'2025-07-27 15:37:15');
insert  into `oj_account`(`user_id`,`role_id`,`course_id`,`nickname`,`avatar`,`student_id`,`username`,`password`,`gender`,`email`,`specialty`,`qq`,`blog_address`,`github_address`,`enabled`,`create_time`) values (42,2,1,'ccc',NULL,'23008678',NULL,'$2a$10$eP8SYApiJzypLS3VkNE2Ku9KHao3AiJzfTD8xr7H/El5.Q0XPbL3y',NULL,'111@qq.com','计算机',NULL,NULL,NULL,1,'2025-09-07 15:21:14');
insert  into `oj_account`(`user_id`,`role_id`,`course_id`,`nickname`,`avatar`,`student_id`,`username`,`password`,`gender`,`email`,`specialty`,`qq`,`blog_address`,`github_address`,`enabled`,`create_time`) values (43,2,NULL,'ppp',NULL,'teacher',NULL,'$2a$10$nP0wqKs2cGTYXRnBq9su1.HkPuAwy3VTI7o8CFbybNFXvePnaMtE2',NULL,'333@qq.com','计算机',NULL,NULL,NULL,1,'2025-09-10 11:53:12');

/*Table structure for table `oj_assessment_result` */

CREATE TABLE `oj_assessment_result` (
  `result_id` int(11) NOT NULL,
  `user_id` int(11) DEFAULT NULL,
  `topic_id` int(11) DEFAULT NULL,
  `code` varchar(255) DEFAULT NULL,
  `hash` varchar(255) DEFAULT NULL,
  `exam_id` int(11) DEFAULT NULL,
  `score` varchar(255) DEFAULT NULL,
  `all_time` varchar(255) DEFAULT NULL,
  `all_memory` varchar(255) DEFAULT NULL,
  `status` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`result_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;

/*Data for the table `oj_assessment_result` */

/*Table structure for table `oj_column` */

CREATE TABLE `oj_column` (
  `column_id` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `column_name` varchar(32) NOT NULL,
  `column_describe` varchar(100) NOT NULL,
  `enabled` tinyint(1) NOT NULL DEFAULT '1',
  PRIMARY KEY (`column_id`) USING BTREE,
  UNIQUE KEY `column_id` (`column_id`) USING BTREE,
  UNIQUE KEY `oj_column_pk` (`column_name`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;

/*Data for the table `oj_column` */

insert  into `oj_column`(`column_id`,`column_name`,`column_describe`,`enabled`) values (2,'测试栏目','测试栏目',1);
insert  into `oj_column`(`column_id`,`column_name`,`column_describe`,`enabled`) values (3,'哈哈','none',0);
insert  into `oj_column`(`column_id`,`column_name`,`column_describe`,`enabled`) values (4,'猪猪侠','好帅',1);
insert  into `oj_column`(`column_id`,`column_name`,`column_describe`,`enabled`) values (5,'11','11',0);
insert  into `oj_column`(`column_id`,`column_name`,`column_describe`,`enabled`) values (7,'111','111',0);
insert  into `oj_column`(`column_id`,`column_name`,`column_describe`,`enabled`) values (8,'daisldlias','cafa',0);
insert  into `oj_column`(`column_id`,`column_name`,`column_describe`,`enabled`) values (9,'1','1',0);
insert  into `oj_column`(`column_id`,`column_name`,`column_describe`,`enabled`) values (10,'龙','哈哈哈哈',1);
insert  into `oj_column`(`column_id`,`column_name`,`column_describe`,`enabled`) values (12,'12','简单',1);
insert  into `oj_column`(`column_id`,`column_name`,`column_describe`,`enabled`) values (13,'xixi','大测试',0);
insert  into `oj_column`(`column_id`,`column_name`,`column_describe`,`enabled`) values (15,'666','666',1);
insert  into `oj_column`(`column_id`,`column_name`,`column_describe`,`enabled`) values (16,'java','222222',1);

/*Table structure for table `oj_column_topic` */

CREATE TABLE `oj_column_topic` (
  `column_id` int(10) unsigned NOT NULL,
  `topic_id` int(10) unsigned NOT NULL,
  PRIMARY KEY (`column_id`,`topic_id`) USING BTREE,
  KEY `topic_id` (`topic_id`) USING BTREE,
  CONSTRAINT `oj_column_topic_ibfk_1` FOREIGN KEY (`column_id`) REFERENCES `oj_column` (`column_id`),
  CONSTRAINT `oj_column_topic_ibfk_2` FOREIGN KEY (`topic_id`) REFERENCES `oj_topic` (`topic_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;

/*Data for the table `oj_column_topic` */

insert  into `oj_column_topic`(`column_id`,`topic_id`) values (2,1);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (4,1);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (5,1);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (7,1);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (8,1);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (9,1);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (10,1);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (2,2);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (9,2);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (10,2);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (13,2);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (15,2);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (2,3);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (7,3);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (10,3);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (12,3);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (13,3);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (4,6);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (5,6);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (8,6);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (9,6);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (10,6);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (12,6);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (15,6);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (16,6);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (2,7);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (4,7);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (10,7);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (16,7);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (4,16);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (16,27);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (16,31);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (16,32);
insert  into `oj_column_topic`(`column_id`,`topic_id`) values (10,33);

/*Table structure for table `oj_course` */

CREATE TABLE `oj_course` (
  `course_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `course_name` text,
  `creator_id` bigint(20) NOT NULL,
  PRIMARY KEY (`course_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8;

/*Data for the table `oj_course` */

insert  into `oj_course`(`course_id`,`course_name`,`creator_id`) values (1,'测试班级',41);
insert  into `oj_course`(`course_id`,`course_name`,`creator_id`) values (2,'test',36);

/*Table structure for table `oj_course_exam` */

CREATE TABLE `oj_course_exam` (
  `course_id` bigint(20) NOT NULL,
  `exam_id` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Data for the table `oj_course_exam` */

insert  into `oj_course_exam`(`course_id`,`exam_id`) values (1,20);
insert  into `oj_course_exam`(`course_id`,`exam_id`) values (1,26);
insert  into `oj_course_exam`(`course_id`,`exam_id`) values (1,28);
insert  into `oj_course_exam`(`course_id`,`exam_id`) values (1,29);
insert  into `oj_course_exam`(`course_id`,`exam_id`) values (1,30);
insert  into `oj_course_exam`(`course_id`,`exam_id`) values (1,31);
insert  into `oj_course_exam`(`course_id`,`exam_id`) values (2,33);

/*Table structure for table `oj_exam` */

CREATE TABLE `oj_exam` (
  `exam_id` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `host_id` bigint(20) unsigned NOT NULL,
  `describe` varchar(255) DEFAULT '',
  `start_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '考试开始时间',
  `end_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '结束时间，默认为开始时间后七天',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '该项考试创建时间，和enabled字段搭配实现复用',
  `ranked` tinyint(1) NOT NULL DEFAULT '1' COMMENT '是否进行排行',
  `opened` tinyint(1) NOT NULL DEFAULT '1' COMMENT '是否公布成绩',
  `enabled` tinyint(1) NOT NULL DEFAULT '1',
  PRIMARY KEY (`exam_id`) USING BTREE,
  UNIQUE KEY `exam_id` (`exam_id`) USING BTREE,
  KEY `host_id` (`host_id`) USING BTREE,
  CONSTRAINT `oj_exam_ibfk_1` FOREIGN KEY (`host_id`) REFERENCES `oj_account` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=34 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;

/*Data for the table `oj_exam` */

insert  into `oj_exam`(`exam_id`,`host_id`,`describe`,`start_time`,`end_time`,`create_time`,`ranked`,`opened`,`enabled`) values (4,1,'my demo','2024-08-12 12:38:09','2026-08-12 12:38:09','2024-05-19 00:00:00',1,1,1);
insert  into `oj_exam`(`exam_id`,`host_id`,`describe`,`start_time`,`end_time`,`create_time`,`ranked`,`opened`,`enabled`) values (5,8,'haha exam','2024-08-05 12:55:55','2024-08-12 12:56:03','2024-08-05 12:56:03',1,1,0);
insert  into `oj_exam`(`exam_id`,`host_id`,`describe`,`start_time`,`end_time`,`create_time`,`ranked`,`opened`,`enabled`) values (9,8,'demo','2024-08-01 13:38:09','2024-08-31 13:38:09','2024-08-05 13:38:09',1,1,1);
insert  into `oj_exam`(`exam_id`,`host_id`,`describe`,`start_time`,`end_time`,`create_time`,`ranked`,`opened`,`enabled`) values (10,8,'猪猪侠','2024-08-05 15:34:34','2024-08-12 15:34:34','2024-08-05 15:34:34',1,1,1);
insert  into `oj_exam`(`exam_id`,`host_id`,`describe`,`start_time`,`end_time`,`create_time`,`ranked`,`opened`,`enabled`) values (11,8,'龙','2024-08-05 15:48:03','2024-09-04 06:14:45','2024-08-05 15:48:03',1,1,1);
insert  into `oj_exam`(`exam_id`,`host_id`,`describe`,`start_time`,`end_time`,`create_time`,`ranked`,`opened`,`enabled`) values (12,8,'6','2024-09-04 14:00:20','2024-09-11 14:00:20','2024-09-04 14:00:20',1,1,0);
insert  into `oj_exam`(`exam_id`,`host_id`,`describe`,`start_time`,`end_time`,`create_time`,`ranked`,`opened`,`enabled`) values (14,8,'666','2024-09-04 15:56:31','2024-09-11 15:56:31','2024-09-04 15:56:31',1,1,0);
insert  into `oj_exam`(`exam_id`,`host_id`,`describe`,`start_time`,`end_time`,`create_time`,`ranked`,`opened`,`enabled`) values (15,8,'666','2024-09-04 15:57:15','2024-09-11 15:57:15','2024-09-04 15:57:15',1,1,1);
insert  into `oj_exam`(`exam_id`,`host_id`,`describe`,`start_time`,`end_time`,`create_time`,`ranked`,`opened`,`enabled`) values (16,8,'6666','2024-09-04 15:57:21','2024-09-11 15:57:21','2024-09-04 15:57:21',1,1,0);
insert  into `oj_exam`(`exam_id`,`host_id`,`describe`,`start_time`,`end_time`,`create_time`,`ranked`,`opened`,`enabled`) values (17,8,'66666','2024-09-04 15:57:25','2024-09-11 15:57:25','2024-09-04 15:57:25',1,1,0);
insert  into `oj_exam`(`exam_id`,`host_id`,`describe`,`start_time`,`end_time`,`create_time`,`ranked`,`opened`,`enabled`) values (18,8,'666','2024-09-10 20:57:00','2024-09-26 12:57:00','2024-09-12 12:57:20',1,1,1);
insert  into `oj_exam`(`exam_id`,`host_id`,`describe`,`start_time`,`end_time`,`create_time`,`ranked`,`opened`,`enabled`) values (19,36,'期中测试','2025-08-01 12:49:23','2025-08-01 12:49:23','2025-08-01 12:49:23',1,1,1);
insert  into `oj_exam`(`exam_id`,`host_id`,`describe`,`start_time`,`end_time`,`create_time`,`ranked`,`opened`,`enabled`) values (20,36,'期末考试','2025-08-01 12:50:06','2025-08-01 12:50:06','2025-08-01 12:50:06',1,1,1);
insert  into `oj_exam`(`exam_id`,`host_id`,`describe`,`start_time`,`end_time`,`create_time`,`ranked`,`opened`,`enabled`) values (21,36,'666','2025-08-01 19:05:42','2025-08-01 19:05:42','2025-08-01 19:05:42',1,1,1);
insert  into `oj_exam`(`exam_id`,`host_id`,`describe`,`start_time`,`end_time`,`create_time`,`ranked`,`opened`,`enabled`) values (26,41,'testcourse','2025-09-07 17:27:22','2025-09-07 17:27:22','2025-09-07 17:27:22',1,1,1);
insert  into `oj_exam`(`exam_id`,`host_id`,`describe`,`start_time`,`end_time`,`create_time`,`ranked`,`opened`,`enabled`) values (27,41,'testcourse2','2025-09-07 17:44:38','2025-09-07 17:44:38','2025-09-07 17:44:38',1,1,1);
insert  into `oj_exam`(`exam_id`,`host_id`,`describe`,`start_time`,`end_time`,`create_time`,`ranked`,`opened`,`enabled`) values (28,41,'testcourse3','2025-09-08 15:15:16','2025-09-08 15:15:16','2025-09-08 15:15:16',1,1,1);
insert  into `oj_exam`(`exam_id`,`host_id`,`describe`,`start_time`,`end_time`,`create_time`,`ranked`,`opened`,`enabled`) values (29,41,'testcourse4','2025-09-09 21:20:26','2025-09-09 21:20:26','2025-09-09 21:20:26',1,1,1);
insert  into `oj_exam`(`exam_id`,`host_id`,`describe`,`start_time`,`end_time`,`create_time`,`ranked`,`opened`,`enabled`) values (30,41,'testcourse5','2025-09-09 21:27:21','2025-09-09 21:27:21','2025-09-09 21:27:21',1,1,1);
insert  into `oj_exam`(`exam_id`,`host_id`,`describe`,`start_time`,`end_time`,`create_time`,`ranked`,`opened`,`enabled`) values (31,41,'testcourse6','2025-09-09 21:30:19','2025-11-09 21:30:19','2025-09-09 21:30:19',1,1,1);
insert  into `oj_exam`(`exam_id`,`host_id`,`describe`,`start_time`,`end_time`,`create_time`,`ranked`,`opened`,`enabled`) values (32,36,'test1111','2025-09-03 20:04:00','2025-10-04 20:04:00','2025-09-11 20:04:49',1,1,1);
insert  into `oj_exam`(`exam_id`,`host_id`,`describe`,`start_time`,`end_time`,`create_time`,`ranked`,`opened`,`enabled`) values (33,36,'test','2025-09-11 12:09:00','2025-10-03 13:09:00','2025-09-11 20:09:43',1,1,1);

/*Table structure for table `oj_exam_participate` */

CREATE TABLE `oj_exam_participate` (
  `exam_id` int(10) unsigned NOT NULL,
  `participant_id` bigint(20) unsigned NOT NULL,
  PRIMARY KEY (`exam_id`,`participant_id`) USING BTREE,
  KEY `participant_id` (`participant_id`) USING BTREE,
  CONSTRAINT `oj_exam_participate_ibfk_1` FOREIGN KEY (`exam_id`) REFERENCES `oj_exam` (`exam_id`),
  CONSTRAINT `oj_exam_participate_ibfk_2` FOREIGN KEY (`participant_id`) REFERENCES `oj_account` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;

/*Data for the table `oj_exam_participate` */

/*Table structure for table `oj_exam_topic` */

CREATE TABLE `oj_exam_topic` (
  `exam_id` int(10) unsigned NOT NULL,
  `topic_id` int(10) unsigned NOT NULL,
  `score` int(10) unsigned NOT NULL,
  PRIMARY KEY (`exam_id`,`topic_id`) USING BTREE,
  KEY `topic_id` (`topic_id`) USING BTREE,
  CONSTRAINT `oj_exam_topic_ibfk_1` FOREIGN KEY (`exam_id`) REFERENCES `oj_exam` (`exam_id`),
  CONSTRAINT `oj_exam_topic_ibfk_2` FOREIGN KEY (`topic_id`) REFERENCES `oj_topic` (`topic_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;

/*Data for the table `oj_exam_topic` */

insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (4,1,25);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (4,2,25);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (4,3,25);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (4,6,25);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (5,6,50);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (5,7,50);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (9,1,50);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (9,6,50);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (10,1,50);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (10,7,50);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (11,1,20);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (11,2,20);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (11,3,20);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (12,2,100);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (14,25,100);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (15,25,100);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (16,25,100);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (17,25,100);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (18,2,21);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (18,23,32);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (19,1,50);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (19,2,50);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (20,1,10);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (20,23,10);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (21,1,50);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (28,1,50);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (28,16,50);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (29,1,100);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (30,2,100);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (31,2,100);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (32,23,100);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (33,16,50);
insert  into `oj_exam_topic`(`exam_id`,`topic_id`,`score`) values (33,23,50);

/*Table structure for table `oj_example` */

CREATE TABLE `oj_example` (
  `example_id` int(11) NOT NULL AUTO_INCREMENT,
  `topic_id` int(11) DEFAULT NULL,
  `input` varchar(255) DEFAULT NULL,
  `output` varchar(255) DEFAULT NULL,
  `showed` tinyint(1) DEFAULT '1',
  `assessed` tinyint(1) DEFAULT '1',
  PRIMARY KEY (`example_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=24 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;

/*Data for the table `oj_example` */

insert  into `oj_example`(`example_id`,`topic_id`,`input`,`output`,`showed`,`assessed`) values (2,12,'11','11',1,1);
insert  into `oj_example`(`example_id`,`topic_id`,`input`,`output`,`showed`,`assessed`) values (3,13,'213','321',1,1);
insert  into `oj_example`(`example_id`,`topic_id`,`input`,`output`,`showed`,`assessed`) values (4,14,'213','321',1,1);
insert  into `oj_example`(`example_id`,`topic_id`,`input`,`output`,`showed`,`assessed`) values (5,15,'321','312',1,1);
insert  into `oj_example`(`example_id`,`topic_id`,`input`,`output`,`showed`,`assessed`) values (6,16,'11','11',1,1);
insert  into `oj_example`(`example_id`,`topic_id`,`input`,`output`,`showed`,`assessed`) values (11,21,'77','77',1,1);
insert  into `oj_example`(`example_id`,`topic_id`,`input`,`output`,`showed`,`assessed`) values (13,23,'666','666',1,1);
insert  into `oj_example`(`example_id`,`topic_id`,`input`,`output`,`showed`,`assessed`) values (14,24,'11','11',1,1);
insert  into `oj_example`(`example_id`,`topic_id`,`input`,`output`,`showed`,`assessed`) values (15,25,'11','11',1,1);
insert  into `oj_example`(`example_id`,`topic_id`,`input`,`output`,`showed`,`assessed`) values (17,27,'111','111',1,1);
insert  into `oj_example`(`example_id`,`topic_id`,`input`,`output`,`showed`,`assessed`) values (21,31,'无','hello world',1,1);
insert  into `oj_example`(`example_id`,`topic_id`,`input`,`output`,`showed`,`assessed`) values (22,32,'1','2',1,1);
insert  into `oj_example`(`example_id`,`topic_id`,`input`,`output`,`showed`,`assessed`) values (23,33,'aaa','ccc',1,1);

/*Table structure for table `oj_example_result` */

CREATE TABLE `oj_example_result` (
  `example_id` int(11) NOT NULL,
  `result_id` int(11) DEFAULT NULL,
  `memory` varchar(255) DEFAULT NULL,
  `cpu_time` varchar(255) DEFAULT NULL,
  `real_time` varchar(255) DEFAULT NULL,
  `assessment_status` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`example_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;

/*Data for the table `oj_example_result` */

/*Table structure for table `oj_label` */

CREATE TABLE `oj_label` (
  `label_id` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `label_name` varchar(32) NOT NULL,
  PRIMARY KEY (`label_id`) USING BTREE,
  UNIQUE KEY `label_id` (`label_id`) USING BTREE,
  UNIQUE KEY `oj_label_pk` (`label_name`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;

/*Data for the table `oj_label` */

insert  into `oj_label`(`label_id`,`label_name`) values (28,'1');
insert  into `oj_label`(`label_id`,`label_name`) values (18,'zhuzhuhzu');
insert  into `oj_label`(`label_id`,`label_name`) values (9,'一维数组');
insert  into `oj_label`(`label_id`,`label_name`) values (10,'动态规划');
insert  into `oj_label`(`label_id`,`label_name`) values (12,'循环');
insert  into `oj_label`(`label_id`,`label_name`) values (11,'数组');
insert  into `oj_label`(`label_id`,`label_name`) values (25,'测试');

/*Table structure for table `oj_leaderboard` */

CREATE TABLE `oj_leaderboard` (
  `leaderboard_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NOT NULL,
  `period_type` varchar(100) NOT NULL,
  `period_date` datetime NOT NULL,
  `total_submissions` int(11) DEFAULT NULL,
  `ac_submissions` int(11) DEFAULT NULL,
  `acceptance_rate` double DEFAULT NULL,
  `ranking` int(11) DEFAULT NULL,
  PRIMARY KEY (`leaderboard_id`),
  UNIQUE KEY `user_period` (`user_id`,`period_type`,`period_date`)
) ENGINE=InnoDB AUTO_INCREMENT=28 DEFAULT CHARSET=utf8;

/*Data for the table `oj_leaderboard` */

insert  into `oj_leaderboard`(`leaderboard_id`,`user_id`,`period_type`,`period_date`,`total_submissions`,`ac_submissions`,`acceptance_rate`,`ranking`) values (2,41,'weekly','2025-08-18 00:00:00',3,2,0.6666666666666666,5);
insert  into `oj_leaderboard`(`leaderboard_id`,`user_id`,`period_type`,`period_date`,`total_submissions`,`ac_submissions`,`acceptance_rate`,`ranking`) values (7,41,'monthly','2025-07-01 00:00:00',1,1,1,1);
insert  into `oj_leaderboard`(`leaderboard_id`,`user_id`,`period_type`,`period_date`,`total_submissions`,`ac_submissions`,`acceptance_rate`,`ranking`) values (14,32,'weekly','2025-08-18 00:00:00',2,2,1,4);
insert  into `oj_leaderboard`(`leaderboard_id`,`user_id`,`period_type`,`period_date`,`total_submissions`,`ac_submissions`,`acceptance_rate`,`ranking`) values (18,4,'weekly','2025-08-18 00:00:00',4,3,0.75,2);
insert  into `oj_leaderboard`(`leaderboard_id`,`user_id`,`period_type`,`period_date`,`total_submissions`,`ac_submissions`,`acceptance_rate`,`ranking`) values (19,5,'weekly','2025-08-18 00:00:00',2,1,0.5,6);
insert  into `oj_leaderboard`(`leaderboard_id`,`user_id`,`period_type`,`period_date`,`total_submissions`,`ac_submissions`,`acceptance_rate`,`ranking`) values (22,2,'weekly','2025-08-18 00:00:00',3,3,1,1);
insert  into `oj_leaderboard`(`leaderboard_id`,`user_id`,`period_type`,`period_date`,`total_submissions`,`ac_submissions`,`acceptance_rate`,`ranking`) values (23,3,'weekly','2025-08-18 00:00:00',2,2,1,3);
insert  into `oj_leaderboard`(`leaderboard_id`,`user_id`,`period_type`,`period_date`,`total_submissions`,`ac_submissions`,`acceptance_rate`,`ranking`) values (24,41,'weekly','2025-09-08 00:00:00',4,3,0.75,1);
insert  into `oj_leaderboard`(`leaderboard_id`,`user_id`,`period_type`,`period_date`,`total_submissions`,`ac_submissions`,`acceptance_rate`,`ranking`) values (27,41,'monthly','2025-09-01 00:00:00',4,3,0.75,1);

/*Table structure for table `oj_like` */

CREATE TABLE `oj_like` (
  `like_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `solution_id` int(11) DEFAULT NULL,
  `comment_id` int(11) DEFAULT NULL,
  `user_id` int(11) DEFAULT NULL,
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `enable` tinyint(1) DEFAULT '1',
  `is_read` tinyint(1) DEFAULT '0',
  PRIMARY KEY (`like_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=144 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;

/*Data for the table `oj_like` */

insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (2,3,NULL,8,'2024-08-10 19:21:53',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (3,3,NULL,30,'2024-08-10 19:21:53',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (4,NULL,1,30,'2024-08-10 19:28:18',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (15,6,NULL,8,'2024-08-12 13:18:56',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (19,1,NULL,30,'2024-08-12 13:24:45',0,1);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (24,4,NULL,8,'2024-08-12 23:36:14',1,1);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (25,4,NULL,30,'2024-08-13 11:34:38',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (38,NULL,9,30,'2024-08-13 22:45:51',1,1);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (41,NULL,6,8,'2024-08-14 08:57:12',1,1);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (42,NULL,9,8,'2024-08-14 08:57:20',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (43,NULL,8,8,'2024-08-14 08:57:24',1,1);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (45,NULL,10,8,'2024-08-14 19:00:03',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (50,NULL,27,8,'2024-08-15 12:35:35',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (51,NULL,12,30,'2024-08-15 13:57:36',1,1);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (52,9,NULL,8,'2024-08-15 14:35:41',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (53,10,NULL,8,'2024-08-15 14:38:00',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (54,10,NULL,30,'2024-08-15 14:38:13',0,1);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (58,NULL,48,8,'2024-08-15 23:37:51',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (61,NULL,43,30,'2024-08-16 00:24:32',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (62,NULL,43,8,'2024-08-16 13:23:19',1,1);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (63,9,NULL,30,'2024-08-16 15:35:11',0,1);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (64,NULL,67,8,'2024-08-16 15:35:45',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (66,NULL,68,30,'2024-08-16 15:36:05',0,1);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (67,NULL,69,30,'2024-08-16 15:40:36',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (68,15,NULL,30,'2024-08-16 18:25:24',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (69,15,NULL,8,'2024-08-16 18:25:30',1,1);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (72,17,NULL,8,'2024-09-04 16:09:03',1,1);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (73,17,NULL,30,'2024-09-04 16:09:08',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (75,NULL,106,30,'2024-09-04 16:15:26',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (76,NULL,108,30,'2024-09-04 16:15:29',0,1);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (77,NULL,109,30,'2024-09-04 16:15:30',0,1);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (78,NULL,106,8,'2024-09-04 16:16:01',1,1);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (79,NULL,107,8,'2024-09-04 16:19:11',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (80,NULL,112,8,'2024-09-12 13:08:25',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (81,NULL,112,30,'2024-09-12 13:08:45',1,1);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (83,NULL,117,8,'2024-09-12 19:22:37',1,1);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (84,19,NULL,8,'2024-09-12 19:23:13',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (85,19,NULL,32,'2024-09-12 19:27:28',1,1);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (86,18,NULL,32,'2024-09-12 19:27:50',1,1);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (87,24,NULL,8,'2024-09-18 19:16:05',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (88,2,NULL,8,'2024-09-18 20:33:47',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (97,NULL,16,41,'2025-08-18 16:17:38',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (98,NULL,16,41,'2025-08-18 16:17:43',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (99,NULL,16,41,'2025-08-18 16:17:57',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (100,NULL,16,41,'2025-08-18 16:20:54',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (101,NULL,16,41,'2025-08-18 16:25:20',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (102,NULL,16,41,'2025-08-18 16:25:24',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (103,NULL,16,41,'2025-08-18 16:25:24',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (104,NULL,16,41,'2025-08-18 16:25:24',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (105,NULL,16,41,'2025-08-18 16:25:25',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (106,NULL,16,41,'2025-08-18 16:25:25',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (107,NULL,16,41,'2025-08-18 16:25:25',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (108,NULL,16,41,'2025-08-18 16:25:25',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (109,NULL,16,41,'2025-08-18 16:25:25',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (110,NULL,16,41,'2025-08-18 16:25:25',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (111,NULL,16,41,'2025-08-18 16:25:26',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (112,NULL,16,41,'2025-08-18 16:25:26',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (113,NULL,16,41,'2025-08-18 16:25:26',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (114,NULL,16,41,'2025-08-18 16:25:26',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (115,NULL,16,41,'2025-08-18 16:26:21',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (116,NULL,118,41,'2025-08-18 16:27:19',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (117,NULL,118,41,'2025-08-18 16:27:24',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (118,NULL,118,41,'2025-08-18 16:28:00',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (119,NULL,118,41,'2025-08-18 16:29:43',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (120,NULL,122,41,'2025-08-18 16:32:34',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (121,NULL,118,41,'2025-08-18 16:38:20',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (122,NULL,118,41,'2025-08-18 16:38:52',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (123,NULL,118,41,'2025-08-18 16:38:54',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (124,NULL,118,41,'2025-08-18 16:40:26',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (125,NULL,118,41,'2025-08-18 16:40:55',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (126,NULL,118,41,'2025-08-18 16:42:25',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (127,NULL,118,41,'2025-08-18 16:44:01',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (128,NULL,122,41,'2025-08-18 16:44:13',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (129,NULL,122,41,'2025-08-18 16:44:52',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (130,NULL,122,41,'2025-08-18 16:46:10',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (131,NULL,122,41,'2025-08-18 16:46:13',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (132,NULL,122,41,'2025-08-18 16:46:15',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (133,NULL,122,41,'2025-08-18 16:46:15',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (134,NULL,122,41,'2025-08-18 16:46:15',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (135,NULL,122,41,'2025-08-18 16:46:16',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (136,NULL,122,41,'2025-08-18 16:46:16',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (137,NULL,122,41,'2025-08-18 16:46:16',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (138,NULL,120,41,'2025-08-18 16:46:46',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (139,16,NULL,41,'2025-08-18 16:48:54',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (140,35,NULL,41,'2025-08-19 16:26:07',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (141,34,NULL,41,'2025-08-19 16:35:50',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (142,NULL,118,36,'2025-09-11 20:11:44',1,0);
insert  into `oj_like`(`like_id`,`solution_id`,`comment_id`,`user_id`,`create_time`,`enable`,`is_read`) values (143,16,NULL,36,'2025-09-11 20:11:54',1,0);

/*Table structure for table `oj_message` */

CREATE TABLE `oj_message` (
  `message_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `type_id` int(11) NOT NULL COMMENT '为1就是公告，2是发给个人的',
  `user_id` bigint(20) DEFAULT NULL,
  `title` varchar(255) NOT NULL,
  `content` varchar(255) NOT NULL,
  `send_to_user_id` bigint(20) DEFAULT NULL,
  `send_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `is_read` tinyint(1) DEFAULT '0',
  PRIMARY KEY (`message_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=52 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;

/*Data for the table `oj_message` */

insert  into `oj_message`(`message_id`,`type_id`,`user_id`,`title`,`content`,`send_to_user_id`,`send_time`,`is_read`) values (40,2,NULL,'删除提醒','你的题解测试被管理员删除了',30,'2024-09-12 19:24:15',1);
insert  into `oj_message`(`message_id`,`type_id`,`user_id`,`title`,`content`,`send_to_user_id`,`send_time`,`is_read`) values (41,2,NULL,'删除提醒','你的题解好被管理员删除了',30,'2024-09-12 19:24:52',1);
insert  into `oj_message`(`message_id`,`type_id`,`user_id`,`title`,`content`,`send_to_user_id`,`send_time`,`is_read`) values (42,2,NULL,'未实名提醒','请前往个人中心进行实名',32,'2024-09-12 19:26:46',0);
insert  into `oj_message`(`message_id`,`type_id`,`user_id`,`title`,`content`,`send_to_user_id`,`send_time`,`is_read`) values (43,2,NULL,'未实名提醒','请前往个人中心进行实名',32,'2024-09-12 19:27:23',0);
insert  into `oj_message`(`message_id`,`type_id`,`user_id`,`title`,`content`,`send_to_user_id`,`send_time`,`is_read`) values (44,2,NULL,'test','test',41,'2025-08-28 15:14:04',1);
insert  into `oj_message`(`message_id`,`type_id`,`user_id`,`title`,`content`,`send_to_user_id`,`send_time`,`is_read`) values (45,3,NULL,'题目审核','31',NULL,'2025-08-29 21:38:02',1);
insert  into `oj_message`(`message_id`,`type_id`,`user_id`,`title`,`content`,`send_to_user_id`,`send_time`,`is_read`) values (46,2,NULL,'题目审核结果通知','您提交的题目（ID: 31）审核已通过。',41,'2025-08-30 01:44:31',1);
insert  into `oj_message`(`message_id`,`type_id`,`user_id`,`title`,`content`,`send_to_user_id`,`send_time`,`is_read`) values (47,1,NULL,'test','公告测试',NULL,'2025-09-11 13:02:29',0);
insert  into `oj_message`(`message_id`,`type_id`,`user_id`,`title`,`content`,`send_to_user_id`,`send_time`,`is_read`) values (48,3,NULL,'题目待审核','32',NULL,'2025-09-11 17:43:31',1);
insert  into `oj_message`(`message_id`,`type_id`,`user_id`,`title`,`content`,`send_to_user_id`,`send_time`,`is_read`) values (49,2,NULL,'题目审核结果通知','您提交的题目（ID: 32）审核已拒绝。',41,'2025-09-11 19:55:30',1);
insert  into `oj_message`(`message_id`,`type_id`,`user_id`,`title`,`content`,`send_to_user_id`,`send_time`,`is_read`) values (50,3,NULL,'题目待审核','33',NULL,'2025-09-11 20:21:42',1);
insert  into `oj_message`(`message_id`,`type_id`,`user_id`,`title`,`content`,`send_to_user_id`,`send_time`,`is_read`) values (51,2,NULL,'题目审核结果通知','您提交的题目（ID: 33）审核已通过。',41,'2025-09-11 20:23:51',1);

/*Table structure for table `oj_message_account` */

CREATE TABLE `oj_message_account` (
  `message_id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `all_read` tinyint(1) DEFAULT '0',
  PRIMARY KEY (`message_id`,`user_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;

/*Data for the table `oj_message_account` */

/*Table structure for table `oj_message_type` */

CREATE TABLE `oj_message_type` (
  `type_id` int(11) NOT NULL AUTO_INCREMENT,
  `type_name` varchar(255) NOT NULL,
  `type_describe` varchar(255) NOT NULL,
  PRIMARY KEY (`type_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;

/*Data for the table `oj_message_type` */

/*Table structure for table `oj_role` */

CREATE TABLE `oj_role` (
  `role_id` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `role_name` varchar(32) NOT NULL,
  `role_describe` varchar(100) NOT NULL,
  PRIMARY KEY (`role_id`) USING BTREE,
  UNIQUE KEY `role_id` (`role_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;

/*Data for the table `oj_role` */

insert  into `oj_role`(`role_id`,`role_name`,`role_describe`) values (1,'ROLE_ADMIN','管理员');
insert  into `oj_role`(`role_id`,`role_name`,`role_describe`) values (2,'ROLE_USER','普通用户');

/*Table structure for table `oj_sample` */

CREATE TABLE `oj_sample` (
  `sample_id` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `topic_id` int(10) unsigned NOT NULL,
  `input` longtext NOT NULL,
  `output` longtext NOT NULL,
  `showed` tinyint(1) NOT NULL DEFAULT '1' COMMENT '是否展示',
  `assessed` tinyint(1) NOT NULL DEFAULT '1' COMMENT '是否参与测评',
  PRIMARY KEY (`sample_id`) USING BTREE,
  UNIQUE KEY `example_id` (`sample_id`) USING BTREE,
  KEY `topic_id` (`topic_id`) USING BTREE,
  CONSTRAINT `oj_sample_ibfk_1` FOREIGN KEY (`topic_id`) REFERENCES `oj_topic` (`topic_id`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;

/*Data for the table `oj_sample` */

insert  into `oj_sample`(`sample_id`,`topic_id`,`input`,`output`,`showed`,`assessed`) values (9,6,'1 2','3',1,1);
insert  into `oj_sample`(`sample_id`,`topic_id`,`input`,`output`,`showed`,`assessed`) values (10,6,'2 3','5',1,1);
insert  into `oj_sample`(`sample_id`,`topic_id`,`input`,`output`,`showed`,`assessed`) values (11,6,'3 4','7',1,1);
insert  into `oj_sample`(`sample_id`,`topic_id`,`input`,`output`,`showed`,`assessed`) values (12,6,'4 5','9',1,1);

/*Table structure for table `oj_sample_result` */

CREATE TABLE `oj_sample_result` (
  `sample_result_id` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `sample_id` int(10) unsigned NOT NULL,
  `result_id` int(10) unsigned NOT NULL,
  `memory` int(10) unsigned NOT NULL,
  `time` int(10) unsigned NOT NULL,
  `assessment_status` enum('AC','WA','TLE','OLE','MLE','RE','PE','CE') NOT NULL,
  PRIMARY KEY (`sample_result_id`) USING BTREE,
  UNIQUE KEY `example_result_id` (`sample_result_id`) USING BTREE,
  KEY `example_id` (`sample_id`) USING BTREE,
  KEY `result_id` (`result_id`) USING BTREE,
  KEY `assessment_status` (`assessment_status`) USING BTREE,
  CONSTRAINT `oj_sample_result_ibfk_1` FOREIGN KEY (`sample_id`) REFERENCES `oj_sample` (`sample_id`),
  CONSTRAINT `oj_sample_result_ibfk_2` FOREIGN KEY (`result_id`) REFERENCES `oj_topic_result` (`topic_result_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;

/*Data for the table `oj_sample_result` */

/*Table structure for table `oj_submission` */

CREATE TABLE `oj_submission` (
  `submission_id` bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) unsigned NOT NULL,
  `exam_id` bigint(20) DEFAULT NULL,
  `topic_id` bigint(20) unsigned DEFAULT NULL,
  `status` text,
  `submit_time` datetime DEFAULT NULL,
  `execution_time` int(11) DEFAULT NULL,
  `memory_usage` int(11) DEFAULT NULL,
  `code` text,
  `lang` text,
  PRIMARY KEY (`submission_id`)
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8;

/*Data for the table `oj_submission` */

insert  into `oj_submission`(`submission_id`,`user_id`,`exam_id`,`topic_id`,`status`,`submit_time`,`execution_time`,`memory_usage`,`code`,`lang`) values (1,41,20,23,'AC','2025-08-20 22:27:06',1,1,'printf','c');
insert  into `oj_submission`(`submission_id`,`user_id`,`exam_id`,`topic_id`,`status`,`submit_time`,`execution_time`,`memory_usage`,`code`,`lang`) values (2,41,20,21,'AC','2025-07-25 23:23:47',2,1,'scanf','c');
insert  into `oj_submission`(`submission_id`,`user_id`,`exam_id`,`topic_id`,`status`,`submit_time`,`execution_time`,`memory_usage`,`code`,`lang`) values (3,41,20,23,'WA','2025-08-19 19:01:43',3,2,'iostream','c++');
insert  into `oj_submission`(`submission_id`,`user_id`,`exam_id`,`topic_id`,`status`,`submit_time`,`execution_time`,`memory_usage`,`code`,`lang`) values (4,41,NULL,22,'AC','2025-08-24 19:03:01',1,1,'sout','java');
insert  into `oj_submission`(`submission_id`,`user_id`,`exam_id`,`topic_id`,`status`,`submit_time`,`execution_time`,`memory_usage`,`code`,`lang`) values (5,32,20,21,'AC','2025-08-22 19:04:24',1,1,'vvv','c');
insert  into `oj_submission`(`submission_id`,`user_id`,`exam_id`,`topic_id`,`status`,`submit_time`,`execution_time`,`memory_usage`,`code`,`lang`) values (6,32,NULL,23,'AC','2025-08-20 19:03:54',1,1,'aaa','c');
insert  into `oj_submission`(`submission_id`,`user_id`,`exam_id`,`topic_id`,`status`,`submit_time`,`execution_time`,`memory_usage`,`code`,`lang`) values (7,5,20,23,'AC','2025-08-20 19:19:16',NULL,NULL,NULL,NULL);
insert  into `oj_submission`(`submission_id`,`user_id`,`exam_id`,`topic_id`,`status`,`submit_time`,`execution_time`,`memory_usage`,`code`,`lang`) values (8,5,20,22,'WA','2025-08-20 19:19:25',NULL,NULL,NULL,NULL);
insert  into `oj_submission`(`submission_id`,`user_id`,`exam_id`,`topic_id`,`status`,`submit_time`,`execution_time`,`memory_usage`,`code`,`lang`) values (9,4,NULL,23,'AC','2025-08-20 19:19:31',NULL,NULL,NULL,NULL);
insert  into `oj_submission`(`submission_id`,`user_id`,`exam_id`,`topic_id`,`status`,`submit_time`,`execution_time`,`memory_usage`,`code`,`lang`) values (10,4,NULL,22,'AC','2025-08-19 19:19:36',NULL,NULL,NULL,NULL);
insert  into `oj_submission`(`submission_id`,`user_id`,`exam_id`,`topic_id`,`status`,`submit_time`,`execution_time`,`memory_usage`,`code`,`lang`) values (11,4,NULL,21,'AC','2025-08-21 19:19:39',NULL,NULL,NULL,NULL);
insert  into `oj_submission`(`submission_id`,`user_id`,`exam_id`,`topic_id`,`status`,`submit_time`,`execution_time`,`memory_usage`,`code`,`lang`) values (12,4,NULL,20,'WA','2025-08-21 19:19:42',NULL,NULL,NULL,NULL);
insert  into `oj_submission`(`submission_id`,`user_id`,`exam_id`,`topic_id`,`status`,`submit_time`,`execution_time`,`memory_usage`,`code`,`lang`) values (13,3,NULL,21,'AC','2025-08-21 20:58:35',1,NULL,NULL,NULL);
insert  into `oj_submission`(`submission_id`,`user_id`,`exam_id`,`topic_id`,`status`,`submit_time`,`execution_time`,`memory_usage`,`code`,`lang`) values (14,2,NULL,21,'AC','2025-08-21 20:58:39',1,NULL,NULL,NULL);
insert  into `oj_submission`(`submission_id`,`user_id`,`exam_id`,`topic_id`,`status`,`submit_time`,`execution_time`,`memory_usage`,`code`,`lang`) values (15,3,NULL,20,'AC','2025-08-20 20:58:41',1,NULL,NULL,NULL);
insert  into `oj_submission`(`submission_id`,`user_id`,`exam_id`,`topic_id`,`status`,`submit_time`,`execution_time`,`memory_usage`,`code`,`lang`) values (16,2,NULL,20,'AC','2025-08-22 20:58:47',1,NULL,NULL,NULL);
insert  into `oj_submission`(`submission_id`,`user_id`,`exam_id`,`topic_id`,`status`,`submit_time`,`execution_time`,`memory_usage`,`code`,`lang`) values (17,2,NULL,19,'AC','2025-08-22 20:58:55',1,NULL,NULL,NULL);
insert  into `oj_submission`(`submission_id`,`user_id`,`exam_id`,`topic_id`,`status`,`submit_time`,`execution_time`,`memory_usage`,`code`,`lang`) values (18,41,31,2,'AC','2025-09-09 23:04:01',NULL,NULL,NULL,NULL);
insert  into `oj_submission`(`submission_id`,`user_id`,`exam_id`,`topic_id`,`status`,`submit_time`,`execution_time`,`memory_usage`,`code`,`lang`) values (19,41,31,2,'WA','2025-09-09 23:07:53',NULL,NULL,NULL,NULL);
insert  into `oj_submission`(`submission_id`,`user_id`,`exam_id`,`topic_id`,`status`,`submit_time`,`execution_time`,`memory_usage`,`code`,`lang`) values (20,41,31,2,'AC','2025-09-11 19:36:46',NULL,NULL,NULL,NULL);
insert  into `oj_submission`(`submission_id`,`user_id`,`exam_id`,`topic_id`,`status`,`submit_time`,`execution_time`,`memory_usage`,`code`,`lang`) values (21,41,31,2,'AC','2025-09-11 20:26:47',NULL,NULL,NULL,NULL);

/*Table structure for table `oj_topic` */

CREATE TABLE `oj_topic` (
  `topic_id` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `upload_user_id` bigint(20) unsigned NOT NULL,
  `title` varchar(32) NOT NULL COMMENT '标题',
  `content` text NOT NULL COMMENT '题面',
  `difficulty` enum('低','中','高') NOT NULL,
  `limited_memory` int(10) unsigned NOT NULL COMMENT '限制内存',
  `limited_time` int(10) unsigned NOT NULL COMMENT '限制时间',
  `input_describe` text NOT NULL COMMENT '输入描述',
  `output_describe` text NOT NULL COMMENT '输出描述',
  `enabled_solution` tinyint(1) NOT NULL DEFAULT '1' COMMENT '是否开启题解',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '题目创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '题目更新时间',
  `precautions` varchar(32) DEFAULT '' COMMENT '注意事项',
  `from` varchar(64) NOT NULL DEFAULT 'Kexie',
  `topic_enabled` tinyint(1) NOT NULL DEFAULT '1',
  PRIMARY KEY (`topic_id`) USING BTREE,
  UNIQUE KEY `topic_id` (`topic_id`) USING BTREE,
  KEY `upload_user_id` (`upload_user_id`) USING BTREE,
  CONSTRAINT `oj_topic_ibfk_1` FOREIGN KEY (`upload_user_id`) REFERENCES `oj_account` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=34 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;

/*Data for the table `oj_topic` */

insert  into `oj_topic`(`topic_id`,`upload_user_id`,`title`,`content`,`difficulty`,`limited_memory`,`limited_time`,`input_describe`,`output_describe`,`enabled_solution`,`create_time`,`update_time`,`precautions`,`from`,`topic_enabled`) values (1,1,'A + B','A + B','低',64,1,'test','test',1,'2024-05-15 14:04:08','2024-05-15 14:03:51','无','test',1);
insert  into `oj_topic`(`topic_id`,`upload_user_id`,`title`,`content`,`difficulty`,`limited_memory`,`limited_time`,`input_describe`,`output_describe`,`enabled_solution`,`create_time`,`update_time`,`precautions`,`from`,`topic_enabled`) values (2,1,'A + B 2','A + B 2','中',64,1,'test2','test2',1,'2024-05-15 14:04:08','2024-05-15 14:03:51','无','test2',1);
insert  into `oj_topic`(`topic_id`,`upload_user_id`,`title`,`content`,`difficulty`,`limited_memory`,`limited_time`,`input_describe`,`output_describe`,`enabled_solution`,`create_time`,`update_time`,`precautions`,`from`,`topic_enabled`) values (3,1,'A + B 3','','高',64,1,'暂无','暂无',0,'2024-05-15 14:04:08','2024-05-15 14:03:51','','',1);
insert  into `oj_topic`(`topic_id`,`upload_user_id`,`title`,`content`,`difficulty`,`limited_memory`,`limited_time`,`input_describe`,`output_describe`,`enabled_solution`,`create_time`,`update_time`,`precautions`,`from`,`topic_enabled`) values (6,2,'A + B 4','A + B 4','高',64,1,'输入两个数','输出两个数的和',1,'2024-05-16 00:00:00','2024-05-16 13:42:26','不要忘记c语言要写return','test4',1);
insert  into `oj_topic`(`topic_id`,`upload_user_id`,`title`,`content`,`difficulty`,`limited_memory`,`limited_time`,`input_describe`,`output_describe`,`enabled_solution`,`create_time`,`update_time`,`precautions`,`from`,`topic_enabled`) values (7,8,'A + B 7','好好玩','高',64,1,'笑','不笑',1,'2024-08-01 18:36:30','2024-08-01 18:36:30','无所谓了','111',1);
insert  into `oj_topic`(`topic_id`,`upload_user_id`,`title`,`content`,`difficulty`,`limited_memory`,`limited_time`,`input_describe`,`output_describe`,`enabled_solution`,`create_time`,`update_time`,`precautions`,`from`,`topic_enabled`) values (12,8,'1212','1212','低',1212,11,'11','11',0,'2024-08-17 23:45:39','2024-08-17 23:45:39','11','11',1);
insert  into `oj_topic`(`topic_id`,`upload_user_id`,`title`,`content`,`difficulty`,`limited_memory`,`limited_time`,`input_describe`,`output_describe`,`enabled_solution`,`create_time`,`update_time`,`precautions`,`from`,`topic_enabled`) values (13,8,'123','23','高',213,321,'312','321',0,'2024-08-17 23:54:16','2024-08-17 23:54:16','321','321',1);
insert  into `oj_topic`(`topic_id`,`upload_user_id`,`title`,`content`,`difficulty`,`limited_memory`,`limited_time`,`input_describe`,`output_describe`,`enabled_solution`,`create_time`,`update_time`,`precautions`,`from`,`topic_enabled`) values (14,8,'123','23','高',213,321,'312','321',0,'2024-08-17 23:54:23','2024-08-17 23:54:23','321','321',1);
insert  into `oj_topic`(`topic_id`,`upload_user_id`,`title`,`content`,`difficulty`,`limited_memory`,`limited_time`,`input_describe`,`output_describe`,`enabled_solution`,`create_time`,`update_time`,`precautions`,`from`,`topic_enabled`) values (15,8,'123','123','高',11,11,'11','11',0,'2024-08-17 23:56:03','2024-08-17 23:56:03','11','12',1);
insert  into `oj_topic`(`topic_id`,`upload_user_id`,`title`,`content`,`difficulty`,`limited_memory`,`limited_time`,`input_describe`,`output_describe`,`enabled_solution`,`create_time`,`update_time`,`precautions`,`from`,`topic_enabled`) values (16,8,'111','11','高',11,11,'11','11',1,'2024-08-17 23:59:09','2024-08-17 23:59:09','11','11',1);
insert  into `oj_topic`(`topic_id`,`upload_user_id`,`title`,`content`,`difficulty`,`limited_memory`,`limited_time`,`input_describe`,`output_describe`,`enabled_solution`,`create_time`,`update_time`,`precautions`,`from`,`topic_enabled`) values (21,8,'77','77','高',7,77,'77','77',1,'2024-08-18 00:30:07','2024-08-18 00:30:07','77','77',1);
insert  into `oj_topic`(`topic_id`,`upload_user_id`,`title`,`content`,`difficulty`,`limited_memory`,`limited_time`,`input_describe`,`output_describe`,`enabled_solution`,`create_time`,`update_time`,`precautions`,`from`,`topic_enabled`) values (23,8,'666','kyia ','高',666,666,'77','77',1,'2024-09-04 14:24:51','2024-09-04 14:24:51','77','77',1);
insert  into `oj_topic`(`topic_id`,`upload_user_id`,`title`,`content`,`difficulty`,`limited_memory`,`limited_time`,`input_describe`,`output_describe`,`enabled_solution`,`create_time`,`update_time`,`precautions`,`from`,`topic_enabled`) values (24,8,'11','11','低',11,11,'11','11',1,'2024-09-04 15:50:17','2024-09-04 15:50:17','11','11',1);
insert  into `oj_topic`(`topic_id`,`upload_user_id`,`title`,`content`,`difficulty`,`limited_memory`,`limited_time`,`input_describe`,`output_describe`,`enabled_solution`,`create_time`,`update_time`,`precautions`,`from`,`topic_enabled`) values (25,8,'11','11','中',11,11,'11','11',1,'2024-09-04 15:55:05','2024-09-04 15:55:05','11','11',1);
insert  into `oj_topic`(`topic_id`,`upload_user_id`,`title`,`content`,`difficulty`,`limited_memory`,`limited_time`,`input_describe`,`output_describe`,`enabled_solution`,`create_time`,`update_time`,`precautions`,`from`,`topic_enabled`) values (27,8,'789','111','中',11,11,'11','11',1,'2024-09-12 19:19:22','2024-09-12 19:19:22','11','11',1);
insert  into `oj_topic`(`topic_id`,`upload_user_id`,`title`,`content`,`difficulty`,`limited_memory`,`limited_time`,`input_describe`,`output_describe`,`enabled_solution`,`create_time`,`update_time`,`precautions`,`from`,`topic_enabled`) values (31,41,'hello world','输出helloworld','低',1048576,1,'无输入','直接输出',1,'2025-08-27 17:15:35','2025-08-27 17:15:35','','',1);
insert  into `oj_topic`(`topic_id`,`upload_user_id`,`title`,`content`,`difficulty`,`limited_memory`,`limited_time`,`input_describe`,`output_describe`,`enabled_solution`,`create_time`,`update_time`,`precautions`,`from`,`topic_enabled`) values (32,41,'test topic','testtesttest','低',1048576,1,'11111','222222',1,'2025-09-11 17:43:31','2025-09-11 17:43:31','无','无',0);
insert  into `oj_topic`(`topic_id`,`upload_user_id`,`title`,`content`,`difficulty`,`limited_memory`,`limited_time`,`input_describe`,`output_describe`,`enabled_solution`,`create_time`,`update_time`,`precautions`,`from`,`topic_enabled`) values (33,41,'hello world','111223','低',1048576,1,'aaa','ssss',1,'2025-09-11 20:21:42','2025-09-11 20:21:42','qwq','ffd',1);

/*Table structure for table `oj_topic_label` */

CREATE TABLE `oj_topic_label` (
  `label_id` int(10) unsigned NOT NULL,
  `topic_id` int(10) unsigned NOT NULL,
  PRIMARY KEY (`label_id`,`topic_id`) USING BTREE,
  KEY `topic_id` (`topic_id`) USING BTREE,
  CONSTRAINT `oj_topic_label_ibfk_1` FOREIGN KEY (`topic_id`) REFERENCES `oj_topic` (`topic_id`),
  CONSTRAINT `oj_topic_label_ibfk_2` FOREIGN KEY (`label_id`) REFERENCES `oj_label` (`label_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;

/*Data for the table `oj_topic_label` */

insert  into `oj_topic_label`(`label_id`,`topic_id`) values (9,1);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (10,1);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (11,1);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (9,2);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (10,2);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (9,6);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (10,6);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (11,6);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (12,6);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (9,7);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (10,7);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (11,7);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (9,12);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (11,13);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (11,14);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (9,15);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (10,16);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (9,21);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (9,23);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (9,24);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (28,25);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (9,27);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (25,31);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (28,31);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (9,32);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (18,32);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (28,32);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (9,33);
insert  into `oj_topic_label`(`label_id`,`topic_id`) values (10,33);

/*Table structure for table `oj_topic_result` */

CREATE TABLE `oj_topic_result` (
  `topic_result_id` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) unsigned NOT NULL,
  `topic_id` int(10) unsigned NOT NULL,
  `code` text NOT NULL,
  `hash` char(64) DEFAULT NULL,
  `exam_id` int(10) unsigned DEFAULT NULL,
  `score` int(10) unsigned DEFAULT NULL,
  `all_time` int(10) unsigned DEFAULT NULL,
  `status` enum('AC','WA','TLE','OLE','MLE','RE','PE','CE') DEFAULT NULL,
  PRIMARY KEY (`topic_result_id`) USING BTREE,
  UNIQUE KEY `result_id` (`topic_result_id`) USING BTREE,
  KEY `topic_id` (`topic_id`) USING BTREE,
  KEY `exam_id` (`exam_id`) USING BTREE,
  KEY `user_id` (`user_id`,`topic_id`) USING BTREE,
  CONSTRAINT `oj_topic_result_ibfk_1` FOREIGN KEY (`topic_id`) REFERENCES `oj_topic` (`topic_id`),
  CONSTRAINT `oj_topic_result_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `oj_account` (`user_id`),
  CONSTRAINT `oj_topic_result_ibfk_3` FOREIGN KEY (`exam_id`) REFERENCES `oj_exam` (`exam_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;

/*Data for the table `oj_topic_result` */

/*Table structure for table `oj_topic_solution` */

CREATE TABLE `oj_topic_solution` (
  `solution_id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NOT NULL,
  `topic_id` int(11) NOT NULL,
  `title` varchar(32) NOT NULL,
  `solution_content` varchar(255) NOT NULL,
  `pined` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否置顶',
  `enabled` tinyint(1) DEFAULT '1',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`solution_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=36 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;

/*Data for the table `oj_topic_solution` */

insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (1,8,7,'一个测试','#include<stdio.h>',0,1,'2024-08-06 11:29:17');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (2,8,2,'demo','12345678',0,1,'2024-08-06 11:38:37');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (4,30,7,'xixi','7777777',0,0,'2024-08-08 11:13:43');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (6,8,3,'121','222',0,1,'2024-08-11 22:56:37');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (7,31,3,'haha','h',0,1,'2024-08-11 22:59:35');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (9,8,7,'111','111',0,1,'2024-08-12 15:47:01');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (10,8,7,'666','6666',0,0,'2024-08-15 14:37:32');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (11,8,7,'猪','猪猪猪',1,0,'2024-08-16 10:49:14');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (12,30,7,'哈哈','111',0,0,'2024-08-16 14:55:51');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (13,30,7,'121341516','猪猪猪猪猪猪',0,0,'2024-08-16 15:28:55');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (14,8,7,'1','1',0,0,'2024-08-16 18:24:51');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (15,30,7,'就是玩儿','happy',1,1,'2024-08-16 18:25:21');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (16,8,23,'这样子','#include<stdio>',0,1,'2024-09-04 15:34:11');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (17,30,25,'测试','测试',0,1,'2024-09-04 16:08:58');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (18,8,27,'121121','123123',0,1,'2024-09-12 19:20:32');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (19,8,27,'121121','www',0,1,'2024-09-12 19:20:42');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (20,30,27,'测试','测试',0,0,'2024-09-12 19:23:55');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (21,30,27,'好','好',0,0,'2024-09-12 19:24:50');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (22,32,27,'1','1',0,1,'2024-09-12 19:28:01');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (23,32,27,'1','1',0,1,'2024-09-12 19:28:14');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (24,8,2,'1111','P',0,1,'2024-09-18 19:15:57');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (25,8,2,'111','111',1,1,'2024-09-18 20:50:43');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (26,41,23,'1z','#1z',0,1,'2025-08-18 17:15:31');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (27,41,23,'666','**六百六十六**',0,1,'2025-08-18 17:18:21');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (28,41,23,'test','*斜体*\n`#include<iostream>`\n```\nusing namespace std;\n```\n[链接](地址)\n',0,1,'2025-08-18 17:28:01');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (29,41,23,'标题','#标题',0,1,'2025-08-18 17:34:41');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (30,41,23,'下一页','[考试](exam.html)',0,1,'2025-08-19 16:23:12');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (31,41,23,'1111','22222',0,1,'2025-08-19 16:23:35');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (32,41,23,'22222','1111',0,1,'2025-08-19 16:23:51');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (33,41,23,'22222','1111111',0,1,'2025-08-19 16:23:56');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (34,41,23,'1234556','4331',0,1,'2025-08-19 16:24:12');
insert  into `oj_topic_solution`(`solution_id`,`user_id`,`topic_id`,`title`,`solution_content`,`pined`,`enabled`,`create_time`) values (35,41,23,'000000','000000',0,1,'2025-08-19 16:24:24');

/*Table structure for table `oj_topic_solution_comment` */

CREATE TABLE `oj_topic_solution_comment` (
  `comment_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NOT NULL COMMENT '发这条评论的用户Id\r\n',
  `up_id` int(11) DEFAULT NULL COMMENT '这条评论最上面的一级评论',
  `solution_id` int(11) NOT NULL COMMENT '在哪个题解下面',
  `file_path` varchar(255) DEFAULT NULL,
  `parent_id` int(11) DEFAULT NULL,
  `comment_content` varchar(255) DEFAULT NULL,
  `enabled` tinyint(1) DEFAULT '1',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `is_read` tinyint(1) DEFAULT '0',
  `at_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`comment_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=130 DEFAULT CHARSET=utf8mb4 ROW_FORMAT=DYNAMIC;

/*Data for the table `oj_topic_solution_comment` */

insert  into `oj_topic_solution_comment`(`comment_id`,`user_id`,`up_id`,`solution_id`,`file_path`,`parent_id`,`comment_content`,`enabled`,`create_time`,`is_read`,`at_id`) values (112,8,111,15,NULL,111,'@小灰灰 在吗',1,'2024-09-12 13:08:19',1,30);
insert  into `oj_topic_solution_comment`(`comment_id`,`user_id`,`up_id`,`solution_id`,`file_path`,`parent_id`,`comment_content`,`enabled`,`create_time`,`is_read`,`at_id`) values (115,8,NULL,18,NULL,NULL,'@小灰灰 111',1,'2024-09-12 19:21:38',1,30);
insert  into `oj_topic_solution_comment`(`comment_id`,`user_id`,`up_id`,`solution_id`,`file_path`,`parent_id`,`comment_content`,`enabled`,`create_time`,`is_read`,`at_id`) values (116,8,114,18,NULL,114,'123',1,'2024-09-12 19:22:06',0,NULL);
insert  into `oj_topic_solution_comment`(`comment_id`,`user_id`,`up_id`,`solution_id`,`file_path`,`parent_id`,`comment_content`,`enabled`,`create_time`,`is_read`,`at_id`) values (117,30,114,18,NULL,116,'222',1,'2024-09-12 19:22:27',1,NULL);
insert  into `oj_topic_solution_comment`(`comment_id`,`user_id`,`up_id`,`solution_id`,`file_path`,`parent_id`,`comment_content`,`enabled`,`create_time`,`is_read`,`at_id`) values (118,41,NULL,16,NULL,NULL,'666',1,'2025-08-13 17:43:07',0,NULL);
insert  into `oj_topic_solution_comment`(`comment_id`,`user_id`,`up_id`,`solution_id`,`file_path`,`parent_id`,`comment_content`,`enabled`,`create_time`,`is_read`,`at_id`) values (119,41,NULL,16,NULL,118,'好6',1,'2025-08-13 17:56:39',0,NULL);
insert  into `oj_topic_solution_comment`(`comment_id`,`user_id`,`up_id`,`solution_id`,`file_path`,`parent_id`,`comment_content`,`enabled`,`create_time`,`is_read`,`at_id`) values (120,41,NULL,16,NULL,118,'@用户#119 可以兄弟',1,'2025-08-15 13:13:42',0,NULL);
insert  into `oj_topic_solution_comment`(`comment_id`,`user_id`,`up_id`,`solution_id`,`file_path`,`parent_id`,`comment_content`,`enabled`,`create_time`,`is_read`,`at_id`) values (121,41,NULL,16,NULL,118,'@bbb OK兄弟',1,'2025-08-15 13:35:53',0,NULL);
insert  into `oj_topic_solution_comment`(`comment_id`,`user_id`,`up_id`,`solution_id`,`file_path`,`parent_id`,`comment_content`,`enabled`,`create_time`,`is_read`,`at_id`) values (124,41,NULL,16,NULL,123,'我认可了',1,'2025-08-15 14:08:39',0,NULL);
insert  into `oj_topic_solution_comment`(`comment_id`,`user_id`,`up_id`,`solution_id`,`file_path`,`parent_id`,`comment_content`,`enabled`,`create_time`,`is_read`,`at_id`) values (125,41,NULL,16,NULL,NULL,'1111',1,'2025-08-15 16:36:51',0,NULL);
insert  into `oj_topic_solution_comment`(`comment_id`,`user_id`,`up_id`,`solution_id`,`file_path`,`parent_id`,`comment_content`,`enabled`,`create_time`,`is_read`,`at_id`) values (126,41,NULL,16,NULL,NULL,'好写哥们',1,'2025-08-18 15:56:10',0,NULL);
insert  into `oj_topic_solution_comment`(`comment_id`,`user_id`,`up_id`,`solution_id`,`file_path`,`parent_id`,`comment_content`,`enabled`,`create_time`,`is_read`,`at_id`) values (127,41,NULL,26,NULL,NULL,'1111',1,'2025-08-19 16:25:06',0,NULL);
insert  into `oj_topic_solution_comment`(`comment_id`,`user_id`,`up_id`,`solution_id`,`file_path`,`parent_id`,`comment_content`,`enabled`,`create_time`,`is_read`,`at_id`) values (128,41,NULL,26,NULL,NULL,'22222',1,'2025-08-19 16:25:13',0,NULL);
insert  into `oj_topic_solution_comment`(`comment_id`,`user_id`,`up_id`,`solution_id`,`file_path`,`parent_id`,`comment_content`,`enabled`,`create_time`,`is_read`,`at_id`) values (129,41,NULL,35,NULL,NULL,'77777',1,'2025-08-19 16:25:22',0,NULL);

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
