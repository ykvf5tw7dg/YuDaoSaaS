alter table haoka_superior_api_sku_config
    ADD COLUMN `index_info` int(11)  COMMENT '排序',
    add column `need_config` bit(1) NOT NULL DEFAULT b'1' COMMENT '需要配置',
    add column `default_value` varchar(2048) COMMENT '默认值';




