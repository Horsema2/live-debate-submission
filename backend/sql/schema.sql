-- 直播辩论系统数据库表结构
-- 注意：当前项目使用Mock数据，此SQL仅供参考扩展使用

-- 辩论表
CREATE TABLE `debate` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `topic` varchar(500) NOT NULL COMMENT '辩论主题',
  `left_side` varchar(100) DEFAULT NULL COMMENT '正方名称',
  `right_side` varchar(100) DEFAULT NULL COMMENT '反方名称',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='辩论表';

-- 投票表
CREATE TABLE `vote` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `debate_id` bigint NOT NULL COMMENT '辩论ID',
  `left_votes` int DEFAULT 0 COMMENT '正方票数',
  `right_votes` int DEFAULT 0 COMMENT '反方票数',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_debate_id` (`debate_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='投票统计表';

-- 用户投票记录表
CREATE TABLE `user_vote` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` varchar(64) NOT NULL COMMENT '用户ID',
  `debate_id` bigint NOT NULL COMMENT '辩论ID',
  `side` varchar(20) NOT NULL COMMENT '投票方向：left/right',
  `vote_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '投票时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_debate` (`user_id`, `debate_id`),
  KEY `idx_debate_id` (`debate_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户投票记录表';

-- 直播状态表
CREATE TABLE `live_status` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `debate_id` bigint NOT NULL COMMENT '辩论ID',
  `is_live` tinyint(1) DEFAULT 0 COMMENT '是否直播中：0-否，1-是',
  `status` varchar(20) DEFAULT 'stopped' COMMENT '状态：live/stopped',
  `start_time` datetime DEFAULT NULL COMMENT '开始时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_debate_id` (`debate_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='直播状态表';

-- AI内容表
CREATE TABLE `ai_content` (
  `id` varchar(64) NOT NULL COMMENT '主键ID',
  `content` text NOT NULL COMMENT 'AI生成内容',
  `type` varchar(50) DEFAULT 'analysis' COMMENT '内容类型',
  `likes` int DEFAULT 0 COMMENT '点赞数',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='AI内容表';

-- 用户表
CREATE TABLE `user` (
  `id` varchar(64) NOT NULL COMMENT '主键ID',
  `nickname` varchar(100) DEFAULT NULL COMMENT '昵称',
  `avatar` varchar(500) DEFAULT NULL COMMENT '头像URL',
  `openid` varchar(100) DEFAULT NULL COMMENT '微信OpenID',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_openid` (`openid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';
