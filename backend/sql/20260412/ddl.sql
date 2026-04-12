create table if not exists recruit_job_tag
(
    id bigint auto_increment
 primary key,
    name varchar(30) not null,
    color varchar(20) default '#409EFF' null,
    creator varchar(64) default '' null,
    create_time datetime default CURRENT_TIMESTAMP not null,
    updater varchar(64) default '' null,
    update_time datetime default CURRENT_TIMESTAMP not null,
    deleted bit default 0 not null,
    tenant_id bigint default 0 not null
);

create index idx_tenant_id on recruit_job_tag (tenant_id);

create table if not exists recruit_job_tag_relation
(
    id bigint auto_increment
 primary key,
    job_id int not null,
    tag_id bigint not null,
    creator varchar(64) default '' null,
    create_time datetime default CURRENT_TIMESTAMP not null,
    deleted bit default 0 not null,
    tenant_id bigint default 0 not null,
    constraint uk_job_tag
        unique (job_id, tag_id)
);

create index idx_job_id on recruit_job_tag_relation (job_id);

create index idx_tag_id on recruit_job_tag_relation (tag_id);

alter table recruit_company_info add column area_id int null comment '地区ID（关联 area.csv）';
alter table recruit_company_info add column detail_address varchar(255) null comment '详细地址';

alter table recruit_company_info add column industry_id int null;
alter table recruit_company_info add column company_size_id int null;

INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('公司所属行业', 'recruit_company_industry', 0, '', '1', '2026-04-06 18:00:00', '1', '2026-04-06 18:00:00', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('公司规模', 'recruit_company_size', 0, '', '1', '2026-04-06 18:00:00', '1', '2026-04-06 18:00:00', false, '1970-01-01 00:00:00');

-- 公司所属行业字典
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '互联网/IT', '1', 'recruit_company_industry', 0, '', '', '', '1', '2026-04-06 18:00:00', '1', '2026-04-06 18:00:00', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '电子商务', '2', 'recruit_company_industry', 0, '', '', '', '1', '2026-04-06 18:00:00', '1', '2026-04-06 18:00:00', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '金融/银行', '3', 'recruit_company_industry', 0, '', '', '', '1', '2026-04-06 18:00:00', '1', '2026-04-06 18:00:00', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (4, '教育/培训', '4', 'recruit_company_industry', 0, '', '', '', '1', '2026-04-06 18:00:00', '1', '2026-04-06 18:00:00', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (5, '医疗/健康', '5', 'recruit_company_industry', 0, '', '', '', '1', '2026-04-06 18:00:00', '1', '2026-04-06 18:00:00', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (6, '制造业', '6', 'recruit_company_industry', 0, '', '', '', '1', '2026-04-06 18:00:00', '1', '2026-04-06 18:00:00', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (7, '房地产/建筑', '7', 'recruit_company_industry', 0, '', '', '', '1', '2026-04-06 18:00:00', '1', '2026-04-06 18:00:00', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (8, '咨询服务', '8', 'recruit_company_industry', 0, '', '', '', '1', '2026-04-06 18:00:00', '1', '2026-04-06 18:00:00', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (9, '文化传媒', '9', 'recruit_company_industry', 0, '', '', '', '1', '2026-04-06 18:00:00', '1', '2026-04-06 18:00:00', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '其他', '10', 'recruit_company_industry', 0, '', '', '', '1', '2026-04-06 18:00:00', '1', '2026-04-06 18:00:00', false);

-- 公司规模字典
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '1-50人', '1', 'recruit_company_size', 0, '', '', '', '1', '2026-04-06 18:00:00', '1', '2026-04-06 18:00:00', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '50-100人', '2', 'recruit_company_size', 0, '', '', '', '1', '2026-04-06 18:00:00', '1', '2026-04-06 18:00:00', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '100-500人', '3', 'recruit_company_size', 0, '', '', '', '1', '2026-04-06 18:00:00', '1', '2026-04-06 18:00:00', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (4, '500-1000人', '4', 'recruit_company_size', 0, '', '', '', '1', '2026-04-06 18:00:00', '1', '2026-04-06 18:00:00', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (5, '1000人以上', '5', 'recruit_company_size', 0, '', '', '', '1', '2026-04-06 18:00:00', '1', '2026-04-06 18:00:00', false);

INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2813, '职位标签', 'recruit:job-tag:query', 2, 6, 2781, 'job-tag', 'ep:price-tag', 'recruit/job-tag/index', 'RecruitJobTag', 0, true, true, true, '1', '2026-04-08 00:00:00', '1', '2026-04-08 00:00:00', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2814, '新增标签', 'recruit:job-tag:create', 3, 1, 2805, '', '', '', '', 0, true, true, true, '1', '2026-04-08 00:00:00', '1', '2026-04-08 00:00:00', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2815, '修改标签', 'recruit:job-tag:update', 3, 2, 2805, '', '', '', '', 0, true, true, true, '1', '2026-04-08 00:00:00', '1', '2026-04-08 00:00:00', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2816, '删除标签', 'recruit:job-tag:delete', 3, 3, 2805, '', '', '', '', 0, true, true, true, '1', '2026-04-08 00:00:00', '1', '2026-04-08 00:00:00', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2809, '更新职位', 'recruit:job-requirement:update', 3, 5, 2782, '', '', '', '', 0, true, true, true, '1', '2026-03-15 11:58:30', '1', '2026-03-15 11:58:30', false);



INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2803, '新增简历', 'recruit:resume:create', 3, 2, 2785, '', '', '', '', 0, true, true, true, '1', '2026-03-16 23:30:58', '1', '2026-03-16 23:30:58', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2804, '导入简历', 'recruit:resume:import', 3, 3, 2785, '', '', '', '', 0, true, true, true, '1', '2026-03-16 23:30:58', '1', '2026-03-16 23:30:58', false);
