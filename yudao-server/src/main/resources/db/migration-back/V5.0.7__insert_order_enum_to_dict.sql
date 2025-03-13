-- 创建字典类型
INSERT INTO `system_dict_type` (`name`, `type`, `status`, `remark`, `creator`, `updater`, `deleted`)
VALUES ('订单标旗', 'haoka_order_flag', 0, '', '1', '1', b'0');

-- 插入字典数据
INSERT INTO `system_dict_data` (`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`, `creator`, `updater`, `deleted`)
VALUES
    (1, '灰', '0', 'haoka_order_flag', 0, '', '', NULL, '1', '1', b'0'),
    (2, '红', '1', 'haoka_order_flag', 0, '', '', NULL, '1', '1', b'0'),
    (3, '黄', '2', 'haoka_order_flag', 0, '', '', NULL, '1', '1', b'0'),
    (4, '绿', '3', 'haoka_order_flag', 0, '', '', NULL, '1', '1', b'0'),
    (5, '蓝', '4', 'haoka_order_flag', 0, '', '', NULL, '1', '1', b'0'),
    (6, '紫', '5', 'haoka_order_flag', 0, '', '', NULL, '1', '1', b'0');


-- 创建字典类型
INSERT INTO `system_dict_type` (`name`, `type`, `status`, `remark`, `creator`, `updater`, `deleted`)
VALUES ('订单转单', 'haoka_order_trans', 0, '', '1', '1', b'0');

-- 插入字典数据
INSERT INTO `system_dict_data` (`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`, `creator`, `updater`, `deleted`)
VALUES
    (1, '未转单', '0', 'haoka_order_trans', 0, '', '', NULL, '1', '1', b'0'),
    (2, '转单', '1', 'haoka_order_trans', 0, '', '', NULL, '1', '1', b'0'),
    (3, '全部', '2', 'haoka_order_trans', 0, '', '', NULL, '1', '1', b'0');


-- 创建字典类型
INSERT INTO `system_dict_type` (`name`, `type`, `status`, `remark`, `creator`, `updater`, `deleted`)
VALUES ('订单修改', 'haoka_order_change', 0, '', '1', '1', b'0');

-- 插入字典数据
INSERT INTO `system_dict_data` (`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`, `creator`, `updater`, `deleted`)
VALUES
    (1, '未修改', '0', 'haoka_order_change', 0, '', '', NULL, '1', '1', b'0'),
    (2, '已修改', '1', 'haoka_order_change', 0, '', '', NULL, '1', '1', b'0');

-- 创建字典类型
INSERT INTO `system_dict_type` (`name`, `type`, `status`, `remark`, `creator`, `updater`, `deleted`)
VALUES ('订单联系', 'haoka_order_call', 0, '', '1', '1', b'0');

-- 插入字典数据
INSERT INTO `system_dict_data` (`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`, `creator`, `updater`, `deleted`)
VALUES
    (1, '未联系', '0', 'haoka_order_call', 0, '', '', NULL, '1', '1', b'0'),
    (2, '已联系', '1', 'haoka_order_call', 0, '', '', NULL, '1', '1', b'0');