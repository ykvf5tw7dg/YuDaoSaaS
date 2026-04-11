-- 职位标签功能相关表
-- 创建时间: 2026-04-08

-- ========================================
-- 1. 职位标签表
-- ========================================
DROP TABLE IF EXISTS `recruit_job_tag`;
CREATE TABLE `recruit_job_tag` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '标签ID，主键自增',
  `name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '标签名称，如：急招、高薪、远程办公等',
  `color` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '#409EFF' COMMENT '标签颜色，前端展示用，默认蓝色。格式如：#409EFF、#67C23A、#E6A23C',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除，0-未删除，1-已删除（逻辑删除）',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号，支持多租户隔离',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_tenant_id` (`tenant_id`) USING BTREE COMMENT '租户索引，加速租户隔离查询'
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='职位标签表';

-- ========================================
-- 2. 职位标签关联表
-- ========================================
DROP TABLE IF EXISTS `recruit_job_tag_relation`;
CREATE TABLE `recruit_job_tag_relation` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `job_id` int NOT NULL COMMENT '职位ID，关联 recruit_job_requirement.id',
  `tag_id` bigint NOT NULL COMMENT '标签ID，关联 recruit_job_tag.id',
  `creator` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除，0-未删除，1-已删除',
  `tenant_id` bigint NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `uk_job_tag` (`job_id`, `tag_id`) USING BTREE COMMENT '职位-标签唯一索引，防止重复关联',
  KEY `idx_job_id` (`job_id`) USING BTREE COMMENT '职位ID索引，加速正向查询',
  KEY `idx_tag_id` (`tag_id`) USING BTREE COMMENT '标签ID索引，加速反向查询',
  KEY `idx_tenant_id` (`tenant_id`) USING BTREE COMMENT '租户索引'
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='职位标签关联表';

-- ========================================
-- 3. 初始标签数据
-- ========================================
INSERT INTO `recruit_job_tag` (`name`, `color`, `tenant_id`) VALUES
('急招', '#F56C6C', 1),      -- 红色，表示紧急招聘
('高薪', '#E6A23C', 1),      -- 橙色，表示薪资较高
('远程办公', '#67C23A', 1),  -- 绿色，表示可远程
('弹性工作', '#409EFF', 1),  -- 蓝色，表示工作时间灵活
('双休', '#909399', 1);      -- 灰色，表示周末双休

-- ========================================
-- 4. 菜单权限配置
-- ========================================
-- 职位标签管理菜单
INSERT INTO `system_menu` (`name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES ('职位标签管理', '', 2, 5, 0, '/recruit/job-tag', 'ep:collection-tag', 'recruit/job-tag/index', 'JobTag', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');

-- 获取刚插入的菜单ID
SET @job_tag_menu_id = LAST_INSERT_ID();

-- 职位标签按钮权限
INSERT INTO `system_menu` (`name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`) VALUES
('标签查询', 'recruit:job-tag:query', 3, 1, @job_tag_menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
('标签新增', 'recruit:job-tag:create', 3, 2, @job_tag_menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
('标签修改', 'recruit:job-tag:update', 3, 3, @job_tag_menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0'),
('标签删除', 'recruit:job-tag:delete', 3, 4, @job_tag_menu_id, '', '', '', '', 0, b'1', b'1', b'1', 'admin', NOW(), 'admin', NOW(), b'0');