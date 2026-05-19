-- CRM 融资情况字典数据
-- 字典类型：crm_funding_status

-- 1. 插入字典类型
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time)
VALUES ('CRM 融资情况', 'crm_funding_status', 0, 'CRM 客户融资情况', '1', NOW(), '1', NOW(), b'0', NULL);

-- 2. 插入字典数据
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted)
VALUES
(1, '未融资', '0', 'crm_funding_status', 0, 'info', '', '未融资', '1', NOW(), '1', NOW(), b'0'),
(2, '种子轮', '1', 'crm_funding_status', 0, 'warning', '', '种子轮', '1', NOW(), '1', NOW(), b'0'),
(3, 'A轮', '2', 'crm_funding_status', 0, 'primary', '', 'A轮', '1', NOW(), '1', NOW(), b'0'),
(4, 'B轮', '3', 'crm_funding_status', 0, 'primary', '', 'B轮', '1', NOW(), '1', NOW(), b'0'),
(5, 'C轮', '4', 'crm_funding_status', 0, 'success', '', 'C轮', '1', NOW(), '1', NOW(), b'0'),
(6, 'Pre-IPO', '5', 'crm_funding_status', 0, 'success', '', 'Pre-IPO', '1', NOW(), '1', NOW(), b'0'),
(7, '已上市', '6', 'crm_funding_status', 0, 'danger', '', '已上市', '1', NOW(), '1', NOW(), b'0');