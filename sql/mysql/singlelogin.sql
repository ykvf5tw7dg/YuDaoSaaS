-- by panda 25.04.23
-- 单账号登录新增字段
SET FOREIGN_KEY_CHECKS=0;
-- 登录来源
ALTER TABLE `ruoyi-vue-pro`.`system_oauth2_refresh_token` ADD COLUMN `terminal` int NULL DEFAULT NULL COMMENT '登录来源' AFTER `expires_time`;
-- 失效原因，用于判断通知前台便于准确提示
ALTER TABLE `ruoyi-vue-pro`.`system_oauth2_refresh_token` ADD COLUMN `delete_type` int NULL DEFAULT NULL COMMENT '失效原因' AFTER `terminal`;

SET FOREIGN_KEY_CHECKS = 1;