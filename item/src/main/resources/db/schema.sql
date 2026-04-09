-- 活动参与者表
CREATE TABLE `activity_participant` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `activity_id` bigint(20) NOT NULL COMMENT '活动ID',
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `status` tinyint(4) DEFAULT 1 COMMENT '状态(1:已报名 2:已取消)',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_activity_user` (`activity_id`, `user_id`)
) COMMENT '活动参与者表';

-- 刺绣项目表
CREATE TABLE `heritage_item` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `name` varchar(100) NOT NULL COMMENT '项目名称',
  `category` varchar(50) NOT NULL COMMENT '类别',
  `region` varchar(50) NOT NULL COMMENT '地区',
  `description` varchar(500) DEFAULT NULL COMMENT '简介',
  `cover_image` varchar(255) DEFAULT NULL COMMENT '封面图片',
  `content` text COMMENT '详细内容',
  `status` tinyint(4) DEFAULT '1' COMMENT '状态(0:禁用 1:启用)',
  `level` tinyint(4) DEFAULT '1' COMMENT '级别(1:国家级 2:省级 3:市级)',
  `view_count` int(11) DEFAULT '0' COMMENT '浏览量',
  `favorite_count` int(11) DEFAULT '0' COMMENT '收藏数',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_category` (`category`),
  KEY `idx_region` (`region`)
) COMMENT='刺绣项目表';

-- 刺绣产品表
CREATE TABLE `heritage_product` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `name` varchar(100) NOT NULL COMMENT '产品名称',
  `category` varchar(50) NOT NULL COMMENT '产品类别',
  `region` varchar(50) NOT NULL COMMENT '地区',
  `description` varchar(500) DEFAULT NULL COMMENT '产品描述',
  `cover_image` varchar(255) DEFAULT NULL COMMENT '封面图片',
  `images` text COMMENT '产品图片',
  `details` text COMMENT '详细介绍',
  `price` decimal(10,2) NOT NULL COMMENT '价格',
  `heritage_item` varchar(100) NOT NULL COMMENT '关联刺绣项目',
  `inheritor` varchar(50) NOT NULL COMMENT '制作传承人',
  `materials` varchar(500) DEFAULT NULL COMMENT '材料工艺',
  `stock` int(11) DEFAULT '0' COMMENT '库存',
  `sales` int(11) DEFAULT '0' COMMENT '销量',
  `status` tinyint(4) DEFAULT '1' COMMENT '状态(0:下架 1:上架)',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_category` (`category`),
  KEY `idx_region` (`region`),
  KEY `idx_heritage_item` (`heritage_item`)
) COMMENT='刺绣产品表';

-- 教学视频表
CREATE TABLE `heritage_video` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `title` varchar(100) NOT NULL COMMENT '视频标题',
  `description` varchar(500) DEFAULT NULL COMMENT '视频描述',
  `cover_image` varchar(255) DEFAULT NULL COMMENT '封面图片',
  `video_url` varchar(255) NOT NULL COMMENT '视频地址',
  `heritage_item` varchar(100) NOT NULL COMMENT '关联刺绣项目',
  `inheritor` varchar(50) NOT NULL COMMENT '传承人',
  `category` varchar(50) NOT NULL COMMENT '视频类别',
  `duration` int(11) DEFAULT '0' COMMENT '视频时长(秒)',
  `view_count` int(11) DEFAULT '0' COMMENT '观看次数',
  `like_count` int(11) DEFAULT '0' COMMENT '点赞数',
  `status` tinyint(4) DEFAULT '1' COMMENT '状态(0:未发布 1:已发布)',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_heritage_item` (`heritage_item`),
  KEY `idx_category` (`category`)
) COMMENT='教学视频表';

-- 文化活动表
CREATE TABLE `cultural_activity` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `title` varchar(100) NOT NULL COMMENT '活动标题',
  `description` varchar(500) DEFAULT NULL COMMENT '活动描述',
  `cover_image` varchar(255) DEFAULT NULL COMMENT '封面图片',
  `location` varchar(100) NOT NULL COMMENT '活动地点',
  `start_time` datetime NOT NULL COMMENT '开始时间',
  `end_time` datetime NOT NULL COMMENT '结束时间',
  `max_participants` int(11) DEFAULT '0' COMMENT '最大参与人数',
  `current_participants` int(11) DEFAULT '0' COMMENT '当前参与人数',
  `organizer` varchar(100) NOT NULL COMMENT '主办方',
  `contact` varchar(100) DEFAULT NULL COMMENT '联系方式',
  `category` varchar(50) NOT NULL COMMENT '活动类别',
  `status` tinyint(4) DEFAULT '0' COMMENT '状态(0:未开始 1:进行中 2:已结束 3:已取消)',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_category` (`category`),
  KEY `idx_status` (`status`),
  KEY `idx_start_time` (`start_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文化活动表';

