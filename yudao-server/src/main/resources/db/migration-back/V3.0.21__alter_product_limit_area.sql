ALTER TABLE `haoka_product_limit_area`
    MODIFY COLUMN `address_code` varchar(128) NOT NULL COMMENT '地区' AFTER `haoka_product_limit_id`;
