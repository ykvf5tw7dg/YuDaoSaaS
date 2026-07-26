-- 消防模块 数据字典 SQL 记录
-- 对应表：system_dict_type（字典类型）、system_dict_data（字典数据）
-- 用途：记录本模块新增的数据字典，便于环境间同步与维护
-- 备注：仅作记录用途，不会自动执行；需手动在 MySQL 中执行
--       执行前请确认 dict_type 不与已有字典冲突（可执行 SELECT * FROM system_dict_type WHERE type = 'xxx'）

-- ============================================================================
-- 一、字典类型 system_dict_type
-- 字段：name(字典名称), type(字典类型,唯一), status(0正常 1停用), remark(备注)
-- ============================================================================
USE `ruoyi-vue-pro`;

-- [初始版本] ----
-- 1. 设备状态
INSERT INTO `system_dict_type`(`name`, `type`, `status`, `remark`)
VALUES ('消防设备状态', 'fire_device_status', 0, '消防设备运行状态');

-- 2. 在线状态
INSERT INTO `system_dict_type`(`name`, `type`, `status`, `remark`)
VALUES ('消防设备在线状态', 'fire_online_status', 0, '设备网络在线状态');

-- 3. 设备类型
INSERT INTO `system_dict_type`(`name`, `type`, `status`, `remark`)
VALUES ('消防设备类型', 'fire_device_type', 0, '消防设备分类');

-- 4. 网络接入方式
INSERT INTO `system_dict_type`(`name`, `type`, `status`, `remark`)
VALUES ('网络接入方式', 'fire_network_access_type', 0, '设备联网方式');

-- [2026-07-08 新增] ----
-- 5. 接入协议
INSERT INTO `system_dict_type`(`name`, `type`, `status`, `remark`)
VALUES ('接入协议', 'fire_access_protocol', 0, '设备接入协议类型');

-- [2026-07-09 新增] 物联网卡 ----
-- 6. 运营商
INSERT INTO `system_dict_type`(`name`, `type`, `status`, `remark`)
VALUES ('物联网卡运营商', 'fire_iot_card_operator', 0, '物联网卡运营商类型');

-- 7. 卡类型
INSERT INTO `system_dict_type`(`name`, `type`, `status`, `remark`)
VALUES ('物联网卡类型', 'fire_iot_card_type', 0, '物联网卡类型');

-- 8. 卡状态
INSERT INTO `system_dict_type`(`name`, `type`, `status`, `remark`)
VALUES ('物联网卡状态', 'fire_iot_card_status', 0, '物联网卡运行状态');

-- 9. 逾期状态
INSERT INTO `system_dict_type`(`name`, `type`, `status`, `remark`)
VALUES ('物联网卡逾期状态', 'fire_iot_card_overdue_status', 0, '物联网卡逾期状态');

-- 10. 告警大类/告警类型
INSERT INTO `system_dict_type`(`name`, `type`, `status`, `remark`)
VALUES ('告警类型', 'fire_alarm_type', 0, '消防设备告警分类（火警/故障/预警）');

-- 11. 告警消警状态
INSERT INTO `system_dict_type`(`name`, `type`, `status`, `remark`)
VALUES ('告警消警状态', 'fire_alarm_status', 0, '告警消警状态：未消警/已消警');

-- 12. 告警确认处置状态
INSERT INTO `system_dict_type`(`name`, `type`, `status`, `remark`)
VALUES ('告警确认状态', 'fire_alarm_confirm_status', 0, '告警人工处置流程状态');

-- [2026-07-10 新增] 主机点位故障日志 ----
-- 13. 故障状态
INSERT INTO `system_dict_type`(`name`, `type`, `status`, `remark`)
VALUES ('故障状态', 'fire_hitch_status', 0, '主机点位故障状态');

-- [2026-07-12 新增] 企业/场所 ----
-- 14. 企业性质
INSERT INTO `system_dict_type`(`name`, `type`, `status`, `remark`)
VALUES ('企业性质', 'fire_company_property', 0, '企业/单位的性质分类');

-- 15. 消防等级
INSERT INTO `system_dict_type`(`name`, `type`, `status`, `remark`)
VALUES ('消防等级', 'fire_fire_rating', 0, '消防分级：重点单位/一般单位');

-- 16. 企业状态
INSERT INTO `system_dict_type`(`name`, `type`, `status`, `remark`)
VALUES ('企业状态', 'fire_company_status', 0, '企业运营状态：停用/正常');

