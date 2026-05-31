-- 求职者类型字典
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted)
VALUES ('求职者类型', 'recruit_jobseeker_type', 0, '匹配策略模板分类标签', 'system', NOW(), 'system', NOW(), 0);

INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted)
VALUES
(1, '应届生', '1', 'recruit_jobseeker_type', 0, 'primary', '', '应届毕业生', 'system', NOW(), 'system', NOW(), 0),
(2, '有经验', '2', 'recruit_jobseeker_type', 0, 'success', '', '有工作经验的求职者', 'system', NOW(), 'system', NOW(), 0),
(3, '资深专家', '3', 'recruit_jobseeker_type', 0, 'warning', '', '资深技术专家', 'system', NOW(), 'system', NOW(), 0),
(4, '管理岗', '4', 'recruit_jobseeker_type', 0, 'danger', '', '管理岗位求职者', 'system', NOW(), 'system', NOW(), 0),
(5, '通用', '5', 'recruit_jobseeker_type', 0, 'info', '', '通用匹配策略', 'system', NOW(), 'system', NOW(), 0);