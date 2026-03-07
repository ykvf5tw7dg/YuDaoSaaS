CREATE TABLE `knowledge_base` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `question` varchar(500) NOT NULL COMMENT '问题',
  `answer` text NOT NULL COMMENT '答案', 
  `category` varchar(100) DEFAULT NULL COMMENT '分类',
  `last_sync_at` datetime DEFAULT NULL COMMENT '最后同步时间',
  `sync_status` varchar(20) DEFAULT 'pending' COMMENT '同步状态(pending/synced/failed/delete_failed)',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_category` (`category`),
  KEY `idx_sync_status` (`sync_status`),
  KEY `idx_updated_at` (`updated_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='知识库表';