-- 17. 场所状态
INSERT INTO `system_dict_type`(`name`, `type`, `status`, `remark`)
VALUES ('场所状态', 'fire_place_status', 0, '场所运营状态：停用/正常');

-- ============================================================================
-- 二、字典数据 system_dict_data
-- 字段：sort(排序), label(标签), value(键值), dict_type(字典类型),
--       status(0正常 1停用), color_type(颜色类型), css_class(css样式), remark(备注)
-- color_type 可选值：default / primary / success / info / warning / danger
-- ============================================================================

-- 1. 消防设备状态 fire_device_status
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (1, '正常',   '1', 'fire_device_status', 0, 'success', '', '正常运行');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (2, '故障',   '2', 'fire_device_status', 0, 'danger',  '', '设备故障');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (3, '维修中', '3', 'fire_device_status', 0, 'warning', '', '维修维护中');

-- 2. 消防设备在线状态 fire_online_status
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (1, '在线', '1', 'fire_online_status', 0, 'success', '', '设备在线');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (2, '离线', '0', 'fire_online_status', 0, 'info',    '', '设备离线');

-- 3. 消防设备类型 fire_device_type
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (1, '烟感探测器', '1', 'fire_device_type', 0, 'primary', '', '烟雾感应');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (2, '温感探测器', '2', 'fire_device_type', 0, 'primary', '', '温度感应');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (3, '燃气探测器', '3', 'fire_device_type', 0, 'primary', '', '可燃气体');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (4, '喷淋装置',   '4', 'fire_device_type', 0, 'primary', '', '自动喷水灭火');

-- 4. 网络接入方式 fire_network_access_type
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (1, 'NB-IoT', '1', 'fire_network_access_type', 0, 'primary', '', '窄带物联网');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (2, '4G',     '2', 'fire_network_access_type', 0, 'primary', '', '4G 蜂窝网络');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (3, 'WiFi',   '3', 'fire_network_access_type', 0, 'primary', '', '无线局域网');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (4, 'LoRa',   '4', 'fire_network_access_type', 0, 'primary', '', 'LoRa 远距离无线');

-- [2026-07-08 新增] 5. 接入协议 fire_access_protocol
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (1, 'MQTT', 'MQTT', 'fire_access_protocol', 0, 'primary', '', '消息队列遥测传输协议');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (2, 'CoAP', 'CoAP', 'fire_access_protocol', 0, 'primary', '', '受限应用协议');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (3, 'HTTP', 'HTTP', 'fire_access_protocol', 0, 'primary', '', '超文本传输协议');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (4, 'TCP',  'TCP',  'fire_access_protocol', 0, 'primary', '', '传输控制协议');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (5, '消防 TCP', 'fire_tcp', 'fire_access_protocol', 0, 'primary', '', '消防边缘网关 TCP 协议');

-- [2026-07-09 新增] 物联网卡 ----
-- 6. 运营商 fire_iot_card_operator
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (1, '移动', '移动', 'fire_iot_card_operator', 0, 'primary', '', '中国移动');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (2, '联通', '联通', 'fire_iot_card_operator', 0, 'primary', '', '中国联通');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (3, '电信', '电信', 'fire_iot_card_operator', 0, 'primary', '', '中国电信');

-- 7. 卡类型 fire_iot_card_type
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (1, 'NB', 'NB', 'fire_iot_card_type', 0, 'primary', '', 'NB-IoT 窄带物联网卡');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (2, '非NB', '非NB', 'fire_iot_card_type', 0, 'info', '', '非 NB-IoT 卡');

-- 8. 卡状态 fire_iot_card_status
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (1, '使用中', '使用中', 'fire_iot_card_status', 0, 'success', '', '卡正常使用中');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (2, '已停用', '已停用', 'fire_iot_card_status', 0, 'warning', '', '卡已停用');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (3, '已销户', '已销户', 'fire_iot_card_status', 0, 'danger', '', '卡已销户');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (4, '未激活', '未激活', 'fire_iot_card_status', 0, 'info', '', '卡未激活');

-- 9. 逾期状态 fire_iot_card_overdue_status
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (1, '未逾期', '未逾期', 'fire_iot_card_overdue_status', 0, 'success', '', '未逾期');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (2, '已逾期', '已逾期', 'fire_iot_card_overdue_status', 0, 'danger', '', '已逾期');


