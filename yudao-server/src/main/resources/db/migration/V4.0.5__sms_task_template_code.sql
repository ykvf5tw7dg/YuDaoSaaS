ALTER TABLE `haoka_sms_task`
    CHANGE COLUMN `sms_template_id` `sms_template_code` varchar(2048) NOT NULL COMMENT '短信内容' AFTER `sms_type`;
