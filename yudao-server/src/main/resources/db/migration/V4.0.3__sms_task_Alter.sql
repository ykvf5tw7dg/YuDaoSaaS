

alter table haoka_sms_task
    ADD COLUMN `active`
        bit(1)       NOT NULL DEFAULT b'1' COMMENT '是否启用';