-- 10. 告警大类/告警类型
-- 火警 alarmBigType=1
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (1, '火警', '99', 'fire_alarm_type', 0, 'danger', '', '最高优先级火警');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (2, '烟雾报警', '99_20_2', 'fire_alarm_type', 0, 'danger', '', '烟感探测器触发火警');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (3, '燃气报警', '99_2_2', 'fire_alarm_type', 0, 'danger', '', '可燃气体泄漏报警');

-- 故障报警 alarmBigType=2
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (10, '离岗报警', '10', 'fire_alarm_type', 0, 'warning', '', '值班人员离岗');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (11, '水压过高报警', '101_1', 'fire_alarm_type', 0, 'warning', '', '管网水压超标高');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (12, '水压过低报警', '102_1', 'fire_alarm_type', 0, 'warning', '', '管网水压不足');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (13, '水压超波动范围报警', '105_1', 'fire_alarm_type', 0, 'warning', '', '水压波动异常故障');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (14, '液位过高报警', '101_2', 'fire_alarm_type', 0, 'warning', '', '水箱液位过高');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (15, '液位过低报警', '102_2', 'fire_alarm_type', 0, 'warning', '', '水箱液位不足');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (16, '液位超波动范围报警', '105_2', 'fire_alarm_type', 0, 'warning', '', '液位波动异常故障');

-- 预警 alarmBigType=3
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (20, '水压过高预警', '103_1', 'fire_alarm_type', 0, 'primary', '', '水压临近高阈值预警');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (21, '水压过低预警', '104_1', 'fire_alarm_type', 0, 'primary', '', '水压临近低阈值预警');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (22, '水压超波动范围预警', '106_1', 'fire_alarm_type', 0, 'primary', '', '水压波动临近阈值预警');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (23, '液位过高预警', '103_2', 'fire_alarm_type', 0, 'primary', '', '液位临近高阈值预警');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (24, '液位过低预警', '104_2', 'fire_alarm_type', 0, 'primary', '', '液位临近低阈值预警');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (25, '液位超波动范围预警', '106_2', 'fire_alarm_type', 0, 'primary', '', '液位波动临近阈值预警');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (99, '通用报警', '0', 'fire_alarm_type', 0, 'primary', '', '未归类通用告警');

-- 11. 告警消警状态

INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (1, '未消警', '0', 'fire_alarm_status', 0, 'danger', '', '告警未消除，持续提醒');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (2, '已消警', '1', 'fire_alarm_status', 0, 'success', '', '告警已复位消除，归档');


-- 12. 告警确认处置状态
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (1, '未确认', '0', 'fire_alarm_confirm_status', 0, 'warning', '', '新告警，未人工查看');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (2, '已确认', '1', 'fire_alarm_confirm_status', 0, 'success', '', '管理员已知晓告警');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (3, '核实中', '2', 'fire_alarm_confirm_status', 0, 'primary', '', '现场人员排查处置中');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (4, '主机复位', '9', 'fire_alarm_confirm_status', 0, 'success', '', '设备主机自动复位闭环告警');

-- [2026-07-10 新增] 主机点位故障日志 ----
-- 13. 故障状态
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (1, '未处理', '0', 'fire_hitch_status', 0, 'warning', '', '故障未处理');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (2, '已处理', '1', 'fire_hitch_status', 0, 'success', '', '故障已处理');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (3, '主机复位', '9', 'fire_hitch_status', 0, 'info', '', '主机自动复位');

-- [2026-07-12 新增] 企业/场所 ----
-- 14. 企业性质 fire_company_property
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (1, '医院', '医院', 'fire_company_property', 0, 'primary', '', '医疗卫生机构');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (2, '养老院', '养老院', 'fire_company_property', 0, 'primary', '', '养老服务机构');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (3, '政府机构', '政府机构', 'fire_company_property', 0, 'primary', '', '政府机关单位');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (4, '车站', '车站', 'fire_company_property', 0, 'primary', '', '交通枢纽');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (5, '码头', '码头', 'fire_company_property', 0, 'primary', '', '港口码头');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (6, '企业', '企业', 'fire_company_property', 0, 'primary', '', '一般企业单位');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (7, '商店、宾馆', '商店、宾馆', 'fire_company_property', 0, 'primary', '', '商业服务场所');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (8, '住宅', '住宅', 'fire_company_property', 0, 'primary', '', '居民住宅');

-- 15. 消防等级 fire_fire_rating
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (1, '一般单位', '一般单位', 'fire_fire_rating', 0, 'info', '', '一般消防安全单位');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (2, '重点单位', '重点单位', 'fire_fire_rating', 0, 'danger', '', '消防重点单位');

