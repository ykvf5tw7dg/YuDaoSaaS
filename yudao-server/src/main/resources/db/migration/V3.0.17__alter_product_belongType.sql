ALTER TABLE `haoka_dev`.`haoka_product`
    MODIFY COLUMN `belong_area_code` varchar(64) NOT NULL COMMENT '归属地' AFTER `haoka_product_type_id`;