-- 社区帖子表
CREATE TABLE `community_post` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `title` varchar(100) NOT NULL COMMENT '标题',
  `content` text NOT NULL COMMENT '内容',
  `category` varchar(50) NOT NULL COMMENT '分类',
  `author_id` bigint(20) NOT NULL COMMENT '作者ID',
  `view_count` int(11) DEFAULT '0' COMMENT '浏览数',
  `reply_count` int(11) DEFAULT '0' COMMENT '回复数',
  `like_count` int(11) DEFAULT '0' COMMENT '点赞数',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_author` (`author_id`),
  KEY `idx_category` (`category`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='社区帖子表';

-- 评论表
CREATE TABLE `community_comment` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `post_id` bigint(20) NOT NULL COMMENT '帖子ID',
  `author_id` bigint(20) NOT NULL COMMENT '作者ID',
  `content` text NOT NULL COMMENT '评论内容',
  `parent_id` bigint(20) DEFAULT NULL COMMENT '父评论ID',
  `like_count` int(11) DEFAULT '0' COMMENT '点赞数',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_post_id` (`post_id`),
  KEY `idx_author_id` (`author_id`),
  KEY `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='社区评论表';

-- 点赞表
CREATE TABLE `community_like` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `type` varchar(20) NOT NULL COMMENT '类型(POST/COMMENT)',
  `target_id` bigint(20) NOT NULL COMMENT '目标ID',
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_type_target_user` (`type`,`target_id`,`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='点赞记录表';

-- 插入测试数据
INSERT INTO `heritage_item` (`name`, `category`, `region`, `description`, `cover_image`, `content`, `level`, `view_count`, `favorite_count`) VALUES
('景泰蓝制作技艺', '传统技艺', '华北地区', '景泰蓝是中国特有的传统工艺，以其精美绝伦的艺术效果闻名于世。景泰蓝制作工艺复杂，需要掌握多种技法，是中国非物质文化遗产的重要组成部分。', 'https://pic.baike.soso.com/ugc/baikepic2/0/ori-20230904161954-1677435098_jpeg_1024x683_130840.jpg/800', '景泰蓝，又称珐琅器，是中国特有的传统工艺品...', 1, 1200, 368),
('苏州刺绣', '传统美术', '华东地区', '苏州刺绣以其精细的针法、优美的图案、高雅的艺术风格而闻名，是中国四大名绣之一。', 'https://pic.baike.soso.com/ugc/baikepic2/29755/cut-20200721144255-1625876339_jpg_474x474_37661.jpg/300', '苏州刺绣历史悠久，技艺精湛...', 1, 980, 245),
('昆曲艺术', '传统戏剧', '华东地区', '昆曲被称为"百戏之祖"，是中国最古老的戏曲剧种之一，2001年被联合国教科文组织列入"人类口头和非物质文化遗产代表作"名录。', 'https://pic.baike.soso.com/ugc/baikepic2/29755/cut-20200721144255-1625876339_jpg_474x474_37661.jpg/300', '昆曲发源于江苏昆山...', 1, 1500, 420),
('川菜烹饪技艺', '传统技艺', '西南地区', '川菜是中国四大菜系之一，以其独特的烹饪技法和浓郁的口味特色而闻名。', 'https://pic.baike.soso.com/ugc/baikepic2/29755/cut-20200721144255-1625876339_jpg_474x474_37661.jpg/300', '川菜的特点是"一菜一格，百菜百味"...', 2, 2100, 560),
('广绣', '传统美术', '中南地区', '广绣是广州地区特有的刺绣工艺，以其独特的绣法和艳丽的色彩著称。', 'https://pic.baike.soso.com/ugc/baikepic2/29755/cut-20200721144255-1625876339_jpg_474x474_37661.jpg/300', '广绣具有鲜明的岭南特色...', 2, 860, 198),
('二胡制作技艺', '传统音乐', '华北地区', '二胡制作是一门精湛的传统工艺，需要选用上等木材和蟒蛇皮，制作工序繁多。', 'https://pic.baike.soso.com/ugc/baikepic2/29755/cut-20200721144255-1625876339_jpg_474x474_37661.jpg/300', '二胡制作包括选材、制作音箱...', 1, 750, 180);

-- 插入测试数据
INSERT INTO `heritage_product` (`name`, `category`, `region`, `description`, `cover_image`, `price`, `heritage_item`, `inheritor`, `materials`, `stock`, `sales`) VALUES
('景泰蓝花瓶', '工艺品', '北京市', '传统景泰蓝工艺制作的精美花瓶，采用纯铜胎体，搭配传统纹样。', '/static/images/products/jingtailan-vase.jpg', 2999.00, '景泰蓝制作技艺', '张大师', '铜胎、珐琅彩料、金丝', 50, 128),
('苏绣屏风', '家居饰品', '苏州市', '双面绣制作的精美屏风，以传统山水为主题。', '/static/images/products/suzhou-screen.jpg', 4999.00, '苏州刺绣', '李艺师', '真丝面料、彩色丝线', 30, 89),
('龙泉青瓷茶具', '茶具', '浙江省', '传统龙泉窑制作的青瓷茶具套装，包含茶壶、茶杯等。', '/static/images/products/longquan-tea.jpg', 1299.00, '龙泉青瓷制作技艺', '王传承', '青瓷土、天然釉料', 100, 256);

-- 插入测试数据
INSERT INTO `heritage_video` (`title`, `description`, `cover_image`, `video_url`, `heritage_item`, `inheritor`, `category`, `duration`, `view_count`, `like_count`) VALUES
('景泰蓝制作技艺教学（上）', '本视频详细讲解了景泰蓝制作的基本工序和技巧要领。', '/static/images/videos/jingtailan-1.jpg', '/static/videos/jingtailan-1.mp4', '景泰蓝制作技艺', '张大师', '技艺教学', 1800, 2560, 326),
('苏绣技法详解', '苏绣大师现场演示传统刺绣技法，包括基础针法和进阶技巧。', '/static/images/videos/suzhou-1.jpg', '/static/videos/suzhou-1.mp4', '苏州刺绣', '李艺师', '技艺教学', 2400, 1890, 245),
('龙泉青瓷烧制过程', '完整记录了龙泉青瓷从制胎到最终烧制的全过程。', '/static/images/videos/longquan-1.jpg', '/static/videos/longquan-1.mp4', '龙泉青瓷制作技艺', '王传承', '制作过程', 3600, 3200, 512);

-- 插入测试数据
INSERT INTO `cultural_activity` 
(`title`, `description`, `cover_image`, `location`, `start_time`, `end_time`, 
 `max_participants`, `current_participants`, `organizer`, `contact`, `category`, `status`) 
VALUES
('景泰蓝制作技艺展示', '邀请景泰蓝大师现场展示制作技艺，并与观众互动交流。', 
 '/static/images/activities/jingtailan-show.jpg', '北京工艺美术馆', 
 '2024-04-15 14:00:00', '2024-04-15 16:30:00', 50, 32, 
 '北京工艺美术协会', '010-12345678', '技艺体验', 0),

('苏绣技艺传承工作坊', '为期两天的苏绣技艺学习班，由苏绣大师亲自授课。', 
 '/static/images/activities/suzhou-workshop.jpg', '苏州刺绣艺术馆', 
 '2024-04-20 09:00:00', '2024-04-21 17:00:00', 30, 25, 
 '苏州工艺美术行业协会', '0512-87654321', '技艺体验', 0),

('刺绣文化讲座：龙泉青瓷的前世今生', '探讨龙泉青瓷的历史渊源、工艺特点和现代发展。', 
 '/static/images/activities/longquan-lecture.jpg', '浙江省博物馆', 
 '2024-05-01 14:30:00', '2024-05-01 16:30:00', 100, 68, 
 '浙江省非物质文化遗产保护中心', '0571-98765432', '讲座论坛', 0),

('2024年春季刺绣文化节', '集中展示各地刺绣项目，包括技艺展示、互动体验、文艺演出等。', 
 '/static/images/activities/festival-spring.jpg', '杭州西湖文化广场', 
 '2024-05-15 09:00:00', '2024-05-20 18:00:00', 1000, 580, 
 '浙江省文化和旅游厅', '0571-12345678', '文化节庆', 0),

('传统戏曲展演周', '邀请多个地方戏曲剧种进行展演，展示刺绣戏曲艺术的魅力。', 
 '/static/images/activities/opera-week.jpg', '上海大剧院', 
 '2024-06-01 19:30:00', '2024-06-07 21:30:00', 500, 320, 
 '上海市戏剧家协会', '021-87654321', '展览展示', 0);

-- 插入测试数据
INSERT INTO `community_post` 
(`title`, `content`, `category`, `author_id`, `view_count`, `reply_count`, `like_count`) 
VALUES
('分享一下景泰蓝制作技艺的学习心得', '最近参加了景泰蓝制作技艺的培训班，收获很多...', '分享', 1, 156, 23, 45),
('请教龙泉青瓷烧制的问题', '在练习龙泉青瓷烧制过程中遇到了一些困惑...', '提问', 2, 89, 12, 15),
('建议增加更多刺绣技艺的线下交流活动', '希望能有更多机会和其他爱好者面对面交流...', '建议', 3, 234, 45, 78),
('讨论：如何更好地保护和传承刺绣文化', '关于刺绣文化保护和传承的一些想法和建议...', '讨论', 4, 312, 67, 92);