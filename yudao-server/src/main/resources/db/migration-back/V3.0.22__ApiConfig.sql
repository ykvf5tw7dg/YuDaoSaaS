
alter table haoka_superior_api
    ADD COLUMN `api_from`  bigint(20)  NULL DEFAULT 0 COMMENT '接口来源：对接联调的ID';
