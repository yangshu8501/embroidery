/*
 Navicat Premium Data Transfer

 Source Server         : 本地
 Source Server Type    : MySQL
 Source Server Version : 80021 (8.0.21)
 Source Host           : localhost:3306
 Source Schema         : intangible_heritage

 Target Server Type    : MySQL
 Target Server Version : 80021 (8.0.21)
 File Encoding         : 65001

 Date: 08/04/2025 10:30:03
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for activity_participant
-- ----------------------------
DROP TABLE IF EXISTS `activity_participant`;
CREATE TABLE `activity_participant`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `activity_id` bigint NOT NULL COMMENT '活动ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态(1:已报名 2:已取消)',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_activity_user`(`activity_id` ASC, `user_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '活动参与者表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of activity_participant
-- ----------------------------
INSERT INTO `activity_participant` VALUES (7, 5, 4, 1, '2025-03-16 12:07:25', '2025-03-16 12:07:25');
INSERT INTO `activity_participant` VALUES (8, 5, 5, 1, '2025-03-17 20:08:38', '2025-03-17 20:08:38');
INSERT INTO `activity_participant` VALUES (9, 5, 6, 2, '2025-03-18 12:35:25', '2025-03-18 12:35:25');
INSERT INTO `activity_participant` VALUES (10, 5, 7, 1, '2025-03-19 17:19:57', '2025-03-19 17:19:57');

-- ----------------------------
-- Table structure for community_comment
-- ----------------------------
DROP TABLE IF EXISTS `community_comment`;
CREATE TABLE `community_comment`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `post_id` bigint NOT NULL COMMENT '帖子ID',
  `author_id` bigint NOT NULL COMMENT '作者ID',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '评论内容',
  `parent_id` bigint NULL DEFAULT NULL COMMENT '父评论ID',
  `like_count` int NULL DEFAULT 0 COMMENT '点赞数',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_post_id`(`post_id` ASC) USING BTREE,
  INDEX `idx_author_id`(`author_id` ASC) USING BTREE,
  INDEX `idx_parent_id`(`parent_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 37 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '社区评论表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of community_comment
-- ----------------------------
INSERT INTO `community_comment` VALUES (19, 6, 4, '999', 18, 0, '2025-03-14 16:49:02', '2025-03-14 16:49:02');
INSERT INTO `community_comment` VALUES (20, 3, 4, '22', NULL, 0, '2025-03-14 16:49:39', '2025-03-14 16:49:39');
INSERT INTO `community_comment` VALUES (21, 3, 4, '11', 20, 0, '2025-03-14 16:49:44', '2025-03-14 16:49:44');
INSERT INTO `community_comment` VALUES (22, 3, 4, '55', 21, 0, '2025-03-14 16:49:49', '2025-03-14 16:49:49');
INSERT INTO `community_comment` VALUES (23, 2, 4, '景泰蓝制作技艺真是博大精深', NULL, 1, '2025-03-14 18:38:19', '2025-03-14 18:38:19');
INSERT INTO `community_comment` VALUES (24, 4, 4, '很好的idea', NULL, 0, '2025-03-14 18:44:00', '2025-03-14 18:44:00');
INSERT INTO `community_comment` VALUES (25, 2, 5, '很棒', NULL, 0, '2025-03-17 20:08:59', '2025-03-17 20:08:59');
INSERT INTO `community_comment` VALUES (26, 2, 5, '不错', 23, 0, '2025-03-17 20:09:08', '2025-03-17 20:09:08');
INSERT INTO `community_comment` VALUES (27, 2, 6, '11', 23, 0, '2025-03-18 00:04:34', '2025-03-18 00:04:34');
INSERT INTO `community_comment` VALUES (28, 2, 6, '33', NULL, 0, '2025-03-18 00:04:57', '2025-03-18 00:04:57');
INSERT INTO `community_comment` VALUES (29, 2, 6, '11', NULL, 0, '2025-03-18 00:06:05', '2025-03-18 00:06:05');
INSERT INTO `community_comment` VALUES (30, 2, 6, '55', NULL, 1, '2025-03-18 00:06:27', '2025-03-18 00:06:27');
INSERT INTO `community_comment` VALUES (31, 2, 6, '99', NULL, 1, '2025-03-18 00:07:04', '2025-03-18 00:07:04');
INSERT INTO `community_comment` VALUES (32, 2, 6, '不错', 23, 0, '2025-03-18 00:07:22', '2025-03-18 00:07:22');
INSERT INTO `community_comment` VALUES (33, 2, 6, '0', 23, 0, '2025-03-18 00:08:11', '2025-03-18 00:08:11');
INSERT INTO `community_comment` VALUES (34, 2, 6, '0', 23, 0, '2025-03-18 00:11:55', '2025-03-18 00:11:55');
INSERT INTO `community_comment` VALUES (35, 9, 7, '很不错', NULL, 0, '2025-03-19 17:20:17', '2025-03-19 17:20:17');
INSERT INTO `community_comment` VALUES (36, 9, 6, '很好', NULL, 0, '2025-03-22 14:39:44', '2025-03-22 14:39:44');

-- ----------------------------
-- Table structure for community_like
-- ----------------------------
DROP TABLE IF EXISTS `community_like`;
CREATE TABLE `community_like`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '类型(POST/COMMENT)',
  `target_id` bigint NOT NULL COMMENT '目标ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_type_target_user`(`type` ASC, `target_id` ASC, `user_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 40 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '点赞记录表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of community_like
-- ----------------------------
INSERT INTO `community_like` VALUES (15, 'POST', 2, 4, '2025-03-14 18:43:25');
INSERT INTO `community_like` VALUES (24, 'POST', 3, 6, '2025-03-18 00:08:51');
INSERT INTO `community_like` VALUES (30, 'COMMENT', 31, 6, '2025-03-18 00:18:13');
INSERT INTO `community_like` VALUES (31, 'COMMENT', 30, 6, '2025-03-18 00:18:15');
INSERT INTO `community_like` VALUES (32, 'POST', 8, 6, '2025-03-18 17:22:14');
INSERT INTO `community_like` VALUES (38, 'POST', 9, 7, '2025-03-19 17:20:06');
INSERT INTO `community_like` VALUES (39, 'POST', 9, 6, '2025-03-22 14:39:36');

-- ----------------------------
-- Table structure for community_post
-- ----------------------------
DROP TABLE IF EXISTS `community_post`;
CREATE TABLE `community_post`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `title` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '标题',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '内容',
  `category` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '分类',
  `author_id` bigint NOT NULL COMMENT '作者ID',
  `view_count` int NULL DEFAULT 0 COMMENT '浏览数',
  `reply_count` int NULL DEFAULT 0 COMMENT '回复数',
  `like_count` int NULL DEFAULT 0 COMMENT '点赞数',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_author`(`author_id` ASC) USING BTREE,
  INDEX `idx_category`(`category` ASC) USING BTREE,
  INDEX `idx_create_time`(`create_time` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '社区帖子表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of community_post
-- ----------------------------
INSERT INTO `community_post` VALUES (2, '分享一下景泰蓝制作技艺的学习心得', '最近参加了景泰蓝制作技艺的培训班，收获很多...', '分享', 1, 202, 11, 1, '2025-03-12 19:09:31', '2025-03-14 18:43:06');
INSERT INTO `community_post` VALUES (3, '请教龙泉青瓷烧制的问题', '在练习龙泉青瓷烧制过程中遇到了一些困惑...', '提问', 2, 96, 0, 1, '2025-03-12 19:09:31', '2025-03-14 18:43:06');
INSERT INTO `community_post` VALUES (4, '建议增加更多非遗技艺的线下交流活动', '希望能有更多机会和其他爱好者面对面交流...', '建议', 3, 238, 1, 0, '2025-03-12 19:09:31', '2025-03-14 18:43:06');
INSERT INTO `community_post` VALUES (5, '讨论：如何更好地保护和传承非遗文化', '关于非遗文化保护和传承的一些想法和建议...', '讨论', 4, 317, 0, 0, '2025-03-12 19:09:31', '2025-03-14 18:43:06');
INSERT INTO `community_post` VALUES (9, '打铁花', '打铁花是中国古代匠师们在铸造器皿过程中发现的一种民俗文化表演技艺，始于北宋，盛于明清，至今已有千余年历史。打铁花多流传于黄河中下游，以河南、山西最为流行，开封打铁花更被誉为黄河流域十大民间艺术之首。 [8]打铁花表演时，在一处空旷场地搭出六米高的双层花棚，棚上密布新鲜柳枝，上面绑满烟花鞭炮和起货等，棚中间竖立一根六米高的老杆，使花棚总高度达到十米以上。旁边设一熔炉化铁汁，十余名表演者轮番用花棒将千余度高温的铁汁击打到棚上，形成十几米高的铁花，铁花又点燃烟花鞭炮，再配上“龙穿花”的表演，场景蔚为壮观，呈现出惊险刺激、喜庆热闹的特点。', '讨论', 6, 11, 2, 2, '2025-03-18 17:24:40', '2025-03-18 17:24:40');

-- ----------------------------
-- Table structure for cultural_activity
-- ----------------------------
DROP TABLE IF EXISTS `cultural_activity`;
CREATE TABLE `cultural_activity`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `title` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '活动标题',
  `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '活动描述',
  `cover_image` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '封面图片',
  `location` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '活动地点',
  `start_time` datetime NOT NULL COMMENT '开始时间',
  `end_time` datetime NOT NULL COMMENT '结束时间',
  `max_participants` int NULL DEFAULT 0 COMMENT '最大参与人数',
  `current_participants` int NULL DEFAULT 0 COMMENT '当前参与人数',
  `organizer` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主办方',
  `contact` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系方式',
  `category` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '活动类别',
  `status` tinyint NULL DEFAULT 0 COMMENT '状态(0:未开始 1:进行中 2:已结束 3:已取消)',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_category`(`category` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE,
  INDEX `idx_start_time`(`start_time` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '文化活动表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of cultural_activity
-- ----------------------------
INSERT INTO `cultural_activity` VALUES (2, '苏绣技艺传承工作坊', '为期两天的苏绣技艺学习班，由苏绣大师亲自授课。', 'https://q1.itc.cn/q_70/images03/20240530/8ac6e2eeb7874084bd251d061d8a0d14.jpeg', '苏州刺绣艺术馆', '2024-04-20 09:00:00', '2024-04-21 17:00:00', 30, 0, '苏州工艺美术行业协会', '0512-87654321', '技艺体验', 2, '2025-03-12 02:50:50', '2025-03-22 12:04:40');
INSERT INTO `cultural_activity` VALUES (3, '非遗文化讲座：龙泉青瓷的前世今生', '探讨龙泉青瓷的历史渊源、工艺特点和现代发展。', 'https://img0.baidu.com/it/u=818414136,1007714341&fm=253&fmt=auto&app=138&f=JPEG?w=751&h=500', '浙江省博物馆', '2024-05-01 14:30:00', '2024-05-01 16:30:00', 100, 0, '浙江省非物质文化遗产保护中心', '0571-98765432', '讲座论坛', 0, '2025-03-12 02:50:50', '2025-03-22 12:04:40');
INSERT INTO `cultural_activity` VALUES (4, '2024年春季非遗文化节', '集中展示各地非遗项目，包括技艺展示、互动体验、文艺演出等。', 'https://img0.baidu.com/it/u=1894217050,1207074582&fm=253&fmt=auto&app=120&f=JPEG?w=750&h=500', '杭州西湖文化广场', '2024-05-15 09:00:00', '2024-05-20 18:00:00', 1000, 0, '浙江省文化和旅游厅', '0571-12345678', '文化节庆', 0, '2025-03-12 02:50:50', '2025-03-22 12:04:40');
INSERT INTO `cultural_activity` VALUES (5, '兵马俑', '兵马俑兵马俑兵马俑兵马俑兵马俑兵马俑', 'http://localhost:8080/upload/images/2025-03-22/e48560ce135d40f4920e0af1c24caf0c.jpeg', '西安', '2025-03-04 00:00:00', '2025-04-17 00:00:00', 12, 3, '文旅', NULL, '展览展示', 0, '2025-03-22 10:29:59', '2025-03-22 12:04:41');

-- ----------------------------
-- Table structure for heritage_item
-- ----------------------------
DROP TABLE IF EXISTS `heritage_item`;
CREATE TABLE `heritage_item`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '项目名称',
  `category` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '类别',
  `region` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '地区',
  `description` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '简介',
  `cover_image` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '封面图片',
  `content` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '详细内容',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态(0:禁用 1:启用)',
  `level` tinyint NULL DEFAULT 1 COMMENT '级别(1:国家级 2:省级 3:市级)',
  `view_count` int NULL DEFAULT 0 COMMENT '浏览量',
  `favorite_count` int NULL DEFAULT 0 COMMENT '收藏数',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `user_id` bigint NOT NULL COMMENT '用户id',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_category`(`category` ASC) USING BTREE,
  INDEX `idx_region`(`region` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 15 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '非遗项目表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of heritage_item
-- ----------------------------
INSERT INTO `heritage_item` VALUES (1, '景泰蓝制作技艺', '传统技艺', '华北地区', '景泰蓝是中国特有的传统工艺，以其精美绝伦的艺术效果闻名于世。景泰蓝制作工艺复杂，需要掌握多种技法，是中国非物质文化遗产的重要组成部分。', 'https://pic.rmb.bdstatic.com/ee318ad30609d90b31c545962288dae3.jpeg', '景泰蓝，又称珐琅器，是中国特有的传统工艺品...', 1, 1, 1200, 368, '2025-03-11 23:28:20', '2025-04-01 20:17:39', 1);
INSERT INTO `heritage_item` VALUES (2, '苏州刺绣', '传统音乐', '华东地区', '苏州刺绣以其精细的针法、优美的图案、高雅的艺术风格而闻名，是中国四大名绣之一。', 'https://img0.baidu.com/it/u=253069545,1131201858&fm=253&fmt=auto&app=138&f=JPEG?w=800&h=1066', '苏州刺绣历史悠久，技艺精湛...', 1, 1, 980, 245, '2025-03-11 23:28:20', '2025-04-01 20:17:39', 1);
INSERT INTO `heritage_item` VALUES (3, '昆曲艺术', '传统戏剧', '华东地区', '昆曲被称为\"百戏之祖\"，是中国最古老的戏曲剧种之一，2001年被联合国教科文组织列入\"人类口头和非物质文化遗产代表作\"名录。', 'https://b0.bdstatic.com/fac239dc139a931d6f05bf0268bd7f9c.jpg@h_1280', '昆曲发源于江苏昆山...', 1, 1, 1500, 420, '2025-03-11 23:28:20', '2025-04-01 20:17:39', 1);
INSERT INTO `heritage_item` VALUES (4, '川菜烹饪技艺', '传统技艺', '西南地区', '川菜是中国四大菜系之一，以其独特的烹饪技法和浓郁的口味特色而闻名。', 'https://cbgccdn.thecover.cn/WiZQvMfNcnaPyBMmYtY1734001480577.jpg-cgwapimg.jpg', '川菜的特点是\"一菜一格，百菜百味\"...', 1, 2, 2100, 560, '2025-03-11 23:28:20', '2025-04-01 20:17:39', 1);
INSERT INTO `heritage_item` VALUES (5, '广绣', '传统美术', '中南地区', '广绣是广州地区特有的刺绣工艺，以其独特的绣法和艳丽的色彩著称。', 'https://pic.rmb.bdstatic.com/bjh/ca5f3f0f67b2a699aedbe63ffbb49516455.jpeg@h_1280', '广绣具有鲜明的岭南特色...', 1, 2, 860, 198, '2025-03-11 23:28:20', '2025-04-01 20:17:39', 1);
INSERT INTO `heritage_item` VALUES (6, '二胡制作技艺', '传统音乐', '华北地区', '二胡制作是一门精湛的传统工艺，需要选用上等木材和蟒蛇皮，制作工序繁多。', 'https://p5.itc.cn/images01/20200710/e33ade5fb4714c3dae7812c896db9d74.jpeg', '二胡制作包括选材、制作音箱...', 1, 1, 750, 180, '2025-03-11 23:28:20', '2025-04-01 20:17:39', 1);
INSERT INTO `heritage_item` VALUES (14, 'test', '传统美术', '华北地区', '22222222222', 'http://localhost:8080/upload/images/2025-04-01/3f012d27354746868569c52ffa8007f1.jpg', NULL, 0, 1, 0, 0, '2025-04-01 21:00:33', '2025-04-01 21:00:33', 12);

-- ----------------------------
-- Table structure for heritage_product
-- ----------------------------
DROP TABLE IF EXISTS `heritage_product`;
CREATE TABLE `heritage_product`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '产品名称',
  `category` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '产品类别',
  `region` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '地区',
  `description` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '产品描述',
  `cover_image` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '封面图片',
  `images` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '产品图片',
  `details` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '详细介绍',
  `price` decimal(10, 2) NOT NULL COMMENT '价格',
  `heritage_item` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '关联非遗项目',
  `inheritor` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '制作传承人',
  `materials` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '材料工艺',
  `stock` int NULL DEFAULT 0 COMMENT '库存',
  `sales` int NULL DEFAULT 0 COMMENT '销量',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态(0:下架 1:上架)',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `user_id` bigint NOT NULL COMMENT '用户id',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_category`(`category` ASC) USING BTREE,
  INDEX `idx_region`(`region` ASC) USING BTREE,
  INDEX `idx_heritage_item`(`heritage_item` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '非遗产品表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of heritage_product
-- ----------------------------
INSERT INTO `heritage_product` VALUES (1, '景泰蓝花瓶', '工艺品', '北京市', '传统景泰蓝工艺制作的精美花瓶，采用纯铜胎体，搭配传统纹样。', 'https://img2.baidu.com/it/u=3088143127,4227769479&fm=253&fmt=auto&app=138&f=JPEG?w=800&h=800', NULL, NULL, 2999.00, '景泰蓝制作技艺', '张大师', '铜胎、珐琅彩料、金丝', 50, 128, 0, '2025-03-12 00:31:55', '2025-04-01 20:18:41', 1);
INSERT INTO `heritage_product` VALUES (2, '苏绣屏风', '家居饰品', '苏州市', '双面绣制作的精美屏风，以传统山水为主题。', 'https://b0.bdstatic.com/932527b01c633d77a82c7d2078e07cc8.jpg@h_1280', NULL, NULL, 4999.00, '苏州刺绣', '李艺师', '真丝面料、彩色丝线', 30, 89, 0, '2025-03-12 00:31:55', '2025-04-01 20:18:41', 1);
INSERT INTO `heritage_product` VALUES (3, '龙泉青瓷茶具', '茶具', '浙江省', '传统龙泉窑制作的青瓷茶具套装，包含茶壶、茶杯等。', 'http://img1.baidu.com/it/u=3115068805,3404997999&fm=253&app=138&f=JPEG?w=514&h=500', NULL, NULL, 1299.00, '龙泉青瓷制作技艺', '王传承', '青瓷土、天然釉料', 97, 259, 1, '2025-03-12 00:31:55', '2025-04-01 20:18:41', 1);
INSERT INTO `heritage_product` VALUES (7, 'test', '家居饰品', '华北地区', 'test', 'http://localhost:8080/upload/images/2025-03-22/f73e29d2257e4bd796cb52ea93301b0f.png', NULL, NULL, 1500.00, 'test', 'test', 'test', 4, 1, 1, '2025-03-22 11:34:56', '2025-04-01 20:18:41', 1);
INSERT INTO `heritage_product` VALUES (8, 'test', '家居饰品', '华北地区', 'w', 'http://localhost:8080/upload/images/2025-04-01/279d40ca772b49e292c090a1bf6f689f.jpg', NULL, NULL, 0.30, 'ww', 'w', 'w', 3, 0, 1, '2025-04-01 21:10:24', '2025-04-01 21:10:24', 12);

-- ----------------------------
-- Table structure for heritage_video
-- ----------------------------
DROP TABLE IF EXISTS `heritage_video`;
CREATE TABLE `heritage_video`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `title` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '视频标题',
  `description` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '视频描述',
  `cover_image` varchar(10000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '封面图片',
  `video_url` varchar(10000) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '视频地址',
  `heritage_item` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '关联非遗项目',
  `inheritor` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '传承人',
  `category` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '视频类别',
  `duration` int NULL DEFAULT 0 COMMENT '视频时长(秒)',
  `view_count` int NULL DEFAULT 0 COMMENT '观看次数',
  `like_count` int NULL DEFAULT 0 COMMENT '点赞数',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态(0:未发布 1:已发布)',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `user_id` bigint NOT NULL COMMENT '用户id',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_heritage_item`(`heritage_item` ASC) USING BTREE,
  INDEX `idx_category`(`category` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '教学视频表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of heritage_video
-- ----------------------------
INSERT INTO `heritage_video` VALUES (1, '景泰蓝制作技艺教学', '本视频详细讲解了景泰蓝制作的基本工序和技巧要领。', 'https://gimg4.baidu.com/poster/src=http%3A%2F%2Ft15.baidu.com%2Fit%2Fu%3D3881147810%2C4122000219%26fm%3D225%26app%3D113%26f%3DJPEG%3Fw%3D720%26h%3D405%26s%3D12B459844A33BECA4AA85DA603005092&refer=http%3A%2F%2Fwww.baidu.com&app=2004&size=f352,234&n=0&g=0n&q=100?sec=1741802069&t=963c8edfd7cd8a239115d78866702453', 'http://127.0.0.1:8080/static/video/mda-rbimu3iws5rfthhb.mp4', '景泰蓝制作技艺', '张大师', '技艺教学', 267, 2560, 326, 1, '2025-03-12 01:38:36', '2025-04-01 20:19:20', 1);
INSERT INTO `heritage_video` VALUES (2, '苏绣技法详解', '苏绣大师现场演示传统刺绣技法，包括基础针法和进阶技巧。', 'https://gimg4.baidu.com/poster/src=http%3A%2F%2Ft15.baidu.com%2Fit%2Fu%3D3986955373%2C3677901976%26fm%3D225%26app%3D113%26f%3DJPEG%3Fw%3D1921%26h%3D1080%26s%3D61743B628A9005FF9BA0C11D010080C2&refer=http%3A%2F%2Fwww.baidu.com&app=2004&size=f352,234&n=0&g=0n&q=100?sec=1741802184&t=f10044bda03264d24ccc71bc8f21a29f', 'http://127.0.0.1:8080/static/video/mda-pc7e3g5m222kydce.mp4', '苏州刺绣', '李艺师', '技艺教学', 173, 1890, 245, 1, '2025-03-12 01:38:36', '2025-04-01 20:19:20', 1);
INSERT INTO `heritage_video` VALUES (7, '龙泉青瓷烧制过程', '龙泉青瓷制作技艺', 'http://localhost:8080/upload/images/2025-03-22/1bb9992511184e32a70c9204b4485288.png', 'http://localhost:8080/upload/videos/2025-03-22/5d91c42fb79340cc8790dc5d4248d7a1.mp4', '完整记录了龙泉青瓷从制胎到最终烧制的全过程。', '王传承', '制作过程', 0, 0, 0, 1, '2025-03-22 11:19:14', '2025-04-01 20:19:20', 1);
INSERT INTO `heritage_video` VALUES (8, 'test', '少时诵诗书守', 'http://localhost:8080/upload/images/2025-03-22/13f92904c7ab4fc69c07e1ea56a081e1.jpeg', 'http://localhost:8080/upload/videos/2025-03-22/81bc1de5ad264e37b5db5f2e52e3de1f.mp4', 'feiyi1', '芙蓉', '制作过程', 0, 0, 0, 1, '2025-03-22 14:22:05', '2025-04-01 20:19:20', 1);
INSERT INTO `heritage_video` VALUES (9, 'ww', '123', 'http://localhost:8080/upload/images/2025-04-01/a5630525a65e492881b8c5ca0b71c9eb.jpg', 'http://localhost:8080/upload/videos/2025-04-01/31b33bf6c423497fa1888cc2418e6547.mp4', '33', '332', '制作过程', 0, 0, 0, 1, '2025-04-01 21:23:06', '2025-04-01 21:23:06', 12);

-- ----------------------------
-- Table structure for inheritor
-- ----------------------------
DROP TABLE IF EXISTS `inheritor`;
CREATE TABLE `inheritor`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '姓名',
  `avatar` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '头像',
  `age` int NULL DEFAULT NULL COMMENT '年龄',
  `gender` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '性别',
  `region` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '地区',
  `heritage_item` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '传承项目',
  `title` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '称号',
  `description` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '简介',
  `achievement` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '主要成就',
  `contact` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '联系方式',
  `status` tinyint NULL DEFAULT 0 COMMENT '状态(0:禁用 1:启用)',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `user_id` bigint NOT NULL COMMENT '用户id',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_region`(`region` ASC) USING BTREE,
  INDEX `idx_heritage_item`(`heritage_item` ASC) USING BTREE,
  UNIQUE INDEX `id_user_id`(`user_id` ASC, `status` ASC) USING BTREE COMMENT '一个用户只能绑定一个继承者'
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '传承人表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of inheritor
-- ----------------------------
INSERT INTO `inheritor` VALUES (1, '张大师', 'https://q1.itc.cn/q_70/images03/20240819/d6cae6340e614e3b9b177362b2186705.jpeg', 70, '男', '华北地区', '景泰蓝制作技艺', '国家级', '从事景泰蓝制作40余年，精通传统工艺，作品多次获得国家级奖项。', '获得\"中国工艺美术大师\"称号，作品被故宫博物院收藏。', 'contact@example.com', 1, '2025-03-12 00:01:54', '2025-04-01 20:22:08', 1);
INSERT INTO `inheritor` VALUES (2, '李艺师', 'https://pic.rmb.bdstatic.com/bjh/240408/cc378bb01529736ae8cf9590f38004684903.jpeg@h_1280', 58, '女', '东北地区', '苏州刺绣', '国家级', '专注苏绣技艺传承30余年，擅长双面绣等传统技法。', '多次参与国际文化交流展览，获得联合国教科文组织表彰。', 'contact@example.com', 1, '2025-03-12 00:01:54', '2025-04-01 21:31:30', 2);
INSERT INTO `inheritor` VALUES (3, '王传承', 'https://q9.itc.cn/images01/20240418/c90ee4a3749149629001f441682fec4a.jpeg', 72, '男', '中南地区', '龙井茶制作技艺', '省级', '世代传承龙井茶制作技艺，对传统工艺有独到见解。', '编著《龙井茶传统制作工艺》，培养多名技艺传承人。', 'contact@example.com', 1, '2025-03-12 00:01:54', '2025-04-01 21:31:31', 3);
INSERT INTO `inheritor` VALUES (4, '郭承', 'https://q9.itc.cn/images01/20240418/c90ee4a3749149629001f441682fec4a.jpeg', 46, '男', '西北地区', '打铁花', '国家级', '开封市祥符区范村乡葛寨村人， 打铁花非物质文化遗产传承人。 王军生于冶铁世家，从事冶铁技艺与经营40年， 从事打铁花技艺已有30年。', '在传统技艺的基础上融入民俗元素创造了“铁花火龙”表演， 打造的实景演出打铁花火，奠定了“开封打铁花”在全国的影响力，为这一民间技艺的市场化发展起到了至关重要的作用。', 'contact@example.com', 1, '2025-03-12 00:01:54', '2025-04-01 21:31:33', 4);
INSERT INTO `inheritor` VALUES (8, 'sdsdsd', 'http://localhost:8080/upload/images/2025-04-01/116a7a759e4b428e9b2571b498422e23.jpg', 18, '男', '华北地区', 'sd', '国家级', 'sd', 'sdsd', 'dsd', 1, '2025-04-01 21:38:10', '2025-04-01 21:38:10', 12);

-- ----------------------------
-- Table structure for product_order
-- ----------------------------
DROP TABLE IF EXISTS `product_order`;
CREATE TABLE `product_order`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `pro_id` bigint NOT NULL COMMENT '产品id',
  `user_id` bigint NOT NULL COMMENT '用户id',
  `name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '产品名称',
  `category` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '产品类别',
  `region` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '地区',
  `description` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '产品描述',
  `cover_image` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '封面图片',
  `images` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '产品图片',
  `details` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '详细介绍',
  `price` decimal(10, 2) NOT NULL COMMENT '价格',
  `heritage_item` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '关联非遗项目',
  `inheritor` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '制作传承人',
  `materials` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '材料工艺',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态(0:删除 1:未删除)',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_category`(`category` ASC) USING BTREE,
  INDEX `idx_region`(`region` ASC) USING BTREE,
  INDEX `idx_heritage_item`(`heritage_item` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '产品订单表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of product_order
-- ----------------------------
INSERT INTO `product_order` VALUES (8, 7, 6, 'test', '家居饰品', '华北地区', 'test', 'http://localhost:8080/upload/images/2025-03-22/f73e29d2257e4bd796cb52ea93301b0f.png', NULL, NULL, 1500.00, 'test', 'test', 'test', 1, '2025-03-22 11:34:56', '2025-03-22 11:34:56');
INSERT INTO `product_order` VALUES (9, 3, 6, '龙泉青瓷茶具', '茶具', '浙江省', '传统龙泉窑制作的青瓷茶具套装，包含茶壶、茶杯等。', 'http://img1.baidu.com/it/u=3115068805,3404997999&fm=253&app=138&f=JPEG?w=514&h=500', NULL, NULL, 1299.00, '龙泉青瓷制作技艺', '王传承', '青瓷土、天然釉料', 1, '2025-03-12 00:31:55', '2025-03-12 00:38:34');
INSERT INTO `product_order` VALUES (10, 3, 6, '龙泉青瓷茶具', '茶具', '浙江省', '传统龙泉窑制作的青瓷茶具套装，包含茶壶、茶杯等。', 'http://img1.baidu.com/it/u=3115068805,3404997999&fm=253&app=138&f=JPEG?w=514&h=500', NULL, NULL, 1299.00, '龙泉青瓷制作技艺', '王传承', '青瓷土、天然釉料', 1, '2025-03-12 00:31:55', '2025-03-24 10:17:21');
INSERT INTO `product_order` VALUES (11, 3, 6, '龙泉青瓷茶具', '茶具', '浙江省', '传统龙泉窑制作的青瓷茶具套装，包含茶壶、茶杯等。', 'http://img1.baidu.com/it/u=3115068805,3404997999&fm=253&app=138&f=JPEG?w=514&h=500', NULL, NULL, 1299.00, '龙泉青瓷制作技艺', '王传承', '青瓷土、天然釉料', 1, '2025-03-12 00:31:55', '2025-03-24 10:17:37');

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户名',
  `password` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '密码',
  `nickname` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '昵称',
  `avatar` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT 'https://cdn.stocksnap.io/img-thumbs/960w/wren-bird_PPLYG23ZRF.jpg' COMMENT '头像URL',
  `email` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `radio` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '角色 1用户，2继承人',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_username`(`username` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 16 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES (1, 'admin', '$2a$10$Rjlbv6tByaJj.gnCm2iPlu./I5iFOZAq/4RPHT485WTlkvJqxExbq', '管理员', 'https://cdn.stocksnap.io/img-thumbs/960w/wren-bird_PPLYG23ZRF.jpg', 'admin@example.com', '3', '2025-03-11 19:25:59', '2025-03-31 11:02:12');
INSERT INTO `user` VALUES (2, 'sa', '$2a$10$N.ZOn9G6/YLFixAOPMg/h.z7pCu6v2XyFDtC4q.jeeGM/GNruU.3q', '测试用户1', 'https://oss.tan8.com/yuepuku_dzq/94/47014/47014_prev.jpg?v=1647144936?v=1659772980', 'test1@example.com', '1', '2025-03-11 19:25:59', '2025-03-31 10:54:51');
INSERT INTO `user` VALUES (3, 'root', '$2a$10$SBAyKc1FzkwJATF4tqqkRe3iVmRpL1j2dZ5kGELzExynbM10M.DPK', 'root', 'https://q7.itc.cn/q_70/images03/20240320/799723cdfa8e4ce4a10fbdc771db9906.jpeg', 'root@163.com', '1', '2025-03-11 22:21:27', '2025-03-31 10:54:51');
INSERT INTO `user` VALUES (4, 'gzz1', '$2a$10$Rjlbv6tByaJj.gnCm2iPlu./I5iFOZAq/4RPHT485WTlkvJqxExbq', NULL, 'https://cdn.stocksnap.io/img-thumbs/960w/wren-bird_PPLYG23ZRF.jpg', '123456@qq.com', '1', '2025-03-14 15:36:21', '2025-04-01 20:58:43');
INSERT INTO `user` VALUES (5, 'test', '$2a$10$UeK0nco6v/oK7azdapiFY.IKof1a/0VROosz3Fr1l06W1G99An3LS', NULL, 'https://cdn.stocksnap.io/img-thumbs/960w/wren-bird_PPLYG23ZRF.jpg', '12345@qq.com', '1', '2025-03-17 20:07:08', '2025-03-31 10:54:51');
INSERT INTO `user` VALUES (6, 'res', '$2a$10$3HOWykMLPcHXKepH0VqZiO1fmb46wlnt4ZLOH04O6ZsKmi8a2ENte', NULL, 'https://cdn.stocksnap.io/img-thumbs/960w/wren-bird_PPLYG23ZRF.jpg', '123@qq.com', '1', '2025-03-17 22:31:49', '2025-03-31 10:54:51');
INSERT INTO `user` VALUES (7, 'gzty', '$2a$10$ewuqt4FmMAGGsz014PjKOeyO.KNJrZxmKlRqrhJSmUhzMSw/qMXZS', 'gz', 'https://cdn.stocksnap.io/img-thumbs/960w/wren-bird_PPLYG23ZRF.jpg', '123456@qq.com', '1', '2025-03-19 17:14:05', '2025-03-31 10:54:51');
INSERT INTO `user` VALUES (8, '123', '$2a$10$wGxuL9brZ5w25zf6KT373u0yQf1QEMv/Zv3riVUI372s7pW16g2ru', '123', '', '123@qq.com', '1', '2025-03-22 13:46:32', '2025-03-31 10:54:51');
INSERT INTO `user` VALUES (9, '1234', '$2a$10$eY8vp0g4OuLveGYm/bC3ruS6JDeY3p8jIX6hk33KHF1O5lmx/G.Uy', '123', '', '123@qq.com', '1', '2025-03-22 13:47:03', '2025-03-31 10:54:51');
INSERT INTO `user` VALUES (10, '234', '$2a$10$YUnbl4LMfUr/GxyKJTIkEurFbYNP./aD.pqRravf1g5POMFZ5TfNK', '234', '', '123@qq.com', '1', '2025-03-22 13:47:22', '2025-03-31 10:54:51');
INSERT INTO `user` VALUES (11, '12344', '$2a$10$AC7DU8WnUVECCX3VeHPyquhiF2HyocoEpMaoEvDjR8K.tPyEzCme6', '123456', '', '1234@qq.com', '1', '2025-03-22 13:47:39', '2025-03-31 10:54:51');
INSERT INTO `user` VALUES (12, 'aaa', '$2a$10$NsHNBl88DnwjcjMlEFI6k.gfPufVnG1214OVRkbUmV9vtJJTVXMYS', '继承人', 'https://cdn.stocksnap.io/img-thumbs/960w/wren-bird_PPLYG23ZRF.jpg', 'asd@qq.com', '2', '2025-03-31 10:32:16', '2025-03-31 11:33:36');

-- ----------------------------
-- Table structure for user_browse_history
-- ----------------------------
DROP TABLE IF EXISTS `user_browse_history`;
CREATE TABLE `user_browse_history`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `content_type` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '内容类型',
  `content_id` bigint NOT NULL COMMENT '内容ID',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '浏览时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户浏览历史表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of user_browse_history
-- ----------------------------

SET FOREIGN_KEY_CHECKS = 1;
