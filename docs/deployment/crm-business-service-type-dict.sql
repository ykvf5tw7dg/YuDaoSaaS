-- =============================================
-- CRM 商机模块 - 多服务类型字典数据 SQL
-- =============================================

-- 1. 服务类型字典 crm_service_type
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted)
VALUES ('CRM 商机服务类型', 'crm_service_type', 0, 'CRM商机服务类型：招聘、HR驻场、协助运营、人力外包', '1', NOW(), '1', NOW(), b'0');

INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted)
VALUES 
(1, '招聘', '1', 'crm_service_type', 0, 'primary', '', '招聘服务', '1', NOW(), '1', NOW(), b'0'),
(2, 'HR驻场', '2', 'crm_service_type', 0, 'success', '', 'HR驻场服务', '1', NOW(), '1', NOW(), b'0'),
(3, '协助运营', '3', 'crm_service_type', 0, 'warning', '', '协助运营服务', '1', NOW(), '1', NOW(), b'0'),
(4, '人力外包', '4', 'crm_service_type', 0, 'danger', '', '人力外包服务', '1', NOW(), '1', NOW(), b'0');

-- 2. 岗位类型字典 crm_position_type
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted)
VALUES ('CRM 岗位类型', 'crm_position_type', 0, 'CRM商机岗位类型', '1', NOW(), '1', NOW(), b'0');

INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted)
VALUES 
(1, '技术岗', '1', 'crm_position_type', 0, 'primary', '', '技术岗位', '1', NOW(), '1', NOW(), b'0'),
(2, '管理岗', '2', 'crm_position_type', 0, 'success', '', '管理岗位', '1', NOW(), '1', NOW(), b'0'),
(3, '销售岗', '3', 'crm_position_type', 0, 'warning', '', '销售岗位', '1', NOW(), '1', NOW(), b'0'),
(4, '行政岗', '4', 'crm_position_type', 0, 'info', '', '行政岗位', '1', NOW(), '1', NOW(), b'0'),
(5, '财务岗', '5', 'crm_position_type', 0, 'danger', '', '财务岗位', '1', NOW(), '1', NOW(), b'0'),
(6, '人事岗', '6', 'crm_position_type', 0, 'default', '', '人事岗位', '1', NOW(), '1', NOW(), b'0'),
(7, '其他', '7', 'crm_position_type', 0, 'default', '', '其他岗位', '1', NOW(), '1', NOW(), b'0');

-- 3. 紧急程度字典 crm_urgency_level
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted)
VALUES ('CRM 紧急程度', 'crm_urgency_level', 0, 'CRM商机紧急程度', '1', NOW(), '1', NOW(), b'0');

INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted)
VALUES 
(1, '低', '1', 'crm_urgency_level', 0, 'info', '', '低紧急程度', '1', NOW(), '1', NOW(), b'0'),
(2, '中', '2', 'crm_urgency_level', 0, 'warning', '', '中紧急程度', '1', NOW(), '1', NOW(), b'0'),
(3, '高', '3', 'crm_urgency_level', 0, 'danger', '', '高紧急程度', '1', NOW(), '1', NOW(), b'0'),
(4, '紧急', '4', 'crm_urgency_level', 0, 'danger', '', '紧急', '1', NOW(), '1', NOW(), b'0');