-- 16. 企业状态 fire_company_status
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (1, '正常', '1', 'fire_company_status', 0, 'success', '', '正常运营');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (2, '停用', '0', 'fire_company_status', 0, 'danger', '', '已停用');

-- 17. 场所状态 fire_place_status
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (1, '正常', '1', 'fire_place_status', 0, 'success', '', '正常运营');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (2, '停用', '0', 'fire_place_status', 0, 'danger', '', '已停用');

-- [2026-07-12 新增] 点码表 ----
-- 18. 点码表-类型
INSERT INTO `system_dict_type`(`name`, `type`, `status`, `remark`)
VALUES ('点码表-类型', 'fire_device_point_unit_type', 0, '点码表点位类型（切非/排烟/送风等）');

-- 19. 点码表-总线
INSERT INTO `system_dict_type`(`name`, `type`, `status`, `remark`)
VALUES ('点码表-总线', 'fire_device_point_total_thread', 0, '点码表总线类型（非总线/总线/反馈）');

-- 20. 点码表-是否多线
INSERT INTO `system_dict_type`(`name`, `type`, `status`, `remark`)
VALUES ('点码表-是否多线', 'fire_device_point_multi_thread', 0, '点码表是否多线设备');

-- 18. 点码表-类型 fire_device_point_unit_type
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (1, '切非', '切非', 'fire_device_point_unit_type', 0, 'primary', '', '消防切非');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (2, '排烟', '排烟', 'fire_device_point_unit_type', 0, 'primary', '', '排烟设备');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (3, '送风', '送风', 'fire_device_point_unit_type', 0, 'primary', '', '送风设备');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (4, '声光', '声光', 'fire_device_point_unit_type', 0, 'primary', '', '声光报警器');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (5, '广播', '广播', 'fire_device_point_unit_type', 0, 'primary', '', '消防广播');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (6, '风机', '风机', 'fire_device_point_unit_type', 0, 'primary', '', '消防风机');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (7, '电梯', '电梯', 'fire_device_point_unit_type', 0, 'primary', '', '消防电梯');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (8, '卷帘', '卷帘', 'fire_device_point_unit_type', 0, 'primary', '', '防火卷帘');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (9, '消火栓', '消火栓', 'fire_device_point_unit_type', 0, 'primary', '', '消火栓');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (10, '喷淋泵', '喷淋泵', 'fire_device_point_unit_type', 0, 'primary', '', '喷淋泵');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (11, '其它', '其它', 'fire_device_point_unit_type', 0, 'info', '', '其它类型');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (12, '手自动', '手自动', 'fire_device_point_unit_type', 0, 'warning', '', '手自动状态');

-- 19. 点码表-总线 fire_device_point_total_thread
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (1, '非总线', '0', 'fire_device_point_total_thread', 0, 'info', '', '非总线设备');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (2, '总线', '1', 'fire_device_point_total_thread', 0, 'success', '', '总线设备');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (3, '反馈', '99', 'fire_device_point_total_thread', 0, 'warning', '', '反馈信号');

-- 20. 点码表-是否多线 fire_device_point_multi_thread
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (1, '否', '0', 'fire_device_point_multi_thread', 0, 'info', '', '非多线设备');
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (2, '是', '1', 'fire_device_point_multi_thread', 0, 'primary', '', '多线设备');

-- [2026-07-18 新增] IoT 协议类型 - 消防边缘网关 TCP 协议
-- 说明：前端 IoT 产品表单的"协议类型"下拉框使用字典 iot_protocol_type，
--       需在此追加 fire_tcp 字典数据，否则前端下拉框看不到该协议
INSERT INTO `system_dict_data`(`sort`, `label`, `value`, `dict_type`, `status`, `color_type`, `css_class`, `remark`)
VALUES (9, '消防 TCP', 'fire_tcp', 'iot_protocol_type', 0, 'primary', '', '消防边缘网关 TCP 协议');

-- ============================================================================
-- 维护说明：
-- 1. 新增字典时，先 INSERT system_dict_type，再 INSERT 对应的 system_dict_data
-- 2. dict_type 字段在两张表中必须保持一致
-- 3. 删除字典时建议使用 update deleted = b'1' 软删除，避免直接 DELETE
--    示例：UPDATE system_dict_type SET deleted = b'1' WHERE type = 'fire_device_status';
--    示例：UPDATE system_dict_data SET deleted = b'1' WHERE dict_type = 'fire_device_status';
-- 4. 前端使用：<dict-tag :type="'fire_device_status'" :value="row.deviceStatus" />
-- ============================================================================
