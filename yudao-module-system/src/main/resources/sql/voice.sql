-- 语音渠道 & 语音模板模块 SQL 记录
-- 对应 DO:
--   cn.iocoder.yudao.module.system.dal.dataobject.voice.VoiceChannelDO
--   cn.iocoder.yudao.module.system.dal.dataobject.voice.VoiceTemplateDO
-- 备注：仅作模块内 SQL 记录用途，正式部署建表请参考 sql/mysql/ruoyi-vue-pro.sql

USE `ruoyi-vue-pro`;

-- ==================== 建表 SQL ====================

-- 语音渠道表
CREATE TABLE IF NOT EXISTS `system_voice_channel` (
    `id`                 bigint       NOT NULL AUTO_INCREMENT COMMENT '编号',
    `name`               varchar(63)  NOT NULL DEFAULT '' COMMENT '渠道名称',
    `provider`           varchar(63)  NOT NULL DEFAULT '' COMMENT '服务商（ALIYUN 等）',
    `status`             tinyint      NOT NULL DEFAULT 0 COMMENT '开启状态（0=禁用 1=启用）',
    `access_key_id`      varchar(128) NOT NULL DEFAULT '' COMMENT 'AccessKeyId',
    `access_key_secret`  varchar(128) NOT NULL DEFAULT '' COMMENT 'AccessKeySecret',
    `called_show_number` varchar(64)  DEFAULT '' COMMENT '被叫显号',
    `remark`             varchar(255) DEFAULT '' COMMENT '备注',
    `creator`            varchar(64)  DEFAULT '' COMMENT '创建者',
    `create_time`        datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater`            varchar(64)  DEFAULT '' COMMENT '更新者',
    `update_time`        datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted`            bit(1)       NOT NULL DEFAULT b'0' COMMENT '是否删除',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='语音渠道';

-- 语音模板表
CREATE TABLE IF NOT EXISTS `system_voice_template` (
    `id`          bigint       NOT NULL AUTO_INCREMENT COMMENT '编号',
    `channel_id`  bigint       NOT NULL COMMENT '语音渠道编号',
    `code`        varchar(63)  NOT NULL DEFAULT '' COMMENT '模板编码',
    `name`        varchar(63)  NOT NULL DEFAULT '' COMMENT '模板名称',
    `content`     varchar(255) NOT NULL DEFAULT '' COMMENT '模板内容',
    `params`      varchar(255) NOT NULL DEFAULT '' COMMENT '参数数组（JSON）',
    `tts_code`    varchar(63)  NOT NULL DEFAULT '' COMMENT '阿里云 TTS 模板 Code',
    `status`      tinyint      NOT NULL DEFAULT 0 COMMENT '开启状态',
    `remark`      varchar(255) DEFAULT '' COMMENT '备注',
    `creator`     varchar(64)  DEFAULT '' COMMENT '创建者',
    `create_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updater`     varchar(64)  DEFAULT '' COMMENT '更新者',
    `update_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted`     bit(1)       NOT NULL DEFAULT b'0' COMMENT '是否删除',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='语音模板';

-- ==================== 菜单 SQL ====================

-- 查找消息中心菜单 ID
SELECT @msgCenterId := id FROM system_menu WHERE name = '消息中心' LIMIT 1;

-- 语音管理目录
INSERT INTO system_menu(name, permission, type, sort, parent_id, path, icon, component, status, component_name)
VALUES ('语音管理', '', 1, 3, @msgCenterId, 'voice', 'ep:phone', '', 0, 'SystemVoice');

SELECT @voiceMenuId := LAST_INSERT_ID();

-- 语音渠道菜单
INSERT INTO system_menu(name, permission, type, sort, parent_id, path, icon, component, status, component_name)
VALUES ('语音渠道', '', 2, 1, @voiceMenuId, 'voice-channel', 'ep:headset', 'system/voice/channel/index', 0, 'SystemVoiceChannel');

SELECT @voiceChannelMenuId := LAST_INSERT_ID();

INSERT INTO system_menu(name, permission, type, sort, parent_id, path, icon, component, status)
VALUES ('语音渠道查询', 'system:voice-channel:query', 3, 1, @voiceChannelMenuId, '', '', '', 0);
INSERT INTO system_menu(name, permission, type, sort, parent_id, path, icon, component, status)
VALUES ('语音渠道创建', 'system:voice-channel:create', 3, 2, @voiceChannelMenuId, '', '', '', 0);
INSERT INTO system_menu(name, permission, type, sort, parent_id, path, icon, component, status)
VALUES ('语音渠道更新', 'system:voice-channel:update', 3, 3, @voiceChannelMenuId, '', '', '', 0);
INSERT INTO system_menu(name, permission, type, sort, parent_id, path, icon, component, status)
VALUES ('语音渠道删除', 'system:voice-channel:delete', 3, 4, @voiceChannelMenuId, '', '', '', 0);

-- 语音模板菜单
INSERT INTO system_menu(name, permission, type, sort, parent_id, path, icon, component, status, component_name)
VALUES ('语音模板', '', 2, 2, @voiceMenuId, 'voice-template', 'ep:microphone', 'system/voice/template/index', 0, 'SystemVoiceTemplate');

SELECT @voiceTemplateMenuId := LAST_INSERT_ID();

INSERT INTO system_menu(name, permission, type, sort, parent_id, path, icon, component, status)
VALUES ('语音模板查询', 'system:voice-template:query', 3, 1, @voiceTemplateMenuId, '', '', '', 0);
INSERT INTO system_menu(name, permission, type, sort, parent_id, path, icon, component, status)
VALUES ('语音模板创建', 'system:voice-template:create', 3, 2, @voiceTemplateMenuId, '', '', '', 0);
INSERT INTO system_menu(name, permission, type, sort, parent_id, path, icon, component, status)
VALUES ('语音模板更新', 'system:voice-template:update', 3, 3, @voiceTemplateMenuId, '', '', '', 0);
INSERT INTO system_menu(name, permission, type, sort, parent_id, path, icon, component, status)
VALUES ('语音模板删除', 'system:voice-template:delete', 3, 4, @voiceTemplateMenuId, '', '', '', 0);
INSERT INTO system_menu(name, permission, type, sort, parent_id, path, icon, component, status)
VALUES ('语音模板导出', 'system:voice-template:export', 3, 5, @voiceTemplateMenuId, '', '', '', 0);
INSERT INTO system_menu(name, permission, type, sort, parent_id, path, icon, component, status)
VALUES ('发送测试语音', 'system:voice-template:send-voice', 3, 6, @voiceTemplateMenuId, '', '', '', 0);

-- ==================== 字典 SQL ====================

-- 语音服务商字典类型
INSERT INTO `system_dict_type`(`name`, `type`, `status`, `remark`)
VALUES ('语音服务商', 'system_voice_provider', 0, '语音通知的服务商');

-- 字典数据
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (1, '阿里云', 'ALIYUN', 'system_voice_provider', 0, 'primary', '', '阿里云语音服务');
