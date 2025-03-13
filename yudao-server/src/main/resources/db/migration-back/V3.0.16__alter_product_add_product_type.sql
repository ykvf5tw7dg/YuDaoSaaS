alter table haoka_product
    add column `auto_type` int(11) NOT NULL default 1 COMMENT '生产方式';



-- '生产方式' -- 枚举 haoka_auto_type:中国移动，中国联通，中国电信，中国广电，虚拟运营商
INSERT INTO `system_dict_type` (`name`, `type`, `status`, `remark`, `creator`, `updater`, `deleted`)
VALUES ('运营商', 'haoka_auto_type', 0, '', '1', '1', b'0');

INSERT INTO `system_dict_data` (`sort`, `label`, `value`, `dict_type`, `status`, `color_type`,
                                `css_class`, `remark`, `creator`, `updater`,
                                `deleted`)
VALUES (1, '手动生产', '1', 'haoka_auto_type', 0, '', '', NULL, '', '', b'0'),
       (2, '自动生产', '2', 'haoka_auto_type', 0, '', '', NULL, '', '', b'0');
