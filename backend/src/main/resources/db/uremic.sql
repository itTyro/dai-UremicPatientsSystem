/*
 Navicat Premium Dump SQL

 Source Server         : localhost
 Source Server Type    : MySQL
 Source Server Version : 50724 (5.7.24)
 Source Host           : localhost:3306
 Source Schema         : uremic

 Target Server Type    : MySQL
 Target Server Version : 50724 (5.7.24)
 File Encoding         : 65001

 Date: 16/05/2025 12:43:26
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for appointment
-- ----------------------------
DROP TABLE IF EXISTS `appointment`;
CREATE TABLE `appointment`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NULL DEFAULT NULL,
  `doctor` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `date` datetime NULL DEFAULT NULL,
  `status` tinyint(4) NULL DEFAULT NULL,
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1923181558467682306 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of appointment
-- ----------------------------
INSERT INTO `appointment` VALUES (1, 1, '王医生', '2025-05-17 00:00:00', 1, '2025-05-15 19:49:04');
INSERT INTO `appointment` VALUES (2, 2, '李医生', '2025-05-18 00:00:00', 0, '2025-05-15 19:49:04');
INSERT INTO `appointment` VALUES (3, 1, '王医生', '2025-05-05 00:00:00', 1, '2025-05-05 19:49:04');
INSERT INTO `appointment` VALUES (1923181192825036802, 1, '张医生', '2025-05-17 00:00:00', 1, '2025-05-16 08:58:22');

-- ----------------------------
-- Table structure for health_record
-- ----------------------------
DROP TABLE IF EXISTS `health_record`;
CREATE TABLE `health_record`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NULL DEFAULT NULL,
  `weight` decimal(5, 2) NULL DEFAULT NULL,
  `bmi` decimal(4, 2) NULL DEFAULT NULL,
  `age` int(11) NULL DEFAULT NULL,
  `gender` tinyint(4) NULL DEFAULT NULL,
  `blood_pressure_high` int(11) NULL DEFAULT NULL,
  `blood_pressure_low` int(11) NULL DEFAULT NULL,
  `blood_sugar` decimal(4, 2) NULL DEFAULT NULL,
  `potassium` decimal(4, 2) NULL DEFAULT NULL,
  `cholesterol` decimal(4, 2) NULL DEFAULT NULL,
  `creatinine` decimal(5, 2) NULL DEFAULT NULL,
  `record_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1923022163393908739 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of health_record
-- ----------------------------
INSERT INTO `health_record` VALUES (1, 1, 70.50, 22.10, 45, 1, 118, 78, 5.20, 4.20, 4.80, 105.00, '2025-05-15 19:49:04');
INSERT INTO `health_record` VALUES (2, 1, 71.00, 22.30, 45, 1, 130, 85, 7.00, 5.80, 5.50, 120.00, '2025-05-08 19:49:04');
INSERT INTO `health_record` VALUES (3, 2, 60.00, 24.50, 52, 0, 110, 75, 4.50, 3.80, 4.20, 95.00, '2025-05-15 19:49:04');
INSERT INTO `health_record` VALUES (4, 2, 59.50, 24.00, 52, 0, 125, 82, 6.50, 6.00, 6.00, 110.00, '2025-05-05 19:49:04');
INSERT INTO `health_record` VALUES (1923022163393908738, 1, 70.00, 22.00, 18, 1, 120, 80, 6.30, 2.00, 5.00, 110.00, '2025-05-15 22:26:26');

-- ----------------------------
-- Table structure for knowledge
-- ----------------------------
DROP TABLE IF EXISTS `knowledge`;
CREATE TABLE `knowledge`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `title` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `content` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL,
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1923010977424289795 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of knowledge
-- ----------------------------
INSERT INTO `knowledge` VALUES (1, '尿毒症饮食建议', '尿毒症患者应低盐、低蛋白饮食，避免高钾食物。', '2025-05-15 19:49:04');
INSERT INTO `knowledge` VALUES (2, '如何监测血压', '每天定时测量血压，记录变化，发现异常及时就医。', '2025-05-15 19:49:04');
INSERT INTO `knowledge` VALUES (1923010977424289794, '测试', '测额', '2025-05-15 21:41:59');

-- ----------------------------
-- Table structure for message
-- ----------------------------
DROP TABLE IF EXISTS `message`;
CREATE TABLE `message`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NULL DEFAULT NULL,
  `type` tinyint(4) NULL DEFAULT NULL,
  `content` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL,
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `read_flag` tinyint(4) NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1923012474505609219 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of message
-- ----------------------------
INSERT INTO `message` VALUES (1, 1, 0, '请注意饮食，保持健康生活习惯。', '2025-05-15 19:49:04', 0);
INSERT INTO `message` VALUES (2, 1, 1, '您的血压超出正常范围，请及时复查。', '2025-05-15 19:49:04', 0);
INSERT INTO `message` VALUES (3, 2, 0, '多喝水，注意休息。', '2025-05-15 19:49:04', 1);
INSERT INTO `message` VALUES (4, 2, 1, '您的胆固醇偏高，请注意饮食。', '2025-05-15 19:49:04', 0);
INSERT INTO `message` VALUES (1923012474505609218, 1, 0, '测试', '2025-05-15 21:47:56', 0);

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `password` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `age` int(11) NULL DEFAULT NULL,
  `gender` tinyint(4) NULL DEFAULT NULL,
  `phone` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `role` tinyint(4) NULL DEFAULT NULL,
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `username`(`username`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1922996693411663875 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES (1, 'patient1', '123456', '张三', 46, 1, '13800000001', 0, '2025-05-15 19:49:03');
INSERT INTO `user` VALUES (2, 'patient2', '123456', '李四', 52, 0, '13800000002', 0, '2025-05-15 19:49:03');
INSERT INTO `user` VALUES (3, 'admin1', 'admin123', '管理员A', 35, 1, '13900000001', 1, '2025-05-15 19:49:03');

SET FOREIGN_KEY_CHECKS = 1;
