/*
 Navicat Premium Data Transfer

 Source Server         : 本地
 Source Server Type    : MySQL
 Source Server Version : 80021 (8.0.21)
 Source Host           : localhost:3306
 Source Schema         : intangible_heritage

 Target Server Type    : MySQL
 Target Server Version : 80021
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
  `heritage_id` bigint NULL DEFAULT NULL COMMENT '关联刺绣ID',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '评论内容',
  `parent_id` bigint NULL DEFAULT NULL COMMENT '父评论ID',
  `like_count` int NULL DEFAULT 0 COMMENT '点赞数',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_post_id`(`post_id` ASC) USING BTREE,
  INDEX `idx_author_id`(`author_id` ASC) USING BTREE,
  INDEX `idx_parent_id`(`parent_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 37 CHARACTER SET = utf8mb4 COLLATE utf8mb4_general_ci COMMENT = '社区评论表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of community_comment
-- ----------------------------
INSERT INTO `community_comment` VALUES (19, 6, 4, NULL, '蜀绣的双面绣技法太难了，求教程', 18, 0, '2025-03-14 16:49:02', '2025-03-14 16:49:02');
INSERT INTO `community_comment` VALUES (20, 3, 4, NULL, '苏绣的平针绣我练了一周才入门', NULL, 0, '2025-03-14 16:49:39', '2025-03-14 16:49:39');
INSERT INTO `community_comment` VALUES (21, 3, 4, NULL, '我觉得湘绣的狮虎绣更考验功底', 20, 0, '2025-03-14 16:49:44', '2025-03-14 16:49:44');
INSERT INTO `community_comment` VALUES (22, 3, 4, NULL, '粤绣的金银线绣太华丽了', 21, 0, '2025-03-14 16:49:49', '2025-03-14 16:49:49');
INSERT INTO `community_comment` VALUES (23, 2, 4, NULL, '蜀绣制作技艺真是博大精深，尤其是熊猫题材的作品', NULL, 1, '2025-03-14 18:38:19', '2025-03-14 18:38:19');
INSERT INTO `community_comment` VALUES (24, 4, 4, NULL, '建议多举办苏绣和粤绣的交流活动', NULL, 0, '2025-03-14 18:44:00', '2025-03-14 18:44:00');
INSERT INTO `community_comment` VALUES (25, 2, 5, NULL, '蜀绣的针法确实多，光是基础针法就有几十种', NULL, 0, '2025-03-17 20:08:59', '2025-03-17 20:08:59');
INSERT INTO `community_comment` VALUES (26, 2, 5, NULL, '同意，苏绣的双面三异绣更是一绝', 23, 0, '2025-03-17 20:09:08', '2025-03-17 20:09:08');
INSERT INTO `community_comment` VALUES (27, 2, 6, NULL, '湘绣的鬅毛针绣出来的动物毛发栩栩如生', 23, 0, '2025-03-18 00:04:34', '2025-03-18 00:04:34');
INSERT INTO `community_comment` VALUES (28, 2, 6, NULL, '粤绣的吉祥纹样特别适合做礼品', NULL, 0, '2025-03-18 00:04:57', '2025-03-18 00:04:57');
INSERT INTO `community_comment` VALUES (29, 2, 6, NULL, '我收藏了一幅蜀绣的芙蓉锦鲤图', NULL, 0, '2025-03-18 00:06:05', '2025-03-18 00:06:05');
INSERT INTO `community_comment` VALUES (30, 2, 6, NULL, '苏绣的山水题材作品意境太美了', NULL, 1, '2025-03-18 00:06:27', '2025-03-18 00:06:27');
INSERT INTO `community_comment` VALUES (31, 2, 6, NULL, '湘绣的人物绣也很有特色', NULL, 1, '2025-03-18 00:07:04', '2025-03-18 00:07:04');
INSERT INTO `community_comment` VALUES (32, 2, 6, NULL, '四大名绣各有千秋，都值得传承', 23, 0, '2025-03-18 00:07:22', '2025-03-18 00:07:22');
INSERT INTO `community_comment` VALUES (33, 2, 6, NULL, '希望能有更多年轻人学习传统刺绣技艺', 23, 0, '2025-03-18 00:08:11', '2025-03-18 00:08:11');
INSERT INTO `community_comment` VALUES (34, 2, 6, NULL, '是的，现在会粤绣金银绣的老师傅越来越少了', 23, 0, '2025-03-18 00:11:55', '2025-03-18 00:11:55');
INSERT INTO `community_comment` VALUES (35, 9, 7, NULL, '蜀绣的熊猫绣品太受欢迎了，每次展览都被抢购', NULL, 0, '2025-03-19 17:20:17', '2025-03-19 17:20:17');
INSERT INTO `community_comment` VALUES (36, 9, 6, NULL, '苏绣的屏风作品放在家里特别有格调', NULL, 0, '2025-03-22 14:39:44', '2025-03-22 14:39:44');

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
) ENGINE = InnoDB AUTO_INCREMENT = 40 CHARACTER SET = utf8mb4 COLLATE utf8mb4_general_ci COMMENT = '点赞记录表' ROW_FORMAT = DYNAMIC;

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
  `image` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '帖子图片URL，多个用逗号分隔',
  `video` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '帖子视频URL',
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
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE utf8mb4_general_ci COMMENT = '社区帖子表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of community_post
-- ----------------------------
INSERT INTO `community_post` VALUES (2, '分享一下蜀绣制作技艺的学习心得', '最近参加了蜀绣制作技艺的培训班，学习了基础的滚针、掺针等针法，蜀绣的熊猫题材刺绣需要特别注意毛发的层次感，收获很多...', 'https://img0.baidu.com/it/u=253069545,1131201858&fm=253&fmt=auto&app=138&f=JPEG?w=800&h=1066', NULL, '分享', 1, 202, 11, 1, '2025-03-12 19:09:31', '2025-03-14 18:43:06');
INSERT INTO `community_post` VALUES (3, '请教苏绣双面三异绣的制作问题', '在练习苏绣双面三异绣过程中，遇到了正反图案色彩协调的困惑，有没有老师傅能指点一下...', 'https://p1.ssl.qhimgs1.com/sdr/400__/t01af293cda10027171.jpg', NULL, '提问', 2, 96, 0, 1, '2025-03-12 19:09:31', '2025-03-14 18:43:06');
INSERT INTO `community_post` VALUES (4, '建议增加更多四大名绣的线下交流活动', '希望能有更多机会和苏绣、湘绣、粤绣、蜀绣的爱好者面对面交流，互相学习不同绣种的技法...', 'https://p0.ssl.qhimgs1.com/sdr/400__/t0435feb1fc750e99d4.jpg', NULL, '建议', 3, 238, 1, 0, '2025-03-12 19:09:31', '2025-03-14 18:43:06');
INSERT INTO `community_post` VALUES (5, '讨论：如何更好地保护和传承四大名绣文化', '关于蜀绣、苏绣、湘绣、粤绣的保护和传承的一些想法和建议，比如建立数字化档案、开展青少年培训等...', 'https://pic.rmb.bdstatic.com/ee318ad30609d90b31c545962288dae3.jpeg', NULL, '讨论', 4, 317, 0, 0, '2025-03-12 19:09:31', '2025-03-14 18:43:06');
INSERT INTO `community_post` VALUES (9, '粤绣金银线绣的特色与传承', '粤绣又称广绣，是以广东省广州市为中心的珠江三角洲民间刺绣工艺的总称，其中金银线绣是粤绣最具特色的技法之一。粤绣金银线绣多应用于嫁衣、戏服等，采用金线、银线结合彩色丝线绣制，纹样多为龙凤、牡丹等吉祥图案，色彩艳丽，富丽堂皇。目前会传统金银线绣的传承人越来越少，急需加强保护和传承。', 'https://p0.ssl.qhimgs1.com/sdr/400__/t04fd4b7a17bd53cf00.jpg', NULL, '讨论', 6, 11, 2, 2, '2025-03-18 17:24:40', '2025-03-18 17:24:40');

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
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE utf8mb4_general_ci COMMENT = '文化活动表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of cultural_activity
-- ----------------------------
INSERT INTO `cultural_activity` VALUES (2, '苏绣技艺传承工作坊', '为期两天的苏绣技艺学习班，由苏绣大师亲自授课，讲解平针、缠针、套针等基础针法和双面绣技法。', 'https://q1.itc.cn/q_70/images03/20240530/8ac6e2eeb7874084bd251d061d8a0d14.jpeg', '苏州刺绣艺术馆', '2024-04-20 09:00:00', '2024-04-21 17:00:00', 30, 0, '苏州工艺美术行业协会', '0512-87654321', '技艺体验', 2, '2025-03-12 02:50:50', '2025-03-22 12:04:40');
INSERT INTO `cultural_activity` VALUES (3, '湘绣的前世今生', '探讨湘绣的历史渊源、鬅毛针等特色工艺特点和现代发展，邀请国家级湘绣传承人现场讲解。', 'https://p0.ssl.qhimgs1.com/t04b6a15047b3ae97fe.jpg', '湖南省湘绣博物馆', '2024-05-01 14:30:00', '2024-05-01 16:30:00', 100, 0, '湖南省非物质文化遗产保护中心', '0731-98765432', '讲座论坛', 0, '2025-03-12 02:50:50', '2025-03-22 12:04:40');
INSERT INTO `cultural_activity` VALUES (4, '春季四大名绣文化节', '集中展示蜀绣、苏绣、湘绣、粤绣刺绣项目，包括技艺展示、互动体验、精品展览等。', 'https://p0.ssl.qhimgs1.com/sdr/400__/t0435feb1fc750e99d4.jpg', '成都刺绣博览园', '2024-05-15 09:00:00', '2024-05-20 18:00:00', 1000, 0, '四川省文化和旅游厅', '028-12345678', '文化节庆', 0, '2025-03-12 02:50:50', '2025-03-22 12:04:40');
INSERT INTO `cultural_activity` VALUES (5, '泰合蜀绣坊', '蜀绣,蜀绣批发,刺绣店,成都蜀绣店,四川蜀绣厂！', 'https://pica.zhimg.com/v2-d377e88aa41305e8968d1c1929a20ffc_r.jpg', '成都', '2025-03-04 00:00:00', '2025-04-17 00:00:00', 12, 3, '成都文旅局', NULL, '技艺体验', 0, '2025-03-22 10:29:59', '2025-03-22 12:04:41');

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
  `embroidery_type` varchar(20) COMMENT '刺绣品类：苏绣/蜀绣/湘绣/粤绣',
  `region_feature` TEXT COMMENT '地域特色',
  `craft_feature` TEXT COMMENT '工艺特点',
  `cultural_meaning` TEXT COMMENT '文化寓意',
  `theme` VARCHAR(50) COMMENT '题材分类',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_category`(`category` ASC) USING BTREE,
  INDEX `idx_region`(`region` ASC) USING BTREE,
  INDEX `idx_embroidery_type`(`embroidery_type` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 15 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '刺绣项目表' ROW_FORMAT = DYNAMIC;

INSERT INTO `heritage_item` VALUES (1, '苏绣制作技艺', '苏绣（江苏）', '华东地区', '苏绣是中国四大名绣之一，以苏州为中心，以精细的针法、优美的图案、高雅的艺术风格而闻名，双面绣、双面三异绣是其代表技艺。', 'https://pic.rmb.bdstatic.com/ee318ad30609d90b31c545962288dae3.jpeg', '苏绣历史悠久，最早可追溯到三国时期，针法多达40余种，题材广泛，包括山水、花鸟、人物等，2006年被列入国家级非物质文化遗产名录...', 1, 1, 1200, 368, '2025-03-11 23:28:20', '2025-04-01 20:17:39', 1, '苏绣','苏绣以江苏苏州为核心，受江南水乡文化浸润，风格秀丽雅致、针法细腻，题材多取自江南园林、花鸟山水，极具东方婉约之美。','苏绣针法多达40余种，以平针、套针、滚针见长，擅长表现物象的细腻质感，双面绣、双面三异绣是其顶级技艺。','苏绣承载着江南文人的审美意趣，常以花鸟、山水为题材，寓意清雅高洁、福寿绵长，是东方美学的重要载体。','花鸟/山水');
INSERT INTO `heritage_item` VALUES (2, '蜀绣制作技艺', '蜀绣（四川）', '西南地区', '蜀绣又名川绣，是以四川成都为中心的刺绣品总称，是中国四大名绣之一，以软缎、彩丝为主要原料，针法包括12大类122种。', 'https://img0.baidu.com/it/u=253069545,1131201858&fm=253&fmt=auto&app=138&f=JPEG?w=800&h=1066', '蜀绣历史悠久，距今已有3000多年历史，以熊猫、芙蓉花等四川特色题材为代表，2006年被列入国家级非物质文化遗产名录...', 1, 1, 980, 245, '2025-03-11 23:28:20', '2025-04-01 20:17:39', 1, '蜀绣','蜀绣以四川成都为核心，受巴蜀文化影响，风格浑厚饱满、色彩明快，题材多取材于四川本土风物，如熊猫、芙蓉花等，具有鲜明的西南地域特征。','蜀绣针法丰富，有12大类122种，以滚针、掺针、晕针等见长，擅长表现动物毛发的质感和植物的层次，作品立体感强。','蜀绣承载着巴蜀人民对自然的热爱与对生活的美好向往，常以吉祥图案、花鸟走兽为题材，寓意平安顺遂、福寿绵长。','花鸟/动物');
INSERT INTO `heritage_item` VALUES (3, '湘绣制作技艺', '湘绣（湖南）', '中南地区', '湘绣是以湖南长沙为中心的刺绣产品总称，中国四大名绣之一，以狮、虎为主要题材，鬅毛针技法独树一帜，作品形象生动逼真。', 'https://p0.ssl.qhimgs1.com/sdr/400__/t04a92234e2a844ad86.jpg', '湘绣起源于楚绣，发展于唐宋，鼎盛于明清，配色以浓艳见长，2006年被列入国家级非物质文化遗产名录...', 1, 1, 1500, 420, '2025-03-11 23:28:20', '2025-04-01 20:17:39', 1, '湘绣','湘绣以湖南长沙为核心，受楚文化和湖湘文化熏陶，风格豪放粗犷、色彩浓艳，题材以狮、虎等猛兽为代表，极具张力。','湘绣以鬅毛针技法独树一帜，擅长表现狮虎等动物的毛发质感，针法刚劲有力，作品形象生动逼真、栩栩如生。','湘绣承载着湖湘人民的豪迈气概，常以猛兽、英雄人物为题材，寓意勇猛无畏、自强不息。','动物/人物');
INSERT INTO `heritage_item` VALUES (4, '粤绣制作技艺', '粤绣（广东）', '中南地区', '粤绣又称广绣，是以广东省广州市为中心的珠江三角洲民间刺绣工艺的总称，中国四大名绣之一，以金银线绣、垫绣为特色。', 'https://p0.ssl.qhimgs1.com/sdr/400__/t04fd4b7a17bd53cf00.jpg', '粤绣分为广绣和潮绣两大流派，色彩艳丽，纹样多为龙凤、牡丹等吉祥图案，2006年被列入国家级非物质文化遗产名录...', 1, 1, 2100, 560, '2025-03-11 23:28:20', '2025-04-01 20:17:39', 1, '粤绣','粤绣以广东广州、潮州为核心，受岭南文化和海洋文化影响，风格富丽堂皇、色彩艳丽，题材多为龙凤、牡丹等吉祥纹样，极具岭南特色。','粤绣以金银线绣、垫绣为特色，针法繁复多变，擅长用金线、银线勾勒纹样，作品金碧辉煌、富丽华贵。','粤绣承载着岭南人民对美好生活的向往，常以龙凤、牡丹等吉祥图案为题材，寓意富贵吉祥、繁荣昌盛。','吉祥纹样');
INSERT INTO `heritage_item` VALUES (5, '粤绣金银线绣技艺', '粤绣（广东）', '中南地区', '粤绣金银线绣是粤绣的核心技法之一，采用金线、银线结合彩色丝线绣制，多应用于嫁衣、戏服等，工艺复杂，色彩富丽。', 'https://pic.rmb.bdstatic.com/bjh/ca5f3f0f67b2a699aedbe63ffbb49516455.jpeg@h_1280', '粤绣金银线绣需要艺人具备极高的技艺水平，金线的搓制、盘绕都有严格要求，是粤绣中最具特色的技艺...', 1, 2, 860, 198, '2025-03-11 23:28:20', '2025-04-01 20:17:39', 1, '粤绣','粤绣以广东广州、潮州为核心，受岭南文化和海洋文化影响，风格富丽堂皇、色彩艳丽，题材多为龙凤、牡丹等吉祥纹样，极具岭南特色。','粤绣以金银线绣、垫绣为特色，针法繁复多变，擅长用金线、银线勾勒纹样，作品金碧辉煌、富丽华贵。','粤绣承载着岭南人民对美好生活的向往，常以龙凤、牡丹等吉祥图案为题材，寓意富贵吉祥、繁荣昌盛。','吉祥纹样');
INSERT INTO `heritage_item` VALUES (6, '苏绣双面三异绣技艺', '苏绣（江苏）', '华东地区', '苏绣双面三异绣是苏绣的顶级技艺，指同一块底料上，正反两面绣出不同图案、不同色彩、不同针法的作品，难度极高。', 'https://p1.ssl.qhimgs1.com/sdr/400__/t01af293cda10027171.jpg', '苏绣双面三异绣由苏绣大师沈寿首创，制作过程需要艺人同时兼顾正反两面的图案和色彩，对技艺要求极高...', 1, 1, 750, 180, '2025-03-11 23:28:20', '2025-04-01 20:17:39', 1, '苏绣','苏绣以江苏苏州为核心，受江南水乡文化浸润，风格秀丽雅致、针法细腻，题材多取自江南园林、花鸟山水，极具东方婉约之美。','苏绣针法多达40余种，以平针、套针、滚针见长，擅长表现物象的细腻质感，双面绣、双面三异绣是其顶级技艺。','苏绣承载着江南文人的审美意趣，常以花鸟、山水为题材，寓意清雅高洁、福寿绵长，是东方美学的重要载体。','花鸟/山水');
INSERT INTO `heritage_item` VALUES (14, '蜀绣熊猫题材刺绣技艺', '蜀绣（四川）', '西南地区', '蜀绣熊猫题材刺绣技艺是蜀绣的特色分支，专门以熊猫为创作题材，通过滚针、掺针等针法表现熊猫的毛发质感和神态。', 'https://p0.ssl.qhimgs1.com/sdr/400__/t01929bbc0e2a752634.jpg', '蜀绣熊猫题材刺绣需要艺人深入观察熊猫的形态特征，针法上注重毛发的层次感和立体感，是蜀绣最具代表性的题材之一...', 1, 1, 1823, 380, '2025-04-01 21:00:33', '2025-04-01 21:00:33', 1, '蜀绣','蜀绣以四川成都为核心，受巴蜀文化影响，风格浑厚饱满、色彩明快，题材多取材于四川本土风物，如熊猫、芙蓉花等，具有鲜明的西南地域特征。','蜀绣针法丰富，有12大类122种，以滚针、掺针、晕针等见长，擅长表现动物毛发的质感和植物的层次，作品立体感强。','蜀绣承载着巴蜀人民对自然的热爱与对生活的美好向往，常以吉祥图案、花鸟走兽为题材，寓意平安顺遂、福寿绵长。','花鸟/动物');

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
  `heritage_item` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '关联刺绣项目',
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
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '刺绣产品表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of heritage_product
-- ----------------------------
INSERT INTO `heritage_product` VALUES (1, '苏绣双面绣屏风', '工艺品', '苏州市', '传统苏绣工艺制作的双面绣屏风，采用真丝底料，搭配山水题材图案，正反两面图案一致，色彩协调。', 'https://p0.ssl.qhimgs1.com/sdr/400__/t04a5569011ef5d7504.jpg', 'https://p0.ssl.qhimgs1.com/sdr/400__/t04a5569011ef5d7504.jpg,https://p1.ssl.qhimgs1.com/sdr/400__/t01af293cda10027171.jpg', '苏绣双面绣屏风为纯手工制作，采用苏州传统平针、套针技艺，正反两面图案完全一致，是苏绣技艺最高水平的代表之作。适合家居、办公、礼品收藏。', 2999.00, '苏绣制作技艺', '赵红育', '真丝面料、桑蚕丝线、实木框架', 50, 128, 0, '2025-03-12 00:31:55', '2025-04-01 20:18:41', 1);
INSERT INTO `heritage_product` VALUES (2, '蜀绣熊猫摆件', '家居饰品', '成都市', '蜀绣大师手工制作的熊猫题材摆件，采用滚针针法表现熊猫毛发，神态逼真，极具四川特色。', 'https://p0.ssl.qhimgs1.com/sdr/400__/t04e30ad130c1ce3f3e.jpg', 'https://p0.ssl.qhimgs1.com/sdr/400__/t04e30ad130c1ce3f3e.jpg,https://img0.baidu.com/it/u=253069545,1131201858&fm=253&fmt=auto&app=138&f=JPEG?w=800&h=1066', '蜀绣熊猫摆件由蜀绣大师孟德芝手工制作，采用蜀绣经典滚针、掺针技艺，完美还原熊猫毛发质感，底座采用实木雕刻，是四川特色刺绣礼品。', 4999.00, '蜀绣制作技艺', '孟德芝', '软缎面料、彩色桑蚕丝线、实木底座', 30, 89, 0, '2025-03-12 00:31:55', '2025-04-01 20:18:41', 1);
INSERT INTO `heritage_product` VALUES (3, '湘绣虎纹挂画', '工艺品', '长沙市', '传统湘绣工艺制作的虎纹挂画，采用鬅毛针针法，老虎毛发根根分明，栩栩如生。', 'https://p1.ssl.qhimgs1.com/sdr/400__/t04d96d5733e926c1cb.jpg', 'https://p1.ssl.qhimgs1.com/sdr/400__/t04d96d5733e926c1cb.jpg,https://p0.ssl.qhimgs1.com/sdr/400__/t04a92234e2a844ad86.jpg', '湘绣虎纹挂画采用湘绣独门鬅毛针技艺，老虎毛发立体感极强，威风凛凛，寓意镇宅辟邪、事业兴旺，是湘绣最具代表性作品。', 1299.00, '湘绣制作技艺', '刘爱云', '真丝面料、桑蚕丝线、实木画框', 97, 259, 1, '2025-03-12 00:31:55', '2025-04-01 20:18:41', 1);
INSERT INTO `heritage_product` VALUES (7, '粤绣金银线嫁衣', '服饰', '广州市', '粤绣传统金银线嫁衣，采用金线、银线绣制龙凤图案，富丽堂皇，是粤绣精品之作。', 'https://g-search3.alicdn.com/img/bao/uploaded/i4/i3/922539027/O1CN019UPHGi2GYPy628NvN_!!0-item_pic.jpg', 'https://g-search3.alicdn.com/img/bao/uploaded/i4/i3/922539027/O1CN019UPHGi2GYPy628NvN_!!0-item_pic.jpg,https://p0.ssl.qhimgs1.com/sdr/400__/t04fd4b7a17bd53cf00.jpg', '粤绣金银线嫁衣为纯手工制作，采用粤绣特色金银线绣技艺，龙凤图案栩栩如生，色彩华丽富贵，是岭南传统婚嫁必备珍品。', 1500.00, '粤绣金银线绣技艺', '唐志茹', '绸缎面料、金线、银线、彩色丝线', 4, 1, 1, '2025-03-22 11:34:56', '2025-04-01 20:18:41', 1);
INSERT INTO `heritage_product` VALUES (8, '苏绣手帕', '日用品', '苏州市', '苏绣手工刺绣手帕，采用平针针法，绣制荷花图案，小巧精致，适合日常使用。', 'https://p1.ssl.qhimgs1.com/sdr/400__/t0189a7fc9dcfdef02b.jpg', 'https://p1.ssl.qhimgs1.com/sdr/400__/t0189a7fc9dcfdef02b.jpg,https://pic.rmb.bdstatic.com/ee318ad30609d90b31c545962288dae3.jpeg', '苏绣手帕采用高品质真丝面料，由苏绣传承人手工绣制荷花图案，针法细腻、色彩淡雅，兼具实用性与艺术性，是极具江南韵味的小礼品。', 0.30, '苏绣制作技艺', '卢福英', '真丝面料、彩色桑蚕丝线', 3, 0, 1, '2025-04-01 21:10:24', '2025-04-01 21:10:24', 12);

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
  `heritage_item` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '关联刺绣项目',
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
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8 COLLATE =utf8_general_ci COMMENT = '教学视频表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of heritage_video
-- ----------------------------
INSERT INTO `heritage_video` VALUES (1, '苏绣基础针法教学', '本视频详细讲解了苏绣双面绣的基本工序和滚针、套针等基础针法技巧要领。', 'https://p1.ssl.qhimgs1.com/sdr/400__/t04083d26cc556c26d1.jpg', '/videos/苏绣基础针法教学.mp4', '苏绣制作技艺', '那些传承者', '技艺教学', 267, 2560, 326, 1, '2025-03-12 01:38:36', '2025-04-01 20:19:20', 1);
INSERT INTO `heritage_video` VALUES (2, '蜀绣熊猫题材刺绣技法详解', '蜀绣大师现场演示熊猫题材刺绣技法，包括滚针、掺针等基础针法和毛发层次感处理技巧。', 'https://p2.ssl.qhimgs1.com/sdr/400__/t04c8f0f41aa2a041cc.jpg', '/videos/蜀绣熊猫刺绣.mp4', '蜀绣制作技艺', '彭世平', '技艺教学', 173, 1890, 245, 1, '2025-03-12 01:38:36', '2025-04-01 20:19:20', 1);
INSERT INTO `heritage_video` VALUES (7, '湘绣鬅毛针针法教学', '湘绣鬅毛针针法详细教学，完整记录了湘绣鬅毛针的操作手法和技巧。', 'https://p1.ssl.qhimgs1.com/sdr/400__/t04319fe18b51b380e1.jpg', '/videos/湘绣鬅毛针针法教学.mp4', '湘绣制作技艺', '彭娟传承人工作室', '技艺教学', 0, 0, 0, 1, '2025-03-22 11:19:14', '2025-04-01 20:19:20', 1);
INSERT INTO `heritage_video` VALUES (8, '粤绣金银线绣基础教学', '粤绣金银线绣基础技法教学，讲解金线搓制、盘绕等基础操作。', 'https://p0.ssl.qhimgs1.com/sdr/400__/t01728c9931a8153890.jpg', '/videos/粤绣金银线绣技艺.mp4', '粤绣金银线绣技艺', '金爱刺绣', '技艺教学', 0, 0, 0, 1, '2025-03-22 14:22:05', '2025-04-01 20:19:20', 1);
INSERT INTO `heritage_video` VALUES (9, '苏绣双面三异绣创作过程', '苏绣双面三异绣完整创作过程记录，展示从设计到成品的全部工序。', 'https://p0.ssl.qhimgs1.com/sdr/400__/t0401d60d75d210ad06.jpg', '/videos/苏绣双面三异绣.mp4', '苏绣双面三异绣技艺', '天香阁阁主', '制作过程', 0, 0, 0, 1, '2025-04-01 21:23:06', '2025-04-01 21:23:06', 12);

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
  `artschool` varchar(500) DEFAULT NULL COMMENT '技艺流派',
  `representativeworks` varchar(1000) DEFAULT NULL COMMENT '代表作品',
  `inheritcontext` varchar(1000) DEFAULT NULL COMMENT '传承脉络',
  `teachingexperience` varchar(1000) DEFAULT NULL COMMENT '教学经历',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_region`(`region` ASC) USING BTREE,
  INDEX `idx_heritage_item`(`heritage_item` ASC) USING BTREE,
  UNIQUE INDEX `id_user_id`(`user_id` ASC, `status` ASC) USING BTREE COMMENT '一个用户只能绑定一个继承者'
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '传承人表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of inheritor
-- ----------------------------
INSERT INTO `inheritor` VALUES
(1, '姚建萍', 'https://p2.ssl.qhimgs1.com/sdr/400__/t017cee2aa17919accc.jpg', 70, '女', '华东地区', '苏绣制作技艺', '国家级', '第一批国家级非物质文化遗产项目苏绣代表性传承人，作品曾获中国国际民间艺术博览会金奖和民间艺术博览会最高荣誉奖“山花奖”。', '作品多次出现在国家重要外交场合，作为国礼被赠送给各国领袖。', 'contact@example.com', 1, '2025-03-12 00:01:54', '2025-04-01 20:22:08', 1,
'苏绣平针流派、双面绣流派',
'《清明上河图》《百花争艳图》《万里长城》双面绣精品',
'师承苏绣大师顾文霞，为苏绣第六代传承人',
'长期在苏州工艺美术学院授课，培养苏绣技艺人才超200人'),

(2, '孟德芝', 'https://p0.ssl.qhimgs1.com/sdr/400__/t04b3e07ebafa6b06de.jpg', 58, '女', '西南地区', '蜀绣制作技艺', '国家级', '中国工艺美术大师，国家级刺绣（蜀绣）代表性传承人，中国首届刺绣艺术大师。', '参加、领衔或独立绣制了数百幅蜀绣精品，所绣作品多次在国内外展出并获大奖。', 'contact@example.com', 1, '2025-03-12 00:01:54', '2025-04-01 21:31:30', 2,
'蜀绣传统花鸟流派、熊猫题材专项流派',
'《芙蓉鲤鱼》《大熊猫》《百鸟朝凤》',
'师承蜀绣大师郝淑萍，为蜀绣第六代传承人',
'在成都职业技术学院开设蜀绣课程，培养青年传承人100余人'),

(3, '覃曼丽', 'https://p1.ssl.qhimgs1.com/sdr/400__/t01e070033064bceea7.jpg', 46, '女', '中南地区', '湘绣制作技艺', '省级', '技不精道，誓不休。是覃曼丽给自己定下的目标。2014年底，凭着自己过硬的刺绣技术，覃曼丽决定创业。', '她办起了张家界旦旦湘绣公司，招收下岗女工和残疾妇女，并举办湘绣培训班，免费将自己十年的湘绣技艺传授给她们。', 'contact@example.com', 1, '2025-03-12 00:01:54', '2025-04-01 21:31:31', 3,
'湘绣鬅毛针流派、动物题材流派',
'《猛虎下山》《雄狮图》《百鸟图》',
'师承湘绣国家级传承人刘爱云，为湘绣第七代传承人',
'开办湘绣培训班10余期，免费培训下岗女工、残疾人200余人'),

(4, '李淑英', 'https://p2.ssl.qhimgs1.com/sdr/400__/t01adf98e58be21c292.jpg', 63, '女', '中南地区', '粤绣制作技艺', '国家级', '中国刺绣艺术大师，广东省非物质文化遗产项目潮绣代表性传承人，广东省工艺美术大师。', '1990年被国家轻工业部授予从事工艺美术行业工作三十年，为我国工艺美术事业的发展做出了贡献荣誉证书。', 'contact@example.com', 1, '2025-03-12 00:01:54', '2025-04-01 21:31:33', 4,
'粤绣潮绣流派、金银线绣流派',
'《龙凤呈祥》《牡丹凤凰》《百子千孙图》',
'师承粤绣大师林智成，为粤绣第五代传承人',
'在广东潮州、广州开设粤绣传承班，培养金银线绣技艺人才80余人'),

(8, '姚卓', 'https://p2.ssl.qhimgs1.com/sdr/400__/t0158b48f72746ba908.jpg', 28, '女', '华东地区', '苏绣双面三异绣技艺', '市级', '将传统绣技融入现代审美，让苏绣走进寻常百姓家。姚卓说把春天‘搬上’苏绣作品并不是件容易的事，一针一线都得精雕细琢。', '她将这种自然之景融入刺绣艺术，用苏绣来展现“蓬勃向上、生态和谐”的春天。', 'dsd', 1, '2025-04-01 21:38:10', '2025-04-01 21:38:10', 12,
'苏绣现代创新流派、双面三异绣专项流派',
'《四季花鸟》《山水双面三异绣》《荷花图》',
'师承苏绣青年传承人团队，为苏绣新生代传承人',
'在苏州、上海开设苏绣体验课，面向青少年普及苏绣技艺');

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
  `heritage_item` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '关联刺绣项目',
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
INSERT INTO `product_order` VALUES (8, 7, 6, '粤绣金银线嫁衣', '服饰', '广州市', '粤绣传统金银线嫁衣，采用金线、银线绣制龙凤图案，富丽堂皇，是粤绣精品之作。', 'https://g-search3.alicdn.com/img/bao/uploaded/i4/i3/922539027/O1CN019UPHGi2GYPy628NvN_!!0-item_pic.jpg', NULL, NULL, 1500.00, '粤绣金银线绣技艺', '唐志茹', '绸缎面料、金线、银线、彩色丝线', 1, '2025-03-22 11:34:56', '2025-03-22 11:34:56');
INSERT INTO `product_order` VALUES (9, 3, 6, '湘绣虎纹挂画', '工艺品', '长沙市', '传统湘绣工艺制作的虎纹挂画，采用鬅毛针针法，老虎毛发根根分明，栩栩如生。', 'https://p1.ssl.qhimgs1.com/sdr/400__/t04d96d5733e926c1cb.jpg', NULL, NULL, 1299.00, '湘绣制作技艺', '刘爱云', '真丝面料、桑蚕丝线、实木画框', 1, '2025-03-12 00:31:55', '2025-03-12 00:38:34');
INSERT INTO `product_order` VALUES (10, 3, 6, '湘绣虎纹挂画', '工艺品', '长沙市', '传统湘绣工艺制作的虎纹挂画，采用鬅毛针针法，老虎毛发根根分明，栩栩如生。', 'https://p1.ssl.qhimgs1.com/sdr/400__/t04d96d5733e926c1cb.jpg', NULL, NULL, 1299.00, '湘绣制作技艺', '刘爱云', '真丝面料、桑蚕丝线、实木画框', 1, '2025-03-12 00:31:55', '2025-03-24 10:17:21');
INSERT INTO `product_order` VALUES (11, 3, 6, '湘绣虎纹挂画', '工艺品', '长沙市', '传统湘绣工艺制作的虎纹挂画，采用鬅毛针针法，老虎毛发根根分明，栩栩如生。', 'https://p1.ssl.qhimgs1.com/sdr/400__/t04d96d5733e926c1cb.jpg', NULL, NULL, 1299.00, '湘绣制作技艺', '刘爱云', '真丝面料、桑蚕丝线、实木画框', 1, '2025-03-12 00:31:55', '2025-03-24 10:17:37');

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
INSERT INTO `user` VALUES (1, 'admin', '$2a$10$Rjlbv6tByaJj.gnCm2iPlu./I5iFOZAq/4RPHT485WTlkvJqxExbq', '管理员', 'https://cdn.stocksnap.io/img-thumbs/960w/wren-bird_PPLYG23ZRF.jpg', 'admin@example.com', '1', '2025-03-11 19:25:59', '2025-03-31 11:02:12');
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
INSERT INTO `user` VALUES (12, 'aaa', '$2a$10$Rjlbv6tByaJj.gnCm2iPlu./I5iFOZAq/4RPHT485WTlkvJqxExbq', '继承人', 'https://cdn.stocksnap.io/img-thumbs/960w/wren-bird_PPLYG23ZRF.jpg', 'asd@qq.com', '2', '2025-03-31 10:32:16', '2025-03-31 11:33:36');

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