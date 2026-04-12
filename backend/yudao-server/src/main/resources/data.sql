INSERT INTO infra_config (category, type, name, config_key, value, visible, remark, creator, create_time, updater, update_time, deleted) VALUES ('biz', 1, '用户管理-账号初始密码', 'sys.user.init-password', '123456', false, '初始化密码 123456', 'admin', '2021-01-05 17:03:48', '1', '2024-04-03 17:22:28', false);
INSERT INTO infra_config (category, type, name, config_key, value, visible, remark, creator, create_time, updater, update_time, deleted) VALUES ('url', 2, 'MySQL 监控的地址', 'url.druid', '', true, '', '1', '2023-04-07 13:41:16', '1', '2023-04-07 14:33:38', false);
INSERT INTO infra_config (category, type, name, config_key, value, visible, remark, creator, create_time, updater, update_time, deleted) VALUES ('url', 2, 'SkyWalking 监控的地址', 'url.skywalking', '', true, '', '1', '2023-04-07 13:41:16', '1', '2023-04-07 14:57:03', false);
INSERT INTO infra_config (category, type, name, config_key, value, visible, remark, creator, create_time, updater, update_time, deleted) VALUES ('url', 2, 'Spring Boot Admin 监控的地址', 'url.spring-boot-admin', '', true, '', '1', '2023-04-07 13:41:16', '1', '2023-04-07 14:52:07', false);
INSERT INTO infra_config (category, type, name, config_key, value, visible, remark, creator, create_time, updater, update_time, deleted) VALUES ('url', 2, 'Swagger 接口文档的地址', 'url.swagger', '', true, '', '1', '2023-04-07 13:41:16', '1', '2023-04-07 14:59:00', false);
INSERT INTO infra_config (category, type, name, config_key, value, visible, remark, creator, create_time, updater, update_time, deleted) VALUES ('ui', 2, '腾讯地图 key', 'tencent.lbs.key', 'TVDBZ-TDILD-4ON4B-PFDZA-RNLKH-VVF6E', true, '腾讯地图 key', '1', '2023-06-03 19:16:27', '1', '2023-06-03 19:16:27', false);
INSERT INTO infra_config (category, type, name, config_key, value, visible, remark, creator, create_time, updater, update_time, deleted) VALUES ('test2', 2, 'test3', 'test4', 'test5', true, 'test6', '1', '2023-12-03 09:55:16', '1', '2023-12-03 09:55:27', false);
INSERT INTO infra_file_config (name, storage, remark, master, config, creator, create_time, updater, update_time, deleted) VALUES ('数据库', 1, '我是数据库', false, '{"@class":"cn.iocoder.yudao.module.infra.framework.file.core.client.db.DBFileClientConfig","domain":"http://127.0.0.1:48080"}', '1', '2022-03-15 23:56:24', '1', '2024-02-28 22:54:07', false);
INSERT INTO infra_file_config (name, storage, remark, master, config, creator, create_time, updater, update_time, deleted) VALUES ('七牛存储器', 20, '', true, '{"@class":"cn.iocoder.yudao.module.infra.framework.file.core.client.s3.S3FileClientConfig","endpoint":"s3.cn-south-1.qiniucs.com","domain":"http://test.yudao.iocoder.cn","bucket":"ruoyi-vue-pro","accessKey":"3TvrJ70gl2Gt6IBe7_IZT1F6i_k0iMuRtyEv4EyS","accessSecret":"wd0tbVBYlp0S-ihA8Qg2hPLncoP83wyrIq24OZuY"}', '1', '2024-01-13 22:11:12', '1', '2024-04-03 19:38:34', false);
INSERT INTO infra_file (config_id, name, path, url, type, size, creator, create_time, updater, update_time, deleted) VALUES (22, 'wJF5fvINgnPbnQoMFcOaZlfLyzG7nrGc13bG2MyQ0sD6IWig8WgIt9Ir5uzSD-T2.jpg', 'wJF5fvINgnPbnQoMFcOaZlfLyzG7nrGc13bG2MyQ0sD6IWig8WgIt9Ir5uzSD-T2.jpg', 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZlfLyzG7nrGc13bG2MyQ0sD6IWig8WgIt9Ir5uzSD-T2.jpg', 'image/jpeg', 159952, '1', '2025-11-11 21:50:47', '1', '2025-11-11 21:50:47', false);
INSERT INTO infra_file (config_id, name, path, url, type, size, creator, create_time, updater, update_time, deleted) VALUES (22, 'wJF5fvINgnPbnQoMFcOaZlw_4BrJ7qgvu1_GRkv6nmYjOzHndZLfoodBULlPvCEl.jpg', 'wJF5fvINgnPbnQoMFcOaZlw_4BrJ7qgvu1_GRkv6nmYjOzHndZLfoodBULlPvCEl.jpg', 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZlw_4BrJ7qgvu1_GRkv6nmYjOzHndZLfoodBULlPvCEl.jpg', 'image/jpeg', 34769, '1', '2025-11-11 21:51:00', '1', '2025-11-11 21:51:00', false);
INSERT INTO infra_file (config_id, name, path, url, type, size, creator, create_time, updater, update_time, deleted) VALUES (22, 'wJF5fvINgnPbnQoMFcOaZoHQ3Tta0vwiuz_JbIVdDb8j_WcFYla6RXAWc3wnVE32.jpg', 'wJF5fvINgnPbnQoMFcOaZoHQ3Tta0vwiuz_JbIVdDb8j_WcFYla6RXAWc3wnVE32.jpg', 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZoHQ3Tta0vwiuz_JbIVdDb8j_WcFYla6RXAWc3wnVE32.jpg', 'image/jpeg', 26573, '1', '2025-12-20 11:15:06', '1', '2025-12-20 11:15:06', false);
INSERT INTO infra_file (config_id, name, path, url, type, size, creator, create_time, updater, update_time, deleted) VALUES (22, 'wJF5fvINgnPbnQoMFcOaZilaKxjPnRIRVM2Zqo3qHZFdpVp5_gmmKmwTyBseobbO.jpg', 'wJF5fvINgnPbnQoMFcOaZilaKxjPnRIRVM2Zqo3qHZFdpVp5_gmmKmwTyBseobbO.jpg', 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZilaKxjPnRIRVM2Zqo3qHZFdpVp5_gmmKmwTyBseobbO.jpg', 'image/jpeg', 26573, '1', '2025-12-20 11:37:11', '1', '2025-12-20 11:37:11', false);
INSERT INTO infra_file (config_id, name, path, url, type, size, creator, create_time, updater, update_time, deleted) VALUES (22, 'wJF5fvINgnPbnQoMFcOaZm1GSUX4Z33j-gD63kOeS12WvJwQvanBBx5ugxVttQt-.jpg', 'wJF5fvINgnPbnQoMFcOaZm1GSUX4Z33j-gD63kOeS12WvJwQvanBBx5ugxVttQt-.jpg', 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZm1GSUX4Z33j-gD63kOeS12WvJwQvanBBx5ugxVttQt-.jpg', 'image/jpeg', 55768, '1', '2025-12-20 12:31:20', '1', '2025-12-20 12:31:20', false);
INSERT INTO infra_file (config_id, name, path, url, type, size, creator, create_time, updater, update_time, deleted) VALUES (22, 'wJF5fvINgnPbnQoMFcOaZiDnPnjgstweBWDzA9eN4RMOchMKg3XTIhG1sJR7xJGg.jpg', 'wJF5fvINgnPbnQoMFcOaZiDnPnjgstweBWDzA9eN4RMOchMKg3XTIhG1sJR7xJGg.jpg', 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZiDnPnjgstweBWDzA9eN4RMOchMKg3XTIhG1sJR7xJGg.jpg', 'image/jpeg', 55768, '1', '2025-12-20 16:39:07', '1', '2025-12-20 16:39:07', false);
INSERT INTO infra_file (config_id, name, path, url, type, size, creator, create_time, updater, update_time, deleted) VALUES (22, 'wJF5fvINgnPbnQoMFcOaZiHQZP85lereAXcPG5B-jTsh8KDjZqRjsIztRPBavYu8.jpg', 'wJF5fvINgnPbnQoMFcOaZiHQZP85lereAXcPG5B-jTsh8KDjZqRjsIztRPBavYu8.jpg', 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZiHQZP85lereAXcPG5B-jTsh8KDjZqRjsIztRPBavYu8.jpg', 'image/jpeg', 66597, '1', '2025-12-20 16:39:48', '1', '2025-12-20 16:39:48', false);
INSERT INTO infra_file (config_id, name, path, url, type, size, creator, create_time, updater, update_time, deleted) VALUES (22, 'wJF5fvINgnPbnQoMFcOaZtNQgc04FwPj5A5K_tEXB36WMIJNppv1ygOlR_77hV3z.jpg', 'wJF5fvINgnPbnQoMFcOaZtNQgc04FwPj5A5K_tEXB36WMIJNppv1ygOlR_77hV3z.jpg', 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZtNQgc04FwPj5A5K_tEXB36WMIJNppv1ygOlR_77hV3z.jpg', 'image/jpeg', 26573, '1', '2025-12-20 16:50:42', '1', '2025-12-20 16:50:42', false);
INSERT INTO infra_file (config_id, name, path, url, type, size, creator, create_time, updater, update_time, deleted) VALUES (22, 'wJF5fvINgnPbnQoMFcOaZttOBhteL0spS1__obY006Wu96jDmg78Zni0bb5-6H-7.jpg', 'wJF5fvINgnPbnQoMFcOaZttOBhteL0spS1__obY006Wu96jDmg78Zni0bb5-6H-7.jpg', 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZttOBhteL0spS1__obY006Wu96jDmg78Zni0bb5-6H-7.jpg', 'image/jpeg', 66597, '1', '2025-12-20 16:52:52', '1', '2025-12-20 16:52:52', false);
INSERT INTO infra_file (config_id, name, path, url, type, size, creator, create_time, updater, update_time, deleted) VALUES (22, 'wJF5fvINgnPbnQoMFcOaZqEJYkLn4kJb47GRIy8Hxe1ujEH-rJL0zx4ToBIBQlcJ.jpg', 'wJF5fvINgnPbnQoMFcOaZqEJYkLn4kJb47GRIy8Hxe1ujEH-rJL0zx4ToBIBQlcJ.jpg', 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZqEJYkLn4kJb47GRIy8Hxe1ujEH-rJL0zx4ToBIBQlcJ.jpg', 'image/jpeg', 55768, '1', '2025-12-20 16:54:04', '1', '2025-12-20 16:54:04', false);
INSERT INTO infra_file (config_id, name, path, url, type, size, creator, create_time, updater, update_time, deleted) VALUES (22, 'wJF5fvINgnPbnQoMFcOaZmyDPiHB01i-4HFXCqOqhXxZPQvZ-B17qQ2mxudppiiy.jpg', 'wJF5fvINgnPbnQoMFcOaZmyDPiHB01i-4HFXCqOqhXxZPQvZ-B17qQ2mxudppiiy.jpg', 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZmyDPiHB01i-4HFXCqOqhXxZPQvZ-B17qQ2mxudppiiy.jpg', 'image/jpeg', 63871, '1', '2025-12-20 16:59:18', '1', '2025-12-20 16:59:18', false);
INSERT INTO infra_file (config_id, name, path, url, type, size, creator, create_time, updater, update_time, deleted) VALUES (22, 'wJF5fvINgnPbnQoMFcOaZmeV7Xu3t8h294Jx8OEubAB9126ZjA5bsbhZresM3sT1.jpg', 'wJF5fvINgnPbnQoMFcOaZmeV7Xu3t8h294Jx8OEubAB9126ZjA5bsbhZresM3sT1.jpg', 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZmeV7Xu3t8h294Jx8OEubAB9126ZjA5bsbhZresM3sT1.jpg', 'image/jpeg', 40712, '1', '2025-12-20 17:00:38', '1', '2025-12-20 17:00:38', false);
INSERT INTO infra_file (config_id, name, path, url, type, size, creator, create_time, updater, update_time, deleted) VALUES (22, 'wJF5fvINgnPbnQoMFcOaZmJR2z1BxQktYipUEoZ8CxlgjQ2wwLu6BZMZ0I4pNmBA.jpg', 'wJF5fvINgnPbnQoMFcOaZmJR2z1BxQktYipUEoZ8CxlgjQ2wwLu6BZMZ0I4pNmBA.jpg', 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZmJR2z1BxQktYipUEoZ8CxlgjQ2wwLu6BZMZ0I4pNmBA.jpg', 'image/jpeg', 35346, '1', '2025-12-20 17:01:56', '1', '2025-12-20 17:01:56', false);
INSERT INTO infra_job (name, status, handler_name, handler_param, cron_expression, retry_count, retry_interval, monitor_timeout, creator, create_time, updater, update_time, deleted) VALUES ('支付通知 Job', 2, 'payNotifyJob', null, '* * * * * ?', 0, 0, 0, '1', '2021-10-27 08:34:42', '1', '2023-07-09 20:51:41', false);
INSERT INTO infra_job (name, status, handler_name, handler_param, cron_expression, retry_count, retry_interval, monitor_timeout, creator, create_time, updater, update_time, deleted) VALUES ('支付订单同步 Job', 2, 'payOrderSyncJob', null, '0 0/1 * * * ?', 0, 0, 0, '1', '2023-07-22 14:36:26', '1', '2023-07-22 15:39:08', false);
INSERT INTO infra_job (name, status, handler_name, handler_param, cron_expression, retry_count, retry_interval, monitor_timeout, creator, create_time, updater, update_time, deleted) VALUES ('支付订单过期 Job', 2, 'payOrderExpireJob', null, '0 0/1 * * * ?', 0, 0, 0, '1', '2023-07-22 15:36:23', '1', '2023-07-22 15:39:54', false);
INSERT INTO infra_job (name, status, handler_name, handler_param, cron_expression, retry_count, retry_interval, monitor_timeout, creator, create_time, updater, update_time, deleted) VALUES ('退款订单的同步 Job', 2, 'payRefundSyncJob', null, '0 0/1 * * * ?', 0, 0, 0, '1', '2023-07-23 21:03:44', '1', '2023-07-23 21:09:00', false);
INSERT INTO infra_job (name, status, handler_name, handler_param, cron_expression, retry_count, retry_interval, monitor_timeout, creator, create_time, updater, update_time, deleted) VALUES ('交易订单的自动过期 Job', 2, 'tradeOrderAutoCancelJob', '', '0 * * * * ?', 3, 0, 0, '1', '2023-09-25 23:43:26', '1', '2023-09-26 19:23:30', false);
INSERT INTO infra_job (name, status, handler_name, handler_param, cron_expression, retry_count, retry_interval, monitor_timeout, creator, create_time, updater, update_time, deleted) VALUES ('交易订单的自动收货 Job', 2, 'tradeOrderAutoReceiveJob', '', '0 * * * * ?', 3, 0, 0, '1', '2023-09-26 19:23:53', '1', '2023-09-26 23:38:08', false);
INSERT INTO infra_job (name, status, handler_name, handler_param, cron_expression, retry_count, retry_interval, monitor_timeout, creator, create_time, updater, update_time, deleted) VALUES ('交易订单的自动评论 Job', 2, 'tradeOrderAutoCommentJob', '', '0 * * * * ?', 3, 0, 0, '1', '2023-09-26 23:38:29', '1', '2023-09-27 11:03:10', false);
INSERT INTO infra_job (name, status, handler_name, handler_param, cron_expression, retry_count, retry_interval, monitor_timeout, creator, create_time, updater, update_time, deleted) VALUES ('佣金解冻 Job', 2, 'brokerageRecordUnfreezeJob', '', '0 * * * * ?', 3, 0, 0, '1', '2023-09-28 22:01:46', '1', '2023-09-28 22:01:56', false);
INSERT INTO infra_job (name, status, handler_name, handler_param, cron_expression, retry_count, retry_interval, monitor_timeout, creator, create_time, updater, update_time, deleted) VALUES ('访问日志清理 Job', 2, 'accessLogCleanJob', '', '0 0 0 * * ?', 3, 0, 0, '1', '2023-10-03 10:59:41', '1', '2023-10-03 11:01:10', false);
INSERT INTO infra_job (name, status, handler_name, handler_param, cron_expression, retry_count, retry_interval, monitor_timeout, creator, create_time, updater, update_time, deleted) VALUES ('错误日志清理 Job', 2, 'errorLogCleanJob', '', '0 0 0 * * ?', 3, 0, 0, '1', '2023-10-03 11:00:43', '1', '2023-10-03 11:01:12', false);
INSERT INTO infra_job (name, status, handler_name, handler_param, cron_expression, retry_count, retry_interval, monitor_timeout, creator, create_time, updater, update_time, deleted) VALUES ('任务日志清理 Job', 2, 'jobLogCleanJob', '', '0 0 0 * * ?', 3, 0, 0, '1', '2023-10-03 11:01:33', '1', '2023-10-03 11:01:42', false);
INSERT INTO knowledge_base (question, answer, category, last_sync_at, sync_status, created_at, updated_at) VALUES ('杨德翌是谁', '杨德翌是刘德杨的弟弟', '', '2025-08-06 14:25:46', 'synced', '2025-08-06 14:25:45', '2025-08-06 14:25:47');
INSERT INTO knowledge_base (question, answer, category, last_sync_at, sync_status, created_at, updated_at) VALUES ('刘德杨时什么时候去万绿湖的', '2025年8月7日，刘德杨计划和爸爸、哥哥、弟弟去万绿湖玩。他们准备玩浆板、钓鱼、烧烤。', '', '2025-08-06 15:22:50', 'synced', '2025-08-06 15:22:48', '2025-08-06 15:22:50');
INSERT INTO knowledge_base (question, answer, category, last_sync_at, sync_status, created_at, updated_at) VALUES ('乔杨', '乔杨指乔杨咨询顾问有限公司', '', '2025-08-08 14:21:21', 'synced', '2025-08-08 14:21:19', '2025-08-08 14:21:21');
INSERT INTO knowledge_base (question, answer, category, last_sync_at, sync_status, created_at, updated_at) VALUES ('天天', 'ttt', '', '2025-09-14 14:56:00', 'synced', '2025-09-14 14:55:58', '2025-09-14 14:56:00');
INSERT INTO labor_client_company (name, leader, phone, email, address, remark, creator, create_time, updater, update_time, deleted, tenant_id, employee_count) VALUES ('Apple China', 'Jobs Steve', '18665888888', 'jobs.steve@apple.com.cn', '北京市中关村101号10层11', '苹果中国技术有限公司', '1', '2025-07-30 20:38:55', '1', '2025-08-03 20:09:30', false, 1, 3);
INSERT INTO labor_client_company (name, leader, phone, email, address, remark, creator, create_time, updater, update_time, deleted, tenant_id, employee_count) VALUES ('腾讯控股', '马化腾', '13310333333', '10001@qq.com', '深南大道1001号腾讯大厦顶楼', '腾讯公司1111', '1', '2025-08-02 16:28:00', '1', '2025-08-11 02:52:45', false, 1, 7);
INSERT INTO labor_client_company (name, leader, phone, email, address, remark, creator, create_time, updater, update_time, deleted, tenant_id, employee_count) VALUES ('xxxx', '刘备', '13800000000', '', '', '', '1', '2026-01-31 10:30:06', '1', '2026-01-31 10:30:06', false, 1, 0);
INSERT INTO labor_employee (employee_id, username, dispatch_company, client_company_id, dispatch_position, id_number, hire_date, dispatch_months, probation_months, education_background, major, year_of_graduation, previous_employer, mobile, emergency_contact, bank_card_number, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('JYC00000001', '张三', 'JoyangConsulting', 2, 'Chief Executive Officer', '445122197903050677', '2025-08-11', 12, 6, 'FT,BA', '计算机科学与技术', '2020', 'YY科技有限公司', '13800138000', '李四', '6222021234567890123', '1', '2025-08-03 17:50:14', '1', '2025-08-11 04:23:57', true, 1);
INSERT INTO labor_employee (employee_id, username, dispatch_company, client_company_id, dispatch_position, id_number, hire_date, dispatch_months, probation_months, education_background, major, year_of_graduation, previous_employer, mobile, emergency_contact, bank_card_number, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('JYC00000001', '张三', 'JoyangConsulting', 2, 'Chief Executive Officer', '445122197903050677', '2025-08-11', 12, 3, 'FT,AD', '计算机科学与技术', '2020', 'YY科技有限公司', '13800138000', '李四', '6222021234567890123', '1', '2025-08-03 17:56:06', '1', '2025-08-11 04:29:45', true, 1);
INSERT INTO labor_employee (employee_id, username, dispatch_company, client_company_id, dispatch_position, id_number, hire_date, dispatch_months, probation_months, education_background, major, year_of_graduation, previous_employer, mobile, emergency_contact, bank_card_number, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('JYC00000001', '张三', 'JoyangConsulting', 1, 'Chief Executive Officer', '11010119901011234', null, null, 6, '本科', '计算机科学与技术', '2020', 'YY科技有限公司', '13800138000', '李四', '6222021234567890123', '1', '2025-08-03 17:58:33', '1', '2025-08-11 04:29:54', true, 1);
INSERT INTO labor_employee (employee_id, username, dispatch_company, client_company_id, dispatch_position, id_number, hire_date, dispatch_months, probation_months, education_background, major, year_of_graduation, previous_employer, mobile, emergency_contact, bank_card_number, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('JYC00000001', '张飞', 'JoyangConsulting', 2, 'Chief Executive Officer', '440305201101220012', '2025-08-03', 12, 6, '本科', '计算机科学与技术', '2020', 'YY科技有限公司', '13800138000', '李四', '6222021234567890123', '1', '2025-08-03 18:10:22', '1', '2025-08-11 04:29:59', true, 1);
INSERT INTO labor_employee (employee_id, username, dispatch_company, client_company_id, dispatch_position, id_number, hire_date, dispatch_months, probation_months, education_background, major, year_of_graduation, previous_employer, mobile, emergency_contact, bank_card_number, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('JYC00001', '马卫华', '招商银行', 2, '招商银行', '440305195001010000', '2025-08-03', 36, 3, '博士', 'CFO', '1980', '招商银行', '13311111111', '马云', '4392260001544939', '1', '2025-08-03 18:48:58', '1', '2025-08-11 04:30:22', true, 1);
INSERT INTO labor_employee (employee_id, username, dispatch_company, client_company_id, dispatch_position, id_number, hire_date, dispatch_months, probation_months, education_background, major, year_of_graduation, previous_employer, mobile, emergency_contact, bank_card_number, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('JYC00000002', '诸葛亮', '中国移动', 1, '', '440305201101220012', '2025-08-03', 5, 3, '', '', '', '', '18918918921', '', '6226123412341234', '1', '2025-08-03 20:07:47', '1', '2025-08-11 04:30:19', true, 1);
INSERT INTO labor_employee (employee_id, username, dispatch_company, client_company_id, dispatch_position, id_number, hire_date, dispatch_months, probation_months, education_background, major, year_of_graduation, previous_employer, mobile, emergency_contact, bank_card_number, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('JYC00000003', '林黛玉', '乔杨咨询', 2, '', '440305200010101111', '2025-08-03', 12, 3, '', '', '', '', '13813811111', '', '62222222222222222', '1', '2025-08-03 20:09:03', '1', '2025-08-11 04:30:14', true, 1);
INSERT INTO labor_employee (employee_id, username, dispatch_company, client_company_id, dispatch_position, id_number, hire_date, dispatch_months, probation_months, education_background, major, year_of_graduation, previous_employer, mobile, emergency_contact, bank_card_number, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('', '林黛玉', '', 2, '', '445122197903050677', '2025-08-10', 12, 3, '', '', '', '', '18912345678', '', '6226123456781234', '1', '2025-08-10 22:42:39', '1', '2025-08-11 04:30:10', true, 1);
INSERT INTO labor_employee (employee_id, username, dispatch_company, client_company_id, dispatch_position, id_number, hire_date, dispatch_months, probation_months, education_background, major, year_of_graduation, previous_employer, mobile, emergency_contact, bank_card_number, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('', '刘钦根', '', 2, '', '445122197903050677', null, 12, 3, null, '计算机', '', '', '18938961878', '杨琼娜', '4392260001544939', '1', '2025-08-11 10:52:45', '1', '2025-08-11 04:30:07', true, 1);
INSERT INTO labor_employee (employee_id, username, dispatch_company, client_company_id, dispatch_position, id_number, hire_date, dispatch_months, probation_months, education_background, major, year_of_graduation, previous_employer, mobile, emergency_contact, bank_card_number, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('', '刘钦根', '', 1, '', '445122197903050677', '2025-08-11', 12, 3, 'FT,BA', '', '', '', '18938961878', '杨琼娜', '6226123456781234', '1', '2025-08-11 11:10:11', '1', '2025-08-11 04:30:03', true, 1);
INSERT INTO labor_mail_config (server, port, username, password, from_address, ssl_enabled, is_default, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('smtp.exmail.qq.com', 465, 'contact@joyangconsulting.com', 'zRJvp8VqX9awCuYe', 'contact@joyangconsulting.com', 0, 1, 'system', '2025-09-14 14:12:06', '1', '2026-03-22 21:44:10', 0, 1);
INSERT INTO labor_mail_config (server, port, username, password, from_address, ssl_enabled, is_default, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('smtp.exmail.qq.com', 465, 'xxx@example.com', 'your_password', 'your_email@example.com', 0, 1, null, '2026-03-21 15:02:17', null, '2026-03-21 19:18:17', 0, 0);
INSERT INTO mp_account (name, account, app_id, app_secret, url, token, aes_key, qr_code_url, remark, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('1', '2', '3', '4', null, '5', null, null, null, '1', '2023-01-07 17:30:30', '1', '2023-01-07 10:05:49', true, 1);
INSERT INTO mp_account (name, account, app_id, app_secret, url, token, aes_key, qr_code_url, remark, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('1', '2', '3', '4', null, '5', null, null, null, '1', '2023-01-08 00:34:35', '1', '2023-01-14 01:15:56', true, 1);
INSERT INTO mp_account (name, account, app_id, app_secret, url, token, aes_key, qr_code_url, remark, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('gh_337c7f9f7d81', 'gh_337c7f9f7d81', 'wxf76c04807a79cd10', 'bf25e77a869ecf1317fdf55736de9562', null, 'mytoken', '', 'https://mp.weixin.qq.com/cgi-bin/showqrcode?ticket=gQEA8TwAAAAAAAAAAS5odHRwOi8vd2VpeGluLnFxLmNvbS9xLzAyWHd4Mk5MTjhlSW8xMDAwMDAwNzcAAgRDbJxpAwQAAAAA', '', '1', '2025-11-11 21:28:19', '1', '2026-02-23 23:03:32', false, 1);
INSERT INTO mp_auto_reply (account_id, app_id, type, request_keyword, request_match, request_message_type, response_message_type, response_content, response_media_id, response_media_url, response_title, response_description, response_thumb_media_id, response_thumb_media_url, response_articles, response_music_url, response_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', 3, '你猜', 1, 'text', 'voice', '', 't1E3ss-niBf29tpzShjljxwaiBoXV_61ln2hzZGDlvAcT3hqLbC9dvl39YwiBWg9', null, null, null, null, null, null, null, null, '', '2023-01-04 04:40:55', '', '2023-01-16 16:55:48', true, 1);
INSERT INTO mp_material (account_id, app_id, media_id, type, permanent, url, name, mp_url, title, introduction, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', 'r6ryvl6LrxBU0miaST4Y-tlQmcl3RdC-Jcgns6IQtf7zenGy3b86WLT7GzUcrb1T', 'image', true, 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-tlQmcl3RdC-Jcgns6IQtf7zenGy3b86WLT7GzUcrb1T.png', 'file', 'http://mmbiz.qpic.cn/mmbiz_png/btUmCVHwbJUoicwBiacjVeQbu6QxgBVrukfSJXz509boa21SpH8OVHAqXCJiaiaAaHQJNxwwsa0gHRXVr0G5EZYamw/0?wx_fmt=png', '', '', '1', '2023-01-14 00:56:06', '1', '2023-01-14 07:45:41', true, 1);
INSERT INTO mp_material (account_id, app_id, media_id, type, permanent, url, name, mp_url, title, introduction, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', 'r6ryvl6LrxBU0miaST4Y-pWqXoCgpdNp1fvSv7c6zoTnCsW6BGAVFNJ-E9hkAIXO', 'image', true, 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pWqXoCgpdNp1fvSv7c6zoTnCsW6BGAVFNJ-E9hkAIXO.jpg', 'file', 'http://mmbiz.qpic.cn/mmbiz_jpg/btUmCVHwbJUoicwBiacjVeQbu6QxgBVrukzCJPJRkia5cQviaDTbLMc614uobiblN4Au4UApLYOShXNDNjdndjPVswg/0?wx_fmt=jpeg', '', '', '1', '2023-01-14 01:30:49', '1', '2023-01-14 07:31:02', true, 1);
INSERT INTO mp_material (account_id, app_id, media_id, type, permanent, url, name, mp_url, title, introduction, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', 'r6ryvl6LrxBU0miaST4Y-vNzhGc_1b37nxAvj0Zt8iuGACe-mC9_a5OhVFIzt0DX', 'image', true, 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-vNzhGc_1b37nxAvj0Zt8iuGACe-mC9_a5OhVFIzt0DX.png', 'file', 'http://mmbiz.qpic.cn/mmbiz_png/btUmCVHwbJVkZaoiatUmOpaGalzHIVxhUNOGPaZfZUSfKzpS8bPShaicSyErHn2mEzthXochM7GE3tIDAt5FNrUg/0?wx_fmt=png', null, null, '1', '2023-01-14 08:20:53', '1', '2023-01-14 07:30:59', true, 1);
INSERT INTO mp_material (account_id, app_id, media_id, type, permanent, url, name, mp_url, title, introduction, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (4, 'wx01b971b269525c69', 'rdp2FpJLZJb_Z771EZCE0sdggkEkJ9BXy1wIiory8puv2L0sRYeBBVztrxmjjT_P', 'voice', true, 'http://test.yudao.iocoder.cn/rdp2FpJLZJb_Z771EZCE0sdggkEkJ9BXy1wIiory8puv2L0sRYeBBVztrxmjjT_P.amr', 'file', null, '', '', '1', '2023-01-14 16:28:53', '1', '2023-01-14 08:29:36', true, 1);
INSERT INTO mp_material (account_id, app_id, media_id, type, permanent, url, name, mp_url, title, introduction, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (4, 'wx01b971b269525c69', 'rdp2FpJLZJb_Z771EZCE0jlwnElym7bDUZUQI6t36O9xlh-wQWZpdDEVNHj_-Zo3', 'video', true, 'http://test.yudao.iocoder.cn/rdp2FpJLZJb_Z771EZCE0jlwnElym7bDUZUQI6t36O9xlh-wQWZpdDEVNHj_-Zo3.mp4', 'file', null, '1', '2', '1', '2023-01-14 16:53:53', '1', '2023-01-14 08:54:45', true, 1);
INSERT INTO mp_material (account_id, app_id, media_id, type, permanent, url, name, mp_url, title, introduction, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (4, 'wx01b971b269525c69', 'rdp2FpJLZJb_Z771EZCE0nKJFlsOPjLkDApXEgRjaGydiFVTsC0zMq8-x5V6-rG4', 'video', true, 'http://test.yudao.iocoder.cn/rdp2FpJLZJb_Z771EZCE0nKJFlsOPjLkDApXEgRjaGydiFVTsC0zMq8-x5V6-rG4.mp4', 'file', null, '12', '34', '1', '2023-01-14 16:55:02', '1', '2023-01-14 08:55:06', true, 1);
INSERT INTO mp_material (account_id, app_id, media_id, type, permanent, url, name, mp_url, title, introduction, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (4, 'wxf76c04807a79cd10', 'wJF5fvINgnPbnQoMFcOaZlfLyzG7nrGc13bG2MyQ0sD6IWig8WgIt9Ir5uzSD-T2', 'image', true, 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZlfLyzG7nrGc13bG2MyQ0sD6IWig8WgIt9Ir5uzSD-T2.jpg', 'file', 'http://mmbiz.qpic.cn/sz_mmbiz_jpg/eViaNZuR70bKEw13vzLe6t4v5a4hy4w18qib4GWvhgv4u1jAvtwIuEU2ARR7wOGNmMricqIc26Cwo0cUM5w7zr9lA/0?wx_fmt=jpeg', null, null, '1', '2025-11-11 21:50:47', '1', '2025-11-11 14:10:28', true, 1);
INSERT INTO mp_material (account_id, app_id, media_id, type, permanent, url, name, mp_url, title, introduction, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (4, 'wxf76c04807a79cd10', 'wJF5fvINgnPbnQoMFcOaZlw_4BrJ7qgvu1_GRkv6nmYjOzHndZLfoodBULlPvCEl', 'image', true, 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZlw_4BrJ7qgvu1_GRkv6nmYjOzHndZLfoodBULlPvCEl.jpg', 'file', 'http://mmbiz.qpic.cn/sz_mmbiz_jpg/eViaNZuR70bKEw13vzLe6t4v5a4hy4w18He1xBeVeCApH9Yw4iam0nqaYTGLk5HLKUFU7PHk0zfndIP4NecwMsDA/0?wx_fmt=jpeg', null, null, '1', '2025-11-11 21:51:00', '1', '2025-11-11 21:51:00', false, 1);
INSERT INTO mp_material (account_id, app_id, media_id, type, permanent, url, name, mp_url, title, introduction, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (4, 'wxf76c04807a79cd10', 'wJF5fvINgnPbnQoMFcOaZoHQ3Tta0vwiuz_JbIVdDb8j_WcFYla6RXAWc3wnVE32', 'image', true, 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZoHQ3Tta0vwiuz_JbIVdDb8j_WcFYla6RXAWc3wnVE32.jpg', 'file', 'http://mmbiz.qpic.cn/sz_mmbiz_jpg/eViaNZuR70bI30viaTTLwdwcHibvQ01IqvQhRicpvuwJn38Vm8EPM6oeTWavolaVH2LFlcImdT6VhyHjKbyRiaIRtZQ/0?wx_fmt=jpeg', '', '', '1', '2025-12-20 11:15:06', '1', '2025-12-20 11:15:06', false, 1);
INSERT INTO mp_material (account_id, app_id, media_id, type, permanent, url, name, mp_url, title, introduction, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (4, 'wxf76c04807a79cd10', 'wJF5fvINgnPbnQoMFcOaZilaKxjPnRIRVM2Zqo3qHZFdpVp5_gmmKmwTyBseobbO', 'image', true, 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZilaKxjPnRIRVM2Zqo3qHZFdpVp5_gmmKmwTyBseobbO.jpg', 'file', 'http://mmbiz.qpic.cn/sz_mmbiz_jpg/eViaNZuR70bI30viaTTLwdwcHibvQ01IqvQhRicpvuwJn38Vm8EPM6oeTWavolaVH2LFlcImdT6VhyHjKbyRiaIRtZQ/0?wx_fmt=jpeg', null, null, '1', '2025-12-20 11:37:11', '1', '2025-12-20 11:37:11', false, 1);
INSERT INTO mp_material (account_id, app_id, media_id, type, permanent, url, name, mp_url, title, introduction, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (4, 'wxf76c04807a79cd10', 'wJF5fvINgnPbnQoMFcOaZm1GSUX4Z33j-gD63kOeS12WvJwQvanBBx5ugxVttQt-', 'image', true, 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZm1GSUX4Z33j-gD63kOeS12WvJwQvanBBx5ugxVttQt-.jpg', 'file', 'http://mmbiz.qpic.cn/sz_mmbiz_jpg/eViaNZuR70bI30viaTTLwdwcHibvQ01IqvQPDT6KxfHRmRVqrgNF11F9W0oaHlqQZhak1xueQMEcpPGfPIz1n5R6Q/0?wx_fmt=jpeg', null, null, '1', '2025-12-20 12:31:20', '1', '2025-12-20 12:31:20', false, 1);
INSERT INTO mp_material (account_id, app_id, media_id, type, permanent, url, name, mp_url, title, introduction, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (4, 'wxf76c04807a79cd10', 'wJF5fvINgnPbnQoMFcOaZiDnPnjgstweBWDzA9eN4RMOchMKg3XTIhG1sJR7xJGg', 'image', true, 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZiDnPnjgstweBWDzA9eN4RMOchMKg3XTIhG1sJR7xJGg.jpg', 'file', 'http://mmbiz.qpic.cn/sz_mmbiz_jpg/eViaNZuR70bI30viaTTLwdwcHibvQ01IqvQPDT6KxfHRmRVqrgNF11F9W0oaHlqQZhak1xueQMEcpPGfPIz1n5R6Q/0?wx_fmt=jpeg', null, null, '1', '2025-12-20 16:39:07', '1', '2025-12-20 16:39:07', false, 1);
INSERT INTO mp_material (account_id, app_id, media_id, type, permanent, url, name, mp_url, title, introduction, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (4, 'wxf76c04807a79cd10', 'wJF5fvINgnPbnQoMFcOaZiHQZP85lereAXcPG5B-jTsh8KDjZqRjsIztRPBavYu8', 'image', true, 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZiHQZP85lereAXcPG5B-jTsh8KDjZqRjsIztRPBavYu8.jpg', 'file', 'http://mmbiz.qpic.cn/sz_mmbiz_jpg/eViaNZuR70bI30viaTTLwdwcHibvQ01IqvQxyaZDjge5I1KsXAfXJCYH95aJibI7bojJUsSVEPttV8ddKInsSSZ17Q/0?wx_fmt=jpeg', null, null, '1', '2025-12-20 16:39:48', '1', '2025-12-20 16:39:48', false, 1);
INSERT INTO mp_material (account_id, app_id, media_id, type, permanent, url, name, mp_url, title, introduction, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (4, 'wxf76c04807a79cd10', 'wJF5fvINgnPbnQoMFcOaZtNQgc04FwPj5A5K_tEXB36WMIJNppv1ygOlR_77hV3z', 'image', true, 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZtNQgc04FwPj5A5K_tEXB36WMIJNppv1ygOlR_77hV3z.jpg', 'file', 'http://mmbiz.qpic.cn/sz_mmbiz_jpg/eViaNZuR70bI30viaTTLwdwcHibvQ01IqvQhRicpvuwJn38Vm8EPM6oeTWavolaVH2LFlcImdT6VhyHjKbyRiaIRtZQ/0?wx_fmt=jpeg', null, null, '1', '2025-12-20 16:50:42', '1', '2025-12-20 16:50:42', false, 1);
INSERT INTO mp_material (account_id, app_id, media_id, type, permanent, url, name, mp_url, title, introduction, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (4, 'wxf76c04807a79cd10', 'wJF5fvINgnPbnQoMFcOaZttOBhteL0spS1__obY006Wu96jDmg78Zni0bb5-6H-7', 'image', true, 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZttOBhteL0spS1__obY006Wu96jDmg78Zni0bb5-6H-7.jpg', 'file', 'http://mmbiz.qpic.cn/sz_mmbiz_jpg/eViaNZuR70bI30viaTTLwdwcHibvQ01IqvQxyaZDjge5I1KsXAfXJCYH95aJibI7bojJUsSVEPttV8ddKInsSSZ17Q/0?wx_fmt=jpeg', null, null, '1', '2025-12-20 16:52:52', '1', '2025-12-20 16:52:52', false, 1);
INSERT INTO mp_material (account_id, app_id, media_id, type, permanent, url, name, mp_url, title, introduction, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (4, 'wxf76c04807a79cd10', 'wJF5fvINgnPbnQoMFcOaZqEJYkLn4kJb47GRIy8Hxe1ujEH-rJL0zx4ToBIBQlcJ', 'image', true, 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZqEJYkLn4kJb47GRIy8Hxe1ujEH-rJL0zx4ToBIBQlcJ.jpg', 'file', 'http://mmbiz.qpic.cn/sz_mmbiz_jpg/eViaNZuR70bI30viaTTLwdwcHibvQ01IqvQPDT6KxfHRmRVqrgNF11F9W0oaHlqQZhak1xueQMEcpPGfPIz1n5R6Q/0?wx_fmt=jpeg', null, null, '1', '2025-12-20 16:54:04', '1', '2025-12-20 16:54:04', false, 1);
INSERT INTO mp_material (account_id, app_id, media_id, type, permanent, url, name, mp_url, title, introduction, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (4, 'wxf76c04807a79cd10', 'wJF5fvINgnPbnQoMFcOaZmyDPiHB01i-4HFXCqOqhXxZPQvZ-B17qQ2mxudppiiy', 'image', true, 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZmyDPiHB01i-4HFXCqOqhXxZPQvZ-B17qQ2mxudppiiy.jpg', 'file', 'http://mmbiz.qpic.cn/sz_mmbiz_jpg/eViaNZuR70bI30viaTTLwdwcHibvQ01IqvQ7KfXOPFVoGQxlqL6T3DIsxQc2EqsFuIEhvv6iadNtGy9tHg5icycybQA/0?wx_fmt=jpeg', null, null, '1', '2025-12-20 16:59:18', '1', '2025-12-20 16:59:18', false, 1);
INSERT INTO mp_material (account_id, app_id, media_id, type, permanent, url, name, mp_url, title, introduction, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (4, 'wxf76c04807a79cd10', 'wJF5fvINgnPbnQoMFcOaZmeV7Xu3t8h294Jx8OEubAB9126ZjA5bsbhZresM3sT1', 'image', true, 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZmeV7Xu3t8h294Jx8OEubAB9126ZjA5bsbhZresM3sT1.jpg', 'file', 'http://mmbiz.qpic.cn/sz_mmbiz_jpg/eViaNZuR70bI30viaTTLwdwcHibvQ01IqvQPtNanbHsnBBdaBiaz3dVcKMKKPwNx4HgvboUYvBSicMgLCgIaIMoWTMQ/0?wx_fmt=jpeg', null, null, '1', '2025-12-20 17:00:38', '1', '2025-12-20 17:00:38', false, 1);
INSERT INTO mp_material (account_id, app_id, media_id, type, permanent, url, name, mp_url, title, introduction, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (4, 'wxf76c04807a79cd10', 'wJF5fvINgnPbnQoMFcOaZmJR2z1BxQktYipUEoZ8CxlgjQ2wwLu6BZMZ0I4pNmBA', 'image', true, 'http://test.yudao.iocoder.cn/wJF5fvINgnPbnQoMFcOaZmJR2z1BxQktYipUEoZ8CxlgjQ2wwLu6BZMZ0I4pNmBA.jpg', 'file', 'http://mmbiz.qpic.cn/sz_mmbiz_jpg/eViaNZuR70bI30viaTTLwdwcHibvQ01IqvQWXMCx7tlI8FiavVNSjwH1icA7ACPM0DRBzh9Q2vLIqRhJFlKgelZVwuA/0?wx_fmt=jpeg', null, null, '1', '2025-12-20 17:01:56', '1', '2025-12-20 17:01:56', false, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '今日歌曲', 'V1001_TODAY_MUSIC', '0', 'click', null, null, null, null, 'text', '幸会幸会', null, null, null, null, null, null, null, '', '', '', '2023-01-07 02:51:58', '', '2023-01-14 15:44:49', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '搜索', '', '0', 'view', 'http://www.soso.com/', null, null, null, 'text', '幸会幸会', null, null, null, null, null, null, null, '', '', '', '2023-01-07 02:51:58', '', '2023-01-14 13:22:13', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '父按钮', '', '0', '', '', null, null, null, 'text', '幸会幸会', null, null, null, null, null, null, null, '', '', '', '2023-01-07 02:51:58', '', '2023-01-14 15:44:49', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '归去来兮', 'MUSIC', '3', 'click', null, null, null, null, 'text', '幸会幸会', null, null, null, null, null, null, null, '', '', '', '2023-01-07 02:51:58', '', '2023-01-14 15:44:49', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '不说', '', '3', 'view', 'http://www.soso.com/', null, null, null, 'text', '幸会幸会', null, null, null, null, null, null, null, '', '', '', '2023-01-07 02:51:58', '', '2023-01-14 15:44:49', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '今日歌曲', null, null, '', null, null, null, null, null, null, null, null, null, null, null, null, null, '', '', '1', '2023-01-14 23:44:50', '1', '2023-01-14 16:35:05', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '搜索', null, null, '', null, null, null, null, null, null, null, null, null, null, null, null, null, '', '', '1', '2023-01-14 23:44:50', '1', '2023-01-14 16:35:05', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '父按钮', null, null, '', null, null, null, null, null, null, null, null, null, null, null, null, null, '', '', '1', '2023-01-14 23:44:50', '1', '2023-01-14 16:35:05', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '归去来兮', null, null, '', null, null, null, null, null, null, null, null, null, null, null, null, null, '', '', '1', '2023-01-14 23:44:50', '1', '2023-01-14 16:35:05', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '不说', null, null, '', null, null, null, null, null, null, null, null, null, null, null, null, null, '', '', '1', '2023-01-14 23:44:50', '1', '2023-01-14 16:35:05', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '123', null, null, '', null, null, null, null, null, null, null, null, null, null, null, null, null, '', '', '1', '2023-01-15 00:35:05', '1', '2023-01-14 16:35:43', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '123', null, null, '', null, null, null, null, null, null, null, null, null, null, null, null, null, '', '', '1', '2023-01-15 00:35:43', '1', '2023-01-14 16:39:10', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '嘿嘿', null, '0', 'view', 'https://www.iocoder.cn', null, null, null, null, null, null, null, null, null, null, null, null, '', '', '1', '2023-01-15 00:39:10', '1', '2023-01-14 16:40:09', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '顶级1', null, '0', 'view', 'https://www.iocoder.cn', null, null, null, null, null, null, null, null, null, null, null, null, '', '', '1', '2023-01-15 00:42:54', '1', '2023-01-14 16:51:35', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '明星', null, '0', '', null, null, null, null, null, null, null, null, null, null, null, null, null, '', '', '1', '2023-01-15 00:42:54', '1', '2023-01-14 16:51:35', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '喊个', null, '39', 'view', 'https://www.iocoder.cn', null, null, null, null, null, null, null, null, null, null, null, null, '', '', '1', '2023-01-15 00:42:54', '1', '2023-01-14 16:51:35', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', 'haha', null, '39', 'view', 'http://soso.com', null, null, null, null, null, null, null, null, null, null, null, null, '', '', '1', '2023-01-15 00:42:54', '1', '2023-01-14 16:51:35', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '顶级1', null, '0', 'view', 'https://www.iocoder.cn', null, null, null, null, null, null, null, null, null, null, null, null, '', '', '1', '2023-01-15 00:51:35', '1', '2023-01-14 16:51:53', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '明星', null, '0', '', null, null, null, null, null, null, null, null, null, null, null, null, null, '', '', '1', '2023-01-15 00:51:35', '1', '2023-01-14 16:51:53', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '喊个', null, '43', 'view', 'https://www.iocoder.cn', null, null, null, null, null, null, null, null, null, null, null, null, '', '', '1', '2023-01-15 00:51:35', '1', '2023-01-14 16:51:53', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', 'haha', null, '43', 'view', 'http://soso.com', null, null, null, null, null, null, null, null, null, null, null, null, '', '', '1', '2023-01-15 00:51:35', '1', '2023-01-14 16:51:53', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '测试菜单', null, '0', '', null, null, null, null, null, null, null, null, null, null, null, null, null, '', '', '1', '2023-01-15 11:32:17', '1', '2023-01-15 04:39:11', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '跳转网页', null, '46', 'view', 'https://www.iocoder.cn', null, null, null, null, null, null, null, null, null, null, null, null, '', '', '1', '2023-01-15 11:32:17', '1', '2023-01-15 04:39:11', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '点击回复', '123', '0', 'click', null, null, null, null, 'text', '123', null, null, null, null, null, null, null, '', '', '1', '2023-01-15 12:39:12', '1', '2023-01-15 09:19:01', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '点击回复', '123', '0', 'click', null, null, null, null, 'image', '', 'r6ryvl6LrxBU0miaST4Y-pgFtUNLu1foMSAMkoOsrQrTZ8EtTMssBLfTtzP0dfjG', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pgFtUNLu1foMSAMkoOsrQrTZ8EtTMssBLfTtzP0dfjG.png', '', '', null, null, null, '', '', '1', '2023-01-15 17:19:02', '1', '2023-01-15 09:26:50', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '点击回复', '123', '0', 'click', null, null, null, null, 'voice', '', 'a6kOoewXIbX57gB0kCb_Gz-Yg8hVk5OgQ6iWZU_KSOEhpQ31JmkGh0JYPKgi9ebKPthnsckQbQVWfiN58VLrfg', 'http://test.yudao.iocoder.cn/a6kOoewXIbX57gB0kCb_Gz-Yg8hVk5OgQ6iWZU_KSOEhpQ31JmkGh0JYPKgi9ebKPthnsckQbQVWfiN58VLrfg.mp3', '', '', null, null, null, '', '', '1', '2023-01-15 17:26:51', '1', '2023-01-15 09:27:39', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '点击回复', '123', '0', 'click', null, null, null, null, 'video', '', 'XQockIDz-7p8wHuI0wxzd2dZvhKWrQnxM5pPXvaW8Qsid2hLjVxk90wM47ZsYERT', 'http://test.yudao.iocoder.cn/XQockIDz-7p8wHuI0wxzd2dZvhKWrQnxM5pPXvaW8Qsid2hLjVxk90wM47ZsYERT.mp4', '奥特曼', '奥特快', null, null, null, '', '', '1', '2023-01-15 17:27:40', '1', '2023-01-15 09:28:20', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '点击回复', '123', '0', 'click', null, null, null, null, 'video', '', 'XQockIDz-7p8wHuI0wxzd2dZvhKWrQnxM5pPXvaW8Qsid2hLjVxk90wM47ZsYERT', 'http://test.yudao.iocoder.cn/XQockIDz-7p8wHuI0wxzd2dZvhKWrQnxM5pPXvaW8Qsid2hLjVxk90wM47ZsYERT.mp4', null, '奥特快', null, null, null, '', '', '1', '2023-01-15 17:28:21', '1', '2023-01-15 09:29:21', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '点击回复', '123', '0', 'click', null, null, null, null, 'video', '', 'XQockIDz-7p8wHuI0wxzd2dZvhKWrQnxM5pPXvaW8Qsid2hLjVxk90wM47ZsYERT', 'http://test.yudao.iocoder.cn/XQockIDz-7p8wHuI0wxzd2dZvhKWrQnxM5pPXvaW8Qsid2hLjVxk90wM47ZsYERT.mp4', null, '奥特快', null, null, null, '', '', '1', '2023-01-15 17:29:22', '1', '2023-01-15 09:32:49', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复图片', '01', '0', 'click', null, null, null, null, 'image', '', 'r6ryvl6LrxBU0miaST4Y-pgFtUNLu1foMSAMkoOsrQrTZ8EtTMssBLfTtzP0dfjG', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pgFtUNLu1foMSAMkoOsrQrTZ8EtTMssBLfTtzP0dfjG.png', '', '', null, null, null, '', '', '1', '2023-01-15 17:29:22', '1', '2023-01-15 09:32:49', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复图片', 'image', '0', 'click', null, null, null, null, 'image', '', 'r6ryvl6LrxBU0miaST4Y-jVixJGgnBnkBPRbuVptOW0CHYuQFyiOVNtamctS8xU8', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-jVixJGgnBnkBPRbuVptOW0CHYuQFyiOVNtamctS8xU8.jpg', '', '', null, null, null, '', '', '1', '2023-01-15 17:33:06', '1', '2023-01-15 09:33:45', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复图片', 'image', '0', 'click', null, null, null, null, 'image', '', 'r6ryvl6LrxBU0miaST4Y-jVixJGgnBnkBPRbuVptOW0CHYuQFyiOVNtamctS8xU8', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-jVixJGgnBnkBPRbuVptOW0CHYuQFyiOVNtamctS8xU8.jpg', null, '', null, null, null, '', '', '1', '2023-01-15 17:33:45', '1', '2023-01-15 09:33:55', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复语音', 'aoteman', '0', 'click', null, null, null, null, 'voice', '', 'a6kOoewXIbX57gB0kCb_Gz-Yg8hVk5OgQ6iWZU_KSOEhpQ31JmkGh0JYPKgi9ebKPthnsckQbQVWfiN58VLrfg', 'http://test.yudao.iocoder.cn/a6kOoewXIbX57gB0kCb_Gz-Yg8hVk5OgQ6iWZU_KSOEhpQ31JmkGh0JYPKgi9ebKPthnsckQbQVWfiN58VLrfg.mp3', '', '', null, null, null, '', '', '1', '2023-01-15 17:33:45', '1', '2023-01-15 09:33:55', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复图片', 'image', '0', 'click', null, null, null, null, 'image', '', 'r6ryvl6LrxBU0miaST4Y-jVixJGgnBnkBPRbuVptOW0CHYuQFyiOVNtamctS8xU8', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-jVixJGgnBnkBPRbuVptOW0CHYuQFyiOVNtamctS8xU8.jpg', null, '', null, null, null, '', '', '1', '2023-01-15 17:33:56', '1', '2023-01-15 09:34:02', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复语音', 'aoteman', '0', 'click', null, null, null, null, 'voice', '', 'a6kOoewXIbX57gB0kCb_Gz-Yg8hVk5OgQ6iWZU_KSOEhpQ31JmkGh0JYPKgi9ebKPthnsckQbQVWfiN58VLrfg', 'http://test.yudao.iocoder.cn/a6kOoewXIbX57gB0kCb_Gz-Yg8hVk5OgQ6iWZU_KSOEhpQ31JmkGh0JYPKgi9ebKPthnsckQbQVWfiN58VLrfg.mp3', null, '', null, null, null, '', '', '1', '2023-01-15 17:33:56', '1', '2023-01-15 09:34:02', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复图片', 'image', '0', 'click', null, null, null, null, 'image', '', 'r6ryvl6LrxBU0miaST4Y-jVixJGgnBnkBPRbuVptOW0CHYuQFyiOVNtamctS8xU8', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-jVixJGgnBnkBPRbuVptOW0CHYuQFyiOVNtamctS8xU8.jpg', null, '', null, null, null, '', '', '1', '2023-01-15 17:34:02', '1', '2023-01-15 09:34:44', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复语音', 'aoteman', '0', 'click', null, null, null, null, 'voice', '', 'a6kOoewXIbX57gB0kCb_Gz-Yg8hVk5OgQ6iWZU_KSOEhpQ31JmkGh0JYPKgi9ebKPthnsckQbQVWfiN58VLrfg', 'http://test.yudao.iocoder.cn/a6kOoewXIbX57gB0kCb_Gz-Yg8hVk5OgQ6iWZU_KSOEhpQ31JmkGh0JYPKgi9ebKPthnsckQbQVWfiN58VLrfg.mp3', null, '', null, null, null, '', '', '1', '2023-01-15 17:34:02', '1', '2023-01-15 09:34:44', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复语音', 'aoteman', '0', 'click', null, null, null, null, 'voice', '', 'a6kOoewXIbX57gB0kCb_Gz-Yg8hVk5OgQ6iWZU_KSOEhpQ31JmkGh0JYPKgi9ebKPthnsckQbQVWfiN58VLrfg', 'http://test.yudao.iocoder.cn/a6kOoewXIbX57gB0kCb_Gz-Yg8hVk5OgQ6iWZU_KSOEhpQ31JmkGh0JYPKgi9ebKPthnsckQbQVWfiN58VLrfg.mp3', null, '', null, null, null, '', '', '1', '2023-01-15 17:34:45', '1', '2023-01-15 09:36:27', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复语音', 'aoteman', '0', 'click', null, null, null, null, 'voice', '', 'a6kOoewXIbX57gB0kCb_Gz-Yg8hVk5OgQ6iWZU_KSOEhpQ31JmkGh0JYPKgi9ebKPthnsckQbQVWfiN58VLrfg', 'http://test.yudao.iocoder.cn/a6kOoewXIbX57gB0kCb_Gz-Yg8hVk5OgQ6iWZU_KSOEhpQ31JmkGh0JYPKgi9ebKPthnsckQbQVWfiN58VLrfg.mp3', null, '', null, null, null, '', '', '1', '2023-01-15 17:36:28', '1', '2023-01-15 09:37:20', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复语音', 'aoteman', '0', 'click', null, null, null, null, 'voice', '', 'a6kOoewXIbX57gB0kCb_Gz-Yg8hVk5OgQ6iWZU_KSOEhpQ31JmkGh0JYPKgi9ebKPthnsckQbQVWfiN58VLrfg', 'http://test.yudao.iocoder.cn/a6kOoewXIbX57gB0kCb_Gz-Yg8hVk5OgQ6iWZU_KSOEhpQ31JmkGh0JYPKgi9ebKPthnsckQbQVWfiN58VLrfg.mp3', null, '', null, null, null, '', '', '1', '2023-01-15 17:37:21', '1', '2023-01-15 09:40:13', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复语音', 'aoteman', '0', 'click', null, null, null, null, 'voice', '', 'a6kOoewXIbX57gB0kCb_Gz-Yg8hVk5OgQ6iWZU_KSOEhpQ31JmkGh0JYPKgi9ebKPthnsckQbQVWfiN58VLrfg', 'http://test.yudao.iocoder.cn/a6kOoewXIbX57gB0kCb_Gz-Yg8hVk5OgQ6iWZU_KSOEhpQ31JmkGh0JYPKgi9ebKPthnsckQbQVWfiN58VLrfg.mp3', null, '', null, null, null, '', '', '1', '2023-01-15 17:40:14', '1', '2023-01-15 09:40:24', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复语音', 'aoteman', '0', 'click', null, null, null, null, 'voice', '', 'a6kOoewXIbX57gB0kCb_Gz-Yg8hVk5OgQ6iWZU_KSOEhpQ31JmkGh0JYPKgi9ebKPthnsckQbQVWfiN58VLrfg', 'http://test.yudao.iocoder.cn/a6kOoewXIbX57gB0kCb_Gz-Yg8hVk5OgQ6iWZU_KSOEhpQ31JmkGh0JYPKgi9ebKPthnsckQbQVWfiN58VLrfg.mp3', null, '', null, null, null, '', '', '1', '2023-01-15 17:40:24', '1', '2023-01-15 09:41:12', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复语音', 'aoteman', '0', 'click', null, null, null, null, 'video', '', 'a6kOoewXIbX57gB0kCb_Gz-Yg8hVk5OgQ6iWZU_KSOEhpQ31JmkGh0JYPKgi9ebKPthnsckQbQVWfiN58VLrfg', 'http://test.yudao.iocoder.cn/a6kOoewXIbX57gB0kCb_Gz-Yg8hVk5OgQ6iWZU_KSOEhpQ31JmkGh0JYPKgi9ebKPthnsckQbQVWfiN58VLrfg.mp3', '', '', null, null, null, '', '', '1', '2023-01-15 17:41:13', '1', '2023-01-15 09:43:32', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复视频', '123', '0', 'click', null, null, null, null, 'video', '', 'r6ryvl6LrxBU0miaST4Y-v2-X9sD87sdZ8qoWWgu9QgP2NEjlTvDJ47KfF2xhyiU', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-v2-X9sD87sdZ8qoWWgu9QgP2NEjlTvDJ47KfF2xhyiU.mp4', '我是视频', '我真的是视频', null, null, null, '', '', '1', '2023-01-15 17:41:13', '1', '2023-01-15 09:43:32', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复语音', 'aoteman', '0', 'click', null, null, null, null, 'video', '', 'a6kOoewXIbX57gB0kCb_Gz-Yg8hVk5OgQ6iWZU_KSOEhpQ31JmkGh0JYPKgi9ebKPthnsckQbQVWfiN58VLrfg', 'http://test.yudao.iocoder.cn/a6kOoewXIbX57gB0kCb_Gz-Yg8hVk5OgQ6iWZU_KSOEhpQ31JmkGh0JYPKgi9ebKPthnsckQbQVWfiN58VLrfg.mp3', null, '', null, null, null, '', '', '1', '2023-01-15 17:43:33', '1', '2023-01-15 10:06:28', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复视频', '123', '0', 'click', null, null, null, null, 'video', '', 'r6ryvl6LrxBU0miaST4Y-v2-X9sD87sdZ8qoWWgu9QgP2NEjlTvDJ47KfF2xhyiU', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-v2-X9sD87sdZ8qoWWgu9QgP2NEjlTvDJ47KfF2xhyiU.mp4', null, '我真的是视频', null, null, null, '', '', '1', '2023-01-15 17:43:33', '1', '2023-01-15 10:06:28', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复音乐', 'ao11', '0', 'click', null, null, null, null, 'music', '', null, null, '1', '2', null, null, null, '', '', '1', '2023-01-15 17:43:33', '1', '2023-01-15 10:06:28', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复音乐', '01', '0', 'click', null, null, null, null, 'music', '', null, null, '1', '2', 'wBnOlFbeYaWXb7AVX5Ha_Uy373JHA2EoS0FUziAhkwP0r6Hv43PeQHXKY4GADfbl', 'http://test.yudao.iocoder.cn/wBnOlFbeYaWXb7AVX5Ha_Uy373JHA2EoS0FUziAhkwP0r6Hv43PeQHXKY4GADfbl.png', null, 'https://www.iocoder.cn/1.mp3', 'https://www.iocoder.cn/2.mp3', '1', '2023-01-15 18:16:12', '1', '2023-01-15 10:21:13', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复音乐', '01', '0', 'click', null, null, null, null, 'music', '', null, null, '1', '2', 'wBnOlFbeYaWXb7AVX5Ha_Uy373JHA2EoS0FUziAhkwP0r6Hv43PeQHXKY4GADfbl', 'http://test.yudao.iocoder.cn/wBnOlFbeYaWXb7AVX5Ha_Uy373JHA2EoS0FUziAhkwP0r6Hv43PeQHXKY4GADfbl.png', null, 'https://www.iocoder.cn/1.mp3', 'https://www.iocoder.cn/2.mp3', '1', '2023-01-15 18:21:14', '1', '2023-01-15 10:21:36', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复音乐', '01', '0', 'click', null, null, null, null, 'music', '', null, null, '1', '2', 'wBnOlFbeYaWXb7AVX5Ha_Uy373JHA2EoS0FUziAhkwP0r6Hv43PeQHXKY4GADfbl', 'http://test.yudao.iocoder.cn/wBnOlFbeYaWXb7AVX5Ha_Uy373JHA2EoS0FUziAhkwP0r6Hv43PeQHXKY4GADfbl.png', null, 'https://www.iocoder.cn/1.mp3', 'https://www.iocoder.cn/2.mp3', '1', '2023-01-15 18:21:36', '1', '2023-01-15 10:21:59', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复图文', 'music', '0', 'click', null, null, null, null, 'news', '', null, null, '', '', null, null, '[{"title":"我是标题","description":null,"picUrl":"http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pIcmK-zAAId-9TGgy-DrSLhjVuWbuT3ZBjk9K1yQ0Dn.png","url":"http://mp.weixin.qq.com/s?__biz=MzA3NjM4MzQzOQ==&mid=2247483662&idx=1&sn=dadf5d7e9aa594b58666fb2013fdf215&chksm=9f6354aea814ddb8fde13b17a34acbe86987b5c3403c6bd47e1e94977f6988b62653f6ab55e6#rd"},{"title":"我是标题 2","description":null,"picUrl":"http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pIcmK-zAAId-9TGgy-DrSLhjVuWbuT3ZBjk9K1yQ0Dn.png","url":"http://mp.weixin.qq.com/s?__biz=MzA3NjM4MzQzOQ==&mid=2247483662&idx=2&sn=c8041e2fc639c07d73bbbb6f80cf1784&chksm=9f6354aea814ddb8f48d7b330252c0374878014feb45a8fd4c22aaa0483c062f20ba15463368#rd"}]', null, null, '1', '2023-01-15 18:23:23', '1', '2023-01-15 10:23:53', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复图文', 'music', '0', 'click', null, null, null, null, 'text', '123', null, null, '', '', null, null, '[{"title":"我是标题","description":null,"picUrl":"http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pIcmK-zAAId-9TGgy-DrSLhjVuWbuT3ZBjk9K1yQ0Dn.png","url":"http://mp.weixin.qq.com/s?__biz=MzA3NjM4MzQzOQ==&mid=2247483662&idx=1&sn=dadf5d7e9aa594b58666fb2013fdf215&chksm=9f6354aea814ddb8fde13b17a34acbe86987b5c3403c6bd47e1e94977f6988b62653f6ab55e6#rd"},{"title":"我是标题 2","description":null,"picUrl":"http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pIcmK-zAAId-9TGgy-DrSLhjVuWbuT3ZBjk9K1yQ0Dn.png","url":"http://mp.weixin.qq.com/s?__biz=MzA3NjM4MzQzOQ==&mid=2247483662&idx=2&sn=c8041e2fc639c07d73bbbb6f80cf1784&chksm=9f6354aea814ddb8f48d7b330252c0374878014feb45a8fd4c22aaa0483c062f20ba15463368#rd"}]', null, null, '1', '2023-01-15 18:23:54', '1', '2023-01-15 11:13:21', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复图文', null, '0', '', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:13:21', '1', '2023-01-15 11:13:36', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '文本', 't1', '77', 'click', null, null, null, null, 'text', '123', null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:13:21', '1', '2023-01-15 11:13:36', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复图文', null, '0', '', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:13:36', '1', '2023-01-15 11:13:49', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '文本', 't1', '79', 'click', null, null, null, null, 'text', '123', null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:13:36', '1', '2023-01-15 11:13:49', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '图片', 'pic', '79', 'click', null, null, null, null, 'image', '', 'r6ryvl6LrxBU0miaST4Y-pgFtUNLu1foMSAMkoOsrQrTZ8EtTMssBLfTtzP0dfjG', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pgFtUNLu1foMSAMkoOsrQrTZ8EtTMssBLfTtzP0dfjG.png', '', '', null, null, null, null, null, '1', '2023-01-15 19:13:36', '1', '2023-01-15 11:13:49', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复图文', null, '0', '', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:13:49', '1', '2023-01-15 11:14:06', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '文本', 't1', '82', 'click', null, null, null, null, 'text', '123', null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:13:49', '1', '2023-01-15 11:14:06', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '图片', 'pic', '82', 'click', null, null, null, null, 'image', '', 'r6ryvl6LrxBU0miaST4Y-pgFtUNLu1foMSAMkoOsrQrTZ8EtTMssBLfTtzP0dfjG', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pgFtUNLu1foMSAMkoOsrQrTZ8EtTMssBLfTtzP0dfjG.png', '', '', null, null, null, null, null, '1', '2023-01-15 19:13:49', '1', '2023-01-15 11:14:06', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '语音', 'v3', '82', 'click', null, null, null, null, 'voice', '', 'a6kOoewXIbX57gB0kCb_G0h41eeCLWXi-DiMGrPG1iQwjuxGoAoDZCqt6J7IrUrjYwTfa9dGyTJ7qbQ-8TlNrA', 'http://test.yudao.iocoder.cn/a6kOoewXIbX57gB0kCb_G0h41eeCLWXi-DiMGrPG1iQwjuxGoAoDZCqt6J7IrUrjYwTfa9dGyTJ7qbQ-8TlNrA.mp3', '', '', null, null, null, null, null, '1', '2023-01-15 19:13:49', '1', '2023-01-15 11:14:06', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复图文', null, '0', '', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:14:07', '1', '2023-01-15 11:14:35', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '文本', 't1', '86', 'click', null, null, null, null, 'text', '123', null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:14:07', '1', '2023-01-15 11:14:35', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '图片', 'pic', '86', 'click', null, null, null, null, 'image', '', 'r6ryvl6LrxBU0miaST4Y-pgFtUNLu1foMSAMkoOsrQrTZ8EtTMssBLfTtzP0dfjG', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pgFtUNLu1foMSAMkoOsrQrTZ8EtTMssBLfTtzP0dfjG.png', '', '', null, null, null, null, null, '1', '2023-01-15 19:14:07', '1', '2023-01-15 11:14:35', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '语音', 'v3', '86', 'click', null, null, null, null, 'voice', '', 'a6kOoewXIbX57gB0kCb_G0h41eeCLWXi-DiMGrPG1iQwjuxGoAoDZCqt6J7IrUrjYwTfa9dGyTJ7qbQ-8TlNrA', 'http://test.yudao.iocoder.cn/a6kOoewXIbX57gB0kCb_G0h41eeCLWXi-DiMGrPG1iQwjuxGoAoDZCqt6J7IrUrjYwTfa9dGyTJ7qbQ-8TlNrA.mp3', '', '', null, null, null, null, null, '1', '2023-01-15 19:14:07', '1', '2023-01-15 11:14:35', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '子菜单名称', 'o', '86', 'click', null, null, null, null, 'video', '', 'r6ryvl6LrxBU0miaST4Y-v2-X9sD87sdZ8qoWWgu9QgP2NEjlTvDJ47KfF2xhyiU', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-v2-X9sD87sdZ8qoWWgu9QgP2NEjlTvDJ47KfF2xhyiU.mp4', '我是视频', '我真的是视频', null, null, null, null, null, '1', '2023-01-15 19:14:07', '1', '2023-01-15 11:14:35', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复图文', null, '0', '', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:14:35', '1', '2023-01-15 11:18:13', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '文本', 't1', '91', 'click', null, null, null, null, 'text', '123', null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:14:35', '1', '2023-01-15 11:18:13', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '图片', 'pic', '91', 'click', null, null, null, null, 'image', '', 'r6ryvl6LrxBU0miaST4Y-pgFtUNLu1foMSAMkoOsrQrTZ8EtTMssBLfTtzP0dfjG', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pgFtUNLu1foMSAMkoOsrQrTZ8EtTMssBLfTtzP0dfjG.png', '', '', null, null, null, null, null, '1', '2023-01-15 19:14:35', '1', '2023-01-15 11:18:13', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '语音', 'v3', '91', 'click', null, null, null, null, 'voice', '', 'a6kOoewXIbX57gB0kCb_G0h41eeCLWXi-DiMGrPG1iQwjuxGoAoDZCqt6J7IrUrjYwTfa9dGyTJ7qbQ-8TlNrA', 'http://test.yudao.iocoder.cn/a6kOoewXIbX57gB0kCb_G0h41eeCLWXi-DiMGrPG1iQwjuxGoAoDZCqt6J7IrUrjYwTfa9dGyTJ7qbQ-8TlNrA.mp3', '', '', null, null, null, null, null, '1', '2023-01-15 19:14:35', '1', '2023-01-15 11:18:13', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '视频', 'o', '91', 'click', null, null, null, null, 'video', '', 'r6ryvl6LrxBU0miaST4Y-v2-X9sD87sdZ8qoWWgu9QgP2NEjlTvDJ47KfF2xhyiU', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-v2-X9sD87sdZ8qoWWgu9QgP2NEjlTvDJ47KfF2xhyiU.mp4', '我是视频', '我真的是视频', null, null, null, null, null, '1', '2023-01-15 19:14:35', '1', '2023-01-15 11:18:13', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '图文', 'wx', '91', 'click', null, null, null, null, 'news', '', null, null, '', '', null, null, '[{"title":"我是标题","description":null,"picUrl":"http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pIcmK-zAAId-9TGgy-DrSLhjVuWbuT3ZBjk9K1yQ0Dn.png","url":"http://mp.weixin.qq.com/s?__biz=MzA3NjM4MzQzOQ==&mid=2247483662&idx=1&sn=dadf5d7e9aa594b58666fb2013fdf215&chksm=9f6354aea814ddb8fde13b17a34acbe86987b5c3403c6bd47e1e94977f6988b62653f6ab55e6#rd"},{"title":"我是标题 2","description":null,"picUrl":"http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pIcmK-zAAId-9TGgy-DrSLhjVuWbuT3ZBjk9K1yQ0Dn.png","url":"http://mp.weixin.qq.com/s?__biz=MzA3NjM4MzQzOQ==&mid=2247483662&idx=2&sn=c8041e2fc639c07d73bbbb6f80cf1784&chksm=9f6354aea814ddb8f48d7b330252c0374878014feb45a8fd4c22aaa0483c062f20ba15463368#rd"}]', null, null, '1', '2023-01-15 19:14:35', '1', '2023-01-15 11:18:13', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复图文', null, '0', '', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:18:14', '1', '2023-01-15 11:26:07', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '文本', 't1', '97', 'click', null, null, null, null, 'text', '123', null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:18:14', '1', '2023-01-15 11:26:07', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '图片', 'pic', '97', 'click', null, null, null, null, 'image', '', 'r6ryvl6LrxBU0miaST4Y-pgFtUNLu1foMSAMkoOsrQrTZ8EtTMssBLfTtzP0dfjG', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pgFtUNLu1foMSAMkoOsrQrTZ8EtTMssBLfTtzP0dfjG.png', '', '', null, null, null, null, null, '1', '2023-01-15 19:18:14', '1', '2023-01-15 11:26:07', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '语音', 'v3', '97', 'click', null, null, null, null, 'voice', '', 'a6kOoewXIbX57gB0kCb_G0h41eeCLWXi-DiMGrPG1iQwjuxGoAoDZCqt6J7IrUrjYwTfa9dGyTJ7qbQ-8TlNrA', 'http://test.yudao.iocoder.cn/a6kOoewXIbX57gB0kCb_G0h41eeCLWXi-DiMGrPG1iQwjuxGoAoDZCqt6J7IrUrjYwTfa9dGyTJ7qbQ-8TlNrA.mp3', '', '', null, null, null, null, null, '1', '2023-01-15 19:18:14', '1', '2023-01-15 11:26:07', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '视频', 'o', '97', 'click', null, null, null, null, 'video', '', 'r6ryvl6LrxBU0miaST4Y-v2-X9sD87sdZ8qoWWgu9QgP2NEjlTvDJ47KfF2xhyiU', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-v2-X9sD87sdZ8qoWWgu9QgP2NEjlTvDJ47KfF2xhyiU.mp4', '我是视频', '我真的是视频', null, null, null, null, null, '1', '2023-01-15 19:18:14', '1', '2023-01-15 11:26:07', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '图文', 'wx', '97', 'click', null, null, null, null, 'news', '', null, null, '', '', null, null, '[{"title":"我是标题","description":null,"picUrl":"http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pIcmK-zAAId-9TGgy-DrSLhjVuWbuT3ZBjk9K1yQ0Dn.png","url":"http://mp.weixin.qq.com/s?__biz=MzA3NjM4MzQzOQ==&mid=2247483662&idx=1&sn=dadf5d7e9aa594b58666fb2013fdf215&chksm=9f6354aea814ddb8fde13b17a34acbe86987b5c3403c6bd47e1e94977f6988b62653f6ab55e6#rd"},{"title":"我是标题 2","description":null,"picUrl":"http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pIcmK-zAAId-9TGgy-DrSLhjVuWbuT3ZBjk9K1yQ0Dn.png","url":"http://mp.weixin.qq.com/s?__biz=MzA3NjM4MzQzOQ==&mid=2247483662&idx=2&sn=c8041e2fc639c07d73bbbb6f80cf1784&chksm=9f6354aea814ddb8f48d7b330252c0374878014feb45a8fd4c22aaa0483c062f20ba15463368#rd"}]', null, null, '1', '2023-01-15 19:18:14', '1', '2023-01-15 11:26:07', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '测试', null, '0', '', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:18:14', '1', '2023-01-15 11:26:07', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '跳转网页', null, '103', 'view', 'https://www.iocoder.cn', null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:18:14', '1', '2023-01-15 11:26:07', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复图文', null, '0', '', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:26:08', '1', '2023-01-15 11:33:57', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '文本', 't1', '105', 'click', null, null, null, null, 'text', '123', null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:26:08', '1', '2023-01-15 11:33:57', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '图片', 'pic', '105', 'click', null, null, null, null, 'image', '', 'r6ryvl6LrxBU0miaST4Y-pgFtUNLu1foMSAMkoOsrQrTZ8EtTMssBLfTtzP0dfjG', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pgFtUNLu1foMSAMkoOsrQrTZ8EtTMssBLfTtzP0dfjG.png', '', '', null, null, null, null, null, '1', '2023-01-15 19:26:08', '1', '2023-01-15 11:33:57', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '语音', 'v3', '105', 'click', null, null, null, null, 'voice', '', 'a6kOoewXIbX57gB0kCb_G0h41eeCLWXi-DiMGrPG1iQwjuxGoAoDZCqt6J7IrUrjYwTfa9dGyTJ7qbQ-8TlNrA', 'http://test.yudao.iocoder.cn/a6kOoewXIbX57gB0kCb_G0h41eeCLWXi-DiMGrPG1iQwjuxGoAoDZCqt6J7IrUrjYwTfa9dGyTJ7qbQ-8TlNrA.mp3', '', '', null, null, null, null, null, '1', '2023-01-15 19:26:08', '1', '2023-01-15 11:33:57', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '视频', 'o', '105', 'click', null, null, null, null, 'video', '', 'r6ryvl6LrxBU0miaST4Y-v2-X9sD87sdZ8qoWWgu9QgP2NEjlTvDJ47KfF2xhyiU', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-v2-X9sD87sdZ8qoWWgu9QgP2NEjlTvDJ47KfF2xhyiU.mp4', '我是视频', '我真的是视频', null, null, null, null, null, '1', '2023-01-15 19:26:08', '1', '2023-01-15 11:33:57', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '图文', 'wx', '105', 'click', null, null, null, null, 'news', '', null, null, '', '', null, null, '[{"title":"我是标题","description":null,"picUrl":"http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pIcmK-zAAId-9TGgy-DrSLhjVuWbuT3ZBjk9K1yQ0Dn.png","url":"http://mp.weixin.qq.com/s?__biz=MzA3NjM4MzQzOQ==&mid=2247483662&idx=1&sn=dadf5d7e9aa594b58666fb2013fdf215&chksm=9f6354aea814ddb8fde13b17a34acbe86987b5c3403c6bd47e1e94977f6988b62653f6ab55e6#rd"},{"title":"我是标题 2","description":null,"picUrl":"http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pIcmK-zAAId-9TGgy-DrSLhjVuWbuT3ZBjk9K1yQ0Dn.png","url":"http://mp.weixin.qq.com/s?__biz=MzA3NjM4MzQzOQ==&mid=2247483662&idx=2&sn=c8041e2fc639c07d73bbbb6f80cf1784&chksm=9f6354aea814ddb8f48d7b330252c0374878014feb45a8fd4c22aaa0483c062f20ba15463368#rd"}]', null, null, '1', '2023-01-15 19:26:08', '1', '2023-01-15 11:33:57', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '测试', null, '0', '', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:26:08', '1', '2023-01-15 11:33:57', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '跳转网页', null, '111', 'view', 'https://www.iocoder.cn', null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:26:08', '1', '2023-01-15 11:33:57', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '扫码回复', 'test_02', '111', 'scancode_waitmsg', null, null, null, null, 'text', '123', null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:26:08', '1', '2023-01-15 11:33:57', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复图文', null, '0', '', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:33:58', '1', '2023-01-15 11:44:54', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '文本', 't1', '114', 'click', null, null, null, null, 'text', '123', null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:33:58', '1', '2023-01-15 11:44:54', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '图片', 'pic', '114', 'click', null, null, null, null, 'image', '', 'r6ryvl6LrxBU0miaST4Y-pgFtUNLu1foMSAMkoOsrQrTZ8EtTMssBLfTtzP0dfjG', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pgFtUNLu1foMSAMkoOsrQrTZ8EtTMssBLfTtzP0dfjG.png', '', '', null, null, null, null, null, '1', '2023-01-15 19:33:58', '1', '2023-01-15 11:44:54', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '语音', 'v3', '114', 'click', null, null, null, null, 'voice', '', 'a6kOoewXIbX57gB0kCb_G0h41eeCLWXi-DiMGrPG1iQwjuxGoAoDZCqt6J7IrUrjYwTfa9dGyTJ7qbQ-8TlNrA', 'http://test.yudao.iocoder.cn/a6kOoewXIbX57gB0kCb_G0h41eeCLWXi-DiMGrPG1iQwjuxGoAoDZCqt6J7IrUrjYwTfa9dGyTJ7qbQ-8TlNrA.mp3', '', '', null, null, null, null, null, '1', '2023-01-15 19:33:58', '1', '2023-01-15 11:44:54', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '视频', 'o', '114', 'click', null, null, null, null, 'video', '', 'r6ryvl6LrxBU0miaST4Y-v2-X9sD87sdZ8qoWWgu9QgP2NEjlTvDJ47KfF2xhyiU', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-v2-X9sD87sdZ8qoWWgu9QgP2NEjlTvDJ47KfF2xhyiU.mp4', '我是视频', '我真的是视频', null, null, null, null, null, '1', '2023-01-15 19:33:58', '1', '2023-01-15 11:44:54', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '图文', 'wx', '114', 'click', null, null, null, null, 'news', '', null, null, '', '', null, null, '[{"title":"我是标题","description":null,"picUrl":"http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pIcmK-zAAId-9TGgy-DrSLhjVuWbuT3ZBjk9K1yQ0Dn.png","url":"http://mp.weixin.qq.com/s?__biz=MzA3NjM4MzQzOQ==&mid=2247483662&idx=1&sn=dadf5d7e9aa594b58666fb2013fdf215&chksm=9f6354aea814ddb8fde13b17a34acbe86987b5c3403c6bd47e1e94977f6988b62653f6ab55e6#rd"},{"title":"我是标题 2","description":null,"picUrl":"http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pIcmK-zAAId-9TGgy-DrSLhjVuWbuT3ZBjk9K1yQ0Dn.png","url":"http://mp.weixin.qq.com/s?__biz=MzA3NjM4MzQzOQ==&mid=2247483662&idx=2&sn=c8041e2fc639c07d73bbbb6f80cf1784&chksm=9f6354aea814ddb8f48d7b330252c0374878014feb45a8fd4c22aaa0483c062f20ba15463368#rd"}]', null, null, '1', '2023-01-15 19:33:58', '1', '2023-01-15 11:44:54', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '测试', null, '0', '', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:33:58', '1', '2023-01-15 11:44:54', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '跳转网页', null, '120', 'view', 'https://www.iocoder.cn', null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:33:58', '1', '2023-01-15 11:44:54', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '扫码回复', 'test_02', '120', 'scancode_waitmsg', null, null, null, null, 'text', '123', null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:33:58', '1', '2023-01-15 11:44:54', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '扫码直接回结果', '2344455', '120', 'scancode_push', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:33:58', '1', '2023-01-15 11:44:54', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复图文', null, '0', '', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:44:55', '1', '2023-01-15 11:52:04', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '文本', 't1', '124', 'click', null, null, null, null, 'text', '123', null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:44:55', '1', '2023-01-15 11:52:04', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '图片', 'pic', '124', 'click', null, null, null, null, 'image', '', 'r6ryvl6LrxBU0miaST4Y-pgFtUNLu1foMSAMkoOsrQrTZ8EtTMssBLfTtzP0dfjG', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pgFtUNLu1foMSAMkoOsrQrTZ8EtTMssBLfTtzP0dfjG.png', '', '', null, null, null, null, null, '1', '2023-01-15 19:44:55', '1', '2023-01-15 11:52:04', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '语音', 'v3', '124', 'click', null, null, null, null, 'voice', '', 'a6kOoewXIbX57gB0kCb_G0h41eeCLWXi-DiMGrPG1iQwjuxGoAoDZCqt6J7IrUrjYwTfa9dGyTJ7qbQ-8TlNrA', 'http://test.yudao.iocoder.cn/a6kOoewXIbX57gB0kCb_G0h41eeCLWXi-DiMGrPG1iQwjuxGoAoDZCqt6J7IrUrjYwTfa9dGyTJ7qbQ-8TlNrA.mp3', '', '', null, null, null, null, null, '1', '2023-01-15 19:44:55', '1', '2023-01-15 11:52:04', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '视频', 'o', '124', 'click', null, null, null, null, 'video', '', 'r6ryvl6LrxBU0miaST4Y-v2-X9sD87sdZ8qoWWgu9QgP2NEjlTvDJ47KfF2xhyiU', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-v2-X9sD87sdZ8qoWWgu9QgP2NEjlTvDJ47KfF2xhyiU.mp4', '我是视频', '我真的是视频', null, null, null, null, null, '1', '2023-01-15 19:44:55', '1', '2023-01-15 11:52:04', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '图文', 'wx', '124', 'click', null, null, null, null, 'news', '', null, null, '', '', null, null, '[{"title":"我是标题","description":null,"picUrl":"http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pIcmK-zAAId-9TGgy-DrSLhjVuWbuT3ZBjk9K1yQ0Dn.png","url":"http://mp.weixin.qq.com/s?__biz=MzA3NjM4MzQzOQ==&mid=2247483662&idx=1&sn=dadf5d7e9aa594b58666fb2013fdf215&chksm=9f6354aea814ddb8fde13b17a34acbe86987b5c3403c6bd47e1e94977f6988b62653f6ab55e6#rd"},{"title":"我是标题 2","description":null,"picUrl":"http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pIcmK-zAAId-9TGgy-DrSLhjVuWbuT3ZBjk9K1yQ0Dn.png","url":"http://mp.weixin.qq.com/s?__biz=MzA3NjM4MzQzOQ==&mid=2247483662&idx=2&sn=c8041e2fc639c07d73bbbb6f80cf1784&chksm=9f6354aea814ddb8f48d7b330252c0374878014feb45a8fd4c22aaa0483c062f20ba15463368#rd"}]', null, null, '1', '2023-01-15 19:44:55', '1', '2023-01-15 11:52:04', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '测试', null, '0', '', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:44:55', '1', '2023-01-15 11:52:04', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '跳转网页', null, '130', 'view', 'https://www.iocoder.cn', null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:44:55', '1', '2023-01-15 11:52:04', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '扫码回复', 'test_02', '130', 'scancode_waitmsg', null, null, null, null, 'text', '123', null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:44:55', '1', '2023-01-15 11:52:04', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '扫码直接回结果', '2344455', '130', 'scancode_push', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:44:55', '1', '2023-01-15 11:52:04', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '系统拍照', '0x0', '130', 'pic_sysphoto', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:44:55', '1', '2023-01-15 11:52:04', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '拍照或相册', '0x3', '130', 'pic_photo_or_album', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:44:55', '1', '2023-01-15 11:52:04', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '测试2', null, '0', '', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:44:55', '1', '2023-01-15 11:52:04', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '微信相册', 'ppp2222', '136', 'pic_weixin', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:44:55', '1', '2023-01-15 11:52:04', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '回复图文', null, '0', '', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:52:04', '1', '2023-01-15 13:20:22', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '文本', 't1', '138', 'click', null, null, null, null, 'text', '123', null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:52:04', '1', '2023-01-15 13:20:22', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '图片', 'pic', '138', 'click', null, null, null, null, 'image', '', 'r6ryvl6LrxBU0miaST4Y-pgFtUNLu1foMSAMkoOsrQrTZ8EtTMssBLfTtzP0dfjG', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pgFtUNLu1foMSAMkoOsrQrTZ8EtTMssBLfTtzP0dfjG.png', '', '', null, null, null, null, null, '1', '2023-01-15 19:52:04', '1', '2023-01-15 13:20:22', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '语音', 'v3', '138', 'click', null, null, null, null, 'voice', '', 'a6kOoewXIbX57gB0kCb_G0h41eeCLWXi-DiMGrPG1iQwjuxGoAoDZCqt6J7IrUrjYwTfa9dGyTJ7qbQ-8TlNrA', 'http://test.yudao.iocoder.cn/a6kOoewXIbX57gB0kCb_G0h41eeCLWXi-DiMGrPG1iQwjuxGoAoDZCqt6J7IrUrjYwTfa9dGyTJ7qbQ-8TlNrA.mp3', '', '', null, null, null, null, null, '1', '2023-01-15 19:52:04', '1', '2023-01-15 13:20:22', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '视频', 'o', '138', 'click', null, null, null, null, 'video', '', 'r6ryvl6LrxBU0miaST4Y-v2-X9sD87sdZ8qoWWgu9QgP2NEjlTvDJ47KfF2xhyiU', 'http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-v2-X9sD87sdZ8qoWWgu9QgP2NEjlTvDJ47KfF2xhyiU.mp4', '我是视频', '我真的是视频', null, null, null, null, null, '1', '2023-01-15 19:52:04', '1', '2023-01-15 13:20:22', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '图文', 'wx', '138', 'click', null, null, null, null, 'news', '', null, null, '', '', null, null, '[{"title":"我是标题","description":null,"picUrl":"http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pIcmK-zAAId-9TGgy-DrSLhjVuWbuT3ZBjk9K1yQ0Dn.png","url":"http://mp.weixin.qq.com/s?__biz=MzA3NjM4MzQzOQ==&mid=2247483662&idx=1&sn=dadf5d7e9aa594b58666fb2013fdf215&chksm=9f6354aea814ddb8fde13b17a34acbe86987b5c3403c6bd47e1e94977f6988b62653f6ab55e6#rd"},{"title":"我是标题 2","description":null,"picUrl":"http://test.yudao.iocoder.cn/r6ryvl6LrxBU0miaST4Y-pIcmK-zAAId-9TGgy-DrSLhjVuWbuT3ZBjk9K1yQ0Dn.png","url":"http://mp.weixin.qq.com/s?__biz=MzA3NjM4MzQzOQ==&mid=2247483662&idx=2&sn=c8041e2fc639c07d73bbbb6f80cf1784&chksm=9f6354aea814ddb8f48d7b330252c0374878014feb45a8fd4c22aaa0483c062f20ba15463368#rd"}]', null, null, '1', '2023-01-15 19:52:04', '1', '2023-01-15 13:20:22', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '测试', null, '0', '', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:52:04', '1', '2023-01-15 13:20:22', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '跳转网页', null, '144', 'view', 'https://www.iocoder.cn', null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:52:04', '1', '2023-01-15 13:20:22', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '扫码回复', 'test_02', '144', 'scancode_waitmsg', null, null, null, null, 'text', '123', null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:52:04', '1', '2023-01-15 13:20:22', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '扫码直接回结果', '2344455', '144', 'scancode_push', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:52:04', '1', '2023-01-15 13:20:22', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '系统拍照', '0x0', '144', 'pic_sysphoto', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:52:04', '1', '2023-01-15 13:20:22', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '拍照或相册', '0x3', '144', 'pic_photo_or_album', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:52:04', '1', '2023-01-15 13:20:22', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '测试2', null, '0', '', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:52:04', '1', '2023-01-15 13:20:22', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '微信相册', 'ppp2222', '150', 'pic_weixin', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:52:04', '1', '2023-01-15 13:20:22', true, 1);
INSERT INTO mp_menu (account_id, app_id, name, menu_key, parent_id, type, url, mini_program_app_id, mini_program_page_path, article_id, reply_message_type, reply_content, reply_media_id, reply_media_url, reply_title, reply_description, reply_thumb_media_id, reply_thumb_media_url, reply_articles, reply_music_url, reply_hq_music_url, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 'wx5b23ba7a5589ecbb', '选择地理位置', 'lll2', '150', 'location_select', null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, '1', '2023-01-15 19:52:04', '1', '2023-01-15 13:20:22', true, 1);
INSERT INTO mp_tag (tag_id, name, count, account_id, app_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (100, '测试标签啦', 0, 1, 'wx5b23ba7a5589ecbb', '1', '2023-01-01 20:33:28', '1', '2023-01-08 03:23:53', true, 1);
INSERT INTO mp_tag (tag_id, name, count, account_id, app_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, '测试', 0, 1, 'wx5b23ba7a5589ecbb', '1', '2023-01-01 20:33:28', '1', '2023-01-08 03:21:00', true, 1);
INSERT INTO mp_tag (tag_id, name, count, account_id, app_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (102, '搞起来', 0, 1, 'wx5b23ba7a5589ecbb', '1', '2023-01-01 20:33:28', '1', '2023-01-08 04:03:00', true, 1);
INSERT INTO mp_tag (tag_id, name, count, account_id, app_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, '星标组', 0, 4, 'wxf76c04807a79cd10', '1', '2025-11-11 21:29:27', '1', '2025-11-11 21:29:27', false, 1);
INSERT INTO mp_user (openid, union_id, subscribe_status, subscribe_time, nickname, head_image_url, unsubscribe_time, language, country, province, city, remark, tag_ids, account_id, app_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('oMcis2Pv1zIcRdkGTU_vXDfJ4gKo', null, 0, '2025-11-11 21:35:40', '', '', null, 'zh_CN', null, null, null, '', '', 4, 'wxf76c04807a79cd10', null, '2025-11-11 21:36:05', null, '2025-11-11 21:36:05', false, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('你好
', '{
  "answer": "根据公司现行政策，该问题暂无明确规定，建议咨询人力资源部确认",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-07-20 11:07:04', null, '2025-07-20 11:07:04', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('介绍一下入职的流程
', '{
  "answer": "入职流程分为几个主要步骤：1. 用人部门知悉新员工并确认入职日期；2. 人力资源部发放入职通知并与用人部门沟通工位；3. 综合服务部准备入职所需的各类文件和文具工作包；4. 新员工入职当天，人力资源部迎接新员工，进行基础入职引导，包括填写表格、证照复印扫描、发放办公文具等；5. 引导新员工至部门，介绍部门成员，熟悉办公环境；6. 第一天指定专人与新员工共同进餐；7. 劳动合同签订及社保、公积金转移；8. 试用期管理。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-07-20 11:08:29', null, '2025-07-20 11:08:29', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('试用期管理是什么
', '{
  "answer": "试用期管理是指公司为了加强用人部门与试用期员工的沟通，辅导新员工尽快融入团队，适应工作环境，明确工作职责，规范新员工的试用期自我评估及转正审批程序的一系列管理活动。其目的是确保新员工能够顺利过渡到正式员工，同时公司也能在此期间评估员工的工作表现和适应能力。",
  "referenced_files": [
    {
      "file_name": "试用期管理规定",
      "download_link": "无"
    }
  ],
  "form_structure": null
}', 1, '2025-07-20 14:51:10', null, '2025-07-20 14:51:10', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('要做哪些具体的工作
', '{
  "answer": "在试用期管理过程中，具体工作包括但不限于：1. 定期汇报销售进展，及时调整销售策略，确保达成销售目标；2. 积极参与销售团队协作，与其他部门合作，提供销售支持和服务；3. 主动与潜在客户和现有客户保持联系，了解他们的需求和问题，并提供满足其需求的解决方案；4. 虚心听取客户的反馈和建议，及时处理客户的投诉和问题；5. 建立并维护客户数据，确保客户信息的准确和及时更新；6. 积极主动参加公司组织的培训和学习活动，提高业务技能和专业知识；7. 在实际工作中不断积累经验和总结教训，提升解决问题和处理复杂情况的能力；8. 与同事和上级建立良好的合作关系，互相学习和促进。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-07-20 14:51:51', null, '2025-07-20 14:51:51', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('试用期具体要做哪些工作
', '{
  "answer": "根据公司政策，试用期员工需要完成以下具体工作：1. 熟悉公司业务，包括学习公司的产品和服务，与相关部门和同事沟通交流，定期汇报学习进展；2. 掌握销售技巧，参加销售培训，练习销售演示和提问技巧，总结经验教训；3. 达成销售目标，认真跟进销售线索和目标客户，拓展销售渠道，提高销售转化率；4. 建立良好的客户关系，主动与客户保持联系，处理客户反馈和投诉；5. 不断学习和成长，参加培训和学习活动，积累工作经验，提升个人能力。",
  "referenced_files": [
    {
      "file_name": "试用期目标责任书（样张）",
      "download_link": "无"
    }
  ],
  "form_structure": null
}', 1, '2025-07-20 14:53:42', null, '2025-07-20 14:53:42', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('有没有一般岗位的试用期工作介绍
', '{
  "answer": "根据公司政策，一般岗位的试用期工作主要包括以下几个方面：1. 熟悉公司文化和规章制度，快速融入团队；2. 了解并掌握岗位职责和业务流程，确保能够独立完成工作任务；3. 与直属上级和同事保持良好的沟通，及时反馈工作进展和遇到的问题；4. 参加公司组织的培训和学习活动，提升专业技能和业务能力；5. 根据岗位要求，完成试用期内的绩效目标或工作任务；6. 定期进行自我评估，接受公司的试用期考核。具体工作内容可能因岗位不同而有所差异，建议参考岗位说明书或咨询直属上级。",
  "referenced_files": [
    {
      "file_name": "试用期管理规定",
      "download_link": "无"
    },
    {
      "file_name": "试用期目标责任书（样张）",
      "download_link": "无"
    }
  ],
  "form_structure": null
}', 1, '2025-07-20 15:12:46', null, '2025-07-20 15:12:46', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('一般销售岗的岗位说明书有哪些？
', '{
  "answer": "一般销售岗的岗位说明书通常包括以下内容：1. 岗位名称：明确岗位的名称和级别；2. 岗位职责：详细列出销售岗位的主要职责，如开发新客户、维护现有客户关系、达成销售目标等；3. 任职资格：包括教育背景、工作经验、技能要求等；4. 工作条件：描述工作环境、工作时间、出差要求等；5. 绩效标准：明确销售目标和考核标准；6. 职业发展：提供岗位晋升路径和培训机会。具体内容可能因公司而异，建议参考公司提供的具体岗位说明书。",
  "referenced_files": [
    {
      "file_name": "销售岗位说明书模板",
      "download_link": "无"
    }
  ],
  "form_structure": {
    "fields": [
      {
        "name": "岗位名称",
        "type": "文本",
        "description": "销售岗位的名称和级别"
      },
      {
        "name": "岗位职责",
        "type": "文本",
        "description": "销售岗位的主要职责"
      },
      {
        "name": "任职资格",
        "type": "文本",
        "description": "教育背景、工作经验、技能要求等"
      },
      {
        "name": "工作条件",
        "type": "文本",
        "description": "工作环境、工作时间、出差要求等"
      },
      {
        "name": "绩效标准",
        "type": "文本",
        "description": "销售目标和考核标准"
      },
      {
        "name": "职业发展",
        "type": "文本",
        "description": "岗位晋升路径和培训机会"
      }
    ]
  }
}', 1, '2025-07-20 15:13:43', null, '2025-07-20 15:13:43', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('人力资源部的职责是什么
', '{
  "answer": "人力资源部的职责包括制定和完善新员工导师制度，对导师工作进行抽查，推动制度的深化；督促相关人员按规定时间完成相关计划、工作总结等，并负责文档的整理、存档工作；在导师辅导期满后，与导师所在部门负责人一起对导师工作绩效进行考核，将考核结果与导师奖励挂钩；负责导师的资格审查和入库流程；汇总编制公司年度/季度/月度人力需求，确定人员编制，制定年度招聘计划；分析公司岗位职责及人员任职资格，制订并完善职位说明书；决定招聘形式和渠道，设计面试选拔和测评方法，主持实施具体工作，提供录用建议；进行外部市场岗位薪酬水平调研，提供招聘岗位薪酬、福利建议；提供各类招聘数据统计及分析报表。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-06 10:11:48', null, '2025-08-06 10:11:48', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('杨德翌和刘德杨什么关系
', '{
  "answer": "杨德翌是刘德杨的弟弟",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-06 14:58:58', null, '2025-08-06 14:58:58', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('万绿湖有什么好玩的
', '{
  "answer": "根据公司现行政策，该问题暂无明确规定，建议咨询人力资源部确认",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-06 15:23:15', null, '2025-08-06 15:23:15', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('刘德杨去万绿湖干什么
', '{
  "answer": "2025年8月7日，刘德杨计划和爸爸、哥哥、弟弟去万绿湖玩。他们准备玩浆板、钓鱼、烧烤。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-06 15:23:31', null, '2025-08-06 15:23:31', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('杨德翌什么时候去万绿湖
', '{
  "answer": "2025年8月7日，杨德翌计划和刘德杨、爸爸、哥哥去万绿湖玩。他们准备玩浆板、钓鱼、烧烤。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-06 15:23:54', null, '2025-08-06 15:23:54', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('杨德翌的哥哥准备去哪里玩
', '{
  "answer": "2025年8月7日，杨德翌的哥哥刘德杨计划和爸爸、弟弟去万绿湖玩。他们准备玩浆板、钓鱼、烧烤。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-06 15:24:16', null, '2025-08-06 15:24:16', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('25年8月，万绿湖
', '{
  "answer": "2025年8月7日，刘德杨计划和爸爸、哥哥、弟弟去万绿湖玩。他们准备玩浆板、钓鱼、烧烤。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-06 15:24:39', null, '2025-08-06 15:24:39', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('乔杨', '{
  "answer": "乔杨指乔杨咨询顾问有限公司，是中国最早、最专注于创新创业领域的HR解决方案与服务机构，致力于帮助高成长性公司发展。服务包括SHR™（人才管理运营服务）、VHR™（组织管理升级咨询）和课程类产品，覆盖初创期和成长期企业。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-25 14:41:47', null, '2025-08-25 14:41:47', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('乔杨', '{
  "answer": "乔杨指乔杨咨询顾问有限公司，是中国最早、最专注于创新创业领域的HR解决方案与服务机构，致力于帮助高成长性的公司走得更快速、更稳定、更顺利。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-25 14:41:49', null, '2025-08-25 14:41:49', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('乔杨', '{
  "answer": "乔杨指乔杨咨询顾问有限公司，是中国最早、最专注于创新创业领域的HR解决方案与服务机构，致力于帮助高成长性公司发展。服务包括SHR™（人才管理运营服务）、VHR™（组织管理升级咨询）和课程类产品，覆盖初创期和成长期企业。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-25 14:41:56', null, '2025-08-25 14:41:56', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('乔杨', '{
  "answer": "乔杨指乔杨咨询顾问有限公司，是中国最早、最专注于创新创业领域的HR解决方案与服务机构，致力于帮助高成长性的公司走得更快速、更稳定、更顺利。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-25 14:42:00', null, '2025-08-25 14:42:00', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('乔杨', '{
  "answer": "乔杨指乔杨咨询顾问有限公司，是中国最早、最专注于创新创业领域的HR解决方案与服务机构，致力于帮助高成长性公司发展。服务包括SHR™（人才管理运营服务）、VHR™（组织管理升级咨询）和课程类产品，覆盖初创期和成长期企业。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-25 14:42:05', null, '2025-08-25 14:42:05', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('乔杨', '{
  "answer": "乔杨指乔杨咨询顾问有限公司，是中国最早、最专注于创新创业领域的HR解决方案与服务机构，致力于帮助高成长性的公司走得更快速、更稳定、更顺利。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-25 14:42:09', null, '2025-08-25 14:42:09', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('乔杨', '{
  "answer": "乔杨指乔杨咨询顾问有限公司，是中国最早、最专注于创新创业领域的HR解决方案与服务机构，致力于帮助高成长性公司发展。服务包括SHR™（人才管理运营服务）、VHR™（组织管理升级咨询）和课程类产品，覆盖初创期和成长期企业。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-25 14:42:16', null, '2025-08-25 14:42:16', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('乔杨', '{
  "answer": "乔杨指乔杨咨询顾问有限公司，是中国最早、最专注于创新创业领域的HR解决方案与服务机构，致力于帮助高成长性的公司走得更快速、更稳定、更顺利。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-25 14:42:21', null, '2025-08-25 14:42:21', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('乔杨', '{
  "answer": "乔杨指乔杨咨询顾问有限公司，是中国最早、最专注于创新创业领域的HR解决方案与服务机构，致力于帮助高成长性公司发展。服务包括SHR™（人才管理运营服务）、VHR™（组织管理升级咨询）和课程类产品，覆盖初创期和成长期企业。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-25 14:42:26', null, '2025-08-25 14:42:26', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('乔杨', '{
  "answer": "乔杨指乔杨咨询顾问有限公司，是中国最早、最专注于创新创业领域的HR解决方案与服务机构，致力于帮助高成长性公司发展。服务包括SHR™（人才管理运营服务）、VHR™（组织管理升级咨询）和课程类产品，覆盖初创期和成长期企业。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-25 14:43:31', null, '2025-08-25 14:43:31', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('乔杨', '{
  "answer": "乔杨指乔杨咨询顾问有限公司，是中国最早、最专注于创新创业领域的HR解决方案与服务机构，致力于帮助高成长性公司发展。服务包括SHR™（人才管理运营服务）、VHR™（组织管理升级咨询）和课程类产品，覆盖初创期和成长期企业。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-25 14:43:36', null, '2025-08-25 14:43:36', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('乔杨', '{
  "answer": "乔杨指乔杨咨询顾问有限公司，是中国最早、最专注于创新创业领域的HR解决方案与服务机构，致力于帮助高成长性公司发展。服务包括SHR™（人才管理运营服务）、VHR™（组织管理升级咨询）和课程类产品，覆盖初创期和成长期企业。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-25 14:43:42', null, '2025-08-25 14:43:42', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('乔杨', '{
  "answer": "乔杨指乔杨咨询顾问有限公司，是中国最早、最专注于创新创业领域的HR解决方案与服务机构，致力于帮助高成长性公司发展。服务包括SHR™（人才管理运营服务）、VHR™（组织管理升级咨询）和课程类产品，覆盖初创期和成长期企业。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-25 14:43:46', null, '2025-08-25 14:43:46', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('乔杨', '{
  "answer": "乔杨指乔杨咨询顾问有限公司，是中国最早、最专注于创新创业领域的HR解决方案与服务机构，致力于帮助高成长性公司发展。服务包括SHR™（人才管理运营服务）、VHR™（组织管理升级咨询）和课程类产品，覆盖初创期和成长期企业。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-25 14:43:51', null, '2025-08-25 14:43:51', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('乔杨', '{
  "answer": "乔杨指乔杨咨询顾问有限公司，是中国最早、最专注于创新创业领域的HR解决方案与服务机构，致力于帮助高成长性公司发展。服务包括SHR™（人才管理运营服务）、VHR™（组织管理升级咨询）和课程类产品，覆盖初创期和成长期企业。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-25 14:43:57', null, '2025-08-25 14:43:57', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('乔杨', '{
  "answer": "乔杨指乔杨咨询顾问有限公司，是中国最早、最专注于创新创业领域的HR解决方案与服务机构，致力于帮助高成长性公司发展。服务包括SHR™（人才管理运营服务）、VHR™（组织管理升级咨询）和课程类产品，覆盖初创期和成长期企业。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-25 14:44:01', null, '2025-08-25 14:44:01', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('乔杨', '{
  "answer": "乔杨指乔杨咨询顾问有限公司，是中国最早、最专注于创新创业领域的HR解决方案与服务机构，致力于帮助高成长性公司发展。服务包括SHR™（人才管理运营服务）、VHR™（组织管理升级咨询）和课程类产品，覆盖初创期和成长期企业。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-25 14:44:06', null, '2025-08-25 14:44:06', 0, 1);
INSERT INTO pelegant_qa_record (question, answer, user_id, create_time, updater, update_time, deleted, tenant_id) VALUES ('乔杨', '{
  "answer": "乔杨指乔杨咨询顾问有限公司，是中国最早、最专注于创新创业领域的HR解决方案与服务机构，致力于帮助高成长性公司发展。服务包括SHR™（人才管理运营服务）、VHR™（组织管理升级咨询）和课程类产品，覆盖初创期和成长期企业。",
  "referenced_files": [],
  "form_structure": null
}', 1, '2025-08-25 14:44:12', null, '2025-08-25 14:44:12', 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (4, 1, 1, 'PENDING', '2026-01-24 13:17:16', null, null, '测试投递', 'system', '2026-01-24 13:17:16', null, null, 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (11, 6, 1, 'PENDING', '2026-01-24 13:28:06', null, null, '测试投递功能', 'system', '2026-01-24 13:28:06', null, null, 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (12, 15, 1, 'CANCELLED', '2026-01-24 15:41:11', null, null, null, 'system', '2026-01-24 15:41:11', 'system', '2026-01-25 10:55:38', 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (12, 12, 1, 'PENDING', '2026-01-24 20:17:48', null, null, null, 'system', '2026-01-24 20:17:48', null, null, 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (19, 15, 1, 'CANCELLED', '2026-01-25 11:01:43', null, null, null, 'system', '2026-01-25 11:01:43', 'system', '2026-01-25 14:50:23', 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (19, 7, 1, 'PENDING', '2026-01-25 11:02:06', null, null, null, 'system', '2026-01-25 11:02:06', null, null, 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (20, 15, 1, 'ACCEPTED', '2026-01-25 14:13:37', null, null, null, 'system', '2026-01-25 14:13:37', 'system', '2026-01-25 09:13:25', 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (20, 14, 1, 'ACCEPTED', '2026-01-25 14:14:04', null, null, null, 'system', '2026-01-25 14:14:04', 'system', '2026-01-25 09:13:25', 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (22, 15, 1, 'PENDING', '2026-01-25 20:27:55', null, null, null, 'system', '2026-01-25 20:27:55', null, null, 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (22, 12, 1, 'PENDING', '2026-01-25 20:28:37', null, null, null, 'system', '2026-01-25 20:28:37', null, null, 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (31, 15, 1, 'PENDING', '2026-02-15 12:57:45', null, null, null, 'system', '2026-02-15 12:57:45', null, '2026-03-12 14:40:54', 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (3, 12, 72, 'PENDING', '2026-02-15 17:37:33', null, null, null, 'system', '2026-02-15 17:37:33', 'system', '2026-03-12 14:41:11', 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (3, 15, 60, 'CANCELLED', '2026-02-15 17:38:03', null, null, null, 'system', '2026-02-15 17:38:03', 'system', '2026-02-15 17:38:58', 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (3, 14, 63, 'PENDING', '2026-02-15 17:38:08', null, null, null, 'system', '2026-02-15 17:38:08', 'system', '2026-03-14 04:37:44', 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (32, 14, 73, 'PENDING', '2026-03-12 22:46:39', null, null, null, 'system', '2026-03-12 22:46:39', null, null, 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (33, 14, 74, 'REVIEWING', '2026-03-14 09:53:45', '2026-03-14 14:35:45', null, null, 'system', '2026-03-14 09:53:45', 'system', '2026-03-14 14:35:45', 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (36, 21, 75, 'PENDING', '2026-03-14 11:28:54', null, null, null, 'system', '2026-03-14 11:28:54', null, null, 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (36, 23, 75, 'PENDING', '2026-03-14 11:29:01', null, null, null, 'system', '2026-03-14 11:29:01', null, null, 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (36, 30, 75, 'PENDING', '2026-03-14 11:29:08', null, null, null, 'system', '2026-03-14 11:29:08', null, null, 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (36, 36, 75, 'PENDING', '2026-03-14 11:29:15', null, null, null, 'system', '2026-03-14 11:29:15', null, null, 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (35, 14, 76, 'ACCEPTED', '2026-03-14 11:57:08', null, null, null, 'system', '2026-03-14 11:57:08', 'system', '2026-03-14 14:30:19', 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (3, 21, 63, 'PENDING', '2026-03-14 12:24:55', null, null, null, 'system', '2026-03-14 12:24:55', null, null, 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (63, 21, 83, 'PENDING', '2026-03-14 15:34:32', null, null, null, 'system', '2026-03-14 15:34:32', null, null, 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (63, 14, 83, 'PENDING', '2026-03-14 15:34:51', null, null, null, 'system', '2026-03-14 15:34:51', null, null, 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (73, 127, 99, 'ACCEPTED', '2026-03-14 18:26:28', null, null, null, 'system', '2026-03-14 18:26:28', 'system', '2026-03-14 18:28:04', 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (73, 124, 99, 'REVIEWING', '2026-03-14 18:26:34', '2026-03-14 18:28:17', null, null, 'system', '2026-03-14 18:26:34', 'system', '2026-03-14 18:28:17', 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (75, 39, 100, 'PENDING', '2026-03-15 13:26:21', null, null, null, 'system', '2026-03-15 13:08:53', 'system', '2026-03-15 13:26:12', 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (75, 126, 100, 'PENDING', '2026-03-15 13:26:32', null, null, null, 'system', '2026-03-15 13:26:32', null, null, 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (75, 125, 100, 'PENDING', '2026-03-15 13:26:41', null, null, null, 'system', '2026-03-15 13:26:41', null, null, 0, 1);
INSERT INTO recruit_application (user_id, job_id, resume_id, status, apply_time, review_time, interview_time, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (76, 127, 100, 'PENDING', '2026-03-15 13:33:54', null, null, null, 'system', '2026-03-15 13:33:54', null, null, 0, 1);
INSERT INTO recruit_binding_attempt (user_id, company_id, binding_code, attempt_result, fail_reason, ip_address, device_id, creator, create_time) VALUES (87, 18, '779252', 1, null, '192.168.31.170', 'HONOR_MTN-AN00', 'system', '2026-03-21 13:47:24');
INSERT INTO recruit_binding_attempt (user_id, company_id, binding_code, attempt_result, fail_reason, ip_address, device_id, creator, create_time) VALUES (88, 14, '599059', 1, null, '192.168.31.170', 'HONOR_MTN-AN00', 'system', '2026-03-21 13:48:23');
INSERT INTO recruit_binding_attempt (user_id, company_id, binding_code, attempt_result, fail_reason, ip_address, device_id, creator, create_time) VALUES (89, null, '599059', 0, 'CODE_NOT_FOUND', '192.168.31.170', 'HONOR_MTN-AN00', 'system', '2026-03-21 14:00:52');
INSERT INTO recruit_binding_attempt (user_id, company_id, binding_code, attempt_result, fail_reason, ip_address, device_id, creator, create_time) VALUES (89, 18, '206758', 1, null, '192.168.31.170', 'HONOR_MTN-AN00', 'system', '2026-03-21 14:01:08');
INSERT INTO recruit_company_binding_code (company_id, binding_code, code_version, status, expire_time, last_used_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (14, '334154', 2, 1, null, '2026-03-21 13:48:23', null, '2026-03-17 23:45:34', 'system', '2026-03-21 05:48:22', 0, 1);
INSERT INTO recruit_company_binding_code (company_id, binding_code, code_version, status, expire_time, last_used_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (18, '879860', 3, 1, null, '2026-03-21 14:01:08', 'system', '2026-03-21 11:55:10', 'system', '2026-03-21 06:01:08', 0, 1);
INSERT INTO recruit_company_info (company_name, established_date, company_intro, core_advantages, work_location, area_id, detail_address, resume_email, contact_info, industry, industry_id, company_size, company_size_id, creator, create_time, updater, update_time, deleted, tenant_id, company_products, founding_team_background, work_atmosphere, other_notes) VALUES ('深圳市卓力能技术有限公司(ALD Group Limited)', '2009-1-1', '全球领先的专注电子雾化技术研究和应用的国家高新技术企业，业务涵盖尼古丁电子雾化设备(ENDS)、医疗健康雾化设备(IMV)及加热不燃烧设备(HnB Device)等多个领域', '国家高新技术企业，CNAS资质认证，电子雾化行业团体标准起草单位，研发投入占营收10%以上，拥有超300人研发团队，350+技术专利，与国内外知名高校和研究院所开展技术合作', '深圳市', 440300, null, 'abc@def.com', 'jo', null, null, null, null, 'system', '2025-11-02 17:32:01', null, '2025-11-02 17:32:01', 0, 1, null, null, null, null);
INSERT INTO recruit_company_info (company_name, established_date, company_intro, core_advantages, work_location, area_id, detail_address, resume_email, contact_info, industry, industry_id, company_size, company_size_id, creator, create_time, updater, update_time, deleted, tenant_id, company_products, founding_team_background, work_atmosphere, other_notes) VALUES ('测试科技有限公司', '2020-1-1', '一家专注于人工智能技术研发的创新企业', '技术领先，团队优秀，市场前景广阔', '北京市', 110100, null, 'hr@test.com', '张经理', null, null, null, null, 'system', '2025-11-02 17:32:45', null, '2025-11-02 17:32:45', 0, 1, null, null, null, null);
INSERT INTO recruit_company_info (company_name, established_date, company_intro, core_advantages, work_location, area_id, detail_address, resume_email, contact_info, industry, industry_id, company_size, company_size_id, creator, create_time, updater, update_time, deleted, tenant_id, company_products, founding_team_background, work_atmosphere, other_notes) VALUES ('深圳市卓力能技术有限公司(ALD Group Limited)', '2009年', '全球领先的专注电子雾化技术研究和应用的国家高新技术企业，业务涵盖尼古丁电子雾化设备(ENDS)、医疗健康雾化设备(IMV)及加热不燃烧设备(HnB Device)等多个领域', '国家高新技术企业，CNAS资质认证，电子雾化行业团体标准起草单位，研发投入占营收10%以上，拥有超300人研发团队，350+技术专利，与国内外知名高校和研究院所开展技术合作', '深圳市', 440300, null, '11111', '1111', null, null, null, null, 'system', '2025-11-02 17:35:24', null, '2025-11-02 17:35:24', 0, 1, null, null, null, null);
INSERT INTO recruit_company_info (company_name, established_date, company_intro, core_advantages, work_location, area_id, detail_address, resume_email, contact_info, industry, industry_id, company_size, company_size_id, creator, create_time, updater, update_time, deleted, tenant_id, company_products, founding_team_background, work_atmosphere, other_notes) VALUES ('深圳市卓力能技术有限公司（ALD Group Limited）', '2009年', '全球领先的专注电子雾化技术研究和应用的国家高新技术企业，业务涵盖尼古丁电子雾化设备（ENDS）、医疗健康雾化设备（IMV）及加热不燃烧设备（HnB Device）等多个领域。', '国家高新技术企业，CNAS资质认证；专注研发，年研发投入超营收10%；自有300+人研发团队，拥有900+技术专利；全球领先的电子雾化技术平台；与国内外知名高校、研究院所及跨国烟草公司战略合作；深圳市500强企业，行业排名前三。', '深圳', 440300, null, 'abc@aa.com', '1111111', null, null, null, null, 'system', '2025-11-02 17:36:52', null, '2025-11-02 17:36:52', 0, 1, null, null, null, null);
INSERT INTO recruit_company_info (company_name, established_date, company_intro, core_advantages, work_location, area_id, detail_address, resume_email, contact_info, industry, industry_id, company_size, company_size_id, creator, create_time, updater, update_time, deleted, tenant_id, company_products, founding_team_background, work_atmosphere, other_notes) VALUES ('芯洲科技（SCT）', '2020-11-02', '芯洲科技（SCT）是一家聚焦于高性能电源管理集成电路产品研发、设计与销售的芯片设计公司。公司拥有独立自主知识产权和丰富的IP积累，致力于功率转换、功率控制和功率保护的核心技术，提供有商业竞争力的模拟电源芯片解决方案和服务，致力于为世界节能降耗，共创绿色低碳新生活。', '国家高新技术企业、北京中关村高端芯片前沿企业、北京市专精特新中小企业、北京专精特新”小巨人”等荣誉；已完成B轮融资，投资股东包括著名投资方高瓴资本等，战略投资方包括汇川、中芯国际等；创始及核心研发、管理团队来自世界顶级半导体设计公司；已建立企业信息系统和高效协同管理基础', '北京望京、深圳科技园、成都、杭州', 110100, '望京、深圳科技园、成都、杭州', 'aa@abc.com', 'aaaa', '制造业', 6, '50-100人', 2, 'system', '2025-11-02 20:32:37', null, '2025-11-16 14:17:42', 0, 1, null, null, null, null);
INSERT INTO recruit_company_info (company_name, established_date, company_intro, core_advantages, work_location, area_id, detail_address, resume_email, contact_info, industry, industry_id, company_size, company_size_id, creator, create_time, updater, update_time, deleted, tenant_id, company_products, founding_team_background, work_atmosphere, other_notes) VALUES ('腾讯', '2000-11-01', '公司简介ffaaaa', '核心优势', '深圳南山', 440305, '南山', '10000@qq.com', '10000', 'IT/互联网', 1, '100-500人', 3, 'system', '2025-11-16 15:01:09', null, null, 0, 1, null, null, null, null);
INSERT INTO recruit_company_info (company_name, established_date, company_intro, core_advantages, work_location, area_id, detail_address, resume_email, contact_info, industry, industry_id, company_size, company_size_id, creator, create_time, updater, update_time, deleted, tenant_id, company_products, founding_team_background, work_atmosphere, other_notes) VALUES ('深圳市赢赛创新科技有限公司', '2024-03-01', '深圳市赢赛创新科技有限公司是一家专注于人工智能领域的创新型企业。我们致力于通过前沿的 AI 技术，为客户提供智能化、高效化和个性化的软硬件解决方案。 公司拥有一支由资深工程师和行业专家组成的优秀团队，我们秉持着创新、卓越和合作的理念，不断探索 AI 技术应用落地的无限可能。 我们的 AI 产品为个人用户带来了更加便捷、智能的生活体验。我们注重与用户的沟通和合作，深入了解他们的需求和痛点，为其提供定制化的解决方案，公司将始终坚持创新精神，不断推动 AI 技术的发展和应用，为消费者创造更大的价值，为社会的进步贡献力量。', '', '广东省深圳市南山区高发科技园西路方大城-3号楼1304室', 440305, '高发科技园西路方大城-3号楼1304室', 'hr@wintechinno.com', ' Nicky  15012956139', '制造业', 6, null, null, 'system', '2025-11-23 11:06:18', null, '2025-11-23 11:14:06', 0, 1, 'AI智能眼镜', '一线大厂背景，市场➕产品➕研发', '扁平化管理，开放好沟通/用户至上，诚信正直，追求极致', '');
INSERT INTO recruit_company_info (company_name, established_date, company_intro, core_advantages, work_location, area_id, detail_address, resume_email, contact_info, industry, industry_id, company_size, company_size_id, creator, create_time, updater, update_time, deleted, tenant_id, company_products, founding_team_background, work_atmosphere, other_notes) VALUES ('深圳市溯脑科技有限责任公司', '成立时间2018/12/21
工商注册时间2025年3月13日', '溯脑科技是一家以脑机接口技术为核心，专注于非侵入式脑机接口设备的研发以及商业化的高科技企业。历经13年的研发，自研第三代高精度脑电采集硬件BrainTrace凭借”超小型化”、”闭环干预”、”多模态同步”三大技术优势，在全球竞品中性能领先、体积最小、重量仅为竞品的数分之一。搭载AI算法实现癫痫预测、睡眠监测等功能，并具备高可解释性。核心算法、硬件、脑电采集系统与柔性电极材料均为自主研发。BrainTrace的核心团队由顶尖科研人才与连续创业者组成，在脑机接口、医学AI及临床转化领域具备深厚积累。团队已类似申请专利20余项，发表论文100+篇，研发第三代脑电采集设备及AI癫痫诊断系统，并与粤港澳大湾区6家顶尖医疗机构深度合作。', '', '北京市 / 北京市 / 东城区 区设立职场', 110100, '东城区设立职场', 'aa@abc.com.cn', '18802810482', '医疗/健康', 5, '1-50人', 1, 'system', '2025-11-23 11:24:35', 'system', '2026-03-21 13:42:36', 0, 1, '', '陈润禧 联合创始人兼CEO，曾获”全球学生创业者大奖中国区20强” “医学人工智能创新企业奖”等荣誉，具备丰富的跨领域创业经验，专注于技术创新与商业转化；
陈世雄 首席科学家，博士，深圳市级人才，南山区领航人才及深圳市高层次专业人才，拥有在脑机接口领域拥有13年的开发研究经验，发表SCI/EI论文110余篇，授权专利20余项。', '整体年轻，希望95后，有冲劲有干劲，聪明灵活', '');
INSERT INTO recruit_company_info (company_name, established_date, company_intro, core_advantages, work_location, area_id, detail_address, resume_email, contact_info, industry, industry_id, company_size, company_size_id, creator, create_time, updater, update_time, deleted, tenant_id, company_products, founding_team_background, work_atmosphere, other_notes) VALUES ('测试公司1', null, null, null, null, null, null, null, null, 'IT/互联网', 1, '小于50人', 1, 'system', '2025-12-13 13:18:52', 'system', '2026-03-01 14:40:42', 0, 1, null, null, null, null);
INSERT INTO recruit_company_info (company_name, established_date, company_intro, core_advantages, work_location, area_id, detail_address, resume_email, contact_info, industry, industry_id, company_size, company_size_id, creator, create_time, updater, update_time, deleted, tenant_id, company_products, founding_team_background, work_atmosphere, other_notes) VALUES ('深圳市赢赛创新科技有限公司', '2024-03-01', '深圳市赢赛创新科技有限公司是一家专注于人工智能领域的创新型企业。我们致力于通过前沿的 AI 技术，为客户提供智能化、高效化和个性化的软硬件解决方案。 公司拥有一支由资深工程师和行业专家组成的优秀团队，我们秉持着创新、卓越和合作的理念，不断探索 AI 技术应用落地的无限可能。 我们的 AI 产品为个人用户带来了更加便捷、智能的生活体验。我们注重与用户的沟通和合作，深入了解他们的需求和痛点，为其提供定制化的解决方案，公司将始终坚持创新精神，不断推动 AI 技术的发展和应用，为消费者创造更大的价值，为社会的进步贡献力量。', null, '广东省深圳市南山区高发科技园西路方大城-3号楼1304室', 440305, '高发科技园西路方大城-3号楼1304室', 'hr@wintechinno.com', ' Nicky  15012956139', null, null, null, null, 'system', '2025-11-23 11:24:35', null, '2025-11-23 11:24:35', 0, 1, 'AI智能眼镜', '一线大厂背景，市场➕产品➕研发', '扁平化管理，开放好沟通/用户至上，诚信正直，追求极致', null);
INSERT INTO recruit_company_info (company_name, established_date, company_intro, core_advantages, work_location, area_id, detail_address, resume_email, contact_info, industry, industry_id, company_size, company_size_id, creator, create_time, updater, update_time, deleted, tenant_id, company_products, founding_team_background, work_atmosphere, other_notes) VALUES ('深圳市赢赛创新科技有限公司', '2024-03-01', '深圳市赢赛创新科技有限公司是一家专注于人工智能领域的创新型企业。我们致力于通过前沿的 AI 技术，为客户提供智能化、高效化和个性化的软硬件解决方案。 公司拥有一支由资深工程师和行业专家组成的优秀团队，我们秉持着创新、卓越和合作的理念，不断探索 AI 技术应用落地的无限可能。 我们的 AI 产品为个人用户带来了更加便捷、智能的生活体验。我们注重与用户的沟通和合作，深入了解他们的需求和痛点，为其提供定制化的解决方案，公司将始终坚持创新精神，不断推动 AI 技术的发展和应用，为消费者创造更大的价值，为社会的进步贡献力量。', null, '广东省深圳市南山区高发科技园西路方大城-3号楼1304室', 440305, '高发科技园西路方大城-3号楼1304室', 'hr@wintechinno.com', ' Nicky  15012956139', null, null, null, null, 'system', '2025-11-23 11:24:35', null, '2025-11-23 11:24:35', 0, 1, 'AI智能眼镜', '一线大厂背景，市场➕产品➕研发', '扁平化管理，开放好沟通/用户至上，诚信正直，追求极致', null);
INSERT INTO recruit_company_info (company_name, established_date, company_intro, core_advantages, work_location, area_id, detail_address, resume_email, contact_info, industry, industry_id, company_size, company_size_id, creator, create_time, updater, update_time, deleted, tenant_id, company_products, founding_team_background, work_atmosphere, other_notes) VALUES ('深圳市赢赛创新科技有限公司', '2024-03-01', '深圳市赢赛创新科技有限公司是一家专注于人工智能领域的创新型企业。我们致力于通过前沿的 AI 技术，为客户提供智能化、高效化和个性化的软硬件解决方案。 公司拥有一支由资深工程师和行业专家组成的优秀团队，我们秉持着创新、卓越和合作的理念，不断探索 AI 技术应用落地的无限可能。 我们的 AI 产品为个人用户带来了更加便捷、智能的生活体验。我们注重与用户的沟通和合作，深入了解他们的需求和痛点，为其提供定制化的解决方案，公司将始终坚持创新精神，不断推动 AI 技术的发展和应用，为消费者创造更大的价值，为社会的进步贡献力量。', null, '广东省深圳市南山区高发科技园西路方大城-3号楼1304室', 440305, '高发科技园西路方大城-3号楼1304室', 'hr@wintechinno.com', ' Nicky  15012956139', null, null, null, null, 'system', '2026-01-03 14:36:21', null, '2026-01-03 14:36:21', 0, 1, 'AI智能眼镜', '一线大厂背景，市场➕产品➕研发', '扁平化管理，开放好沟通/用户至上，诚信正直，追求极致', null);
INSERT INTO recruit_company_info (company_name, established_date, company_intro, core_advantages, work_location, area_id, detail_address, resume_email, contact_info, industry, industry_id, company_size, company_size_id, creator, create_time, updater, update_time, deleted, tenant_id, company_products, founding_team_background, work_atmosphere, other_notes) VALUES ('深圳市赢赛创新科技有限公司', '2024-03-01', '深圳市赢赛创新科技有限公司是一家专注于人工智能领域的创新型企业。我们致力于通过前沿的 AI 技术，为客户提供智能化、高效化和个性化的软硬件解决方案。 公司拥有一支由资深工程师和行业专家组成的优秀团队，我们秉持着创新、卓越和合作的理念，不断探索 AI 技术应用落地的无限可能。 我们的 AI 产品为个人用户带来了更加便捷、智能的生活体验。我们注重与用户的沟通和合作，深入了解他们的需求和痛点，为其提供定制化的解决方案，公司将始终坚持创新精神，不断推动 AI 技术的发展和应用，为消费者创造更大的价值，为社会的进步贡献力量。', null, '广东省深圳市南山区高发科技园西路方大城-3号楼1304室', 440305, '高发科技园西路方大城-3号楼1304室', 'hr@wintechinno.com', ' Nicky  15012956139', '制造业', 6, '50-100人', 2, 'system', '2026-01-03 14:36:34', 'system', '2026-02-23 22:52:11', 0, 1, 'AI智能眼镜', '一线大厂背景，市场➕产品➕研发', '扁平化管理，开放好沟通/用户至上，诚信正直，追求极致', null);
INSERT INTO recruit_company_info (company_name, established_date, company_intro, core_advantages, work_location, area_id, detail_address, resume_email, contact_info, industry, industry_id, company_size, company_size_id, creator, create_time, updater, update_time, deleted, tenant_id, company_products, founding_team_background, work_atmosphere, other_notes) VALUES ('测试迁移公司', '2025-01-01', '这是一个测试公司，用于验证迁移功能', null, '北京', 110100, null, 'hr@test.com', '张经理 13800138000', null, null, null, null, 'system', '2026-01-18 12:07:38', null, null, 0, null, null, null, null, null);
INSERT INTO recruit_company_info (company_name, established_date, company_intro, core_advantages, work_location, area_id, detail_address, resume_email, contact_info, industry, industry_id, company_size, company_size_id, creator, create_time, updater, update_time, deleted, tenant_id, company_products, founding_team_background, work_atmosphere, other_notes) VALUES ('测试Jackson公司', '2025-02-01', '测试Jackson注解功能', null, '上海', 310100, null, 'hr@jackson.com', '李经理 13900139000', null, null, null, null, 'system', '2026-01-18 12:16:11', null, null, 0, null, null, null, null, null);
INSERT INTO recruit_company_info (company_name, established_date, company_intro, core_advantages, work_location, area_id, detail_address, resume_email, contact_info, industry, industry_id, company_size, company_size_id, creator, create_time, updater, update_time, deleted, tenant_id, company_products, founding_team_background, work_atmosphere, other_notes) VALUES ('fff', '2026-03-12', '', '', '河北省 / 石家庄市 / 唐山市 / 秦皇岛市 / 山海关区', 130303, '山海关区', 'fff@abc.com', 'ssss', '医疗/健康', 5, '100-500人', 3, 'system', '2026-03-12 23:58:02', '1', '2026-03-15 04:50:23', 1, 1, '', '', '', '');
INSERT INTO recruit_company_info (company_name, established_date, company_intro, core_advantages, work_location, area_id, detail_address, resume_email, contact_info, industry, industry_id, company_size, company_size_id, creator, create_time, updater, update_time, deleted, tenant_id, company_products, founding_team_background, work_atmosphere, other_notes) VALUES ('sss', '2000-01-01', '', null, 'fff', null, 'fff', 'aaa@aaa.com.cn', '18938999392', '其他', 10, '1-50人', 1, '微信用户', '2026-03-21 11:55:10', null, null, 0, 1, null, null, null, null);
INSERT INTO recruit_company_llm_standardize (company_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, '{
  "公司分析": {
    "公司概况": "成立于2009年的国家高新技术企业，全球领先的电子雾化技术研究和应用公司，研发投入占营收10%以上，拥有超300人研发团队和350+技术专利。",
    "行业定位": "电子雾化技术行业，业务涵盖尼古丁电子雾化设备(ENDS)、医疗健康雾化设备(IMV)及加热不燃烧设备(HnB Device)等多个细分领域，是行业团体标准起草单位。",
    "发展阶段": "成熟期",
    "技术方向": "电子雾化技术、医疗健康雾化技术、加热不燃烧技术、雾化器设计与制造、电池管理、流体力学、热力学、材料科学。",
    "产品特点": "专注于雾化技术的多领域应用，产品线覆盖消费电子与医疗健康，注重技术创新与专利布局，与高校及研究院所合作紧密。"
  },
  "研发需求分析": {
    "核心技术栈": [
      "电子工程",
      "嵌入式系统",
      "流体力学与热力学仿真",
      "材料科学（特别是雾化芯材料）",
      "电池管理与电源电路设计",
      "医疗设备相关法规与标准",
      "自动化生产与精密制造",
      "传感器技术",
      "无线通信技术（如蓝牙）"
    ],
    "研发重点": [
      "新型雾化技术研发",
      "医疗雾化设备的精准给药与安全性",
      "加热不燃烧设备的口感与减害平衡",
      "产品小型化、智能化与用户体验提升",
      "符合国际国内法规的产品开发",
      "生产工艺优化与自动化"
    ],
    "技术挑战": [
      "雾化效率与稳定性的持续提升",
      "有害物质控制与安全性验证",
      "医疗雾化设备的精准度与可靠性",
      "多材料兼容性与寿命测试",
      "应对全球不同市场的法规合规要求",
      "核心技术专利的布局与规避"
    ],
    "创新方向": [
      "下一代雾化技术（如超声波雾化）",
      "智能雾化设备（IoT、数据追踪）",
      "个性化医疗雾化解决方案",
      "环保与可降解材料应用",
      "人工智能在雾化控制与用户体验优化中的应用"
    ]
  },
  "匹配人才画像": {
    "理想人才类型": "具备扎实的工程理论基础和丰富的产品开发经验，能深度理解雾化技术原理，并能在严格法规框架下进行创新的研发工程师或科学家。",
    "核心技能要求": [
      "电子雾化器或类似精密流体设备的设计与开发经验",
      "嵌入式系统开发（MCU编程、驱动开发）",
      "CAD/CAE仿真能力（流体、热、结构）",
      "熟悉医疗或消费电子产品的开发流程与质量体系",
      "材料测试与选型能力",
      "硬件电路设计与调试"
    ],
    "经验背景偏好": [
      "有电子烟、医疗雾化、吸入式给药设备、小家电或精密仪器研发经验",
      "参与过从概念到量产的全流程产品开发",
      "有国内外知名企业或高校研究所研发背景",
      "有专利撰写或技术标准参与经验者优先"
    ],
    "软技能要求": [
      "严谨的工程思维与问题解决能力",
      "强烈的质量与安全意识",
      "良好的跨部门沟通与协作能力",
      "创新能力与学习能力",
      "对技术细节有执着追求"
    ],
    "文化适配度": "适应技术驱动、注重研发投入、追求卓越和合规性的企业文化，能与高校及研究机构有效合作，具备团队精神和持续学习态度。"
  },
  "人才规格描述": {
    "学历要求": "硕士及以上学历，特别优秀的本科生可考虑",
    "工作经验": "3年以上相关领域产品研发经验，高级职位要求5-8年或以上",
    "技术深度": "要求在特定技术领域（如流体、电子、材料）有深入理解和实践经验，能独立解决复杂技术问题。",
    "项目经验": "至少完整参与过1-2个成功量产的项目，熟悉产品开发全生命周期。",
    "团队协作": "具备良好的团队协作精神，能领导或参与跨职能项目团队，有效沟通。"
  },
  "岗位匹配建议": {
    "推荐岗位": [
      "电子雾化研发工程师",
      "结构设计工程师（流体/热设计方向）",
      "嵌入式软件工程师",
      "硬件开发工程师（电源/射频）",
      "材料研发工程师",
      "医疗设备研发工程师",
      "仿真分析工程师",
      "高级科学家（雾化技术）"
    ],
    "技能优先级": [
      "领域经验（雾化/医疗设备）",
      "核心工程能力（仿真、设计、编程）",
      "系统思维与问题解决",
      "法规与标准知识",
      "创新能力"
    ],
    "成长路径": "从具体模块开发到系统架构设计，或从技术专家向技术管理（项目经理、技术总监）发展，有机会参与前沿技术研究和行业标准制定。",
    "发展空间": "在快速发展的雾化技术领域有广阔的技术纵深和管理宽度发展空间，可成为行业技术专家或领军人物，公司研发投入大，支持长期技术积累。"
  },
  "竞争力分析": {
    "人才吸引力": "高。作为行业龙头和国家高新企业，技术领先，研发投入大，项目前沿，对技术人才有较强吸引力。",
    "薪资竞争力": "推测具有竞争力（基于其行业地位和研发投入），具体需参照市场水平。",
    "技术氛围": "浓厚。拥有大规模研发团队、CNAS认证实验室、与高校合作，注重技术创新和专利。",
    "创新环境": "良好。研发投入占比高，参与标准制定，业务覆盖多领域，为技术创新提供应用场景和资源支持。"
  },
  "招聘策略建议": {
    "招聘渠道": [
      "行业技术论坛与展会",
      "专业招聘网站（侧重工程师类）",
      "高校及研究所合作招聘（硕博）",
      "内部推荐",
      "猎头（针对高端人才）"
    ],
    "面试重点": [
      "技术深度与项目经验细节考察",
      "解决实际工程问题的思路",
      "对雾化技术原理和行业趋势的理解",
      "质量意识与合规性思维",
      "团队协作与沟通能力"
    ],
    "评估标准": [
      "技术能力与经验匹配度",
      "项目成果与贡献",
      "学习能力与创新潜力",
      "文化契合度与职业稳定性",
      "对行业和公司的认同感"
    ],
    "入职引导": "应提供系统的产品与技术培训，介绍公司严格的质量与安全体系，安排资深员工作为导师，并尽快让其参与实际项目，了解公司研发流程与合作模式。"
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-02T18:43:55.984163",
    "data_source": "company_id",
    "analysis_version": "1.0",
    "analysis_type": "company_talent_matching"
  }
}', '1.0', '2025-12-02 18:43:56', 'system', '2025-11-30 12:59:00', null, '2025-12-02 18:43:56', 0, null);
INSERT INTO recruit_company_llm_standardize (company_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (5, '{
  "公司分析": {
    "公司概况": "芯洲科技（SCT）成立于2020年，是一家专注于高性能电源管理集成电路（PMIC）研发、设计与销售的芯片设计公司，拥有独立自主知识产权和丰富的IP积累。公司规模50-100人，在北京、深圳、成都、杭州设有办公地点，已完成B轮融资，投资方包括高瓴资本、汇川技术、中芯国际等。",
    "行业定位": "半导体/集成电路设计行业，专注于模拟芯片中的电源管理芯片（PMIC）细分领域，致力于为各类电子设备提供高效、可靠的电源解决方案。",
    "发展阶段": "成长阶段。公司成立约3年，已完成B轮融资，获得多项国家级和北京市级资质认证（如国家高新技术企业、专精特新“小巨人”），正处于技术产品化、市场拓展和团队扩张的关键时期。",
    "技术方向": "专注于功率转换、功率控制和功率保护三大核心技术方向，致力于高性能模拟电源芯片的研发。",
    "产品特点": "提供有商业竞争力的模拟电源芯片解决方案，核心价值在于高性能、高可靠性及节能降耗，服务于绿色低碳的产业目标。"
  },
  "研发需求分析": {
    "核心技术栈": [
      "模拟集成电路设计",
      "电源管理芯片（PMIC）设计",
      "功率半导体器件",
      "BCD工艺",
      "芯片版图设计",
      "信号完整性分析",
      "热设计与可靠性分析",
      "芯片测试与验证"
    ],
    "研发重点": [
      "高性能DC-DC转换器",
      "AC-DC控制器",
      "电池管理芯片",
      "功率驱动芯片",
      "芯片级功率保护电路",
      "提升电源转换效率与功率密度"
    ],
    "技术挑战": [
      "在先进工艺节点（可能涉及BCD等）上实现高性能、高可靠性的模拟电路设计",
      "解决高功率密度下的热管理和电磁干扰（EMI）问题",
      "优化芯片成本与性能的平衡以保持商业竞争力",
      "构建完整且高效的芯片测试与可靠性验证体系"
    ],
    "创新方向": [
      "面向新能源汽车、工业控制、数据中心、消费电子等应用的高效电源解决方案",
      "基于新工艺、新材料的功率器件与电路设计创新",
      "智能化、可配置的电源管理芯片",
      "系统级电源架构优化与芯片集成"
    ]
  },
  "匹配人才画像": {
    "理想人才类型": "具备扎实模拟电路基础，专注于电源管理芯片领域，有从设计到流片、测试全流程经验，能解决复杂工程问题，并对高性能、高可靠性设计有追求的工程师。",
    "核心技能要求": [
      "深厚的模拟电路设计基础（运放、基准源、比较器等）",
      "精通至少一种主流EDA工具（如Cadence Virtuoso, Spectre）",
      "熟悉电源管理芯片架构与关键模块设计（如PWM控制器、LDO、Gate Driver）",
      "具备芯片版图设计及后仿真能力，了解DFM规则",
      "熟悉芯片测试流程、测试板设计及数据分析",
      "了解半导体工艺（如CMOS, BCD）及其对电路性能的影响"
    ],
    "经验背景偏好": [
      "有国内外知名半导体设计公司（如TI, ADI, MPS, 矽力杰等）工作经验者优先",
      "有成功流片并量产电源管理芯片项目经验",
      "有新能源汽车、工业电源、服务器/数据中心等高压、大电流应用场景芯片开发经验者更佳",
      "团队核心成员来自世界顶级半导体公司，偏好有类似背景或技术水准的人才"
    ],
    "软技能要求": [
      "强烈的责任心和严谨的工作态度",
      "出色的分析和解决复杂问题的能力",
      "良好的团队沟通与协作精神",
      "快速学习能力和创新意识",
      "能够适应创业公司快节奏、多任务的工作环境"
    ],
    "文化适配度": "需要认同公司“为世界节能降耗”的使命，适应技术驱动、注重实干、高效协同的创业团队文化，能与来自顶级公司的核心团队进行高水平技术对话与合作。"
  },
  "人才规格描述": {
    "学历要求": "硕士及以上学历，微电子、集成电路、电子工程等相关专业。对于经验特别丰富的资深工程师，可放宽至优秀本科。",
    "工作经验": "初级工程师：1-3年相关经验；中级工程师：3-5年；高级/专家工程师：5年以上，并有成功流片经验。",
    "技术深度": "要求深入理解模拟电路原理，能独立完成关键模块或子系统的设计、仿真和验证，对系统级问题和芯片最终性能负责。",
    "项目经验": "至少完整参与过1个以上芯片设计到测试的全流程，有量产经验者价值极高。有应对设计挑战（如低功耗、高精度、高可靠性）的实际案例。",
    "团队协作": "需具备良好的文档习惯和代码/设计版本管理意识，能清晰表达设计思路和问题，积极参与设计评审，与版图工程师、测试工程师等紧密合作。"
  },
  "岗位匹配建议": {
    "推荐岗位": [
      "模拟集成电路设计工程师",
      "电源管理芯片设计工程师",
      "模拟版图设计工程师",
      "芯片应用工程师（AE）",
      "芯片测试与验证工程师",
      "系统架构工程师（电源方向）"
    ],
    "技能优先级": [
      "模拟电路设计与仿真能力",
      "电源管理芯片专业知识与项目经验",
      "芯片全流程理解与实践经验",
      "问题调试与解决能力",
      "团队协作与沟通能力"
    ],
    "成长路径": "从模块设计者逐步成长为子系统或芯片负责人，技术路径可向设计专家、架构师发展，管理路径可向项目经理、技术总监发展。",
    "发展空间": "公司处于快速成长期，技术骨干有较大机会参与核心产品开发，承担关键职责，并随着公司发展获得重要的职位晋升和股权激励机会。"
  },
  "竞争力分析": {
    "人才吸引力": "较高。赛道前景好（国产替代、绿色能源），技术团队背景强，拥有知名资本背书，为人才提供参与前沿项目、快速成长及分享公司成长红利（如期权）的机会。",
    "薪资竞争力": "预计处于市场中上水平。作为获得知名风投的成长型科技公司，能够提供有竞争力的薪资包（工资+奖金+期权），对于关键人才会更具吸引力。",
    "技术氛围": "预计较好。核心团队来自世界顶级公司，技术起点高，注重知识产权和IP积累，有利于形成严谨、专业、追求极致的技术氛围。",
    "创新环境": "积极。公司聚焦于高性能和商业竞争力，在明确的功率芯片技术方向上鼓励创新以解决实际应用挑战，并已建立高效协同的管理基础支持创新活动。"
  },
  "招聘策略建议": {
    "招聘渠道": [
      "专业招聘网站（猎聘、脉脉）",
      "半导体行业垂直社区和论坛",
      "高校微电子/集成电路相关院系招聘（储备人才）",
      "内部推荐（利用核心团队人脉）",
      "行业技术峰会与展会"
    ],
    "面试重点": [
      "深入考察模拟电路基础知识和电源芯片专业知识",
      "详细追问过往项目经历、承担角色、解决的具体技术难题及量化成果",
      "进行电路设计、仿真分析相关的技术笔试或上机考核",
      "评估其技术热情、学习能力和文化契合度"
    ],
    "评估标准": [
      "技术基本功的扎实程度",
      "项目经验的深度、广度和真实性",
      "解决复杂工程问题的思维逻辑与实践能力",
      "与现有技术团队的协作互补性",
      "对行业和公司发展的认同感"
    ],
    "入职引导": "应安排技术导师（Mentor）制，系统介绍公司技术平台、设计流程和规范，快速融入项目组。组织技术分享会，促进新老员工技术交流，加速其对公司核心技术理解与贡献。"
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-06T15:06:05.129842",
    "data_source": "company_id",
    "analysis_version": "1.0",
    "analysis_type": "company_talent_matching"
  }
}', '1.0', '2025-12-06 15:06:05', 'system', '2025-12-06 15:06:05', null, '2025-12-06 15:06:05', 0, null);
INSERT INTO recruit_company_llm_standardize (company_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (9, '{
  "公司分析": {
    "公司概况": "深圳市溯脑科技有限责任公司成立于2018年12月，是一家专注于非侵入式脑机接口设备研发与商业化的高科技企业。公司规模1-50人，核心团队由顶尖科研人才与连续创业者组成，拥有13年研发积累，已申请专利20余项，发表论文100余篇，并与粤港澳大湾区6家顶尖医疗机构深度合作。",
    "行业定位": "医疗科技行业，具体为脑机接口（BCI）与医学人工智能领域，专注于高精度脑电采集硬件及AI辅助诊断系统的研发与商业化。",
    "发展阶段": "成长阶段。公司已推出第三代自研产品，拥有核心技术积累和临床合作基础，正处于产品迭代与市场拓展期。",
    "技术方向": "非侵入式脑机接口技术、高精度脑电信号采集与处理、医学AI算法（癫痫预测、睡眠监测等）、多模态信号同步、柔性电极材料、闭环干预系统。",
    "产品特点": "核心产品BrainTrace脑电采集硬件具有“超小型化”、“闭环干预”、“多模态同步”三大技术优势，全球竞品中性能领先、体积最小、重量轻；搭载高可解释性AI算法，实现癫痫预测、睡眠监测等功能；核心算法、硬件、采集系统与柔性电极材料均为自主研发。"
  },
  "研发需求分析": {
    "核心技术栈": [
      "脑电信号处理",
      "机器学习/深度学习",
      "嵌入式系统开发",
      "硬件设计与集成",
      "生物医学信号分析",
      "材料科学（柔性电极）",
      "多模态数据融合",
      "闭环控制系统"
    ],
    "研发重点": [
      "高精度脑电采集硬件迭代",
      "AI诊断算法优化与验证",
      "多模态数据同步技术",
      "柔性电极材料研发",
      "临床数据采集与分析",
      "产品小型化与功耗优化"
    ],
    "技术挑战": [
      "脑电信号信噪比提升",
      "AI算法在临床场景的鲁棒性与可解释性",
      "硬件在超小型化下的性能稳定性",
      "多模态数据实时同步与融合",
      "临床转化与合规性要求"
    ],
    "创新方向": [
      "下一代更微型化、高性能的脑电采集设备",
      "新型AI辅助诊断与干预算法",
      "脑机接口在更多医疗场景的应用探索",
      "云端脑电数据分析平台",
      "与临床工作流深度集成的解决方案"
    ]
  },
  "匹配人才画像": {
    "理想人才类型": "具备扎实理论基础和强烈工程实践能力的复合型研发人才，对脑机接口或医疗科技有浓厚兴趣，能适应快速迭代的创业环境，兼具创新思维和解决实际问题的能力。",
    "核心技能要求": [
      "信号处理（尤其脑电/生物信号）",
      "Python/C++/MATLAB编程",
      "机器学习/深度学习框架",
      "嵌入式开发（ARM， FPGA等）",
      "硬件电路设计",
      "数据分析和算法建模",
      "临床研究或医疗器械开发经验"
    ],
    "经验背景偏好": [
      "生物医学工程、电子工程、计算机科学、神经科学等相关专业背景",
      "有脑机接口、医疗影像、可穿戴设备、生物信号处理等项目经验",
      "熟悉医疗器械研发流程或相关法规者优先",
      "有学术论文或专利产出经验"
    ],
    "软技能要求": [
      "快速学习能力",
      "团队协作精神",
      "沟通表达能力",
      "解决问题的韧性",
      "创新思维",
      "对细节的关注"
    ],
    "文化适配度": "需适应年轻、有冲劲、有干劲、聪明灵活的工作氛围，偏好95后，能够拥抱变化，积极主动，愿意在创业公司中承担多角色任务。"
  },
  "人才规格描述": {
    "学历要求": "硕士及以上学历为主，特别优秀的本科生也可考虑，专业需高度相关。",
    "工作经验": "应届生至5年经验均可，更看重项目经验和实际能力。资深岗位可能需要5年以上相关领域研发经验。",
    "技术深度": "需要在至少一个核心领域（如信号处理、AI算法、硬件设计）有深入理解和实践经验，并对交叉领域有足够的知识广度。",
    "项目经验": "拥有完整的项目开发经验，从问题定义、方案设计、实现到测试验证。有实际产品落地或临床合作经验者尤佳。",
    "团队协作": "必须具备良好的团队协作能力，能够与硬件、软件、算法、临床等不同背景的同事有效沟通，共同推进项目。"
  },
  "岗位匹配建议": {
    "推荐岗位": [
      "脑电算法工程师",
      "机器学习算法工程师",
      "嵌入式软件工程师",
      "硬件工程师（模拟/数字电路）",
      "生物医学信号处理工程师",
      "系统集成工程师",
      "临床数据科学家"
    ],
    "技能优先级": [
      "脑电/生物信号处理专业知识",
      "编程与算法实现能力",
      "硬件或嵌入式系统技能",
      "跨学科知识融合能力",
      "临床或产品化思维"
    ],
    "成长路径": "从参与具体模块研发开始，逐步负责更复杂的子系统或整机功能，有机会向技术专家、项目负责人或团队管理者方向发展。",
    "发展空间": "在快速成长的脑机接口赛道，有机会深度参与前沿技术研发和产品从实验室到临床的全过程，技术成长和职业发展空间大。"
  },
  "竞争力分析": {
    "人才吸引力": "较高。公司处于前沿的脑机接口赛道，技术有独创性，产品已迭代至第三代并有临床合作基础，对追求技术挑战和医疗 impact 的人才吸引力强。",
    "薪资竞争力": "未知，但作为高科技创业公司，可能提供有竞争力的薪资加上股权激励，以吸引顶尖人才。",
    "技术氛围": "浓厚。由首席科学家领衔，团队研发积累深厚（论文、专利），专注于核心技术自主研发，技术驱动特征明显。",
    "创新环境": "优越。公司鼓励创新，拥有从硬件、算法到材料的全栈研发能力，并与顶尖医疗机构合作，为创新提供临床验证场景。"
  },
  "招聘策略建议": {
    "招聘渠道": [
      "高校招聘（重点瞄准生物医学工程、电子、计算机等专业顶尖院校）",
      "专业技术社区和论坛",
      "行业会议和学术研讨会",
      "内部推荐",
      "猎头（针对资深岗位）"
    ],
    "面试重点": [
      "技术基础深度与广度",
      "项目经验细节与贡献",
      "解决复杂技术问题的思路",
      "对脑机接口和医疗应用的理解与热情",
      "团队协作与沟通能力"
    ],
    "评估标准": [
      "技术能力匹配度",
      "项目经验相关性",
      "学习能力与成长潜力",
      "文化契合度（冲劲、灵活性）",
      "职业稳定性与长期发展意向"
    ],
    "入职引导": "应提供系统的技术培训和产品知识导入，安排资深员工作为导师，快速融入项目团队，并明确初期工作目标和成长期望。"
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-14T18:07:00.401052",
    "data_source": "company_id",
    "analysis_version": "1.0",
    "analysis_type": "company_talent_matching"
  }
}', '1.0', '2025-12-14 18:07:00', 'system', '2025-12-14 18:07:00', null, '2025-12-14 18:07:00', 0, null);
INSERT INTO recruit_company_llm_standardize (company_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (8, '{
  "公司分析": {
    "公司概况": "深圳市赢赛创新科技有限公司成立于2024年3月，是一家专注于人工智能领域的创新型企业，致力于通过AI技术提供智能化、高效化、个性化的软硬件解决方案。公司位于深圳南山区科技园，团队由资深工程师和行业专家组成，秉持创新、卓越、合作的理念。",
    "行业定位": "制造业（具体为AI硬件产品制造与解决方案提供），专注于人工智能技术应用落地。",
    "发展阶段": "初创期（成立时间短，产品明确但团队和规模待发展）。",
    "技术方向": "人工智能（AI）、软硬件一体化、智能穿戴设备、个性化解决方案。",
    "产品特点": "主打AI智能眼镜，强调便捷、智能的用户体验，注重用户需求挖掘和定制化解决方案。"
  },
  "研发需求分析": {
    "核心技术栈": [
      "人工智能/机器学习",
      "嵌入式系统开发",
      "计算机视觉",
      "传感器融合",
      "移动端/嵌入式操作系统",
      "硬件驱动开发",
      "无线通信技术",
      "云平台对接"
    ],
    "研发重点": [
      "AI智能眼镜的算法优化与集成",
      "软硬件一体化系统开发",
      "用户体验与交互设计",
      "产品小型化与低功耗设计",
      "定制化解决方案开发"
    ],
    "技术挑战": [
      "AI算法在边缘设备上的部署与优化",
      "硬件资源受限下的性能与功耗平衡",
      "多传感器数据融合与实时处理",
      "产品的小型化、轻量化与耐用性设计",
      "个性化需求的快速技术响应与实现"
    ],
    "创新方向": [
      "AI与可穿戴设备的深度结合",
      "新型人机交互方式探索",
      "基于用户数据的个性化智能服务",
      "AIoT生态构建"
    ]
  },
  "匹配人才画像": {
    "理想人才类型": "具备软硬件全栈能力、注重产品落地、对AI+硬件有浓厚兴趣和实践经验的创新型工程师或算法专家。",
    "核心技能要求": [
      "扎实的编程基础（C/C++/Python）",
      "嵌入式系统开发经验",
      "AI/机器学习算法基础与应用经验",
      "计算机视觉或语音识别相关经验",
      "硬件原理与接口知识",
      "系统调试与优化能力"
    ],
    "经验背景偏好": [
      "有智能穿戴、物联网、消费电子类产品开发经验",
      "一线大厂或知名硬件公司背景",
      "参与过从0到1的产品研发项目",
      "具备软硬件协同开发经验"
    ],
    "软技能要求": [
      "强烈的创新意识和探索精神",
      "优秀的沟通与协作能力",
      "用户导向思维",
      "快速学习与适应能力",
      "追求极致的产品态度",
      "诚信正直"
    ],
    "文化适配度": "高度适配扁平化管理、开放沟通、用户至上、追求极致、诚信正直的团队文化，能适应初创公司的快节奏和不确定性。"
  },
  "人才规格描述": {
    "学历要求": "本科及以上学历，计算机、电子工程、自动化、人工智能等相关专业优先。",
    "工作经验": "2-5年相关领域工作经验，特别优秀的应届生或1年经验者也可考虑（针对初级岗位）。",
    "技术深度": "要求在某一技术领域（如嵌入式、AI算法、CV）有扎实基础和项目实践经验，同时对相关领域有广泛了解。",
    "项目经验": "至少完整参与过一个以上的智能硬件或AI产品项目，有解决实际技术难题的经验。",
    "团队协作": "具备良好的团队合作精神，能跨职能（硬件、软件、算法、产品）高效沟通协作。"
  },
  "岗位匹配建议": {
    "推荐岗位": [
      "嵌入式软件工程师",
      "AI算法工程师（CV/NLP方向）",
      "硬件工程师（射频/基带/结构）",
      "Android/iOS系统开发工程师",
      "软件测试工程师（软硬件结合）",
      "系统架构师"
    ],
    "技能优先级": [
      "软硬件结合能力",
      "AI算法应用能力",
      "嵌入式开发经验",
      "产品思维与解决问题能力",
      "编程基础"
    ],
    "成长路径": "技术专家路径或技术管理路径。在初创公司有机会深度参与产品全生命周期，快速成长为技术骨干或项目负责人。",
    "发展空间": "发展空间大。公司处于初创期，技术骨干有機會主导技术方向，参与核心产品决策，伴随公司成长获得显著的职业发展与回报。"
  },
  "竞争力分析": {
    "人才吸引力": "中等偏上。AI+硬件是热门方向，产品具体（智能眼镜），技术挑战性强，对技术人才有吸引力。但公司初创，品牌知名度低，存在一定风险。",
    "薪资竞争力": "未知（数据未提供）。推测可能依靠股权/期权、项目奖金、技术挑战性和成长空间来弥补现金薪酬上可能与大厂的差距。",
    "技术氛围": "推测较好。团队有一线大厂背景，扁平化管理，开放沟通，注重创新和追求极致，有利于技术交流和成长。",
    "创新环境": "高。公司定位就是创新型企业，产品属于前沿领域，工作氛围鼓励探索，为技术人员提供了良好的创新土壤。"
  },
  "招聘策略建议": {
    "招聘渠道": [
      "技术社区/论坛（如CSDN、GitHub、知乎）",
      "垂直招聘平台（拉勾、BOSS直聘）",
      "内部推荐（尤其是一线大厂人脉）",
      "高校招聘（针对基础扎实的应届生）",
      "行业技术大会/沙龙"
    ],
    "面试重点": [
      "过往项目深度（技术细节、难点、个人贡献）",
      "动手实践能力（编程测试、方案设计）",
      "技术广度与学习能力",
      "产品思维与解决问题思路",
      "文化价值观匹配度（沟通方式、工作态度）"
    ],
    "评估标准": [
      "技术硬实力（代码、算法、系统设计）",
      "项目经验与成果",
      "学习潜力与创新能力",
      "沟通协作能力",
      "对公司和产品的热情与认同"
    ],
    "入职引导": "应提供清晰的产品和技术架构介绍，安排资深员工作为导师，快速融入项目，鼓励参与跨部门讨论，明确初期工作目标和挑战。"
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-14T18:10:32.481760",
    "data_source": "company_id",
    "analysis_version": "1.0",
    "analysis_type": "company_talent_matching"
  }
}', '1.0', '2025-12-14 18:10:32', 'system', '2025-12-14 18:10:32', null, '2025-12-14 18:10:32', 0, null);
INSERT INTO recruit_company_llm_standardize (company_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, '{
  "公司分析": {
    "公司概况": "测试科技有限公司成立于2020年，是一家专注于人工智能技术研发的创新企业，总部位于北京市。公司强调技术领先、团队优秀和市场前景广阔。",
    "行业定位": "人工智能技术研发行业",
    "发展阶段": "初创期（成立约3-5年）",
    "技术方向": "人工智能技术",
    "产品特点": "专注于人工智能技术的研发与创新"
  },
  "研发需求分析": {
    "核心技术栈": [
      "人工智能",
      "机器学习",
      "深度学习",
      "相关算法与框架"
    ],
    "研发重点": [
      "人工智能核心技术研发",
      "算法优化与创新",
      "技术产品化探索"
    ],
    "技术挑战": [
      "保持技术领先性",
      "实现技术到产品的有效转化",
      "在竞争激烈的AI市场中构建技术壁垒"
    ],
    "创新方向": [
      "人工智能前沿技术探索",
      "行业应用解决方案创新"
    ]
  },
  "匹配人才画像": {
    "理想人才类型": "具备扎实AI理论基础和较强工程实践能力的技术创新型人才，能够适应初创公司的快节奏和高要求。",
    "核心技能要求": [
      "机器学习/深度学习算法",
      "Python编程",
      "TensorFlow/PyTorch等主流框架",
      "数据处理与分析",
      "模型训练与优化"
    ],
    "经验背景偏好": [
      "人工智能、计算机科学、数学等相关专业背景",
      "有AI项目或研究经验",
      "对技术有热情，乐于探索"
    ],
    "软技能要求": [
      "学习能力强",
      "团队协作精神",
      "沟通能力",
      "解决问题能力",
      "抗压能力"
    ],
    "文化适配度": "适应技术驱动、创新导向、快速变化的初创公司文化，认同技术领先和团队优秀的价值观。"
  },
  "人才规格描述": {
    "学历要求": "本科及以上，硕士优先（人工智能、计算机等相关专业）",
    "工作经验": "1-3年相关经验，优秀应届生亦可考虑",
    "技术深度": "深入理解至少一个AI细分领域（如CV、NLP、推荐系统等），具备扎实的算法和工程基础。",
    "项目经验": "有完整的AI项目开发经验，能从问题定义、数据准备、模型训练到部署上线参与全流程。",
    "团队协作": "具备良好的团队合作意识，能有效与同事沟通协作，共同推进项目。"
  },
  "岗位匹配建议": {
    "推荐岗位": [
      "机器学习算法工程师",
      "AI研发工程师",
      "深度学习工程师",
      "算法研究员（初级）"
    ],
    "技能优先级": [
      "算法理解与实现能力",
      "编程与工程能力",
      "数据处理能力",
      "学习与创新能力"
    ],
    "成长路径": "从参与具体模块开发到独立负责项目或技术方向，技术与管理双通道发展。",
    "发展空间": "在快速发展的AI领域和初创公司中，有广阔的技术成长和职位晋升空间，可能成为未来技术骨干。"
  },
  "竞争力分析": {
    "人才吸引力": "中等偏上。专注于前沿AI技术，对技术人才有吸引力；但作为初创公司，在品牌和稳定性上可能不及大厂。",
    "薪资竞争力": "需提供有竞争力的薪资和期权激励以吸引优秀人才，具体取决于公司融资和发展状况。",
    "技术氛围": "预计技术氛围浓厚，强调技术领先，有利于技术人员成长。",
    "创新环境": "创新环境较好，作为专注于研发的创新企业，鼓励技术探索和创新。"
  },
  "招聘策略建议": {
    "招聘渠道": [
      "技术社区和论坛（如GitHub、知乎、专业社群）",
      "高校招聘（针对应届生和实习生）",
      "招聘网站（BOSS直聘、拉勾等）",
      "内部推荐"
    ],
    "面试重点": [
      "算法与编码能力",
      "机器学习基础知识的深度",
      "项目经验与技术细节",
      "解决问题的思路",
      "学习能力和技术热情"
    ],
    "评估标准": [
      "技术扎实度",
      "工程实践能力",
      "潜力与学习能力",
      "文化契合度"
    ],
    "入职引导": "提供系统的技术入职培训，安排导师指导，快速融入项目团队和技术栈。"
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-22T22:30:49.559450",
    "data_source": "company_id",
    "analysis_version": "1.0",
    "analysis_type": "company_talent_matching"
  }
}', '1.0', '2025-12-22 22:30:50', 'system', '2025-12-22 22:30:50', null, '2025-12-22 22:30:50', 0, null);
INSERT INTO recruit_company_llm_standardize (company_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (3, '{
  "公司分析": {
    "公司概况": "成立于2009年的国家高新技术企业，全球领先的电子雾化技术研究和应用公司，研发投入占营收10%以上，拥有超300人研发团队和350+技术专利，与国内外高校及研究院所有技术合作。",
    "行业定位": "电子雾化技术行业，业务涵盖尼古丁电子雾化设备(ENDS)、医疗健康雾化设备(IMV)及加热不燃烧设备(HnB Device)等多个细分领域，是行业团体标准起草单位。",
    "发展阶段": "成熟期",
    "技术方向": "电子雾化技术、医疗健康雾化技术、加热不燃烧技术、雾化材料、电化学、流体力学、热管理、精密制造、自动化控制。",
    "产品特点": "技术驱动，多领域应用（消费电子、医疗健康），注重研发创新与专利布局，产品需符合高标准（CNAS认证）及行业规范。"
  },
  "研发需求分析": {
    "核心技术栈": [
      "电子工程/电路设计",
      "嵌入式系统开发",
      "电化学与电池管理",
      "流体力学与热仿真",
      "精密机械设计",
      "材料科学（特别是雾化芯材料）",
      "自动化控制与传感器技术",
      "医疗设备相关法规与标准",
      "产品可靠性测试与认证"
    ],
    "研发重点": [
      "新一代雾化技术（提升效率与口感一致性）",
      "医疗健康雾化设备的精准给药与安全性",
      "加热不燃烧设备的热源控制与减害研究",
      "核心部件（如雾化芯）的材料创新与寿命提升",
      "智能化与用户体验优化",
      "产品小型化、集成化与成本控制"
    ],
    "技术挑战": [
      "雾化过程的精准控制与稳定性",
      "不同介质（尼古丁、药物）雾化的安全性与有效性验证",
      "满足医疗级设备的严格法规要求",
      "产品长期使用的可靠性与一致性",
      "核心技术专利的布局与规避",
      "多学科（电子、化学、机械、生物）技术的深度融合"
    ],
    "创新方向": [
      "新型雾化原理探索",
      "智能温控与功率自适应算法",
      "健康数据监测与雾化参数联动",
      "环保与可降解材料应用",
      "基于AI的个性化雾化体验",
      "面向特定医疗场景的定制化雾化解决方案"
    ]
  },
  "匹配人才画像": {
    "理想人才类型": "具备扎实的工程研发背景，在消费电子、医疗器械或精密仪器领域有经验，对技术细节有执着追求，能适应快节奏研发迭代，并具备跨学科学习与合作能力的创新型工程师或科学家。",
    "核心技能要求": [
      "硬件开发（模拟/数字电路、PCB设计）",
      "嵌入式软件编程（C/C++，RTOS）",
      "机械设计（CAD/CAE，精密结构）",
      "仿真分析（热、流体、结构）",
      "材料测试与表征",
      "实验设计与数据分析",
      "产品开发流程（从概念到量产）",
      "熟悉相关行业标准与认证流程"
    ],
    "经验背景偏好": [
      "消费电子（如手机、可穿戴设备）研发经验",
      "医疗器械或精密仪器研发经验",
      "有雾化、吸入给药、电加热等相关技术背景",
      "在知名硬件公司或研究院所的工作经历",
      "有成功量产消费级或医疗级电子产品的完整项目经验",
      "具备专利撰写或技术预研经验"
    ],
    "软技能要求": [
      "强烈的责任心与质量意识",
      "出色的解决问题与逻辑分析能力",
      "良好的跨部门沟通与协作能力",
      "主动学习与快速适应能力",
      "创新思维与严谨的实验精神",
      "具备一定的项目管理能力"
    ],
    "文化适配度": "崇尚技术驱动与创新，注重研发投入与长期技术积累，追求高标准与可靠性，鼓励跨学科合作与产学研结合，适合务实、专注、有韧性的技术人才。"
  },
  "人才规格描述": {
    "学历要求": "硕士及以上学历优先，特别优秀的本科生亦可，专业包括电子工程、机械工程、材料科学与工程、化学工程、生物医学工程、自动化等。",
    "工作经验": "3-8年相关领域产品研发经验，高级职位要求8年以上经验及团队管理经验。应届生需有突出的项目或科研成果。",
    "技术深度": "要求在某一核心领域（如硬件、软件、结构、材料）有深入理解和实践经验，能独立解决复杂技术问题，并对相关领域有广泛了解。",
    "项目经验": "具备从0到1或关键技术攻关的项目经验，有产品量产经验者尤佳，熟悉产品开发全生命周期。",
    "团队协作": "具备良好的团队合作精神，能清晰表达技术观点，能与不同背景的同事（电子、软件、化学、测试）有效协作，共同推进项目。"
  },
  "岗位匹配建议": {
    "推荐岗位": [
      "电子工程师（硬件开发）",
      "嵌入式软件工程师",
      "机械结构工程师",
      "热设计/流体仿真工程师",
      "材料研发工程师",
      "医疗设备研发工程师",
      "系统工程师",
      "高级研究员（雾化技术方向）",
      "测试与可靠性工程师"
    ],
    "技能优先级": [
      "专业领域深度与项目经验",
      "跨学科知识广度与学习能力",
      "解决问题与创新能力",
      "质量意识与严谨性",
      "团队协作与沟通能力"
    ],
    "成长路径": "技术专家路径：从模块开发到系统设计，再到技术预研与架构规划；管理路径：从技术骨干到项目负责人，再到研发团队管理者。公司提供技术培训、项目历练及与高校合作的研究机会。",
    "发展空间": "在快速发展的电子雾化及大健康赛道，有机会参与前沿技术探索和行业标准制定，技术成果可快速产品化并影响全球市场，职业发展通道清晰，技术与管理双通道并行。"
  },
  "竞争力分析": {
    "人才吸引力": "较高。作为行业头部企业，技术积累深厚，提供有挑战性的技术课题和行业影响力，研发投入大，与高校合作紧密，为技术人才提供良好的学习和成长平台。",
    "薪资竞争力": "预计处于行业中上水平。作为国家高新技术企业且研发投入占比高，对核心研发人才应有竞争力的薪酬和激励体系。",
    "技术氛围": "浓厚。拥有300+研发团队和CNAS实验室，注重专利和技术标准，与外部科研机构合作，有利于技术交流与深度钻研。",
    "创新环境": "良好。业务覆盖多个前沿应用领域（ENDS, IMV, HnB），鼓励技术创新和专利布局，研发投入占比高，为创新提供了资源和支持。"
  },
  "招聘策略建议": {
    "招聘渠道": [
      "专业招聘网站（聚焦硬件、电子、机械类）",
      "行业内技术社区和论坛",
      "高校对口专业院系招聘及联合培养",
      "技术峰会与行业展会",
      "员工内部推荐",
      "与猎头合作招聘高端人才"
    ],
    "面试重点": [
      "过往项目深度（技术细节、难点突破、个人贡献）",
      "专业基础知识扎实度",
      "解决复杂工程问题的思路与方法",
      "对新技术的了解与学习能力",
      "质量意识与对行业标准的理解",
      "团队协作经历与沟通表达能力"
    ],
    "评估标准": [
      "技术能力与项目经验的匹配度",
      "解决问题的逻辑性与创新性",
      "学习潜力与知识广度",
      "文化契合度（务实、严谨、合作）",
      "职业稳定性与长期发展意向"
    ],
    "入职引导": "应安排系统的产品与技术培训，介绍公司技术体系与研发流程，指定资深员工作为导师，快速融入项目团队，并明确初期的工作目标和挑战。"
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-22T22:32:01.212371",
    "data_source": "company_id",
    "analysis_version": "1.0",
    "analysis_type": "company_talent_matching"
  }
}', '1.0', '2025-12-22 22:32:01', 'system', '2025-12-22 22:32:01', null, '2025-12-22 22:32:01', 0, null);
INSERT INTO recruit_company_llm_standardize (company_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (14, '{
  "公司分析": {
    "公司概况": "深圳市赢赛创新科技有限公司成立于2024年3月，是一家专注于人工智能领域的创新型企业，致力于通过AI技术提供软硬件解决方案。公司位于深圳南山区科技园，团队由资深工程师和行业专家组成，秉持创新、卓越、合作的理念。",
    "行业定位": "人工智能硬件与软件解决方案提供商，专注于消费级AI智能产品。",
    "发展阶段": "初创期（成立时间短，产品明确，团队初步搭建）",
    "技术方向": "人工智能技术应用、智能硬件研发、软硬件一体化解决方案。",
    "产品特点": "AI智能眼镜，注重便捷性、智能化和个性化体验，通过定制化解决方案解决用户痛点。"
  },
  "研发需求分析": {
    "核心技术栈": [
      "人工智能算法（计算机视觉、语音识别、自然语言处理等）",
      "嵌入式系统开发",
      "移动端/客户端开发",
      "硬件设计与集成",
      "云计算/边缘计算"
    ],
    "研发重点": [
      "AI智能眼镜的产品化与迭代",
      "AI算法在硬件上的优化与部署",
      "用户体验与交互设计",
      "软硬件系统稳定性与性能提升"
    ],
    "技术挑战": [
      "AI模型在低功耗嵌入式设备上的高效运行",
      "硬件与软件的深度集成与优化",
      "实时性、准确性与功耗的平衡",
      "多模态交互技术的实现"
    ],
    "创新方向": [
      "AI与可穿戴设备的深度融合",
      "个性化与场景化AI服务",
      "新型人机交互方式探索",
      "AI驱动的消费硬件创新"
    ]
  },
  "匹配人才画像": {
    "理想人才类型": "具备软硬件结合能力的全栈型AI工程师或专注于某一领域的深度技术专家，兼具创新思维和产品落地经验。",
    "核心技能要求": [
      "扎实的编程基础（C/C++/Python等）",
      "AI/ML算法开发与优化经验",
      "嵌入式Linux/RTOS开发经验",
      "硬件驱动开发或FPGA/ASIC设计经验",
      "移动端（Android/iOS）或跨平台开发能力"
    ],
    "经验背景偏好": [
      "有消费电子或智能硬件产品开发经验",
      "一线大厂（尤其是AI或硬件大厂）研发背景",
      "从0到1的产品开发或核心模块开发经验",
      "熟悉完整的软硬件产品开发流程"
    ],
    "软技能要求": [
      "强烈的创新意识和探索精神",
      "优秀的沟通协作能力（扁平化管理）",
      "用户导向思维，注重产品体验",
      "追求极致的技术态度",
      "快速学习和适应能力"
    ],
    "文化适配度": "高度认同扁平化管理、开放沟通、用户至上、诚信正直、追求极致的公司文化，能适应初创公司的快节奏和不确定性。"
  },
  "人才规格描述": {
    "学历要求": "本科及以上学历，计算机、电子工程、人工智能等相关专业优先。",
    "工作经验": "3年以上相关领域工作经验，有成功项目落地经验者优先。对于资深专家或特殊人才，经验要求可放宽。",
    "技术深度": "要求在AI算法、嵌入式开发或硬件设计等至少一个领域有深入理解和实践经验，并对相关领域有广泛了解。",
    "项目经验": "拥有完整的智能硬件或AI产品项目经验，能独立负责模块开发或主导技术方案。",
    "团队协作": "具备良好的团队合作精神，能在扁平化结构中高效沟通，主动推进项目进展。"
  },
  "岗位匹配建议": {
    "推荐岗位": [
      "AI算法工程师（计算机视觉/语音方向）",
      "嵌入式软件工程师",
      "硬件工程师（射频/结构/光学）",
      "Android/iOS开发工程师",
      "系统架构师",
      "软件测试工程师（软硬件结合）"
    ],
    "技能优先级": [
      "AI算法与硬件部署能力",
      "嵌入式系统开发经验",
      "软硬件系统集成经验",
      "产品思维与用户体验意识",
      "编程与工程能力"
    ],
    "成长路径": "技术专家路径（深耕某一技术领域）或技术管理路径（带领小型研发团队），随着公司成长有机会负责更核心的产品线或技术方向。",
    "发展空间": "在快速发展的AI硬件赛道，有机会深度参与前沿产品从0到1的全过程，技术视野和综合能力将得到快速提升，职业发展空间大。"
  },
  "竞争力分析": {
    "人才吸引力": "中等偏上。赛道（AI+硬件）具有吸引力，扁平化管理和开放氛围对技术人才有吸引力，但作为初创公司，稳定性和品牌知名度是短板。",
    "薪资竞争力": "未知，但考虑到一线大厂背景的创始团队和深圳区位，可能提供有竞争力的薪资或期权激励。",
    "技术氛围": "预计较好。创始团队有研发背景，且强调创新和追求极致，有利于技术钻研和成长。",
    "创新环境": "高。公司定位创新型企业，产品为新兴的AI智能眼镜，鼓励探索AI技术应用落地，创新环境宽松。"
  },
  "招聘策略建议": {
    "招聘渠道": [
      "技术社区和论坛（如GitHub、CSDN、专业微信群）",
      "垂直招聘平台（主打互联网/科技领域）",
      "内部推荐（利用创始团队一线大厂人脉）",
      "高校合作（招募优秀应届生或实习生）",
      "行业技术峰会或沙龙"
    ],
    "面试重点": [
      "技术深度与广度（尤其是项目细节）",
      "解决复杂技术问题的思路",
      "软硬件结合项目的实践经验",
      "创新思维和对AI硬件产品的理解",
      "文化价值观匹配度（沟通方式、工作理念）"
    ],
    "评估标准": [
      "技术能力（代码、算法、系统设计）",
      "项目经验与成果",
      "学习能力与潜力",
      "沟通协作能力",
      "对公司和产品的热情与认同"
    ],
    "入职引导": "应提供清晰的产品和技术架构介绍，安排资深员工作为导师，快速融入扁平化团队，并尽早参与实际项目，在实践中成长。"
  },
  "_metadata": {
    "analysis_timestamp": "2026-01-04T23:10:12.495455",
    "data_source": "company_id",
    "analysis_version": "1.0",
    "analysis_type": "company_talent_matching"
  }
}', '1.0', '2026-01-04 23:10:12', 'system', '2026-01-04 23:10:13', null, '2026-01-04 23:10:13', 0, null);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (9, 5, '测试收藏功能，表已创建', 'system', '2026-01-24 13:27:26', null, null, 0, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (12, 15, null, 'system', '2026-01-24 15:43:19', 'system', '2026-01-24 12:17:38', 0, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (13, 7, '第一次收藏', 'system', '2026-01-24 15:50:52', null, null, 0, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (14, 8, '第一次收藏', 'system', '2026-01-24 15:51:34', null, '2026-01-24 07:51:33', 1, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (14, 8, '第二次收藏', 'system', '2026-01-24 15:51:34', null, null, 0, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (15, 9, '第一次收藏', 'system', '2026-01-24 15:53:18', null, '2026-01-24 07:53:18', 1, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (15, 9, '恢复收藏', 'system', '2026-01-24 15:53:18', null, null, 0, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (16, 10, '第一次收藏', 'system', '2026-01-24 16:01:12', null, '2026-01-24 08:01:12', 1, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (17, 11, '恢复收藏', 'system', '2026-01-24 16:02:59', 'system', '2026-01-24 08:02:59', 0, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (12, 14, null, 'system', '2026-01-24 16:11:05', 'system', null, 1, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (12, 7, null, 'system', '2026-01-24 16:11:18', 'system', null, 1, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (12, 12, null, 'system', '2026-01-24 17:19:41', 'system', '2026-01-24 12:17:44', 0, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (19, 15, null, 'system', '2026-01-24 18:51:25', 'system', '2026-01-24 18:51:35', 0, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (12, 1, null, 'system', '2026-01-24 19:40:47', 'system', null, 1, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (12, 3, null, 'system', '2026-01-24 19:40:53', 'system', null, 1, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (12, 2, null, 'system', '2026-01-24 19:40:58', null, '2026-01-24 11:58:27', 1, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (20, 14, null, 'system', '2026-01-25 14:14:17', 'system', '2026-01-25 06:14:19', 0, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (22, 15, null, 'system', '2026-01-25 20:28:07', null, null, 0, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (27, 12, null, 'system', '2026-02-15 13:27:11', null, null, 0, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (36, 21, null, 'system', '2026-03-14 11:27:11', null, null, 0, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (36, 23, null, 'system', '2026-03-14 11:28:59', null, null, 0, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (36, 30, null, 'system', '2026-03-14 11:29:06', null, null, 0, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (36, 36, null, 'system', '2026-03-14 11:29:14', null, null, 0, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (3, 14, null, 'system', '2026-03-14 12:26:47', null, null, 0, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (62, 22, null, 'system', '2026-03-14 14:41:00', null, null, 0, 1);
INSERT INTO recruit_favorite (user_id, job_id, notes, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (62, 30, null, 'system', '2026-03-14 14:41:07', null, null, 0, 1);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('job1', '1', '8k-12k', '高', 'ssssssssss', '全职', 1, null, null, null, null, null, null, null, null, 0, null, null, null, 'system', '2025-11-02 17:32:01', null, '2025-11-02 17:32:01', 0, 1, null, null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('前端开发工程师', '2', '15k-25k', '高', '负责公司前端项目开发，使用Vue/React等技术栈', '全职', 2, null, null, null, null, null, null, null, null, 0, null, null, null, 'system', '2025-11-02 17:32:45', null, '2025-11-02 17:32:45', 0, 1, null, null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('后端开发工程师', '3', '20k-30k', '高', '负责公司后端服务开发，使用Python/Java等技术', '全职', 2, null, null, null, null, null, null, null, null, 0, null, null, null, 'system', '2025-11-02 17:32:45', null, '2025-11-02 17:32:45', 0, 1, null, null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('产品经理', '1', '18k-28k', '中', '负责产品规划和需求分析', '全职', 2, null, null, null, null, null, null, null, null, 0, null, null, null, 'system', '2025-11-02 17:32:45', null, '2025-11-02 17:32:45', 0, 1, null, null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('11', '23', '123', '高', '3123123', '兼职', 3, null, null, null, null, null, null, null, null, 0, null, null, null, 'system', '2025-11-02 17:35:24', null, '2025-11-02 17:35:24', 0, 1, null, null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('2222', '3', '44444', '高', 'fffffffffff', '兼职', 4, null, null, null, null, null, null, null, null, 0, null, null, null, 'system', '2025-11-02 17:36:52', null, '2025-11-02 17:36:52', 0, 1, null, null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('HRBP经理/主管', '2', '有竞争力的薪酬待遇', '高', '1. 根据业务需求，识别业务部门人力资源管理工作重点与计划; 
2. 负责为业务发展提供人力资源解决方案并实施； 
3. 参与公司人力资源管理体系的搭建、优化及完善; 
4. 处理各项人力资源事务', '人力资源', 5, '1年以内', '本科', '宇宙社会学', '1. 根据业务需求，识别业务部门人力资源管理工作重点与计划; 
2. 负责为业务发展提供人力资源解决方案并实施； 
3. 参与公司人力资源管理体系的搭建、优化及完善; 
4. 处理各项人力资源事务', '1. 根据业务需求，识别业务部门人力资源管理工作重点与计划; 
2. 负责为业务发展提供人力资源解决方案并实施； 
3. 参与公司人力资源管理体系的搭建、优化及完善; 
4. 处理各项人力资源事务', '1. 根据业务需求，识别业务部门人力资源管理工作重点与计划; 
2. 负责为业务发展提供人力资源解决方案并实施； 
3. 参与公司人力资源管理体系的搭建、优化及完善; 
4. 处理各项人力资源事务', '职位亮点', '09:00--18:00', 2, '2025-11-10 23:48:31', null, null, 'system', '2025-11-02 20:32:37', 'system', '2026-03-13 00:08:19', 0, 1, null, null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('HRBP经理/主管', '1', '有竞争力的薪酬待遇', '11', '根据业务需求，识别业务部门人力资源管理工作重点与计划；负责为业务发展提供人力资源解决方案并实施；参与公司人力资源管理体系的搭建、优化及完善；处理各项人力资源事务。', '人力资源', null, '', '', '', '', '', '', '', '', 0, null, null, null, 'system', '2025-11-16 11:46:38', null, '2025-11-16 11:46:38', 0, 1, null, null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('ffff', '1', 'aaaa', 'ffff', '', 'dddd', null, '', '', '', '', '', '', '', '', 0, null, null, null, 'system', '2025-11-16 11:47:41', null, '2025-11-16 11:47:41', 0, 1, null, null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('fffffff', '11', '1111', '11', '', '1111', null, '', '', '', '', '', '', '', '', 0, null, null, null, 'system', '2025-11-16 11:48:56', null, '2025-11-16 11:48:56', 0, 1, null, null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('11111', '2', '222', '1', '', '1', null, '', '', '', '', '', '', '', '', 0, null, null, null, 'system', '2025-11-16 11:51:27', null, '2025-11-16 11:51:27', 0, 1, null, null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('HRBP经理/主管1', '1', '有竞争力的薪酬待遇', '11', '1. 根据业务需求，识别业务部门人力资源管理工作重点与计划; 2. 负责为业务发展提供人力资源解决方案并实施； 3. 参与公司人力资源管理体系的搭建、优化及完善; 4. 处理各项人力资源事务。', 'HRBP', 5, '不限', 'OT', '', '1111', '', '', 'zhiwlxd', '', 0, null, null, null, 'system', '2025-11-16 14:50:38', 'system', '2026-02-18 15:59:36', 0, 1, '杭州余杭区', 30.27370500, 119.97874200, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('ssss', '1', 'ffff', 'aa', '', 'bb', null, '', '', '', '', '', '', '', '', 2, null, null, null, 'system', '2025-11-16 14:51:43', 'system', '2026-03-13 00:08:12', 0, 1, null, null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('前端开发工程师', '10', '20W-50W', '高', '', '研发', 7, '', '', '', '', '', '', '', '', 2, null, null, null, 'system', '2025-11-16 15:01:19', 'system', '2026-03-10 23:39:07', 0, 1, null, null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('算法工程师', '1', '50-100', '高', '', '算法', 7, '不限', '硕士', '', '打发地方', '岗位职责1
岗位职责2
岗位职责3', '', '职位亮点1
职位亮点2
职位亮点3', '9:00-18:00', 1, null, null, null, 'system', '2025-11-16 15:14:14', 'system', '2026-03-14 13:46:25', 0, 1, '深圳南山蛇口', 22.48810900, 113.92726800, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('sdfasdf', 'ff', '123', 'aaaa', '', 'sdfasdf', 14, '1年以内', 'PS', '', 'adfasdf', '', '', '', '', 2, null, null, null, 'system', '2026-02-23 22:45:01', 'system', '2026-03-21 14:30:03', 0, 1, '', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('aa', '1', 'ssss', 'bb', '', 'cc', 13, '1年以内', 'JS', '', 'dd', '', '', '', '', 0, null, null, null, 'system', '2026-02-23 22:52:50', null, null, 0, 1, '', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('fad', '1', 'fff', 'xxx', '', 'aaa', 13, '1-3年', 'HS', '', 'ffff', '', '', '', '', 0, null, null, null, 'system', '2026-02-23 22:56:33', null, null, 0, 1, '', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('asaa', '1', '123', 'aa', '', 'ffff', 10, '1年以内', 'HS', '', 'fffff', '', '', '', '', 0, '2026-03-10 23:40:17', 1019, 'https://example.com/job/19', 'system', '2026-02-23 23:02:19', 'system', '2026-03-10 23:43:20', 0, 1, '', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('ssss', '1', '8K-10K', '高', '', 'ffff', 17, '不限', 'PHD', '', '反反复复', '', '', '', '', 2, null, null, null, 'system', '2026-03-13 00:05:23', 'system', '2026-03-15 04:50:10', 1, 1, '', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('后端开发工程师', '3', '20-35k', '高', '负责腾讯云平台后端服务开发，参与微服务架构设计和实现。', '技术', 1, '2年以上', '本科及以上', '计算机相关专业', '熟悉Java/Go语言，了解微服务架构，熟悉MySQL、Redis', '参与后端服务开发和维护，编写技术文档', '有云平台开发经验优先', '技术氛围好，成长空间大', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('测试工程师', '2', '15-25k', '中', '负责产品质量保障，设计测试用例，执行功能测试和性能测试。', '测试', 1, '1年以上', '本科及以上', '计算机相关专业', '熟悉测试理论和工具，有自动化测试经验优先', '设计测试用例，执行测试，跟踪缺陷', '细心负责', '团队氛围好', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('运维工程师', '2', '18-30k', '中', '负责服务器运维和系统部署，保障系统稳定运行。', '运维', 1, '2年以上', '本科及以上', '计算机相关专业', '熟悉Linux系统，了解Docker、Kubernetes', '负责系统部署、监控和故障处理', '有大型系统运维经验优先', '福利待遇优厚', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('产品运营', '3', '12-20k', '低', '负责产品运营活动策划和执行，提升用户活跃度。', '运营', 1, '1年以上', '本科及以上', '市场营销相关专业', '有运营活动策划经验，数据分析能力强', '策划运营活动，分析运营数据', '有互联网运营经验优先', '发展空间大', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 1, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('UI设计师', '2', '15-25k', '中', '负责产品界面设计，输出设计稿和设计规范。', '设计', 1, '2年以上', '本科及以上', '设计相关专业', '精通设计工具，有良好审美能力', '负责产品UI设计，输出设计规范', '有移动端设计经验优先', '创意团队', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('数据开发工程师', '2', '25-40k', '高', '负责大数据平台开发和数据仓库建设。', '数据', 1, '3年以上', '本科及以上', '计算机相关专业', '熟悉Hadoop、Spark等大数据技术', '开发数据处理流程，建设数据仓库', '有大数据项目经验优先', '技术前沿', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('安全工程师', '2', '30-50k', '高', '负责系统安全防护，漏洞扫描和安全加固。', '安全', 1, '3年以上', '本科及以上', '信息安全相关专业', '熟悉网络安全技术，有渗透测试经验', '负责系统安全评估和加固', '有安全认证优先', '核心技术岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('技术支持工程师', '3', '12-20k', '低', '负责客户技术支持，解决产品使用问题。', '技术', 1, '1年以上', '本科及以上', '计算机相关专业', '沟通能力强，有技术支持经验', '处理客户问题，收集反馈', '服务意识强', '成长型岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('项目经理', '2', '25-40k', '中', '负责项目管理和团队协调，确保项目按时交付。', '管理', 1, '3年以上', '本科及以上', '管理相关专业', 'PMP认证优先，沟通协调能力强', '管理项目进度，协调资源', '有敏捷开发经验优先', '管理晋升通道', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('商务拓展经理', '3', '15-30k', '中', '负责商务合作拓展，维护客户关系。', '商务', 1, '2年以上', '本科及以上', '市场营销相关专业', '商务谈判能力强，有客户资源优先', '拓展商务合作，维护客户关系', '有互联网商务经验优先', '业绩提成', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 1, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('内容运营', '2', '10-18k', '低', '负责内容策划和编辑，提升内容质量。', '运营', 1, '1年以上', '本科及以上', '新闻传播相关专业', '文字功底好，有内容运营经验', '策划内容专题，编辑发布内容', '有新媒体经验优先', '创意工作', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('Android开发工程师', '3', '25-40k', '高', '负责移动端Android应用开发和维护。', '技术', 1, '3年以上', '本科及以上', '计算机相关专业', '精通Java/Kotlin，熟悉Android框架', '开发Android应用，优化性能', '有大型App开发经验优先', '核心开发岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('后台开发工程师', '4', '20-35k', '高', '负责后台服务开发，参与系统架构设计。', '技术', 1, '2年以上', '本科及以上', '计算机相关专业', '熟悉C++/Go，了解分布式系统', '开发后台服务，参与架构设计', '有高并发系统经验优先', '技术挑战大', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('游戏开发工程师', '3', '25-45k', '高', '负责游戏客户端开发，参与游戏引擎优化。', '技术', 1, '3年以上', '本科及以上', '计算机相关专业', '熟悉C++，了解游戏引擎', '开发游戏功能，优化性能', '有游戏开发经验优先', '游戏核心岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 1, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('用户研究员', '2', '18-30k', '中', '负责用户研究和体验优化，输出研究报告。', '产品', 1, '2年以上', '本科及以上', '心理学相关专业', '用户研究方法熟悉，数据分析能力强', '设计研究方案，分析用户行为', '有互联网用研经验优先', '用户导向', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('培训专员', '1', '10-18k', '低', '负责员工培训组织和管理。', 'HR', 1, '1年以上', '本科及以上', '人力资源相关专业', '培训组织能力强，沟通能力好', '组织培训活动，管理培训资源', '有企业培训经验优先', '发展型岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('财务主管', '1', '20-35k', '中', '负责财务管理和报表分析。', '财务', 1, '3年以上', '本科及以上', '财务会计相关专业', '财务专业知识扎实，CPA优先', '负责财务核算，出具报表', '有互联网财务经验优先', '核心财务岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('行政助理', '2', '8-12k', '低', '负责行政事务处理和办公环境维护。', '行政', 1, '1年以上', '本科及以上', '行政管理相关专业', '细心负责，沟通能力强', '处理行政事务，维护办公环境', '熟练使用办公软件', '稳定工作', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('品牌策划', '2', '15-25k', '中', '负责品牌策划和推广，提升品牌影响力。', '市场', 1, '2年以上', '本科及以上', '市场营销相关专业', '品牌策划能力强，创意丰富', '策划品牌活动，管理品牌形象', '有品牌策划经验优先', '创意工作', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 1, 2, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('法务专员', '1', '18-30k', '中', '负责公司法务事务，审核合同和处理纠纷。', '法务', 1, '2年以上', '本科及以上', '法学相关专业', '法律专业知识扎实，通过法考优先', '审核合同，处理法律纠纷', '有互联网法务经验优先', '专业岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('高级Java开发', '5', '35-55k', '高', '负责电商平台核心系统开发，参与架构设计和技术攻关。', '技术', 2, '5年以上', '本科及以上', '计算机相关专业', '精通Java，熟悉Spring生态，了解分布式系统', '开发核心系统，参与架构设计', '有大型电商系统经验优先', '技术挑战大', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('前端技术专家', '2', '40-60k', '高', '负责前端架构设计和技术选型，推动前端技术演进。', '技术', 2, '5年以上', '本科及以上', '计算机相关专业', '精通前端技术栈，有架构设计经验', '设计前端架构，推动技术演进', '有大型项目架构经验优先', '技术领袖岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('大数据工程师', '3', '30-50k', '高', '负责大数据平台建设和数据处理流程开发。', '数据', 2, '3年以上', '本科及以上', '计算机相关专业', '熟悉Hadoop生态，有大数据开发经验', '开发数据处理流程，维护大数据平台', '有PB级数据处理经验优先', '核心技术岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('算法专家', '2', '50-80k', '高', '负责推荐算法优化和机器学习模型研发。', '算法', 2, '5年以上', '硕士及以上', '计算机相关专业', '精通机器学习算法，有推荐系统经验', '优化推荐算法，研发新模型', '有顶级会议论文优先', '算法核心岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('产品总监', '1', '50-80k', '高', '负责产品战略规划和团队管理，推动业务增长。', '管理', 2, '8年以上', '本科及以上', '管理相关专业', '产品思维强，有团队管理经验', '制定产品战略，管理产品团队', '有电商产品经验优先', '管理层岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('运营总监', '1', '45-70k', '高', '负责运营战略规划和团队管理，提升运营效率。', '管理', 2, '8年以上', '本科及以上', '管理相关专业', '运营思维强，有团队管理经验', '制定运营战略，管理运营团队', '有电商运营经验优先', '管理层岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('交互设计师', '3', '20-35k', '中', '负责产品交互设计，输出交互设计稿。', '设计', 2, '2年以上', '本科及以上', '设计相关专业', '交互设计能力强，熟悉设计工具', '设计产品交互，输出设计规范', '有电商设计经验优先', '设计核心岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('视觉设计师', '3', '18-30k', '中', '负责产品视觉设计，输出视觉设计稿。', '设计', 2, '2年以上', '本科及以上', '设计相关专业', '视觉设计能力强，审美优秀', '设计产品视觉，输出设计稿', '有电商平台设计经验优先', '创意设计岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 1, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('数据分析师', '4', '20-35k', '中', '负责业务数据分析，输出分析报告支持决策。', '数据', 2, '2年以上', '本科及以上', '统计学相关专业', '数据分析能力强，熟悉SQL和Python', '分析业务数据，输出分析报告', '有电商数据分析经验优先', '数据驱动岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('商业化产品经理', '2', '30-50k', '高', '负责商业化产品设计，推动商业化变现。', '产品', 2, '4年以上', '本科及以上', '计算机相关专业', '商业化思维强，有产品经验', '设计商业化产品，推动变现', '有商业化产品经验优先', '核心业务岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('国际化运营', '2', '20-35k', '中', '负责海外市场运营，推动产品国际化。', '运营', 2, '2年以上', '本科及以上', '外语相关专业', '外语能力强，有海外运营经验', '运营海外市场，分析市场数据', '有跨境电商经验优先', '国际化岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 1, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('供应链产品经理', '2', '25-40k', '中', '负责供应链产品设计，优化供应链效率。', '产品', 2, '3年以上', '本科及以上', '物流相关专业', '供应链知识扎实，有产品经验', '设计供应链产品，优化流程', '有供应链系统经验优先', '核心业务岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('客服主管', '2', '15-25k', '中', '负责客服团队管理，提升服务质量。', '管理', 2, '3年以上', '本科及以上', '管理相关专业', '客服管理经验丰富，沟通能力强', '管理客服团队，优化服务流程', '有电商客服经验优先', '管理岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('物流运营', '3', '12-20k', '低', '负责物流运营管理，优化物流效率。', '运营', 2, '1年以上', '本科及以上', '物流相关专业', '物流知识扎实，运营能力强', '管理物流运营，优化配送效率', '有电商物流经验优先', '运营岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('营销策划', '3', '18-30k', '中', '负责营销活动策划和执行，提升品牌影响力。', '市场', 2, '2年以上', '本科及以上', '市场营销相关专业', '营销策划能力强，创意丰富', '策划营销活动，执行推广方案', '有电商营销经验优先', '创意岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('风控专员', '2', '20-35k', '中', '负责业务风险控制，识别和防范风险。', '风控', 2, '2年以上', '本科及以上', '金融相关专业', '风险识别能力强，数据分析能力好', '识别业务风险，制定控制策略', '有电商风控经验优先', '核心风控岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('直播运营', '3', '15-25k', '中', '负责直播运营策划和执行，提升直播效果。', '运营', 2, '1年以上', '本科及以上', '传媒相关专业', '直播运营经验丰富，策划能力强', '策划直播活动，分析直播数据', '有电商直播经验优先', '新兴业务岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('内容审核专员', '5', '8-12k', '低', '负责内容审核，确保平台内容合规。', '运营', 2, '不限', '本科及以上', '不限', '细心负责，判断能力强', '审核平台内容，处理违规信息', '有内容审核经验优先', '稳定岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('投资分析师', '2', '25-40k', '中', '负责投资分析和项目评估，支持投资决策。', '投资', 2, '2年以上', '本科及以上', '金融相关专业', '财务分析能力强，投资分析经验', '分析投资项目，输出评估报告', '有投资分析经验优先', '投资岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('战略分析经理', '1', '35-55k', '高', '负责公司战略分析，支持战略决策。', '战略', 2, '5年以上', '本科及以上', 'MBA相关专业', '战略思维强，分析能力优秀', '分析行业趋势，输出战略报告', '有咨询公司经验优先', '核心战略岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('推荐算法工程师', '5', '40-70k', '高', '负责抖音推荐系统算法优化，提升推荐效果。', '算法', 3, '3年以上', '硕士及以上', '计算机相关专业', '精通推荐算法，有大规模系统经验', '优化推荐算法，提升推荐效果', '有顶级会议论文优先', '核心算法岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('NLP算法工程师', '3', '35-60k', '高', '负责自然语言处理算法研发，支持内容理解。', '算法', 3, '3年以上', '硕士及以上', '计算机相关专业', '精通NLP算法，有实际项目经验', '研发NLP算法，支持内容理解', '有NLP比赛获奖优先', '前沿技术岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('音视频开发工程师', '3', '30-50k', '高', '负责音视频编解码和处理，优化音视频体验。', '技术', 3, '3年以上', '本科及以上', '计算机相关专业', '熟悉音视频编解码技术，有FFmpeg经验', '开发音视频功能，优化体验', '有直播系统经验优先', '核心技术岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('Web前端工程师', '4', '25-40k', '中', '负责抖音Web端开发，优化前端性能。', '技术', 3, '2年以上', '本科及以上', '计算机相关专业', '精通React/Vue，有大型项目经验', '开发Web功能，优化性能', '有性能优化经验优先', '核心前端岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('服务端开发工程师', '5', '25-45k', '高', '负责后端服务开发，支持高并发业务。', '技术', 3, '2年以上', '本科及以上', '计算机相关专业', '精通Go/Python，有高并发经验', '开发后端服务，优化性能', '有大型系统经验优先', '核心后端岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('短视频内容运营', '3', '12-20k', '中', '负责短视频内容运营，提升内容质量。', '运营', 3, '1年以上', '本科及以上', '传媒相关专业', '内容敏感度高，运营能力强', '运营内容生态，扶持优质内容', '有短视频运营经验优先', '内容运营岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('增长产品经理', '2', '25-40k', '高', '负责用户增长产品设计，推动用户增长。', '产品', 3, '3年以上', '本科及以上', '计算机相关专业', '增长思维强，有产品经验', '设计增长产品，分析增长数据', '有增长产品经验优先', '核心增长岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('商业化运营', '3', '18-30k', '中', '负责商业化运营，推动广告收入增长。', '运营', 3, '2年以上', '本科及以上', '市场营销相关专业', '商业化思维强，运营能力强', '运营商业化产品，分析收入数据', '有广告运营经验优先', '商业化核心岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('游戏策划', '3', '20-35k', '中', '负责游戏玩法策划和设计，提升游戏体验。', '策划', 3, '2年以上', '本科及以上', '游戏相关专业', '游戏策划能力强，创意丰富', '设计游戏玩法，输出策划文档', '有游戏策划经验优先', '游戏核心岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('游戏美术设计师', '3', '18-30k', '中', '负责游戏美术设计，输出美术资源。', '设计', 3, '2年以上', '本科及以上', '美术相关专业', '美术功底扎实，设计能力强', '设计游戏美术，输出美术资源', '有游戏美术经验优先', '创意设计岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('社区运营', '2', '15-25k', '中', '负责社区运营，提升社区活跃度。', '运营', 3, '1年以上', '本科及以上', '传媒相关专业', '社区运营经验丰富，沟通能力强', '运营社区内容，策划活动', '有社区运营经验优先', '社区运营岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('教育产品经理', '2', '25-40k', '中', '负责教育产品设计，推动教育业务发展。', '产品', 3, '3年以上', '本科及以上', '教育相关专业', '教育行业理解深，产品能力强', '设计教育产品，分析用户需求', '有教育产品经验优先', '教育业务岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('数据产品经理', '2', '25-40k', '中', '负责数据产品设计，支持数据驱动决策。', '产品', 3, '3年以上', '本科及以上', '计算机相关专业', '数据思维强，产品能力强', '设计数据产品，支持分析需求', '有数据产品经验优先', '数据产品岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('iOS开发工程师', '3', '28-45k', '高', '负责抖音iOS端开发，优化用户体验。', '技术', 3, '3年以上', '本科及以上', '计算机相关专业', '精通Swift/Objective-C，有iOS开发经验', '开发iOS功能，优化性能', '有大型App经验优先', '核心iOS岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('Android开发工程师', '3', '28-45k', '高', '负责抖音Android端开发，优化用户体验。', '技术', 3, '3年以上', '本科及以上', '计算机相关专业', '精通Java/Kotlin，有Android开发经验', '开发Android功能，优化性能', '有大型App经验优先', '核心Android岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('搜索算法工程师', '2', '35-60k', '高', '负责搜索算法优化，提升搜索效果。', '算法', 3, '3年以上', '硕士及以上', '计算机相关专业', '精通搜索算法，有搜索系统经验', '优化搜索算法，提升搜索效果', '有大型搜索系统经验优先', '核心搜索岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('图像算法工程师', '2', '35-60k', '高', '负责图像处理算法研发，支持视觉产品。', '算法', 3, '3年以上', '硕士及以上', '计算机相关专业', '精通图像处理算法，有深度学习经验', '研发图像算法，支持视觉产品', '有CVPR论文优先', '前沿技术岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('技术项目经理', '2', '25-40k', '中', '负责技术项目管理，推动项目交付。', '管理', 3, '3年以上', '本科及以上', '计算机相关专业', '项目管理经验丰富，沟通能力强', '管理技术项目，协调资源', '有敏捷开发经验优先', '项目管理岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('品牌营销经理', '2', '25-40k', '中', '负责品牌营销策划，提升品牌影响力。', '市场', 3, '3年以上', '本科及以上', '市场营销相关专业', '品牌营销经验丰富，创意能力强', '策划品牌活动，执行营销方案', '有互联网营销经验优先', '品牌核心岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('用户研究专家', '2', '25-40k', '中', '负责用户研究，支持产品决策。', '产品', 3, '3年以上', '本科及以上', '心理学相关专业', '用户研究方法熟悉，分析能力强', '设计研究方案，分析用户行为', '有用研经验优先', '用户研究岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('5G协议开发工程师', '3', '30-50k', '高', '负责5G协议栈开发，参与标准制定。', '技术', 4, '3年以上', '本科及以上', '通信相关专业', '熟悉5G协议，有通信开发经验', '开发协议栈，参与标准制定', '有3GPP经验优先', '核心技术岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('芯片设计工程师', '2', '40-70k', '高', '负责芯片架构设计和验证，推动芯片研发。', '技术', 4, '5年以上', '硕士及以上', '微电子相关专业', '芯片设计经验丰富，熟悉EDA工具', '设计芯片架构，验证设计', '有先进工艺经验优先', '核心技术岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('射频工程师', '3', '25-45k', '高', '负责射频电路设计和调试，优化射频性能。', '技术', 4, '3年以上', '本科及以上', '电子信息相关专业', '射频设计经验丰富，熟悉射频测试', '设计射频电路，调试性能', '有手机射频经验优先', '核心技术岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('天线工程师', '2', '25-40k', '高', '负责天线设计和优化，提升通信性能。', '技术', 4, '3年以上', '本科及以上', '电子信息相关专业', '天线设计经验丰富，熟悉仿真工具', '设计天线，优化性能', '有手机天线经验优先', '核心技术岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('光通信工程师', '2', '25-40k', '中', '负责光通信产品开发，优化光传输性能。', '技术', 4, '3年以上', '本科及以上', '光通信相关专业', '光通信技术扎实，有产品开发经验', '开发光通信产品，优化性能', '有光传输经验优先', '技术岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('云计算解决方案架构师', '2', '40-80k', '高', '负责云计算解决方案架构设计，支持客户数字化转型。', '架构', 4, '5年以上', '本科及以上', '计算机相关专业', '云计算架构经验丰富，客户沟通能力强', '设计解决方案，支持客户需求', '有大型云项目经验优先', '核心架构岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('AI平台工程师', '3', '30-50k', '高', '负责AI平台开发，支持模型训练和推理。', '技术', 4, '3年以上', '本科及以上', '计算机相关专业', '熟悉深度学习框架，有平台开发经验', '开发AI平台，优化性能', '有大型AI平台经验优先', '前沿技术岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('边缘计算工程师', '2', '25-40k', '中', '负责边缘计算平台开发，优化边缘性能。', '技术', 4, '3年以上', '本科及以上', '计算机相关专业', '边缘计算技术熟悉，有平台开发经验', '开发边缘平台，优化性能', '有边缘计算经验优先', '新兴技术岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('网络安全工程师', '3', '25-45k', '高', '负责网络安全防护，保障产品安全。', '安全', 4, '3年以上', '本科及以上', '信息安全相关专业', '网络安全技术扎实，有渗透测试经验', '安全评估，漏洞修复', '有安全认证优先', '核心安全岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('自动驾驶算法工程师', '2', '40-70k', '高', '负责自动驾驶算法研发，推动智能驾驶发展。', '算法', 4, '3年以上', '硕士及以上', '计算机相关专业', '自动驾驶算法熟悉，有项目经验', '研发自动驾驶算法，优化性能', '有自动驾驶经验优先', '前沿技术岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('智能汽车软件工程师', '3', '28-45k', '高', '负责智能汽车软件开发，优化驾乘体验。', '技术', 4, '3年以上', '本科及以上', '计算机相关专业', '汽车软件开发经验，熟悉车载系统', '开发智能汽车软件，优化性能', '有智能汽车经验优先', '新兴业务岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('物联网平台工程师', '2', '25-40k', '中', '负责物联网平台开发，支持设备接入和管理。', '技术', 4, '3年以上', '本科及以上', '计算机相关专业', '物联网技术熟悉，有平台开发经验', '开发物联网平台，支持设备接入', '有物联网平台经验优先', '新兴业务岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('数字化转型顾问', '3', '30-50k', '中', '负责企业数字化转型咨询，提供解决方案。', '咨询', 4, '5年以上', '本科及以上', '管理相关专业', '数字化转型经验丰富，咨询能力强', '提供咨询方案，支持客户转型', '有咨询公司经验优先', '咨询顾问岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('行业解决方案经理', '2', '25-40k', '中', '负责行业解决方案设计，支持业务拓展。', '产品', 4, '3年以上', '本科及以上', '计算机相关专业', '行业理解深，解决方案能力强', '设计解决方案，支持业务拓展', '有行业解决方案经验优先', '解决方案岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('技术支持专家', '3', '20-35k', '中', '负责技术支持，解决客户技术问题。', '技术', 4, '3年以上', '本科及以上', '计算机相关专业', '技术支持经验丰富，沟通能力强', '处理技术问题，支持客户', '有大型项目支持经验优先', '技术支持岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('供应链管理经理', '2', '25-40k', '中', '负责供应链管理，优化供应链效率。', '管理', 4, '3年以上', '本科及以上', '供应链相关专业', '供应链管理经验丰富，协调能力强', '管理供应链，优化效率', '有电子制造经验优先', '管理岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('质量保证工程师', '3', '18-30k', '中', '负责产品质量保证，确保产品符合标准。', '质量', 4, '2年以上', '本科及以上', '质量相关专业', '质量管理经验丰富，熟悉质量工具', '质量检查，流程优化', '有质量管理经验优先', '质量岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('市场拓展经理', '3', '20-35k', '中', '负责市场拓展，开拓新客户。', '市场', 4, '3年以上', '本科及以上', '市场营销相关专业', '市场拓展能力强，有客户资源', '开拓市场，维护客户关系', '有B2B销售经验优先', '市场岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('专利工程师', '2', '20-35k', '中', '负责专利申请和维护，保护知识产权。', '法务', 4, '2年以上', '本科及以上', '法律相关专业', '专利知识扎实，有专利代理经验', '申请专利，维护知识产权', '有专利代理资格优先', '法务岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('人力资源经理', '2', '25-40k', '中', '负责人力资源管理，支持业务发展。', 'HR', 4, '3年以上', '本科及以上', '人力资源相关专业', 'HR管理经验丰富，沟通能力强', '管理HR工作，支持业务', '有科技公司HR经验优先', '管理岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('全栈开发工程师', '2', '25-40k', '高', '负责全栈开发，前后端都能胜任。', '技术', 1, '3年以上', '本科及以上', '计算机相关专业', '前后端都熟悉，有全栈开发经验', '开发全栈功能，参与架构设计', '有全栈项目经验优先', '技术全能岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('区块链工程师', '2', '30-50k', '高', '负责区块链技术开发，推动区块链应用。', '技术', 2, '2年以上', '本科及以上', '计算机相关专业', '区块链技术熟悉，有项目经验', '开发区块链应用，优化性能', '有区块链项目经验优先', '前沿技术岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('机器学习工程师', '3', '35-60k', '高', '负责机器学习模型研发，支持AI产品。', '算法', 3, '3年以上', '硕士及以上', '计算机相关专业', '机器学习算法熟悉，有项目经验', '研发ML模型，支持AI产品', '有顶级会议论文优先', '核心算法岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('云计算运维工程师', '3', '20-35k', '中', '负责云计算平台运维，保障系统稳定。', '运维', 4, '2年以上', '本科及以上', '计算机相关专业', '云计算运维经验丰富，熟悉云平台', '运维云平台，保障稳定', '有云平台运维经验优先', '运维岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('数据库管理员', '2', '20-35k', '中', '负责数据库管理和优化，保障数据安全。', '技术', 1, '3年以上', '本科及以上', '计算机相关专业', '数据库管理经验丰富，熟悉MySQL', '管理数据库，优化性能', '有DBA经验优先', '数据岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 1, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('系统架构师', '1', '50-80k', '高', '负责系统架构设计，推动技术演进。', '架构', 2, '8年以上', '本科及以上', '计算机相关专业', '架构设计经验丰富，技术视野广', '设计系统架构，推动技术演进', '有大型系统架构经验优先', '技术领袖岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('技术总监', '1', '60-100k', '高', '负责技术团队管理，推动技术发展。', '管理', 3, '10年以上', '本科及以上', '计算机相关专业', '技术管理经验丰富，领导力强', '管理技术团队，推动技术发展', '有技术管理经验优先', '技术管理岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('产品副总裁', '1', '80-120k', '高', '负责产品战略规划，推动业务增长。', '管理', 4, '10年以上', '本科及以上', '管理相关专业', '产品战略思维强，管理能力强', '制定产品战略，管理产品团队', '有产品VP经验优先', '高层管理岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('数据分析经理', '2', '30-50k', '高', '负责数据分析团队管理，支持业务决策。', '数据', 1, '5年以上', '本科及以上', '统计学相关专业', '数据分析能力强，管理能力强', '管理数据团队，支持业务决策', '有数据分析管理经验优先', '数据管理岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('客服经理', '1', '20-35k', '中', '负责客服团队管理，提升服务质量。', '管理', 2, '3年以上', '本科及以上', '管理相关专业', '客服管理经验丰富，沟通能力强', '管理客服团队，提升服务质量', '有客服管理经验优先', '管理岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('新媒体运营', '3', '12-20k', '低', '负责新媒体平台运营，提升品牌影响力。', '运营', 3, '1年以上', '本科及以上', '传媒相关专业', '新媒体运营经验丰富，创意能力强', '运营新媒体平台，策划内容', '有新媒体运营经验优先', '运营岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('SEO优化师', '2', '15-25k', '中', '负责SEO优化，提升网站排名。', '市场', 4, '2年以上', '本科及以上', '市场营销相关专业', 'SEO优化经验丰富，数据分析能力强', '优化网站SEO，提升排名', '有SEO经验优先', '市场岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('产品运营经理', '2', '25-40k', '中', '负责产品运营策略制定和执行。', '运营', 1, '3年以上', '本科及以上', '市场营销相关专业', '产品运营经验丰富，策略能力强', '制定运营策略，执行运营计划', '有产品运营经验优先', '运营管理岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('用户增长经理', '2', '25-40k', '高', '负责用户增长策略制定和执行。', '运营', 2, '3年以上', '本科及以上', '市场营销相关专业', '用户增长经验丰富，策略能力强', '制定增长策略，执行增长计划', '有增长经验优先', '核心增长岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('数据科学家', '2', '40-70k', '高', '负责数据建模和分析，支持业务决策。', '数据', 3, '5年以上', '硕士及以上', '统计学相关专业', '数据建模能力强，有项目经验', '建立数据模型，分析业务数据', '有数据科学经验优先', '核心数据岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('技术文档工程师', '2', '15-25k', '低', '负责技术文档编写和维护。', '技术', 4, '2年以上', '本科及以上', '计算机相关专业', '文档编写能力强，技术理解好', '编写技术文档，维护文档库', '有文档经验优先', '文档岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('设计主管', '1', '25-40k', '中', '负责设计团队管理，把控设计质量。', '设计', 1, '5年以上', '本科及以上', '设计相关专业', '设计管理经验丰富，审美能力强', '管理设计团队，把控设计质量', '有设计管理经验优先', '设计管理岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('测试开发工程师', '3', '20-35k', '中', '负责测试工具开发和自动化测试。', '测试', 2, '2年以上', '本科及以上', '计算机相关专业', '测试开发能力强，有自动化经验', '开发测试工具，编写自动化测试', '有测试开发经验优先', '测试开发岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '杭州西湖大学3栋', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('安全研究员', '2', '35-60k', '高', '负责安全漏洞研究和防护技术。', '安全', 3, '3年以上', '本科及以上', '信息安全相关专业', '安全研究能力强，有漏洞挖掘经验', '研究安全漏洞，开发防护技术', '有安全会议演讲优先', '核心安全岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '北京中南海紫光阁', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('战略投资经理', '1', '40-70k', '高', '负责战略投资分析，支持投资决策。', '投资', 4, '5年以上', '本科及以上', '金融相关专业', '投资分析经验丰富，战略思维强', '分析投资项目，支持战略决策', '有投资银行经验优先', '投资岗位', '9:00-18:00', 2, '2026-03-14 02:30:09', null, null, 'system', '2026-03-14 02:30:09', 'system', '2026-03-14 02:30:09', 0, 1, '深圳市南山区科技园', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('职场保洁', '1', '8K-10K', '', null, '', 7, '不限', '', '会扫地', '吃苦耐劳', '负责翠竹园小区的公共卫生', '', '', '10:00-20:00', 1, null, null, null, 'system', '2026-03-14 13:00:59', 'system', '2026-03-14 13:01:10', 0, 1, '深圳市南山区蛇口翠竹园', null, null, 0, 2, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('保安', '1', '10K-12K', '', null, '', 7, '', '', '', '高大威猛', '负责翠竹园门岗值班', '', '', '06:00-20:00', 2, null, null, null, 'system', '2026-03-14 13:02:47', 'system', '2026-03-14 17:54:01', 0, 1, '翠竹园门口', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('幼儿园老师', '2', '50', '', null, '', 7, '', '', '', '又好又高又比你知', '又热又累又困', '', '', '', 2, null, null, null, 'system', '2026-03-14 13:44:07', 'system', '2026-03-14 17:53:56', 0, 1, '幼儿园', null, null, 0, 0, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('晚托班老师', '2', '80', '', null, '', 7, '', '', '', '教学生', '老师', '', '', '', 2, null, null, null, 'system', '2026-03-14 13:53:43', 'system', '2026-03-14 17:53:52', 0, 1, '翠竹园', null, null, 1, 2, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('洗碗工', '1', '60', '', null, '', 7, '', '', '', '会洗澡', '洗碗', '', '', '', 2, null, null, null, 'system', '2026-03-14 13:56:14', 'system', '2026-03-14 17:53:48', 0, 1, '厨房', null, null, 1, 6, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('清洁工', '1', '100', '', null, '', 7, '', '', '', '会用扫把', '打扫卫生', '', '', '', 2, null, null, null, 'system', '2026-03-14 14:03:08', 'system', '2026-03-14 17:53:44', 0, 1, '篮球场', null, null, 1, 9, null);
INSERT INTO recruit_job_requirement (position_name, headcount, salary_range, priority, job_description, position_type, company_info_id, work_experience, education_requirement, major_requirement, job_requirements, job_responsibilities, other_requirements, job_highlights, work_time, publish_status, publish_date, wordpress_post_id, wordpress_post_url, creator, create_time, updater, update_time, deleted, tenant_id, work_location, latitude, longitude, application_count, view_count, work_form) VALUES ('厨师', '1', '100', '', null, '项目制（兼职）', 7, '5-10年', '硕士', '厨师相关专业', '会做粤菜、川菜、潮州菜', '炒菜
做饭
煮汤', '会用洗碗机', '弹性工作', '05:00-21:00', 2, null, null, null, 'system', '2026-03-14 18:02:28', 'system', '2026-03-14 18:04:52', 0, 1, '厨房', null, null, 2, 9, null);
INSERT INTO recruit_message (user_id, title, content, message_type, status, related_id, read_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (22, '欢迎使用招聘系统', '未读', 'SYSTEM', 1, null, '2026-01-25 20:27:09', 'system', '2026-01-24 04:40:23', 'system', '2026-01-25 20:27:09', 0, 1);
INSERT INTO recruit_message (user_id, title, content, message_type, status, related_id, read_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (22, '岗位推荐', '已读', 'SYSTEM', 1, null, '2026-01-25 19:56:22', 'system', '2026-01-24 04:40:23', 'system', '2026-01-25 12:26:33', 0, 1);
INSERT INTO recruit_message (user_id, title, content, message_type, status, related_id, read_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (22, '岗位推荐', '未读', 'INTERACTION', 1, null, '2026-01-25 20:27:06', 'system', '2026-01-24 04:40:23', 'system', '2026-01-25 20:27:06', 0, 1);
INSERT INTO recruit_message (user_id, title, content, message_type, status, related_id, read_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (24, 'ff', 'ffffffffffffffff', 'SYSTEM', 0, null, null, 'admin', '2026-02-08 22:17:47', null, '2026-02-08 22:17:47', 0, 1);
INSERT INTO recruit_message (user_id, title, content, message_type, status, related_id, read_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (24, 'sss', 'ffff', 'SYSTEM', 0, null, null, 'admin', '2026-02-08 22:18:51', null, '2026-02-08 22:18:51', 0, 1);
INSERT INTO recruit_message (user_id, title, content, message_type, status, related_id, read_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (25, 'asdfasdf', 'fffff', 'SYSTEM', 1, null, '2026-02-08 22:20:16', 'admin', '2026-02-08 22:20:08', 'system', '2026-02-08 22:20:16', 0, 1);
INSERT INTO recruit_message (user_id, title, content, message_type, status, related_id, read_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (25, 'sadfsdfasdfasdf', 'fadfadfadfa', 'INTERVIEW', 0, null, null, 'admin', '2026-02-08 22:20:33', null, '2026-02-08 22:20:33', 0, 1);
INSERT INTO recruit_message (user_id, title, content, message_type, status, related_id, read_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (25, 'asddddddddd', 'ffffffffffffffffffff', 'ADMIN', 0, null, null, 'admin', '2026-02-08 22:20:50', null, '2026-02-08 22:20:50', 0, 1);
INSERT INTO recruit_message (user_id, title, content, message_type, status, related_id, read_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (3, 'xxx', 'fffff', 'ADMIN', 1, null, '2026-02-16 12:33:25', 'admin', '2026-02-16 12:33:10', 'system', '2026-02-16 12:33:25', 0, 1);
INSERT INTO recruit_message (user_id, title, content, message_type, status, related_id, read_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (35, '投递状态更新', '您的投递状态已从 待处理 变更为 已通过', 'APPLICATION', 0, 21, null, 'system', '2026-03-14 14:30:19', null, null, 0, 1);
INSERT INTO recruit_message (user_id, title, content, message_type, status, related_id, read_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (33, '投递状态更新', '您的投递状态已从 待处理 变更为 审核中', 'APPLICATION', 0, 16, null, 'system', '2026-03-14 14:35:45', null, null, 0, 1);
INSERT INTO recruit_message (user_id, title, content, message_type, status, related_id, read_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (73, '投递状态更新', '您的投递状态已从 待处理 变更为 已通过', 'APPLICATION', 0, 25, null, 'system', '2026-03-14 18:28:04', null, null, 0, 1);
INSERT INTO recruit_message (user_id, title, content, message_type, status, related_id, read_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (73, '投递状态更新', '您的投递状态已从 待处理 变更为 审核中', 'APPLICATION', 0, 26, null, 'system', '2026-03-14 18:28:17', null, null, 0, 1);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (27, '{
  "基本信息摘要": {
    "姓名": "黄彬宇",
    "性别": "男",
    "年龄": "",
    "学历": "硕士",
    "专业": "能源动力工程",
    "工作年限": "约2年"
  },
  "职业分析": {
    "职位方向": "能源动力/热管理工程师、电池热管理研发工程师、新能源材料研发工程师",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": "积极求职（简历近期更新）"
  },
  "能力评估": {
    "核心技能": [
      "锂电池热管理系统设计与研发",
      "复合相变材料（PCM）开发与性能优化",
      "工程费用计算与控制（造价）",
      "能源动力工程理论与应用",
      "实验设计与性能测试"
    ],
    "软技能": [
      "科研能力",
      "问题解决能力",
      "实践操作能力"
    ],
    "技术栈": [
      "材料表征（EG、SEM、XRD）",
      "仿真软件（ANSYS Fluent）",
      "绘图软件（AutoCAD、Solidworks）",
      "数据分析软件（Origin）",
      "办公软件（Office）",
      "图像处理（Photoshop）"
    ],
    "语言能力": [
      "英语（CET-4）"
    ],
    "证书资质": [
      "二级建造师（建筑工程）",
      "计算机二级（C++）",
      "C1驾照"
    ]
  },
  "经验分析": {
    "行业背景": [
      "燃气工程",
      "新能源电池",
      "检测认证"
    ],
    "职能经历": [
      "造价工程",
      "专业实践（研发与实验）",
      "科研项目核心成员"
    ],
    "项目经验": [
      "基于复合相变材料的锂电池热管理系统研究（硕士课题）"
    ],
    "管理经验": "",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "硕士",
    "毕业院校": "东莞理工学院",
    "专业领域": "能源动力工程",
    "在校表现": "优秀研究生、获得二等奖学金、拥有SCI论文及多项实用新型专利"
  },
  "人才画像": {
    "人才类型": "技术研发型人才",
    "核心优势": [
      "扎实的能源动力工程专业背景（本硕一致）",
      "聚焦锂电池热管理前沿领域，具备从材料研发到系统应用的完整科研与实践经验",
      "拥有高质量的学术成果（SCI论文、专利）",
      "兼具工程实践（造价）与科研实验双重经验",
      "获得行业相关资质证书（二级建造师）"
    ],
    "发展潜力": "高。在新能源，特别是电池热管理这一高增长领域，具备明确的研究方向和初步成果，从学术到应用转化路径清晰。",
    "适配岗位": [
      "电池热管理工程师",
      "新能源材料研发工程师",
      "储能系统工程师",
      "能源动力工程师",
      "研发工程师（热管理方向）"
    ]
  },
  "匹配度分析": {
    "热门行业匹配度": [
      "新能源（锂电池）: 高度匹配",
      "储能: 高度匹配",
      "智能制造: 部分匹配"
    ],
    "高需求技能匹配": [
      "电池热管理技术: 高度匹配",
      "相变材料研发: 高度匹配",
      "仿真与建模: 部分匹配"
    ],
    "薪资竞争力": "具备竞争力。作为拥有高质量科研成果和行业实践经验的硕士，在新能源热门赛道具备议价基础。",
    "市场价值": "较高。属于新能源领域紧缺的交叉学科（材料+热管理+能源）技术研发人才，市场需求旺盛。"
  },
  "发展建议": {
    "技能提升": [
      "深化电池系统仿真与建模能力",
      "学习电池管理系统（BMS）相关知识",
      "提升项目管理与跨部门沟通能力"
    ],
    "职业规划": "建议深耕电池热管理或储能热管理领域，目标成为该领域的技术专家或研发负责人。可优先选择新能源汽车、储能系统集成商或专业电池企业的研发岗位。",
    "学习方向": [
      "先进电池技术",
      "热管理系统控制策略",
      "储能系统集成技术",
      "项目管理知识"
    ],
    "证书考取": [
      "PMP项目管理专业人士资格认证",
      "英语六级（如未通过）以提升外文文献阅读与国际交流能力"
    ]
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-02T20:29:03.140373",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2025-12-02 20:29:03', 'system', '2025-11-30 23:13:31', null, '2025-12-02 20:29:03', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (22, '{
  "基本信息摘要": {
    "姓名": "封天雨",
    "性别": "男",
    "年龄": "23",
    "学历": "硕士",
    "专业": "材料工程",
    "工作年限": "0.5"
  },
  "职业分析": {
    "职位方向": "材料研发工程师、工艺工程师、应用工程师、技术项目管理",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": "应届毕业生（2026年毕业）"
  },
  "能力评估": {
    "核心技能": [
      "高分子材料合成与设计",
      "材料表征与分析",
      "实验设计与执行",
      "工艺参数优化",
      "项目管理",
      "技术文档撰写"
    ],
    "软技能": [
      "项目管理能力",
      "独立研究能力",
      "数据分析能力",
      "实验室管理能力"
    ],
    "技术栈": [
      "有机硅树脂合成",
      "分子结构设计",
      "微生物传感",
      "梯度湿润抗菌超滑表面",
      "摩擦纳米发电机"
    ],
    "语言能力": [
      "英语（CET-4，良好的听说读写能力）"
    ],
    "证书资质": [
      "大学英语四级(CET-4)",
      "校级二等奖学金"
    ]
  },
  "经验分析": {
    "行业背景": [
      "钢铁冶金",
      "化工涂料",
      "新材料研发"
    ],
    "职能经历": [
      "技术管理辅助",
      "工艺检测",
      "材料研发",
      "项目负责人"
    ],
    "项目经验": [
      "室温湿气固化有机硅树脂产品开发",
      "基于梯度湿润抗菌超滑表面的微生物即时检测传感研究"
    ],
    "管理经验": "作为项目课题负责人，负责项目方案设计、研究思路和实验框架制定、实验执行及数据整理分析",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "硕士",
    "毕业院校": "广州大学",
    "专业领域": "材料工程（高分子聚合物、微生物传感、摩擦纳米发电机方向）",
    "在校表现": "学术成果突出，已参与发表一篇SCI论文（IF:13.2），两项发明专利，一篇SCI一区论文在投（IF=13.2）；获得校级二等奖学金"
  },
  "人才画像": {
    "人才类型": "科研型技术人才/研发工程师",
    "核心优势": [
      "扎实的材料工程与化学工程理论基础",
      "丰富的实验室操作与材料表征经验",
      "前沿的科研项目经历与显著的学术成果（SCI论文、专利）",
      "从工艺检测到独立研发的项目全流程经验",
      "优秀的项目管理与执行能力"
    ],
    "发展潜力": "高。具备扎实的科研基础、前沿的研究视野和独立解决问题的能力，在功能高分子材料、传感材料等前沿领域有明确的研究方向和成果，适合向高级研发工程师、技术专家或研发项目管理方向发展。",
    "适配岗位": [
      "材料研发工程师",
      "工艺工程师",
      "应用工程师",
      "技术项目管理（助理）",
      "科研助理"
    ]
  },
  "匹配度分析": {
    "热门行业匹配度": [
      "新能源材料",
      "生物医用材料",
      "功能涂层材料",
      "先进制造",
      "传感器"
    ],
    "高需求技能匹配": [
      "新材料研发",
      "材料表征",
      "实验设计",
      "数据分析",
      "项目管理"
    ],
    "薪资竞争力": "作为应届硕士，其突出的科研项目经历和学术成果（高IF论文、专利）将显著提升其起薪竞争力，预计高于同专业应届生平均水平。",
    "市场价值": "在材料、化工、新能源等领域的高端研发岗位中具有较高市场价值，尤其受到注重创新和研发实力的企业青睐。"
  },
  "发展建议": {
    "技能提升": [
      "深化特定材料领域（如有机硅、传感材料）的产业化知识",
      "学习实验数据管理与分析的高级软件（如Python、MATLAB）",
      "加强专利撰写与知识产权布局能力",
      "提升技术方案宣讲与沟通能力"
    ],
    "职业规划": "建议优先进入企业的核心研发部门或国家级/省级重点实验室，积累从实验室到中试的完整项目经验。未来3-5年可定位为高级研发工程师或技术项目经理。",
    "学习方向": [
      "材料计算与模拟",
      "产品化流程与质量管理体系（如ISO）",
      "行业前沿动态（如可穿戴电子、生物传感器）",
      "技术成果转化与商业化的相关知识"
    ],
    "证书考取": [
      "大学英语六级(CET-6)",
      "项目管理专业人士资格认证（PMP，为未来管理方向准备）",
      "相关行业认证（视具体就业领域而定）"
    ]
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-02T20:28:11.756270",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2025-12-02 20:28:12', 'system', '2025-12-02 19:54:06', null, '2025-12-02 20:28:12', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (19, '{
  "基本信息摘要": {
    "姓名": "温志林",
    "性别": "男",
    "年龄": "",
    "学历": "博士",
    "专业": "材料与化工",
    "工作年限": "0"
  },
  "职业分析": {
    "职位方向": "材料研发、化工工艺、新能源材料、先进制造",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": "应届博士生（预计2026年毕业）"
  },
  "能力评估": {
    "核心技能": [
      "材料科学与工程",
      "化工工艺",
      "材料成型与控制"
    ],
    "软技能": [],
    "技术栈": [],
    "语言能力": [],
    "证书资质": []
  },
  "经验分析": {
    "行业背景": [],
    "职能经历": [],
    "项目经验": [],
    "管理经验": "",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "博士",
    "毕业院校": "华南理工大学",
    "专业领域": "材料与化工（机械与汽车工程学院）",
    "在校表现": "本硕博均为材料相关专业，教育背景连贯且专业聚焦。本科为材料成型及控制工程（安徽工业大学），硕博为材料与化工（华南理工大学），具备扎实的理论基础和系统的专业训练。"
  },
  "人才画像": {
    "人才类型": "技术专家/研发型人才",
    "核心优势": [
      "顶尖院校博士学历（华南理工大学）",
      "材料与化工领域深度且连贯的专业背景",
      "本硕博均为材料科学核心方向，理论功底扎实",
      "应届身份，可塑性强，适合培养为研发骨干"
    ],
    "发展潜力": "高潜力研发人才，具备在材料、化工、新能源、先进制造等领域从事前沿技术研发的潜力。",
    "适配岗位": [
      "材料研发工程师",
      "工艺工程师",
      "电池材料工程师",
      "高分子材料工程师",
      "失效分析工程师",
      "博士后研究员"
    ]
  },
  "匹配度分析": {
    "热门行业匹配度": [
      "新能源（电池材料）",
      "半导体材料",
      "先进制造",
      "化工新材料"
    ],
    "高需求技能匹配": [
      "材料研发",
      "工艺开发",
      "实验设计与分析"
    ],
    "薪资竞争力": "应届博士在材料化工领域起薪较高，具体取决于行业和地域。",
    "市场价值": "作为顶尖工科院校的应届博士，在材料、新能源等国家重点发展领域具有较高的市场关注度和竞争力。"
  },
  "发展建议": {
    "技能提升": [
      "补充具体实验技能（如SEM/TEM/XRD等材料表征技术）",
      "学习模拟计算软件（如Materials Studio, COMSOL）",
      "提升数据分析与科研绘图能力",
      "了解特定行业（如锂电、半导体）的工艺与标准"
    ],
    "职业规划": "建议聚焦于新能源材料、半导体材料或高端化工等高速发展赛道，从研发工程师岗位起步，积累项目经验，逐步向技术专家或项目负责人方向发展。",
    "学习方向": [
      "特定材料体系（如正负极材料、陶瓷材料、高分子复合材料）的深入知识",
      "行业法规与标准",
      "项目管理基础知识"
    ],
    "证书考取": []
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-02T20:26:34.637961",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2025-12-02 20:26:35', 'system', '2025-12-02 20:14:22', null, '2025-12-02 20:26:35', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (3, '{
  "基本信息摘要": {
    "姓名": "张三",
    "性别": "男",
    "年龄": "",
    "学历": "",
    "专业": "佛学",
    "工作年限": ""
  },
  "职业分析": {
    "职位方向": "",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": ""
  },
  "能力评估": {
    "核心技能": [],
    "软技能": [],
    "技术栈": [],
    "语言能力": [],
    "证书资质": []
  },
  "经验分析": {
    "行业背景": [],
    "职能经历": [],
    "项目经验": [],
    "管理经验": "",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "",
    "毕业院校": "",
    "专业领域": "佛学",
    "在校表现": ""
  },
  "人才画像": {
    "人才类型": "",
    "核心优势": [
      "佛学专业背景"
    ],
    "发展潜力": "",
    "适配岗位": [
      "宗教研究",
      "文化传播",
      "哲学教育",
      "人文社科研究",
      "心灵关怀相关领域"
    ]
  },
  "匹配度分析": {
    "热门行业匹配度": [],
    "高需求技能匹配": [],
    "薪资竞争力": "",
    "市场价值": ""
  },
  "发展建议": {
    "技能提升": [
      "补充具体专业技能或软技能信息"
    ],
    "职业规划": "建议明确求职意向，补充教育背景、工作/项目经验、技能等详细信息，以进行更精准的职业定位。",
    "学习方向": [
      "根据目标岗位补充相关领域知识与技能"
    ],
    "证书考取": []
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-14T15:10:10.458415",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2025-12-14 15:10:10', 'system', '2025-12-14 15:10:10', null, '2025-12-14 15:10:10', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (33, '{
  "基本信息摘要": {
    "姓名": "穆红霞",
    "性别": "女",
    "年龄": "",
    "学历": "研究生",
    "专业": "外国语言学及应用语言学",
    "工作年限": "约4年4个月"
  },
  "职业分析": {
    "职位方向": "海外销售运营/海外商务管理",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": "活跃求职中（简历更新于2025-12-02）"
  },
  "能力评估": {
    "核心技能": [
      "销售运营管理",
      "供应链进销存管理",
      "销售渠道监测与分析",
      "流程体系建设与优化",
      "商务谈判",
      "订单交付管理",
      "物流协调"
    ],
    "软技能": [
      "跨部门沟通与协调",
      "团队建设与管理",
      "数据分析与决策",
      "培训与赋能",
      "项目管理"
    ],
    "技术栈": [
      "CRM系统"
    ],
    "语言能力": [
      "英语（精通：专八、雅思7分、高级BEC、高级口译）",
      "法语（熟练：DELF B2、四级优秀）"
    ],
    "证书资质": [
      "英语专业八级证书",
      "英语高级BEC证书",
      "上海高级口译证书",
      "雅思7分",
      "高中英语教师资格证",
      "法语DELF B2证书",
      "法语四级（优秀）"
    ]
  },
  "经验分析": {
    "行业背景": [
      "消费电子（电子烟）",
      "通信/网络设备"
    ],
    "职能经历": [
      "海外销售运营高级经理",
      "海外商务经理"
    ],
    "项目经验": [
      "从0到1搭建海外销售运营团队",
      "海外销售运营流程体系建设与优化",
      "多国代理与子公司进销存统管项目",
      "欧洲2B大客户订单交付管理"
    ],
    "管理经验": "具备团队管理经验，曾从0到1搭建并管理2人团队；具备跨部门协调与管理经验，对接财务、供应链、制造、研发等多部门。",
    "团队规模": "2人（直接下属）"
  },
  "教育背景": {
    "最高学历": "研究生",
    "毕业院校": "陕西师范大学",
    "专业领域": "外国语言学及应用语言学",
    "在校表现": ""
  },
  "人才画像": {
    "人才类型": "复合型国际化运营管理人才",
    "核心优势": [
      "出色的双语（英法）能力，为国际化业务提供强大支撑",
      "兼具销售运营、供应链管理和商务管理的复合型经验",
      "具备从0到1搭建团队和流程体系的能力",
      "拥有管理多国代理和子公司复杂业务的经验",
      "优秀的跨部门沟通和项目管理能力"
    ],
    "发展潜力": "高。具备扎实的业务运营功底和国际化视野，语言优势突出，有从执行向策略和管理发展的清晰路径，适合在跨国企业或出海业务中担任核心运营管理角色。",
    "适配岗位": [
      "海外销售运营经理/总监",
      "国际业务运营经理",
      "海外商务经理/总监",
      "供应链运营经理（侧重销售端）",
      "客户成功经理（面向大客户/国际客户）"
    ]
  },
  "匹配度分析": {
    "热门行业匹配度": [
      "跨境电商/品牌出海（高度匹配）",
      "消费电子出海（高度匹配）",
      "智能制造/硬件出海（匹配）",
      "互联网国际化业务（匹配）"
    ],
    "高需求技能匹配": [
      "国际化运营管理（高度匹配）",
      "供应链协同（匹配）",
      "数据分析驱动业务（匹配）",
      "跨文化沟通（高度匹配）"
    ],
    "薪资竞争力": "具备4年以上中大型企业海外核心运营经验，且拥有稀缺的双语能力和管理经验，在出海赛道薪资竞争力强，预计处于市场中高水平。",
    "市场价值": "在“国内品牌出海”和“全球化运营”的大趋势下，其复合型技能和经验具有较高的市场稀缺性和价值，尤其受到布局海外市场的科技和消费类公司的青睐。"
  },
  "发展建议": {
    "技能提升": [
      "深入学习数据分析和商业智能（BI）工具，以提升数据驱动决策的能力",
      "补充国际金融、外汇风险管控相关知识",
      "了解目标市场（如欧美、东南亚）的本地法律法规和商业文化"
    ],
    "职业规划": "可沿“海外运营专家 -> 海外运营负责人 -> 国际业务总监”路径发展。短期内可瞄准中型以上出海企业的海外运营负责人岗位，长期可向全面负责国际业务（销售、市场、运营）的战略管理岗位迈进。",
    "学习方向": [
      "数字化供应链管理",
      "国际市场营销策略",
      "海外本地化运营",
      "领导力与战略管理"
    ],
    "证书考取": [
      "项目管理专业人士（PMP）",
      "供应链管理相关证书（如CSCP）",
      "特定目标市场的商业或法律入门证书"
    ]
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-14T15:12:20.032580",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2025-12-14 15:12:20', 'system', '2025-12-14 15:12:20', null, '2025-12-14 15:12:20', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (32, '{
  "基本信息摘要": {
    "姓名": "杨德翌",
    "性别": "男",
    "年龄": "55",
    "学历": "本科",
    "专业": "二中",
    "工作年限": "无法确定"
  },
  "职业分析": {
    "职位方向": "",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": "未知"
  },
  "能力评估": {
    "核心技能": [],
    "软技能": [],
    "技术栈": [],
    "语言能力": [],
    "证书资质": []
  },
  "经验分析": {
    "行业背景": [],
    "职能经历": [],
    "项目经验": [],
    "管理经验": "",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "本科",
    "毕业院校": "育才",
    "专业领域": "二中",
    "在校表现": ""
  },
  "人才画像": {
    "人才类型": "基础信息型人才",
    "核心优势": [
      "本科学历背景"
    ],
    "发展潜力": "基于现有信息难以评估，需补充详细履历",
    "适配岗位": []
  },
  "匹配度分析": {
    "热门行业匹配度": [],
    "高需求技能匹配": [],
    "薪资竞争力": "无法评估",
    "市场价值": "无法评估，简历信息严重不足"
  },
  "发展建议": {
    "技能提升": [
      "建议补充详细的技能描述"
    ],
    "职业规划": "建议完善简历，补充详细的工作经历、项目经验、技能证书等信息，以便进行准确的职业定位和规划。",
    "学习方向": [
      "根据目标职位补充相关领域知识"
    ],
    "证书考取": [
      "根据目标行业考取相关职业资格证书"
    ]
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-14T15:14:25.168203",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2025-12-14 15:14:25', 'system', '2025-12-14 15:14:25', null, '2025-12-14 15:14:25', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (31, '{
  "基本信息摘要": {
    "姓名": "xxxx",
    "性别": "男",
    "年龄": "",
    "学历": "",
    "专业": "",
    "工作年限": ""
  },
  "职业分析": {
    "职位方向": "xxxx",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": "活跃求职中"
  },
  "能力评估": {
    "核心技能": [],
    "软技能": [],
    "技术栈": [],
    "语言能力": [],
    "证书资质": []
  },
  "经验分析": {
    "行业背景": [],
    "职能经历": [],
    "项目经验": [],
    "管理经验": "",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "",
    "毕业院校": "",
    "专业领域": "",
    "在校表现": ""
  },
  "人才画像": {
    "人才类型": "基础求职者",
    "核心优势": [
      "联系方式完整",
      "求职意向明确"
    ],
    "发展潜力": "信息不足，无法评估",
    "适配岗位": [
      "xxxx"
    ]
  },
  "匹配度分析": {
    "热门行业匹配度": [],
    "高需求技能匹配": [],
    "薪资竞争力": "信息不足，无法评估",
    "市场价值": "信息不足，无法评估"
  },
  "发展建议": {
    "技能提升": [
      "补充简历中的技能描述"
    ],
    "职业规划": "完善个人简历，明确职业发展路径",
    "学习方向": [
      "根据目标职位xxxx补充相关领域知识"
    ],
    "证书考取": [
      "根据目标职位xxxx考取相关入门证书"
    ]
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-14T15:50:01.424120",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2025-12-14 15:50:01', 'system', '2025-12-14 15:50:01', null, '2025-12-14 15:50:01', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (30, '{
  "基本信息摘要": {
    "姓名": "杨德翌",
    "性别": "男",
    "年龄": "",
    "学历": "本科",
    "专业": "",
    "工作年限": ""
  },
  "职业分析": {
    "职位方向": "",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": ""
  },
  "能力评估": {
    "核心技能": [],
    "软技能": [],
    "技术栈": [],
    "语言能力": [],
    "证书资质": []
  },
  "经验分析": {
    "行业背景": [],
    "职能经历": [],
    "项目经验": [],
    "管理经验": "",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "本科",
    "毕业院校": "育才",
    "专业领域": "",
    "在校表现": ""
  },
  "人才画像": {
    "人才类型": "",
    "核心优势": [],
    "发展潜力": "",
    "适配岗位": []
  },
  "匹配度分析": {
    "热门行业匹配度": [],
    "高需求技能匹配": [],
    "薪资竞争力": "",
    "市场价值": ""
  },
  "发展建议": {
    "技能提升": [],
    "职业规划": "",
    "学习方向": [],
    "证书考取": []
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-14T15:50:15.138061",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2025-12-14 15:50:15', 'system', '2025-12-14 15:50:15', null, '2025-12-14 15:50:15', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (28, '{
  "基本信息摘要": {
    "姓名": "刘德杨",
    "性别": "男",
    "年龄": "54",
    "学历": "本科",
    "专业": "测试",
    "工作年限": ""
  },
  "职业分析": {
    "职位方向": "",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": "待分析"
  },
  "能力评估": {
    "核心技能": [],
    "软技能": [],
    "技术栈": [],
    "语言能力": [],
    "证书资质": []
  },
  "经验分析": {
    "行业背景": [],
    "职能经历": [],
    "项目经验": [],
    "管理经验": "",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "本科",
    "毕业院校": "测试",
    "专业领域": "测试",
    "在校表现": ""
  },
  "人才画像": {
    "人才类型": "待评估",
    "核心优势": [],
    "发展潜力": "待评估",
    "适配岗位": []
  },
  "匹配度分析": {
    "热门行业匹配度": [],
    "高需求技能匹配": [],
    "薪资竞争力": "待评估",
    "市场价值": "待评估"
  },
  "发展建议": {
    "技能提升": [],
    "职业规划": "简历信息严重不足，建议补充详细的工作经历、项目经验、技能证书等关键信息，以便进行准确的人才评估和职业规划。",
    "学习方向": [],
    "证书考取": []
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-14T15:55:05.976379",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2025-12-14 15:55:06', 'system', '2025-12-14 15:55:06', null, '2025-12-14 15:55:06', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (20, '{
  "基本信息摘要": {
    "姓名": "李恺琳",
    "性别": "女",
    "年龄": "",
    "学历": "硕士",
    "专业": "材料与化工",
    "工作年限": "0"
  },
  "职业分析": {
    "职位方向": "材料研发、化工工艺、新能源材料、分析检测、技术支持",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": "应届毕业生/在校生（预计2026年毕业）"
  },
  "能力评估": {
    "核心技能": [],
    "软技能": [],
    "技术栈": [],
    "语言能力": [],
    "证书资质": []
  },
  "经验分析": {
    "行业背景": [],
    "职能经历": [],
    "项目经验": [],
    "管理经验": "",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "硕士",
    "毕业院校": "暨南大学",
    "专业领域": "材料与化工",
    "在校表现": ""
  },
  "人才画像": {
    "人才类型": "科研型/技术型应届生",
    "核心优势": [
      "重点院校硕士学历",
      "材料与化工专业背景",
      "应届生可塑性强"
    ],
    "发展潜力": "高（具备扎实的专业理论基础，处于职业起步阶段，发展空间大）",
    "适配岗位": [
      "材料研发工程师",
      "工艺工程师",
      "分析测试工程师",
      "技术管培生",
      "实验室研究员"
    ]
  },
  "匹配度分析": {
    "热门行业匹配度": [
      "新能源",
      "半导体",
      "先进制造",
      "化工新材料"
    ],
    "高需求技能匹配": [],
    "薪资竞争力": "应届硕士市场平均水平",
    "市场价值": "潜力型（当前价值基于学历和专业背景，实际价值需通过实习/项目经验积累后提升）"
  },
  "发展建议": {
    "技能提升": [
      "实验室仪器操作",
      "材料表征技术",
      "数据分析软件（如Origin, MATLAB）",
      "CAD/化工模拟软件"
    ],
    "职业规划": "建议在毕业前寻找与专业相关的实习，积累项目经验，明确具体的行业和岗位方向。",
    "学习方向": [
      "新能源材料（如锂电池、光伏材料）",
      "半导体材料",
      "高分子材料",
      "计算材料学"
    ],
    "证书考取": [
      "实验室安全证书",
      "ISO质量管理体系内审员",
      "材料工程师相关资格认证（视具体职业方向而定）"
    ]
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-14T17:37:31.833073",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2025-12-14 17:37:32', 'system', '2025-12-14 17:37:32', null, '2025-12-14 17:37:32', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, '{
  "基本信息摘要": {
    "姓名": "aaa",
    "性别": "男",
    "年龄": "",
    "学历": "",
    "专业": "bb",
    "工作年限": ""
  },
  "职业分析": {
    "职位方向": "",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": ""
  },
  "能力评估": {
    "核心技能": [],
    "软技能": [],
    "技术栈": [],
    "语言能力": [],
    "证书资质": []
  },
  "经验分析": {
    "行业背景": [],
    "职能经历": [],
    "项目经验": [],
    "管理经验": "",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "",
    "毕业院校": "",
    "专业领域": "bb",
    "在校表现": ""
  },
  "人才画像": {
    "人才类型": "",
    "核心优势": [],
    "发展潜力": "",
    "适配岗位": []
  },
  "匹配度分析": {
    "热门行业匹配度": [],
    "高需求技能匹配": [],
    "薪资竞争力": "",
    "市场价值": ""
  },
  "发展建议": {
    "技能提升": [],
    "职业规划": "",
    "学习方向": [],
    "证书考取": []
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-14T18:41:53.430107",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2025-12-14 18:41:53', 'system', '2025-12-14 18:41:53', null, '2025-12-14 18:41:53', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, '{
  "基本信息摘要": {
    "姓名": "sss",
    "性别": "男",
    "年龄": "",
    "学历": "",
    "专业": "bb",
    "工作年限": ""
  },
  "职业分析": {
    "职位方向": "",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": ""
  },
  "能力评估": {
    "核心技能": [],
    "软技能": [],
    "技术栈": [],
    "语言能力": [],
    "证书资质": []
  },
  "经验分析": {
    "行业背景": [],
    "职能经历": [],
    "项目经验": [],
    "管理经验": "",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "",
    "毕业院校": "",
    "专业领域": "bb",
    "在校表现": ""
  },
  "人才画像": {
    "人才类型": "",
    "核心优势": [],
    "发展潜力": "",
    "适配岗位": []
  },
  "匹配度分析": {
    "热门行业匹配度": [],
    "高需求技能匹配": [],
    "薪资竞争力": "",
    "市场价值": ""
  },
  "发展建议": {
    "技能提升": [],
    "职业规划": "",
    "学习方向": [],
    "证书考取": []
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-14T20:47:31.832219",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2025-12-14 20:47:32', 'system', '2025-12-14 20:47:32', null, '2025-12-14 20:47:32', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (4, '{
  "基本信息摘要": {
    "姓名": "张三",
    "性别": "男",
    "年龄": "",
    "学历": "",
    "专业": "佛学",
    "工作年限": ""
  },
  "职业分析": {
    "职位方向": "",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": "已投递简历"
  },
  "能力评估": {
    "核心技能": [],
    "软技能": [],
    "技术栈": [],
    "语言能力": [],
    "证书资质": []
  },
  "经验分析": {
    "行业背景": [],
    "职能经历": [],
    "项目经验": [],
    "管理经验": "",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "",
    "毕业院校": "",
    "专业领域": "佛学",
    "在校表现": ""
  },
  "人才画像": {
    "人才类型": "",
    "核心优势": [
      "佛学专业背景"
    ],
    "发展潜力": "",
    "适配岗位": []
  },
  "匹配度分析": {
    "热门行业匹配度": [],
    "高需求技能匹配": [],
    "薪资竞争力": "",
    "市场价值": ""
  },
  "发展建议": {
    "技能提升": [],
    "职业规划": "建议补充完整的教育背景、工作经历、技能证书等信息，以便进行更精准的人才评估和职业规划。",
    "学习方向": [],
    "证书考取": []
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-14T20:47:44.217157",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2025-12-14 20:47:44', 'system', '2025-12-14 20:47:44', null, '2025-12-14 20:47:44', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (5, '{
  "基本信息摘要": {
    "姓名": "张三",
    "性别": "女",
    "年龄": "9",
    "学历": "大专",
    "专业": "佛学111",
    "工作年限": "0"
  },
  "职业分析": {
    "职位方向": "前端",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": "活跃求职中"
  },
  "能力评估": {
    "核心技能": [],
    "软技能": [],
    "技术栈": [],
    "语言能力": [],
    "证书资质": []
  },
  "经验分析": {
    "行业背景": [],
    "职能经历": [],
    "项目经验": [],
    "管理经验": "",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "大专",
    "毕业院校": "清华111",
    "专业领域": "佛学111",
    "在校表现": ""
  },
  "人才画像": {
    "人才类型": "初级技术人才/应届生",
    "核心优势": [
      "明确的职业方向（前端）"
    ],
    "发展潜力": "待评估，需结合技能与项目经验进一步判断",
    "适配岗位": [
      "初级前端开发工程师",
      "前端实习生"
    ]
  },
  "匹配度分析": {
    "热门行业匹配度": [
      "互联网/科技行业（前端岗位需求旺盛）"
    ],
    "高需求技能匹配": [],
    "薪资竞争力": "缺乏工作经验与技能信息，难以评估",
    "市场价值": "初级/入门水平，市场价值取决于具体技能掌握程度"
  },
  "发展建议": {
    "技能提升": [
      "HTML/CSS/JavaScript核心前端技术",
      "主流前端框架（如Vue.js, React）",
      "版本控制工具（如Git）"
    ],
    "职业规划": "建议补充完整简历信息，尤其是技能、项目经验与实习经历，以明确技术栈与能力水平，并寻求前端实习或初级岗位积累经验。",
    "学习方向": [
      "前端开发基础与进阶",
      "计算机科学基础知识",
      "UI/UX设计基础"
    ],
    "证书考取": []
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-14T20:48:01.930079",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2025-12-14 20:48:02', 'system', '2025-12-14 20:48:02', null, '2025-12-14 20:48:02', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (6, '{
  "基本信息摘要": {
    "姓名": "张三",
    "性别": "女",
    "年龄": "约9岁",
    "学历": "",
    "专业": "佛学",
    "工作年限": "0年"
  },
  "职业分析": {
    "职位方向": "",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": "未知"
  },
  "能力评估": {
    "核心技能": [],
    "软技能": [],
    "技术栈": [],
    "语言能力": [],
    "证书资质": []
  },
  "经验分析": {
    "行业背景": [],
    "职能经历": [],
    "项目经验": [],
    "管理经验": "",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "",
    "毕业院校": "清华",
    "专业领域": "佛学",
    "在校表现": ""
  },
  "人才画像": {
    "人才类型": "应届生/在校生",
    "核心优势": [
      "顶尖院校背景（清华）",
      "独特专业背景（佛学）"
    ],
    "发展潜力": "具备名校背景，专业独特，但缺乏实践经验，需明确职业方向并积累相关技能。",
    "适配岗位": [
      "人文社科研究助理",
      "文化机构相关岗位",
      "教育行业基础岗位"
    ]
  },
  "匹配度分析": {
    "热门行业匹配度": [],
    "高需求技能匹配": [],
    "薪资竞争力": "暂无数据，缺乏工作经验，市场竞争力待评估。",
    "市场价值": "当前市场价值主要基于名校背景，但因专业冷门且无实践经验，价值受限，需通过实习或项目经验提升。"
  },
  "发展建议": {
    "技能提升": [
      "明确职业方向，补充目标岗位所需的核心技能（如研究能力、写作能力、办公软件等）",
      "积累至少1-2段相关实习经历"
    ],
    "职业规划": "建议尽快明确职业方向（如学术研究、文化传播、教育等），并针对性地补充实践经验和技能。",
    "学习方向": [
      "结合佛学专业，拓展学习宗教学、哲学、历史学、社会学等相关领域知识",
      "学习数据分析、新媒体运营等实用技能以增加就业广度"
    ],
    "证书考取": [
      "根据明确的职业方向，考取相关职业资格证书（如教师资格证等）"
    ]
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-14T20:48:22.491336",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2025-12-14 20:48:23', 'system', '2025-12-14 20:48:23', null, '2025-12-14 20:48:23', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (7, '{
  "基本信息摘要": {
    "姓名": "张三",
    "性别": "男",
    "年龄": "约9岁",
    "学历": "大专",
    "专业": "佛学",
    "工作年限": "0年"
  },
  "职业分析": {
    "职位方向": "前端开发",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": "主动求职"
  },
  "能力评估": {
    "核心技能": [],
    "软技能": [],
    "技术栈": [],
    "语言能力": [],
    "证书资质": []
  },
  "经验分析": {
    "行业背景": [],
    "职能经历": [],
    "项目经验": [],
    "管理经验": "",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "大专",
    "毕业院校": "清华大学",
    "专业领域": "佛学",
    "在校表现": ""
  },
  "人才画像": {
    "人才类型": "初级人才/应届生",
    "核心优势": [
      "清华大学背景（需核实）"
    ],
    "发展潜力": "待评估，教育背景与求职方向存在显著差异，需补充技能与项目经验证明转行意愿与能力。",
    "适配岗位": [
      "前端开发实习生",
      "初级前端工程师"
    ]
  },
  "匹配度分析": {
    "热门行业匹配度": [
      "互联网/科技行业：匹配度低，专业背景不匹配，技能信息缺失"
    ],
    "高需求技能匹配": [],
    "薪资竞争力": "缺乏竞争力",
    "市场价值": "较低。简历信息严重不足，专业与目标职位不符，无相关经验与技能展示，市场价值主要依赖毕业院校声誉（需核实），需大幅补充有效信息。"
  },
  "发展建议": {
    "技能提升": [
      "HTML/CSS/JavaScript核心前端技能",
      "至少掌握一种主流前端框架（如React、Vue）",
      "版本控制工具Git"
    ],
    "职业规划": "建议明确职业转型路径，通过系统学习、项目实践和实习积累前端开发经验，弥补专业背景的不足。",
    "学习方向": [
      "前端开发全栈知识体系",
      "计算机科学基础知识（数据结构、算法）",
      "UI/UX设计基础"
    ],
    "证书考取": [
      "相关在线课程或培训证书（如FreeCodeCamp、Coursera前端专项）"
    ]
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-14T20:48:42.302746",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2025-12-14 20:48:42', 'system', '2025-12-14 20:48:42', null, '2025-12-14 20:48:42', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (25, '{
  "基本信息摘要": {
    "姓名": "陈茵芝",
    "性别": "女",
    "年龄": "",
    "学历": "硕士",
    "专业": "材料工程",
    "工作年限": ""
  },
  "职业分析": {
    "职位方向": "材料研发工程师/工艺工程师/研发项目管理",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": ""
  },
  "能力评估": {
    "核心技能": [
      "靶材制备工艺设计与优化",
      "薄膜制备与性能调控",
      "材料表征与分析",
      "实验平台搭建与设备管理",
      "科研项目管理与执行"
    ],
    "软技能": [
      "项目管理",
      "团队协作",
      "采购谈判",
      "问题解决",
      "创新思维"
    ],
    "技术栈": [
      "烧结炉",
      "XRD",
      "DSC",
      "SEM",
      "XPS",
      "BET",
      "霍尔测试",
      "紫红外分光光度计",
      "AFM",
      "拉曼",
      "RPD",
      "PLD",
      "E-beam电子束蒸镀",
      "磁控溅射",
      "CAD",
      "Origin",
      "Jade",
      "Vesta",
      "Blender"
    ],
    "语言能力": [
      "英语六级"
    ],
    "证书资质": [
      "CET-6"
    ]
  },
  "经验分析": {
    "行业背景": [
      "高等教育/科研",
      "新能源（光伏）",
      "新材料研发"
    ],
    "职能经历": [
      "研究人员",
      "项目负责人",
      "实验室助理"
    ],
    "项目经验": [
      "新型无铟化硅异质结太阳能电池关键技术",
      "透明导电氧化物薄膜研究",
      "设备调研工作",
      "超疏水海绵研究"
    ],
    "管理经验": "具备科研项目从0到1的搭建与管理经验，包括设备调研、采购、平台设计及团队协调，曾担任多个竞赛项目的队长。",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "工学硕士",
    "毕业院校": "中山大学",
    "专业领域": "材料工程",
    "在校表现": "学术表现优异，获得校一等奖学金（5%）、优秀毕业生（10%）、优秀共产党员、优秀学生干部、院三好学生等多项荣誉；积极参与创新创业大赛并获奖。"
  },
  "人才画像": {
    "人才类型": "技术研发型人才（兼具项目管理潜力）",
    "核心优势": [
      "扎实的材料工程理论基础与前沿科研经验",
      "具备从实验室研究到工艺放大的全流程实践能力",
      "出色的实验设计、问题解决与数据分析能力",
      "拥有国家级/省市级科研项目及高水平论文/专利成果",
      "具备跨部门协调、设备采购与平台搭建的项目管理经验"
    ],
    "发展潜力": "高。具备深厚的技术功底和解决复杂工程问题的能力，同时展现出项目管理和团队领导潜力，有望向技术专家、项目经理或研发管理岗位发展。",
    "适配岗位": [
      "材料研发工程师",
      "工艺工程师",
      "光伏/新能源研发工程师",
      "科研院所研究员",
      "研发项目管理"
    ]
  },
  "匹配度分析": {
    "热门行业匹配度": [
      "新能源（光伏/储能）",
      "半导体/显示材料",
      "先进制造",
      "新材料研发"
    ],
    "高需求技能匹配": [
      "薄膜制备技术",
      "材料表征与分析",
      "工艺优化与良率提升",
      "科研项目管理",
      "专利撰写与知识产权"
    ],
    "薪资竞争力": "具备硕士学历、顶尖院校背景、高水平科研成果及实际项目经验，在材料研发领域具有较强的薪资竞争力。",
    "市场价值": "高。其技能组合（尤其是薄膜制备、靶材工艺、光伏技术）与当前新能源、半导体等国家重点发展产业高度契合，市场价值突出。"
  },
  "发展建议": {
    "技能提升": [
      "深入掌握特定薄膜沉积工艺（如ALD）的产业化知识",
      "加强数据建模与仿真分析能力（如COMSOL, Materials Studio）",
      "提升跨部门沟通与大型项目管理经验"
    ],
    "职业规划": "建议优先进入新能源（光伏/电池）、半导体材料或高端显示材料领域的龙头企业研发部门，积累产业化经验；中长期可向技术专家或研发管理岗位发展。",
    "学习方向": [
      "产业界最新的材料制备与封装技术",
      "项目管理知识体系（如PMP）",
      "行业标准与法规"
    ],
    "证书考取": [
      "项目管理专业资格认证（如PMP）",
      "六西格玛认证（如绿带）"
    ]
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-21T17:16:52.239207",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2025-12-21 17:16:52', 'system', '2025-12-21 17:16:52', null, '2025-12-21 17:16:52', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (34, '{
  "基本信息摘要": {
    "姓名": "邓禧龙",
    "性别": "未知",
    "年龄": "未知",
    "学历": "硕士",
    "专业": "人力资源管理、供应链管理",
    "工作年限": "约0.5年"
  },
  "职业分析": {
    "职位方向": "人力资源管理、供应链管理",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": "应届毕业生/在校生（预计2026年6月毕业）"
  },
  "能力评估": {
    "核心技能": [
      "招聘与人才初筛",
      "薪酬市场调研",
      "校园雇主品牌建设",
      "员工入职培训管理",
      "人事信息维护",
      "考勤与社保管理"
    ],
    "软技能": [
      "跨文化沟通",
      "团队协作",
      "多任务处理",
      "客户服务"
    ],
    "技术栈": [
      "Excel",
      "Word",
      "PowerPoint"
    ],
    "语言能力": [
      "普通话（二甲）",
      "粤语",
      "英语（流利）"
    ],
    "证书资质": [
      "普通话二甲",
      "C1驾驶证"
    ]
  },
  "经验分析": {
    "行业背景": [
      "IT咨询与技术服务",
      "连锁餐饮"
    ],
    "职能经历": [
      "HR助理",
      "员工（轮岗）",
      "人力资源部总监（实训）"
    ],
    "项目经验": [
      "招聘需求与数据分析",
      "校园雇主品牌宣传",
      "商科实训（负责人力资源全流程）"
    ],
    "管理经验": "在实训项目中担任人力资源部总监，负责人事全流程管理，具备初步的管理认知。",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "硕士",
    "毕业院校": "昆士兰大学",
    "专业领域": "人力资源管理、供应链管理",
    "在校表现": "未知"
  },
  "人才画像": {
    "人才类型": "复合型管理培训生/初级人力资源专员",
    "核心优势": [
      "海外名校商科背景",
      "人力资源与供应链双专业复合知识",
      "跨国企业HR项目实践经验",
      "优秀的跨文化沟通与语言能力",
      "多岗位轮岗适应能力"
    ],
    "发展潜力": "高。具备扎实的理论基础、国际化视野和初步的实战经验，学习能力强，适应多元环境，是优质的管理培训生或初级专业人才苗子。",
    "适配岗位": [
      "人力资源专员/助理",
      "招聘专员",
      "雇主品牌专员",
      "供应链管理培训生",
      "管培生（综合管理方向）"
    ]
  },
  "匹配度分析": {
    "热门行业匹配度": [
      "互联网/科技行业（HR方向）",
      "咨询服务业",
      "跨国企业"
    ],
    "高需求技能匹配": [
      "数据分析能力",
      "跨文化沟通",
      "雇主品牌建设",
      "招聘全流程支持"
    ],
    "薪资竞争力": "作为应届硕士生，具备名企实习和海外经历，起薪预计在市场中上水平。",
    "市场价值": "在人力资源和供应链领域，兼具海外背景和本土实践经验的应届硕士生具有较高市场吸引力，尤其适合有国际化业务或管培生项目的企业。"
  },
  "发展建议": {
    "技能提升": [
      "人力资源数据分析工具（如Tableau, Power BI）",
      "HR系统（如SAP SuccessFactors, Workday）操作",
      "劳动法律法规深度学习",
      "供应链管理相关软件技能"
    ],
    "职业规划": "建议锁定人力资源（招聘、培训、薪酬或HRBP方向）或供应链管理作为初期职业赛道，优先考虑大型企业或跨国公司的管培生项目，积累系统性经验。",
    "学习方向": [
      "高级Excel与数据分析",
      "组织行为学与心理学",
      "数字化人力资源管理趋势",
      "供应链金融与物流管理"
    ],
    "证书考取": [
      "人力资源管理师",
      "SHRM或CIPD等国际HR认证（长期规划）",
      "供应链管理相关认证（如CSCP）"
    ]
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-28T14:32:50.968576",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2025-12-28 14:32:51', 'system', '2025-12-28 14:32:51', null, '2025-12-28 14:32:51', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (18, '{
  "基本信息摘要": {
    "姓名": "温志林",
    "性别": "",
    "年龄": "",
    "学历": "",
    "专业": "",
    "工作年限": ""
  },
  "职业分析": {
    "职位方向": "新材料研发工程师/材料科学家",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": "主动求职（有简历上传记录）"
  },
  "能力评估": {
    "核心技能": [
      "新材料开发",
      "软磁合金成分设计与性能调控",
      "高强钢开发",
      "高性能铝合金开发",
      "非晶薄膜制备",
      "耐候钢开发",
      "失效分析",
      "力学性能表征",
      "磁学性能表征",
      "微观结构分析"
    ],
    "软技能": [],
    "技术栈": [
      "扫描电镜分析",
      "透射电镜分析"
    ],
    "语言能力": [
      "英语CET-6，流畅阅读英文文献，熟练进行英文写作"
    ],
    "证书资质": []
  },
  "经验分析": {
    "行业背景": [
      "材料研发",
      "汽车制造",
      "电力设施"
    ],
    "职能经历": [
      "新材料研发",
      "材料性能测试与表征",
      "成分设计与工艺优化"
    ],
    "项目经验": [
      "软磁合金(非晶、高熵合金)新成分开发及性能调控",
      "汽车用高强钢开发",
      "高性能铝合金开发",
      "高性能非晶薄膜",
      "输电塔用耐候钢"
    ],
    "管理经验": "",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "",
    "毕业院校": "华南理工大学",
    "专业领域": "材料科学与工程（推测）",
    "在校表现": ""
  },
  "人才画像": {
    "人才类型": "技术专家/研发工程师",
    "核心优势": [
      "扎实的新材料研发能力，覆盖软磁合金、高强钢、铝合金、非晶薄膜、耐候钢等多个前沿领域",
      "全面的材料表征与分析技能（力学、磁学、微观结构）",
      "熟练的英文文献阅读与写作能力",
      "毕业于国内材料领域知名院校华南理工大学"
    ],
    "发展潜力": "高，具备多材料体系研发经验，技术覆盖面广，符合国家新材料产业发展战略方向",
    "适配岗位": [
      "材料研发工程师",
      "材料科学家",
      "工艺工程师",
      "失效分析工程师",
      "应用工程师（汽车、电力、电子行业）"
    ]
  },
  "匹配度分析": {
    "热门行业匹配度": [
      "新能源汽车（高强钢、铝合金）",
      "电力设备（耐候钢）",
      "电子信息（软磁合金、非晶薄膜）",
      "高端制造（新材料）"
    ],
    "高需求技能匹配": [
      "新材料开发",
      "材料表征与分析",
      "失效分析",
      "成分设计与优化"
    ],
    "薪资竞争力": "",
    "市场价值": "高，具备复合型材料研发能力，在高端制造、新能源汽车、电子信息等行业需求旺盛"
  },
  "发展建议": {
    "技能提升": [
      "项目管理能力",
      "跨部门沟通协调能力",
      "特定材料体系的产业化工艺知识",
      "数据分析与建模能力"
    ],
    "职业规划": "建议深耕1-2个核心材料方向（如软磁合金或高强钢），从研发工程师向项目负责人或技术专家方向发展，或向材料应用解决方案工程师转型。",
    "学习方向": [
      "材料计算与模拟",
      "先进制造工艺（如增材制造）",
      "行业标准与法规",
      "知识产权管理"
    ],
    "证书考取": [
      "材料工程师相关职业资格证书",
      "项目管理专业人士资格认证（如PMP）",
      "六西格玛认证"
    ]
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-28T15:57:34.413321",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2025-12-28 15:57:34', 'system', '2025-12-28 15:57:34', null, '2025-12-28 15:57:34', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (29, '{
  "基本信息摘要": {
    "姓名": "刘德杨",
    "性别": "男",
    "年龄": "54",
    "学历": "本科",
    "专业": "测试",
    "工作年限": ""
  },
  "职业分析": {
    "职位方向": "",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": "主动求职（已上传简历）"
  },
  "能力评估": {
    "核心技能": [],
    "软技能": [],
    "技术栈": [],
    "语言能力": [],
    "证书资质": []
  },
  "经验分析": {
    "行业背景": [],
    "职能经历": [],
    "项目经验": [],
    "管理经验": "",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "本科",
    "毕业院校": "测试",
    "专业领域": "测试",
    "在校表现": ""
  },
  "人才画像": {
    "人才类型": "基础信息待补充型人才",
    "核心优势": [
      "本科学历背景"
    ],
    "发展潜力": "简历信息严重不足，无法评估。需补充详细的工作经验、技能和项目经历才能进行有效分析。",
    "适配岗位": []
  },
  "匹配度分析": {
    "热门行业匹配度": [],
    "高需求技能匹配": [],
    "薪资竞争力": "信息不足，无法评估",
    "市场价值": "信息不足，无法评估。简历内容过于简略，缺乏关键的工作经验、技能和项目描述，严重削弱了其在人才市场的竞争力。"
  },
  "发展建议": {
    "技能提升": [
      "需首先补充完整的专业技能描述"
    ],
    "职业规划": "1. 立即完善简历：补充详细的工作经历（公司、职位、时间、职责）、项目经验、技能清单和证书资质。\\n2. 明确职业目标：确定具体的求职岗位方向，以便有针对性地展示相关经验和技能。\\n3. 鉴于年龄因素，建议突出经验优势、稳定性及可迁移的核心能力。",
    "学习方向": [
      "根据目标职位补充相关领域知识"
    ],
    "证书考取": [
      "根据目标行业和职位考取相关专业认证"
    ]
  },
  "_metadata": {
    "analysis_timestamp": "2025-12-28T16:31:26.270126",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2025-12-28 16:31:26', 'system', '2025-12-28 16:31:26', null, '2025-12-28 16:31:26', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (38, '{
  "基本信息摘要": {
    "姓名": "黄佳敏",
    "性别": "女",
    "年龄": "38",
    "学历": "本科",
    "专业": "英语",
    "工作年限": "12年"
  },
  "职业分析": {
    "职位方向": "资源总监 / 资源经理",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": "活跃求职"
  },
  "能力评估": {
    "核心技能": [
      "人力资源全盘管理",
      "职级体系搭建",
      "薪酬绩效体系搭建",
      "招聘管理",
      "组织发展",
      "员工关系",
      "企业文化"
    ],
    "软技能": [
      "人员培养",
      "管理能力"
    ],
    "技术栈": [],
    "语言能力": [
      "英语"
    ],
    "证书资质": [
      "2016年度人力资源部优秀员工"
    ]
  },
  "经验分析": {
    "行业背景": [
      "科技/互联网",
      "创业投资",
      "零售/建材",
      "教育",
      "体育/休闲",
      "制造业"
    ],
    "职能经历": [
      "人力资源高级经理",
      "人力资源总监",
      "HRBP经理",
      "招聘经理",
      "招聘副经理",
      "人力资源助理",
      "留学文案顾问"
    ],
    "项目经验": [],
    "管理经验": "具备多年人力资源团队管理经验，历任招聘副经理、经理、HRBP经理、人力资源总监、高级经理等管理岗位。",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "本科",
    "毕业院校": "广东外语外贸大学",
    "专业领域": "英语",
    "在校表现": ""
  },
  "人才画像": {
    "人才类型": "资深人力资源综合管理人才",
    "核心优势": [
      "12年跨行业HR全盘管理经验",
      "具备从助理到总监的完整职业路径",
      "熟悉人力资源各模块（招聘、薪酬绩效、组织发展、员工关系等）",
      "拥有体系搭建（职级、薪酬绩效）与团队管理能力",
      "英语专业背景，具备语言优势"
    ],
    "发展潜力": "具备向人力资源副总裁、首席人力资源官等更高阶战略管理岗位发展的潜力，或在大型集团、快速发展的科技公司担任人力资源负责人。",
    "适配岗位": [
      "人力资源总监",
      "人力资源高级经理",
      "HRBP负责人",
      "组织发展总监",
      "薪酬福利总监"
    ]
  },
  "匹配度分析": {
    "热门行业匹配度": [
      "科技/互联网行业（高匹配）",
      "金融/投资行业（中高匹配）",
      "消费品/零售行业（中匹配）"
    ],
    "高需求技能匹配": [
      "组织发展与变革管理（匹配）",
      "薪酬绩效体系设计（匹配）",
      "人才梯队建设与培养（匹配）",
      "HRBP综合能力（匹配）"
    ],
    "薪资竞争力": "具备12年经验且担任过总监及高级经理职位，在人力资源领域具备较强的薪资竞争力。",
    "市场价值": "在人力资源中高级管理人才市场中属于经验丰富、履历完整的候选人，尤其在需要搭建或优化人力资源体系的中大型企业或快速成长期公司中价值较高。"
  },
  "发展建议": {
    "技能提升": [
      "人力资源数据分析与决策支持",
      "数字化HR系统（如HR SaaS）的规划与实施经验",
      "更深入的组织心理学或战略人力资源管理知识"
    ],
    "职业规划": "可瞄准大型平台型公司或快速发展的独角兽企业的人力资源负责人岗位，进一步积累在复杂组织架构下的战略HR经验。",
    "学习方向": [
      "人力资源管理数字化转型",
      "组织行为学与领导力发展",
      "劳动法规与员工关系最新动态"
    ],
    "证书考取": [
      "高级人力资源管理师",
      "国际人力资源管理相关认证（如SHRM-SCP， CIPD）"
    ]
  },
  "_metadata": {
    "analysis_timestamp": "2026-01-31T16:44:31.151029",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2026-01-31 16:44:31', 'system', '2026-01-31 16:44:31', null, '2026-01-31 16:44:31', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (37, '{
  "基本信息摘要": {
    "姓名": "曾喜珠",
    "性别": "女",
    "年龄": "",
    "学历": "本科",
    "专业": "人力资源",
    "工作年限": "约12年"
  },
  "职业分析": {
    "职位方向": "人力资源经理/人力资源业务伙伴(HRBP)/人力资源总监",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": "求职中"
  },
  "能力评估": {
    "核心技能": [
      "全模块人力资源实操经验",
      "招聘与员工关系",
      "人才盘点与组织调整",
      "员工关怀与沟通",
      "熟悉香港及内地劳动法",
      "北京、深圳、上海、香港四地人事管理经验",
      "远程员工管理"
    ],
    "软技能": [
      "跨区域沟通协调能力",
      "项目管理能力",
      "谈判与冲突解决能力",
      "组织规划能力",
      "抗压能力"
    ],
    "技术栈": [],
    "语言能力": [],
    "证书资质": []
  },
  "经验分析": {
    "行业背景": [
      "科技/互联网",
      "通信/电子",
      "商业运营管理",
      "数字娱乐/游戏",
      "母婴社区/电商"
    ],
    "职能经历": [
      "人力资源经理",
      "人力资源主管",
      "HR专员",
      "总经理秘书",
      "顾问"
    ],
    "项目经验": [
      "集团业务调整与人员整合项目",
      "项目组解散与人员优化项目",
      "校园招聘策划与执行项目"
    ],
    "管理经验": "具备人力资源团队管理及跨区域人事管理经验，主导过复杂组织变革中的人力资源解决方案。",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "本科",
    "毕业院校": "深圳大学",
    "专业领域": "人力资源",
    "在校表现": ""
  },
  "人才画像": {
    "人才类型": "人力资源综合管理人才/组织变革专家",
    "核心优势": [
      "丰富的组织变革与人员整合实战经验",
      "跨区域（北上深港）人力资源管理能力",
      "擅长处理复杂员工关系与劳动法事务",
      "具备从专员到经理的全模块HR经验",
      "成功主导过大规模校园招聘与人才盘点项目"
    ],
    "发展潜力": "具备向人力资源总监、人力资源业务伙伴高级管理者发展的潜力，尤其在支持业务转型、并购整合等复杂场景下的人力资源管理方面有独特优势。",
    "适配岗位": [
      "人力资源经理",
      "高级人力资源业务伙伴(HRBP)",
      "组织发展(OD)经理",
      "员工关系经理",
      "人力资源总监"
    ]
  },
  "匹配度分析": {
    "热门行业匹配度": [
      "互联网/科技",
      "智能制造",
      "企业服务"
    ],
    "高需求技能匹配": [
      "组织发展与变革管理",
      "人才盘点与梯队建设",
      "跨区域人力资源管理",
      "劳动法合规与员工关系"
    ],
    "薪资竞争力": "",
    "市场价值": "具备12年左右人力资源经验，尤其在组织变革、跨区域管理和复杂员工关系处理方面有突出项目经验，在人力资源经理及以上级别的市场中具备较强竞争力。"
  },
  "发展建议": {
    "技能提升": [
      "人力资源数据分析能力",
      "组织发展与人才战略规划",
      "薪酬福利体系设计",
      "领导力发展与教练技术"
    ],
    "职业规划": "建议向人力资源业务伙伴(HRBP)负责人、人力资源总监或组织发展(OD)专家方向发展，聚焦于支持业务战略落地与组织效能提升。",
    "学习方向": [
      "战略性人力资源管理",
      "组织行为学与心理学",
      "人力资源管理数字化工具",
      "股权激励与长期激励设计"
    ],
    "证书考取": [
      "人力资源管理师（一级）",
      "企业培训师",
      "心理咨询师",
      "项目管理专业人士(PMP)"
    ]
  },
  "_metadata": {
    "analysis_timestamp": "2026-01-31T18:42:23.889913",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2026-01-31 18:42:24', 'system', '2026-01-31 18:42:24', null, '2026-01-31 18:42:24', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (40, '{
  "基本信息摘要": {
    "姓名": "吴祥锋",
    "性别": "男",
    "年龄": "",
    "学历": "",
    "专业": "腐蚀科学与防护",
    "工作年限": ""
  },
  "职业分析": {
    "职位方向": "材料工程、腐蚀防护、质量管理",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": "主动求职"
  },
  "能力评估": {
    "核心技能": [
      "材料检验与失效分析",
      "材料腐蚀性能研究",
      "阴极保护技术",
      "供应商质量管理"
    ],
    "软技能": [
      "系统性思维能力",
      "项目管理"
    ],
    "技术栈": [],
    "语言能力": [
      "中文",
      "英文"
    ],
    "证书资质": []
  },
  "经验分析": {
    "行业背景": [],
    "职能经历": [],
    "项目经验": [],
    "管理经验": "",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "",
    "毕业院校": "",
    "专业领域": "腐蚀科学与防护",
    "在校表现": ""
  },
  "人才画像": {
    "人才类型": "专业技术人才",
    "核心优势": [
      "材料腐蚀与防护专业背景",
      "具备材料检验、失效分析与性能研究的专业技能",
      "掌握阴极保护等关键技术",
      "兼具供应商质量管理与项目管理能力",
      "具备中英文双语工作能力"
    ],
    "发展潜力": "具备从技术专家向技术管理或质量管理复合型人才发展的潜力",
    "适配岗位": [
      "腐蚀工程师",
      "材料工程师",
      "失效分析工程师",
      "质量管理工程师",
      "供应商质量工程师",
      "研发工程师"
    ]
  },
  "匹配度分析": {
    "热门行业匹配度": [
      "能源（油气、电力）",
      "化工",
      "海洋工程",
      "航空航天",
      "基础设施",
      "制造业"
    ],
    "高需求技能匹配": [
      "材料失效分析",
      "腐蚀防护技术",
      "质量管理"
    ],
    "薪资竞争力": "",
    "市场价值": "在能源、化工、海洋工程等对腐蚀防护有高需求的行业具有明确的技术价值"
  },
  "发展建议": {
    "技能提升": [
      "深入学习特定行业（如油气、海洋）的腐蚀标准与规范",
      "掌握先进的材料表征与检测技术（如SEM、EDS等）",
      "加强数据分析与报告撰写能力"
    ],
    "职业规划": "建议聚焦于能源、化工或高端制造业，从技术工程师起步，积累项目经验后，可向技术管理、质量管理或咨询顾问方向发展。",
    "学习方向": [
      "行业特定腐蚀案例与解决方案",
      "国际腐蚀防护标准（如NACE、ISO）",
      "项目管理体系（如PMP）",
      "质量管理体系（如ISO 9001）"
    ],
    "证书考取": [
      "NACE认证腐蚀工程师",
      "项目管理专业人士（PMP）",
      "质量管理体系审核员"
    ]
  },
  "_metadata": {
    "analysis_timestamp": "2026-02-01T15:45:55.686252",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2026-02-01 15:45:56', 'system', '2026-02-01 15:45:56', null, '2026-02-01 15:45:56', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (67, '{
  "基本信息摘要": {
    "姓名": "唐飞艺",
    "性别": "男",
    "年龄": "",
    "学历": "本科",
    "专业": "电子科技与技术·微电子方向",
    "工作年限": "约7年"
  },
  "职业分析": {
    "职位方向": "项目经理/主管",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": "活跃求职"
  },
  "能力评估": {
    "核心技能": [
      "Scrum敏捷开发",
      "IPD集成产品开发",
      "大型项目管理",
      "项目管理体系建设",
      "需求优先级管理",
      "干系人沟通管理"
    ],
    "软技能": [
      "项目统筹能力",
      "沟通协调能力",
      "自我驱动",
      "时间管理",
      "学习能力"
    ],
    "技术栈": [
      "Axure",
      "TAPD",
      "Project",
      "Omniplan",
      "Excel",
      "智能家居平台"
    ],
    "语言能力": [
      "英语CET4"
    ],
    "证书资质": [
      "PMP证书"
    ]
  },
  "经验分析": {
    "行业背景": [
      "消费电子/智能硬件",
      "物联网/智能家居",
      "智慧城市",
      "电子科技",
      "信息技术服务"
    ],
    "职能经历": [
      "项目管理经理",
      "高级项目工程师",
      "高级项目经理",
      "项目经理",
      "解决方案工程师",
      "测试工程师"
    ],
    "项目经验": [
      "星络家居APP及物联网平台项目",
      "环卫综合管理系统项目"
    ],
    "管理经验": "具备从0到1建立公司级项目管理体系经验，负责千万级大型项目整体统筹，管理项目全生命周期",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "本科",
    "毕业院校": "深圳技术大学",
    "专业领域": "电子科技与技术·微电子方向",
    "在校表现": ""
  },
  "人才画像": {
    "人才类型": "复合型项目管理人才",
    "核心优势": [
      "兼具电子技术背景与项目管理专业能力",
      "拥有从0到1产品建设及千万级大型项目交付经验",
      "掌握Scrum、IPD等多种项目管理方法论并具备体系搭建能力",
      "横跨消费电子、物联网、智慧城市等多个高增长行业经验"
    ],
    "发展潜力": "高，具备从技术到管理、从单一项目到体系建设的完整成长路径，行业经验与热门领域（物联网、智慧城市）高度契合",
    "适配岗位": [
      "高级项目经理",
      "项目管理主管",
      "项目总监",
      "产品交付经理",
      "PMO专员/经理"
    ]
  },
  "匹配度分析": {
    "热门行业匹配度": [
      "物联网/智能家居（高）",
      "智慧城市/智慧政务（高）",
      "消费电子/硬件（中高）"
    ],
    "高需求技能匹配": [
      "敏捷项目管理（高）",
      "大型复杂项目管理（高）",
      "跨部门协调与干系人管理（高）",
      "产品从0到1经验（高）"
    ],
    "薪资竞争力": "具备PMP认证及多行业大型项目经验，在项目管理岗位中具备较强竞争力",
    "市场价值": "在物联网、智慧城市、智能硬件等领域的高级项目经理/主管岗位中市场价值较高"
  },
  "发展建议": {
    "技能提升": [
      "数据分析和项目量化管理能力",
      "更深入的业务领域知识（如智慧城市具体垂直领域）",
      "预算与成本控制精细化能力"
    ],
    "职业规划": "可向PMO（项目管理办公室）负责人、项目总监或特定业务领域（如物联网、智慧城市）的高级管理岗位发展",
    "学习方向": [
      "DevOps",
      "产品管理",
      "商业分析与战略",
      "更高级别的敏捷或项目管理框架（如SAFe）"
    ],
    "证书考取": [
      "ACP（敏捷管理专业人士）",
      "PgMP（项目集管理专业人士）",
      "信息系统项目管理师（软考高级）"
    ]
  },
  "_metadata": {
    "analysis_timestamp": "2026-03-01T22:24:56.974811",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2026-03-01 22:24:57', 'system', '2026-03-01 22:24:57', null, '2026-03-01 22:24:57', 0, null);
INSERT INTO recruit_resume_llm_standardize (resume_id, analysis_data, analysis_version, analysis_timestamp, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (59, '{
  "基本信息摘要": {
    "姓名": "sssssss",
    "性别": "男",
    "年龄": "56",
    "学历": "本科",
    "专业": "什么吗",
    "工作年限": "0"
  },
  "职业分析": {
    "职位方向": "",
    "期望薪资": "",
    "工作地点偏好": "",
    "求职状态": "主动求职（系统录入）"
  },
  "能力评估": {
    "核心技能": [],
    "软技能": [],
    "技术栈": [],
    "语言能力": [],
    "证书资质": []
  },
  "经验分析": {
    "行业背景": [],
    "职能经历": [],
    "项目经验": [],
    "管理经验": "",
    "团队规模": ""
  },
  "教育背景": {
    "最高学历": "本科",
    "毕业院校": "xomommo",
    "专业领域": "什么吗",
    "在校表现": ""
  },
  "人才画像": {
    "人才类型": "基础人才",
    "核心优势": [
      "本科学历"
    ],
    "发展潜力": "信息不足，难以评估。简历信息极为有限，缺乏工作经历、技能等关键信息，需进一步沟通或补充资料。",
    "适配岗位": []
  },
  "匹配度分析": {
    "热门行业匹配度": [],
    "高需求技能匹配": [],
    "薪资竞争力": "信息不足，无法评估",
    "市场价值": "信息不足，无法评估。简历信息缺失严重，需补充详细的工作经验、技能、项目经历等才能进行有效评估。"
  },
  "发展建议": {
    "技能提升": [
      "需补充具体专业技能"
    ],
    "职业规划": "建议首先明确职业方向，并系统性地补充简历中的工作经历、项目经验、技能等核心信息。鉴于教育背景信息较为模糊，可考虑通过短期培训或认证提升在特定领域的竞争力。",
    "学习方向": [
      "根据目标职位补充相关领域知识"
    ],
    "证书考取": [
      "根据目标行业或职位考取入门级或专业认证"
    ]
  },
  "_metadata": {
    "analysis_timestamp": "2026-03-01T23:11:24.826904",
    "data_source": "resume_id",
    "analysis_version": "2.0"
  }
}', '2.0', '2026-03-01 23:11:25', 'system', '2026-03-01 23:11:25', null, '2026-03-01 23:11:25', 0, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('aaa', '男', null, null, null, null, 'bb', null, '133123123123', '123@abc.com', null, 'system', '2025-10-19 16:03:04', null, '2025-10-19 16:03:04', 0, 1, null, null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('sss', '男', null, null, null, null, 'bb', null, '133123123123', 'ab@c.com', null, 'system', '2025-10-19 16:18:42', null, '2025-10-19 16:18:42', 0, 1, null, null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('张三', '男', null, null, null, null, '佛学', null, '13312341234', 'a@b.c', null, 'system', '2025-10-19 16:38:39', null, '2025-10-19 16:38:39', 0, 1, null, null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('张三', '男', null, null, null, null, '佛学', '20251019_163915_2bf69795.pdf', '13312341234', 'a@b.c', null, 'system', '2025-10-19 16:39:16', null, '2025-11-08 05:32:01', 0, 1, null, null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('张三', '女', '2015-10-19', '前端', '清华111', '大专', '佛学111', '20251019_164952_e13784f6.pdf', '13312341234', 'a@b.c', null, 'system', '2025-10-19 16:49:52', null, '2025-11-08 05:32:01', 0, 1, null, null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('张三', '女', '2015-10-19', '[object Array]', '清华', '[object Array]', '佛学', '20251019_183739_108f43fc.docx', '13312341234', 'a@b.c', null, 'system', '2025-10-19 18:37:40', null, '2025-11-08 05:32:01', 0, 1, null, null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('张三', '男', '2015-10-19', '前端', '清1华', '大专', '佛1学', '20251019_184517_3a5dae12.pdf', '13312341234', 'a@b.c', null, 'system', '2025-10-19 18:45:17', null, '2025-11-08 05:32:01', 0, 1, null, null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('张三', '男', '2015-10-19', '后端开发工程师', '清1华', '本科', '佛1学', '20251019_184939_e1307f96.docx', '13312341234', 'a@b.c', null, 'system', '2025-10-19 18:49:40', null, '2025-11-08 05:32:01', 0, 1, null, null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('张三1', '女', '2015-10-19', 'UI设计师', '11清华', '硕士', '佛学11', '20251019_185509_a99e09b7.docx', '13312341234', 'a@b.c', null, 'system', '2025-10-19 18:55:10', null, '2025-11-08 05:32:01', 0, 1, null, null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('张三', '男', '2015-10-20', '后端开发工程师', '清华', '硕士', '佛学', '20251019_190533_5e47eaf3.docx', '13312341234', 'a@b.c', null, 'system', '2025-10-19 19:05:34', null, '2025-11-08 05:32:01', 0, 1, null, null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('张三', '男', null, '前端', '清华', '大专', '佛学', '20251019_194316_0472c5d7.docx', '13312341234', 'a@b.c', null, 'system', '2025-10-19 19:43:16', null, '2025-11-08 05:32:01', 0, 1, '2025-09-01', null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('张三', '男', null, '前端', '清华', '大专', '佛学', '20251019_225746_e4205d60.pdf', '13312341234', 'a@b.c', null, 'system', '2025-10-19 22:57:47', null, '2025-11-08 05:32:01', 0, 1, '2025-09-01', null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('张三', '男', null, '前端', '清华', '大专', '佛学', '20251019_225927_06218862.pdf', '13312341234', 'a@b.c', null, 'system', '2025-10-19 22:59:28', null, '2025-11-08 05:32:01', 0, 1, '2025-09-01', null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('刘贤德', '男', '1981-01-01', '后端开发工程师', '清北大学', '硕士', '哲学', '20251019_231200_04f06bfe.pdf', '13392411576', 'abc@abc.com', null, 'system', '2025-10-19 23:12:01', null, '2025-11-08 05:32:01', 0, 1, '1970-01-01', null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('aa', '男', '1970-01-01', '', 'sss', '本科', 'bff', '20251102_110406_e11626ec.doc', '13380311044', '123@abc.com', null, 'system', '2025-11-02 11:04:06', null, '2025-11-16 20:30:51', 0, 1, '1970-01-01', null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('陈景乐', '男', null, 'Java', '南开大学', '本科', '软件工程', '20251122_122042_9b0c3948.pdf', '13480893443', 'jingle_chen@126.com', null, 'system', '2025-11-22 12:20:52', null, '2025-11-22 12:20:52', 0, 1, null, null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('温志林', '', null, '', '华南理工大学', '', '', '20251122_135746_f55b17f8.docx', '15755594163', '746458587@qq.com', null, 'system', '2025-11-22 13:57:51', null, '2025-11-22 13:57:51', 0, 1, null, null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('温志林', '', null, '', '华南理工大学', '', '', '20251122_182919_16b283ea.docx', '15755594163', '746458587@qq.com', null, 'system', '2025-11-22 18:29:37', null, '2025-11-22 18:29:37', 0, 1, null, null, '[{"school": "华南理工大学", "degree": "", "major": "", "start_date": "", "end_date": "", "description": ""}]', null, '["软磁合金(非晶、高熵合金)新成分开发及性能调控", "汽车用高强钢开发", "高性能铝合金开发", "高性能非晶薄膜", "输电塔用耐候钢"]', null, '["英语CET-6，流畅阅读英文文献，熟练进行英文写作", "失效分析", "力学性能表征", "磁学性能表征", "微观结构分析", "扫描电镜分析", "透射电镜分析", "新材料开发：高性能软磁材料、高性能非晶薄膜、汽车用高强钢、高强铝合金、输电塔用耐候钢"]', null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('温志林', '男', null, '无', '华南理工大学', '博士', '材料与化工', '20251122_183638_97b69804.pdf', '15755594163', '746458587@qq.com', null, 'system', '2025-11-22 18:39:07', null, '2025-11-22 23:04:20', 0, 1, null, '[]', '[{"school":"安徽工业大学","degree":"本科","major":"材料成型及控制工程","start_date":"2016-09","end_date":"2020-06","description":"冶金工程学院"},{"school":"华南理工大学","degree":"硕士","major":"材料与化工","start_date":"2020-09","end_date":"2022-06","description":"机械与汽车工程学院"},{"school":"华南理工大学","degree":"博士","major":"材料与化工","start_date":"2022-09","end_date":"2026-06","description":"机械与汽车工程学院"}]', '[]', '[]', '[]', '[]', null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('李恺琳', '女', null, '无', '暨南大学', '硕士', '材料与化工', '20251122_221125_bc1fb4c7.pdf', '18664527000', '18664527000@163.com', null, 'system', '2025-11-22 22:12:13', null, '2025-11-22 22:42:29', 0, 1, '2026-06-30', '"[]"', '"[]"', '"[]"', '"[]"', '"[]"', '"[]"', null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('李恺琳', '女', null, 'xx', '暨南大学', '硕士', '材料与化工', '20251122_230454_522bab92.pdf', '18664527000', '18664527000@163.com', null, 'system', '2025-11-22 23:05:33', null, '2025-11-22 23:06:28', 0, 1, '2026-06-30', '[{"company":"","position":"班长","duration":""},{"company":"","position":"学术部部长","duration":""}]', '[{"school":"暨南大学","degree":"硕士","major":"材料与化工","start_date":"2023-09-01","end_date":"2026-06-30","description":"211院校，成绩排名前5%"},{"school":"仲恺农业工程大学","degree":"本科","major":"高分子材料与工程","start_date":"2019-09-01","end_date":"2023-06-30","description":"成绩排名前5%"}]', '[{"name":"热固性聚氨酯复合材料的耐磨性及其优势","role":"主导","description":"针对热固性聚氨酯耐磨性不足的问题，主导开展材料改性实验，通过共混法成功制备聚氨酯复合材料，并引入凯夫拉纤维实现增强改性，系统设计并执行耐磨性能评估测试，对不同改性材料进行多轮对比分析，完成数据整理与结果解读","start_date":"2023-09-01","end_date":"2024-01-31","technologies":["共混法","凯夫拉纤维增强改性","耐磨性能评估"]},{"name":"用于葡萄保鲜的具有协同抗菌和抗氧化活性的聚氨酯生物基薄膜的制备","role":"独立负责","description":"使用聚己内酯三醇合成生物基聚氨酯与绿原酸复合，精准定位''抗菌与抗氧化协同作用''为技术关键，通过分子复合与工艺优化成功解决问题，制备出符合设计要求的功能性薄膜。独立负责从技术方案设计、材料合成到性能测试的全项目流程","start_date":"2023-09-01","end_date":"2024-11-30","technologies":["聚己内酯三醇","绿原酸复合","分子复合","工艺优化"]},{"name":"用于肉类保鲜的具有协同抗菌和抗氧化活性的pH响应聚氨酯生物基薄膜的制备","role":"xx","description":"精准洞察肉类保鲜市场对''环境响应型''材料的特定需求，并据此设计技术路线与实验方案。尝试通过优化高分子配方与工艺参数，解决''pH响应''与''抑菌功能''协同的关键技术问题，制备出高性能智能薄膜","start_date":"2024-12-01","end_date":"","technologies":["pH响应","高分子配方优化","工艺参数优化"]}]', '["以第二作者在《石化技术》(导师一作)(2024,31(10))发表论文《热固性聚氨酯改性材料的制备及其耐磨性能研究》","以第一作者撰写论文《ROS-Activating Antibacterial and Antioxidant Polyurethane Film Based on Chlorogenic Acid for High-Efficiency Grape Preservation》, 已投递至Food Research International期刊(under reviewer)","专利：一种全降解紫外阻隔薄膜材料及其制备方法和应用 CN119661796A","专利：一种中草药抗菌生物基包装膜及其制备方法 CN119798734A"]', '["2024学年暨南大学研究生学业一等奖学金","2023学年暨南大学研究生学业二等奖学金","国家计算机二级 Msoffice应用证书","C1驾照"]', '["语言技能：英语(CET6)，能熟练查阅中英文文献、普通话二级乙等、精通粤语","软件技能：SPSS、OriginLab、chemdraw、Avantage软件"]', null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('封天雨', '男', '2001-02-12', '', '广州大学', '硕士', '材料工程', '20251123_085252_5cfc0d75.docx', '18943575812', 'k1254253565@163.com', null, 'system', '2025-11-23 08:53:23', null, '2025-11-23 08:53:23', 0, 1, '2026-07-01', '[{"company": "通化钢铁股份有限公司", "position": "主管工程师助理", "start_date": "2022-08-01", "end_date": "2022-09-01", "description": "协助专业主管工程师对焦化事业部从事技术、质量管理工作，重点对焦化事业部的技术规程、安全规程、操作规程进行深入学习和实践，了解设备规制，掌握钢铁行业中煤化工整体及运行的工艺参数"}, {"company": "诺丽涂装工程有限公司", "position": "常规工艺检测专员", "start_date": "2022-06-01", "end_date": "2022-08-01", "description": "负责涂料原料（钛白粉、丙烯酸乳液、功能助剂等）的理化指标检测，熟练运用马尔文粒径分析仪及相关测试方法；完成60+批次外墙涂料成品检测，覆盖耐沾污性、耐洗刷性等9项指标；研读国家标准，出具测试报告"}]', '[{"school": "广州大学", "degree": "硕士学位", "major": "材料工程", "start_date": "2023-09-01", "end_date": "2026-07-01", "description": "主修课程：高等分离工程、高等反应工程、材料与化工现代研究方法等；研究方向：高分子聚合物、微生物传感、摩擦纳米发电机"}, {"school": "广州大学", "degree": "学士学位", "major": "化学工程与工艺", "start_date": "2019-09-01", "end_date": "2023-07-01", "description": "主修课程：四大化学、化工原理、化工热力学、高等数学、电工电子学等"}]', '[{"name": "室温湿气固化有机硅树脂产品开发", "role": "项目课题负责人", "start_date": "2023-11-01", "end_date": "2024-06-01", "description": "为克服传统有机硅树脂固化温度高、固化时间长以及功能单一等问题，通过文献资料收集、竞品选择、分子结构设计，合成具有功能性官能团、可室温湿气固化的有机硅树脂", "technologies": ["有机硅树脂合成", "分子结构设计"]}, {"name": "基于梯度湿润抗菌超滑表面的微生物即时检测传感研究", "role": "项目课题负责人", "start_date": "2024-07-01", "end_date": "", "description": "针对微生物防护和即时检测这一国家战略需求，解决微生物检测范围局限、即时性差、操作复杂等难点，独立设计项目中微生物传感单元，负责项目方案设计、研究思路和实验框架、实验执行及数据的整理、分析", "technologies": ["微生物传感", "梯度湿润抗菌超滑表面"]}]', '["已参与发表一篇SCI论文（IF:13.2）", "两项发明专利", "一篇SCI一区论文在投（IF=13.2）"]', '["2023/09-2026/07 校级二等奖学金", "大学英语四级(CET-4)"]', '["实验设备操作：高速摄像机、接触角测试仪、红外热像仪、激光光刻机、等离子体清洗机、紫外光固化机、氙灯光源系统、离心机、冷冻干燥机等", "材料表征技术：SEM、TEM、XRD、XPS、AFM、EDS、EPR/ESR、生物SEM、生物TEM等", "软件技能：Office、PS、CAD、Origin、C4D等", "英语能力：良好的英语听说读写能力", "实验室管理：具备较高的实验室管理水平"]', null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('李恺琳', '', null, '', '暨南大学', '硕士', '', '20251123_085441_bcc4749a.docx', '18664527000', '', null, 'system', '2025-11-23 08:55:08', null, '2025-11-23 08:55:08', 0, 1, null, null, '[{"school": "暨南大学", "degree": "硕士", "major": "", "start_date": "", "end_date": "", "description": "研究生学习期间参与多个科研项目，发表论文和申请专利"}]', '[{"name": "热固性聚氨酯复合材料的耐磨性及其优势", "role": "主导", "start_date": "2023-09", "end_date": "2024-01", "description": "针对热固性聚氨酯耐磨性不足的问题，主导开展材料改性实验，通过共混法成功制备聚氨酯复合材料，并引入凯夫拉纤维实现增强改性，系统设计并执行耐磨性能评估测试，对不同改性材料进行多轮对比分析，完成数据整理与结果解读", "technologies": ["共混法", "凯夫拉纤维", "耐磨性能评估"]}, {"name": "用于葡萄保鲜的具有协同抗菌和抗氧化活性的聚氨酯生物基薄膜的制备", "role": "独立负责", "start_date": "2023-09", "end_date": "2024-11", "description": "使用聚己内酯三醇合成生物基聚氨酯与绿原酸复合，精准定位''抗菌与抗氧化协同作用''为技术关键，通过分子复合与工艺优化成功解决问题，制备出符合设计要求的功能性薄膜。独立负责从技术方案设计、材料合成到性能测试的全项目流程", "technologies": ["聚己内酯三醇", "绿原酸复合", "抗菌抗氧化协同作用"]}, {"name": "用于肉类保鲜的具有协同抗菌和抗氧化活性的pH响应聚氨酯生物基薄膜的制备", "role": "主导", "start_date": "2024-12", "end_date": "", "description": "精准洞察肉类保鲜市场对''环境响应型''材料的特定需求，并据此设计技术路线与实验方案。尝试通过优化高分子配方与工艺参数，解决''pH响应''与''抑菌功能''协同的关键技术问题，制备出高性能智能薄膜", "technologies": ["pH响应", "高分子配方优化", "智能薄膜"]}]', '["以第二作者在《石化技术》(导师一作)(2024,31(10))发表论文《热固性聚氨酯改性材料的制备及其耐磨性能研究》", "以第一作者撰写论文《ROS-Activating Antibacterial and Antioxidant Polyurethane Film Based on Chlorogenic Acid for High-Efficiency Grape Preservation》，已投递至Food Research International期刊(under reviewer)", "专利：一种全降解紫外阻隔薄膜材料及其制备方法和应用 CN119661796A", "专利：一种中草药抗菌生物基包装膜及其制备方法 CN119798734A"]', '["2024学年暨南大学研究生学业一等奖学金", "2023学年暨南大学研究生学业二等奖学金", "优秀班集体荣誉"]', '["英语CET6，能熟练查阅中英文文献", "普通话二级乙等", "精通粤语", "国家计算机二级Ms office应用证书", "SPSS", "OriginLab", "chemdraw", "Avantage软件", "C1驾照"]', null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('陈俊诚', '', null, '', '深圳大学', '硕士', '材料工程', '20251124_230605_36e9d722.pdf', '14774912102', '3554305129@qq.com', null, 'system', '2025-11-24 23:06:45', null, '2025-11-24 23:06:45', 0, 1, '2026-06-30', '[{"company": "三环集团", "position": "校园大使", "start_date": "2025-08-01", "end_date": "", "description": "协助HR进行线上线下宣传活动，执行深圳大学专场宣讲会，吸引超50名同学参与"}, {"company": "岚天健身会所", "position": "投资人销售经理", "start_date": "2020-03-01", "end_date": "2022-12-31", "description": "负责销售健身卡组织销售培训，分享销售技巧，以399的单价创造10w+的业绩并获得一年销冠，培养了市场洞察力和销售谈判能力"}, {"company": "快乐猩球", "position": "投资人兼门店运营", "start_date": "2021-03-01", "end_date": "2021-09-30", "description": "主导物资采购和装修细节，有效控制成本比预算节省15%，通过线上社群推广和线下活动成功引流客户，剧本杀项目曾创造一周2w利润，客户满意度达95%以上"}]', '[{"school": "深圳大学", "degree": "硕士", "major": "材料工程", "start_date": "2023-09-01", "end_date": "2026-06-30", "description": "材料学院，研究方向：新型近红外二区(NIR-I)聚集诱导发光探针的制备、光物理性能研究及其生物应用的探索"}, {"school": "湖南科技大学", "degree": "本科", "major": "材料科学与工程", "start_date": "2019-09-01", "end_date": "2023-06-30", "description": "材料学院"}]', '[{"name": "新型近红外二区聚集诱导发光分子的构建与乳腺癌多模态诊疗一体化研究", "role": "团队核心成员", "start_date": "2025-03-01", "end_date": "", "description": "通过异于传统分子构筑策略实现新型近红外二区聚集诱导发光材料构建，以多种方式表征其结构和性能，并从中筛选综合性能最优异的材料，探究分子构筑机理及在生物成像和肿瘤治疗方面的多模态诊疗应用。设计并制备具有光响应性的近红外二区聚集诱导发光探针，对其光物理性质进行测试表征，并将其用于小鼠原位乳腺癌的多模态诊疗一体化，使抑瘤率达95%以上", "technologies": ["聚集诱导发光材料", "近红外二区探针", "生物成像", "肿瘤治疗"]}, {"name": "具有AIE和J-聚集性质的近红外激发光材料的构建与肿瘤多模态诊疗应用研究", "role": "团队成员", "start_date": "2025-05-01", "end_date": "", "description": "采用AIE和J-聚集性质结合的策略构筑近红外激发光材料，通过多种表征方式对材料进行结构和性能表征，并应用于肿瘤多模态一体化诊疗。对聚集诱导发光材料进行光物理及化学性能测试表征，综合各方面性能选取最具应用前景的材料进行后续应用探究，已尝试原位乳腺癌和原位膀胱癌模型", "technologies": ["AIE材料", "J-聚集性质", "近红外激发光材料", "肿瘤诊疗"]}]', '["新型近红外二区聚集诱导发光探针的制备、光物理性能研究及其生物应用的探索", "参与深圳大学AIE研究中心(唐本忠院士工作站)研究项目"]', '["研究生二等奖学金(2次)", "校级优秀干部"]', '["语言能力：能够较为流畅的阅读英语文献，普通话二乙，英语CET-6", "仪器操作：熟练使用紫外-可见光分光光度计(UV-vis)、瞬态荧光光谱仪(PL)、动态光散射粒度仪(DLS)、激光扫描共聚焦显微镜(CLSM)、流式细胞仪(FCM)、透射电镜(TEM)、扫描电镜(SEM)等仪器", "数据处理：熟练利用Excel处理大量实验数据，熟练利用Origin、Image等作图软件制作满足SCI论文标准的数据图，熟练利用PowerPoint制作课题汇报演示文稿", "综合素养：能够自主查阅文献并独立解决课题相关问题，具备较强的抗压能力", "组织协调：曾担任深圳大学材料研会主席团成员，成功组织多项大型学院活动"]', null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('陈茵芝', '女', null, '', '中山大学', '硕士', '材料工程', '20251124_234836_c3b85d06.pdf', '13873994590', 'chenyzh255@mail2.sysu.edu.cn', null, 'system', '2025-11-24 23:49:19', null, '2025-11-24 23:49:19', 0, 1, null, '[{"company": "中山大学", "position": "实验室助理", "start_date": "", "end_date": "", "description": "协助老师完成实验课的教学操作，负责学院药品库房的管理与维护"}]', '[{"school": "中山大学", "degree": "工学硕士", "major": "材料工程", "start_date": "2023-09", "end_date": "2026-07", "description": "研究课题：透明导电氧化物研究"}, {"school": "南华大学", "degree": "工学学士", "major": "无机非金属材料工程", "start_date": "2018-09", "end_date": "2022-07", "description": "主修课程：材料科学基础(91)、晶体结构学(94)、材料研究与测试方法(90)、物理化学(97)、光电材料与器件(89.9)"}]', '[{"name": "新型无铟化硅异质结太阳能电池关键技术", "role": "研究人员", "start_date": "2023-09", "end_date": "至今", "description": "深圳市科技重大专项基金项目，研究无铟氧化物靶材，联系RPD镀膜工艺原理改进靶材制备工艺，攻克靶材电阻高、融靶、炸靶、裂靶难题，设计高温煅烧低温烧结工艺，将靶材良率由30%提升至80%，研究掺杂对氧化锡靶材性能的影响，优化晶粒生长方法，实现靶材性能精准调控", "technologies": ["烧结炉", "XRD", "DSC", "SEM", "XPS", "BET", "发明专利撰写"]}, {"name": "透明导电氧化物薄膜研究", "role": "研究人员", "start_date": "", "end_date": "", "description": "针对反应等离子沉积新技术进行沉积参数优化，结合后退火处理制备氧化锡基薄膜，迁移率达39cm²/(V·s)，可见光透射率>88%，达到氧化锡锡基薄膜先进水平，依托RPD等离子体诊断技术实现低损伤薄膜制备", "technologies": ["霍尔测试", "紫红外分光光度计", "AFM", "拉曼", "RPD", "PLD", "E-beam电子束蒸镀", "磁控溅射", "CAD", "Origin", "Jade", "Vesta", "Blender"]}, {"name": "设备调研工作", "role": "项目负责人", "start_date": "", "end_date": "", "description": "完成靶材制备全工艺平台从0到1的搭建，包括设备调研、采购、实验平台设计及调试培训，分析和选择设备技术参数，完成设计可行性分析报告，推动设备采购落地总金额达40万元", "technologies": ["设备调研", "采购谈判", "项目采购计划编制", "立项申请"]}, {"name": "超疏水海绵研究", "role": "研究人员", "start_date": "2020-07", "end_date": "2022-03", "description": "国家自然科学基金项目，改性三聚氰胺海绵用于水油分离，提出石蜡-纳米SiO2修饰微纳超疏水结构，改变传统海绵吸水性能，水接触角、滚动角最高达169.8°和5.63°，水油分离能力从65%提高至91%", "technologies": ["超浸润表面设计", "溶胶-凝胶工艺", "海洋耐久测试"]}]', '["发明专利202410942556.6 一种低电阻率氧化锡基靶材及其制备方法与应用（第二发明人）", "Fabrication of high-porosity ITO ceramics for emerging reactive plasma deposition technique（第三作者，Ceramics International，JCR:Q1,SCI）"]', '["通过CET-6", "第十八届赢在中大创意组铜奖（队长）", "第二届粤港澳大湾区博士博士后创新创业大赛优胜奖（学生排名第一）", "第一届能源电子产业创新大赛太阳能光伏赛道优秀奖（队长）", "优秀共产党员", "优秀学生干部", "院三好学生", "校一等奖学金（5%）", "校二等奖助学金", "优秀毕业生（10%）"]', '["熟练使用各式烧结炉", "熟悉发明专利撰写", "掌握不同组分靶材制备工艺设计", "熟练使用XRD、DSC、SEM、XPS、BET等表征方法", "掌握霍尔测试、紫红外分光光度计、AFM、拉曼等测试方法", "熟练使用RPD、PLD、E-beam电子束蒸镀系统、磁控溅射进行薄膜制备", "掌握CAD、Origin、Jade、Vesta、Blender等软件", "掌握设备调研、采购谈判及交付流程", "熟悉项目采购计划编制及立项申请", "掌握超浸润表面设计、溶胶-凝胶工艺及海洋耐久测试", "英语六级水平"]', null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('樊若曦', '女', null, '', '江南大学', '硕士', '材料与化工', '20251124_235242_17c845e7.pdf', '15890100319', 'Fanruoxi2022@163.com', null, 'system', '2025-11-24 23:53:11', null, '2025-11-24 23:53:11', 0, 1, null, null, '[{"school": "江南大学", "degree": "硕士", "major": "材料与化工", "start_date": "2023-09", "end_date": "", "description": "研究方向：宽温域活用环氧树脂改性及其复合材高性能热塑性粒子改性，MXene改性等。主修课程：有机化学，高分子化学，复合材料原理，复合材料成型工艺及应用，现代分析测试技术，材料分析与表征方法等。专业成绩：2023-2024学年综合测评排名第一"}, {"school": "河南工程学院", "degree": "学士", "major": "服装设计与工程", "start_date": "2017-09", "end_date": "2021-07", "description": "主修课程：CAD, 化工原理，染整概论，服装材料学，纺织材料学，非织造理论等。专业成绩：专业前5%"}]', '[{"name": "缠绕成型复合材料树脂体系研发", "role": "项目负责人", "start_date": "2024-04", "end_date": "2024-11", "description": "与南京晨光集团有限责任公司合作，针对缠绕成型工艺需求，创新性设计并开发了一种耐高温、低粘度的复合材料树脂体系。全面负责树脂体系的配方设计、原材料筛选、合成工艺制定及性能优化，确保体系在高温环境下具备优异的力学性能和工艺适应性。对其进行了DSC、DMA、SEM等多项表征与测试，系统评估树脂的热性能、力学性能及微观结构并及时调整配方以提升综合性能。", "technologies": ["DSC", "DMA", "SEM", "树脂配方设计", "性能优化"]}, {"name": "大型复合材料航天运载器贮箱一体化制造基础", "role": "核心成员", "start_date": "2023-11", "end_date": "2025-04", "description": "国家重点研发计划项目，围绕航天运载火箭贮箱的高性能需求，研发兼具液氧相容性与低温强韧性的特种树脂体系。主要负责树脂配方的优化设计，通过系统性实验筛选和性能评估，提升了材料在极端低温环境下的力学性能和安全性。同时，主导了树脂体系的成型工艺分析，制定并优化了关键工艺参数，显著提高了复合材料贮箱的成型质量与生产效率。进行多项工程测试并承担了项目资料的整理归档及结题报告的撰写工作。", "technologies": ["树脂配方优化", "成型工艺分析", "工程测试"]}]', '["Effect of polyetherimide on the mechanical properties of epoxy resin under extreme environmental conditions (SCI二区，一作)", "Trifluoromethyl-containing phthalonitrile modified epoxy thermoset with improved flame retardancy and thermal stability (SCI一区，二作)"]', '["江南大学一等学业奖学金", "江南大学三等学业奖学金", "江南大学优秀研究生", "江南大学优秀研究生干部", "江南大学研究生会优秀干事"]', '["研发能力：具有从实验室到产线的完整实操经验，具备从方案设计到结果分析的完整研发执行力", "设备与数据分析：熟练操作DSC、DMA、SEM、XRD等主流材料/器件表征设备", "软件工具：熟练Origin、Chemdraw、AutoCAD以及Office等工具", "语言能力：CET-6，能够独立且高效实现英文资料的阅读与产出", "项目管理：具备跨部门协作与项目管理能力"]', null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('黄彬宇', '男', null, '', '东莞理工学院', '硕士', '能源动力工程', '/Users/liuqingen/Documents/aa/黄彬宇.pdf', '15975914977', 'huangbinyu1997@163.com', null, 'batch_import', '2025-11-24 23:58:01', null, '2025-11-24 23:58:01', 0, 1, null, '[{"company": "湛江新奥燃气有限公司", "position": "造价工程", "start_date": "2020-07", "end_date": "2022-10", "description": "围绕工程项目，进行全过程、全方位的费用计算、控制与管理，包括工程预算、工程结算等"}, {"company": "深圳好电科技有限公司", "position": "专业实践", "start_date": "2023-07", "end_date": "2023-09", "description": "了解并熟悉锂电池的组成结构、各种材料组成以及作用、工作机制；了解并熟悉锂电池的产热机理；在企业单位中完成日常实验工作，并熟练提升实操技能"}, {"company": "沃德检测(广东)有限公司", "position": "专业实践", "start_date": "2024-07", "end_date": "2025-08", "description": "通过研究应用于锂电池热管理系统的复合相变材料，提高复合相变材料在热管理系统中的适用性、功能性和热管理效率等"}]', '[{"school": "东莞理工学院", "degree": "硕士", "major": "能源动力工程", "start_date": "2023-09", "end_date": "", "description": "主修课程：工程热力学、传热学、流体力学、能源材料及储能技术、现代制冷空调理论及仿真技术等"}, {"school": "东莞理工学院", "degree": "本科", "major": "能源动力工程", "start_date": "2016-09", "end_date": "2020-06", "description": "主修课程：高等数学、线性代数、概率论与数理统计、工程热力学、传热学、流体力学、大学物理、大学化学、燃烧学、锅炉原理等"}]', '[{"name": "基于复合相变材料的锂电池热管理系统研究", "role": "核心成员", "start_date": "2023-09", "end_date": "", "description": "针对目前石蜡基复合相变材料导热性差、容易泄露、柔性差、易燃性等问题，成功开发出一种兼具高导热、强柔韧和阻燃特性的复合相变材料，能使电池在3C倍率运行时的最高温度较自然冷却降低14℃，同时通过UL-94V-0阻燃认证，为高安全性电池热管理提供了有效解决方案", "technologies": ["材料表征(EG、SEM、XRD等)", "性能测试", "复合相变材料制备"]}]', '["SCI四区二作：Heat Transfer Performance Study on Several Composite Phase Change Materials for Battery Thermal Management (期刊：International Journal of Thermophysics)", "实用新型专利：一种基于相变热开关的电池热管理装置(专利号：ZL202322468499.6)", "实用新型专利：一种基于新型柔性复合相变材料的锂电池热管理系统(专利号：ZL202322886119.0)", "实用新型专利：一种电池热管理系统(专利号：ZL202322468499.6)", "SCI二区共同一作审稿中：Experimental investigation on novel composite phase change materials with flexibility and flame retardancy for high-safety battery thermal management(期刊：Journal of Energy Storage)"]', '["2023-2024学年二等奖学金", "2023-2024学年优秀研究生", "英语四级", "计算机二级(C++)", "二级建造师(建筑工程)", "C1驾照"]', '["办公软件：熟练使用Origin、Office等软件", "专业软件：熟悉使用AutoCAD、Solidwork等绘图软件，ANSYS Fluent等仿真软件，Photoshop等软件"]', null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('刘德杨', '男', '1970-01-01', null, '测试', '本科', '测试', '20251202_152846_07555896.pdf', '13380311044', '11@qq.com', null, 'system', '2025-12-02 15:28:52', null, '2025-12-02 15:28:52', 0, 1, '1970-01-01', null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('刘德杨', '男', '1970-01-01', null, '测试', '本科', '测试', '20251202_152944_861b014c.pdf', '13380311044', '11@qq.com', null, 'system', '2025-12-02 15:29:47', null, '2025-12-02 15:29:47', 0, 1, '1970-01-01', null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('杨德翌', '男', '1970-01-01', null, '育才', '本科', '二中', '20251202_154919_fcea9c20.pdf', '13380311044', '111@qq.com', null, 'system', '2025-12-02 15:50:18', null, '2025-12-02 15:50:18', 0, 1, '1970-01-01', null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('xxxx', '男', null, 'xxxx', null, null, null, null, '13380311044', 'xxx@qq.com', null, 'system', '2025-12-02 15:52:19', null, '2025-12-02 15:52:19', 0, 1, null, '[]', '[]', '[]', '[]', '[]', '[]', null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('杨德翌', '男', '1970-01-01', null, '育才', '本科', '二中', '20251202_155230_c3855969.pdf', '13380311044', '111@qq.com', null, 'system', '2025-12-02 15:52:40', null, '2025-12-02 15:52:40', 0, 1, '1970-01-01', null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('穆红霞', '女', null, null, '陕西师范大学', '研究生', '外国语言学及应用语言学', '20251202_181831_368663d9.pdf', '18821772135', '1641800849@qq.com', null, 'system', '2025-12-02 18:19:24', null, '2025-12-02 18:19:24', 0, 1, null, '[{"company": "深圳米我创芯科技有限公司", "position": "海外销售运营高级经理", "start_date": "2022-09", "end_date": "2024-11", "description": "负责电子烟海外销售运营工作，包括：1. 销售绩效管理：制定、监督与考核海外10+名销售绩效，分解年度、季度、月度目标，依据业务进展调整策略，助力销售目标达成；监管国家代理业绩达成率。2. 供应链进销存管理：统管海外4个国家代理（西班牙、印尼、南非、秘鲁）和3家海外子公司（加拿大、英国、新西兰）的进销存，基于销售预测和库存水平决策采购备货（精确到SKU）。3. 销售渠道监测：监控国家代理的Sell in、Sell through、二级渠道开拓、门店开拓等数据，分析业务困难点并协助制定激励政策；监控海外子公司的门店开拓、地推、回款、复购、留存等情况，基于数据进行门店评级与优化。4. 流程体系建设及培训：搭建、完善及优化样品使用、订单管理、售后、核销、市场物料、销售汇报、单据合规等运营流程；培训销售产品信息、贸易模式、工作流程、CRM系统使用等内容。5. 团队建设及管理：从0到1搭建海外销售运营团队（2人），带领团队实现高效跨部门沟通，提升团队协同和公司运营效率。"}, {"company": "深圳创维数字技术有限公司", "position": "海外商务经理", "start_date": "2020-07", "end_date": "2022-09", "description": "负责通信/网络设备海外商务工作，包括：1. 欧洲子公司2C零售业务采购及物流管理（2020.7-2021.7）：统计分析海外子公司库存和销量，及时下达采购订单并管控交货，预防缺货和呆滞；对接海内外20+家供应商，参与报价、贸易条款、付款账期等商务谈判，跟进交付并安排货款；协调货代与供应商，安排空海运出货，协助目的地进口清关。2. 欧洲2B大客户订单交付管理（2021.8-2022.9）：面向欧洲运营商客户（包括战略级大客户）提供全面销售支持，应答客户需求；对内进行跨部门沟通，对接财务、供应链、制造、研发、项目、船务等部门；负责订单激活，跟进生产和交付，关注库存压力和应收账款风险，控制业务成本；跟进相关商务合同、协议的内部评审。"}]', '[]', '[]', '[]', '["英语高级BEC证书", "上海高级口译证书", "雅思7分", "英语专业八级证书", "高中英语教师资格证", "法语DELF B2证书", "法语四级（优秀）"]', '["英语：高级BEC、上海高级口译证书、雅思7分、英语专八、高中英语教师资格证", "法语：法语DELF B2证书、法语四级（优秀）", "销售运营管理", "供应链管理", "渠道监测与分析", "流程体系建设", "团队建设与管理", "跨部门沟通", "商务谈判", "订单交付管理", "物流协调"]', null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('邓禧龙', '男', null, 'xx', '昆士兰大学', '硕士', '人力资源管理、供应链管理', '20251221_194646_3edfb686.pdf', '13632081519', 'helloandy2000@163.com', null, 'system', '2025-12-21 19:47:09', 'system', '2026-01-18 15:49:47', 0, 1, '2026-06-30', '[{"company":"凯捷(Capgemini)","position":"HR助理","duration":""},{"company":"Le Bon Choix","position":"员工","duration":""}]', '[]', '[{"name":"商科实训","role":"人力资源部总监","description":"负责招聘渠道的管理、负责人事信息的实时更新与维护、负责公司员工考勤管理以及汇总整理员工入职、调动、管理、办理社会保险、住房公积金缴纳等。","start_date":"","end_date":"","technologies":[]}]', '[]', '["普通话二甲","C1驾驶证"]', '["普通话","粤语","英语","Excel","Word","PowerPoint"]', null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('刘德杨', '男', '2011-01-22', 'CEO', null, null, null, null, '13380311044', 'liudeyang@liudeyang.com', null, 'system', '2026-01-03 11:19:43', null, '2026-01-03 11:19:43', 0, 1, null, '[]', '[{"school":"育才中学","degree":"高中","major":"","start_date":"20260901","end_date":"20290701","description":""}]', '[]', '[]', '[]', '[]', null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('穆红霞11', '女', '2026-01-03', '无', '陕西师范大学', '研究生', '外国语言学及应用语言学', '20260103_131406_6954f25b.pdf', '18821772135', '1641800849@qq.com', null, 'system', '2026-01-03 13:15:40', null, '2026-01-03 13:29:03', 0, 1, '2025-09-01', '[{"company":"深圳米我创芯科技有限公司","position":"海外销售运营高级经理","duration":"2022-09 ~ 2024-11"},{"company":"深圳创维数字技术有限公司","position":"海外商务经理","duration":"2020-07 ~ 2022-09"}]', '[{"school":"育才中学","degree":"本科","major":"无","start_date":"20260901","end_date":"20290701","description":""}]', '[{"name":"太平洋贴砖","role":"项目经理","description":"承接太平洋洋底贴砖工程 ","start_date":"20290901","end_date":"20310101","technologies":["吹牛"]}]', '[]', '["高级BEC证书","上海高级口译证书","雅思7分","英语专业八级证书","高中英语教师资格证","法语DELF B2证书","法语四级（优秀）"]', '["英语：高级BEC、上海高级口译证书、雅思7分、英语专八、高中英语教师资格证","法语：法语DELF B2证书、法语四级（优秀）","项目管理","销售运营管理","供应链管理","跨部门沟通","团队管理","流程优化"]', null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('曾喜珠', '女', null, '无', '深圳大学', null, '人力资源', '20260103_133358_5556ade7.pdf', '15811839010', '289794395@qq.com', null, 'system', '2026-01-03 13:34:49', null, '2026-01-03 13:35:25', 0, 1, '2012-06-01', '[{"company":"深圳某商业运营管理有限公司","position":"顾问","duration":""},{"company":"FDT集团","position":"人力资源经理","duration":""},{"company":"TCL集团股份有限公司-豪客数字娱乐","position":"人力资源经理","duration":""},{"company":"深圳市辣妈帮科技有限公司","position":"人力资源主管","duration":""},{"company":"爱瑞森特科技（深圳）有限公司-原诺基亚西门子","position":"HR专员兼总经理秘书","duration":""}]', '[{"school":"深圳大学","degree":"","major":"人力资源","start_date":"2008-09-01","end_date":"2012-06-01","description":""}]', '[{"name":"集团间业务调整","role":"项目负责人","description":"TCL集团旗下互联网公司雷鸟科技获得腾讯战略投资，根据集团战略规划，将豪客数娱平台型业务（视购、游戏、音乐）整合至雷鸟科技。负责提供业务剥离方案并进行人才盘点，将相关人员分为剥离人员、保留人员及富余人员（约25人需解除劳动合同）。进行员工访谈沟通，包括员工意愿沟通、集团内流程优化沟通，并对保留人员做好安抚工作。最终实现所有人员平滑过渡，并在规定时间内办理相关手续。","start_date":"2017-06-01","end_date":"2017-07-01","technologies":[]},{"name":"荷花亲子项目组","role":"协商解除劳动合同组织者","description":"因新收购的电商产品荷花亲子未实现集团制定的绩效目标，为优化公司产业结构，对项目进行解散处理。负责人才盘点，对专业技能、绩效表现优异者进行项目转调；对应届毕业生安排转调至其他项目组并设置考核期；对其他成员进行协商解除劳动合同沟通并签订协议。最终68名项目组成员中，5名进行业务转调，剩余63名顺利解除劳动合同。","start_date":"2016-02-01","end_date":"2016-03-01","technologies":[]},{"name":"西安交通大学校园招聘会","role":"","description":"为满足公司2015年开拓电商业务的基础岗位需求及人才培养，策划并执行校园招聘。前期负责院校沟通、招募校园经理、校园BBS及海报宣传；当天负责场地布置与安排、简历筛选与面试安排；后期负责聘用通知审批及发放、组织签订三方协议、安排前期过度住宿及解答其他问题。最终收到投递简历超过500份，签订三方协议45人，报到43人。","start_date":"2015-03-01","end_date":"","technologies":[]}]', '[]', '[]', '["全模块人力资源实操经验","熟悉香港及内地劳动法","北京、深圳、上海、香港四地人事管理经验","擅长招聘与员工关系模块","远程员工管理经验","员工关怀"]', null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('黄佳敏', '女', '1985-08-31', '资源总监 / 资源经理', '广东外语外贸大学', '本科', '英语1', '20260103_143157_524370d2.pdf', '15989541005', 'bhhjibfhj@qq.com', null, 'system', '2026-01-03 14:33:01', 'system', '2026-01-31 15:30:10', 0, 1, null, '[{"company":"深圳云路信息科技有限责任公司","position":"人力资源高级经理","duration":"2020-05 ~ 2024-02"},{"company":"深圳个尚科技有限公司","position":"人力资源总监","duration":"2019-10 ~ 2020-05"},{"company":"深圳市中安信业创业投资有限公司","position":"HRBP经理","duration":"2016-05 ~ 2019-09"},{"company":"深圳玮伦鞋业信息咨询有限公司（CBI 亚洲总部）","position":"招聘经理","duration":"2011-11 ~ 2012-11"},{"company":"深圳观澜湖高尔夫球会有限公司","position":"招聘副经理","duration":"2009-12 ~ 2011-11"},{"company":"深圳百安居装饰建材有限公司（华南区总部）","position":"人力资源助理","duration":"2008-09 ~ 2009-11"},{"company":"启德教育集团深圳公司","position":"美国留学文案顾问","duration":"2007-06 ~ 2008-08"}]', '[]', '[]', '[]', '["2016年度人力资源部优秀员工"]', '["12年HR经验","人力资源全盘管理","职级体系搭建","人员培养","薪酬绩效体系搭建","招聘管理","组织发展","员工关系","企业文化","英语"]', null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('张三', '男', null, 'Java开发工程师', '清华大学', '本科', '计算机科学与技术', null, '13800138000', 'zhangsan@example.com', null, 'system', '2026-01-18 12:35:28', null, '2026-01-18 04:35:27', 0, null, null, '5年Java开发经验', '清华大学计算机科学与技术本科', '多个大型分布式系统开发', null, null, 'Java, Spring, MySQL, Redis', null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('吴祥锋', '男', null, '行行行', '', '', '腐蚀科学与防护', '', '15051518940', 'wuxf90@126.com', null, 'system', '2026-01-31 19:20:03', 'system', '2026-01-31 22:10:08', 0, 1, null, '[]', '[]', '[]', '[]', '[""]', '["材料工程与管理","材料检验与失效分析","材料腐蚀性能研究","阴极保护技术","供应商质量管理","项目管理","系统性思维能力","中英文双语工作能力"]', null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('李恺琳', null, null, null, '暨南大学', '硕士', '材料与化工', '20260207_170722_47179586.pdf', '18664527000', '18664527000@163.com', null, 'system', '2026-02-07 17:07:53', null, '2026-02-07 17:07:53', 0, 1, '2026-06-30', '[]', '[]', '[{"name": "热固性聚氨酯复合材料的耐磨性及其优势", "role": "主导", "start_date": "2023-09-01", "end_date": "2024-01-31", "description": "针对热固性聚氨酯耐磨性不足的问题，主导开展材料改性实验，通过共混法成功制备聚氨酯复合材料，并引入凯夫拉纤维实现增强改性，系统设计并执行耐磨性能评估测试，对不同改性材料进行多轮对比分析，完成数据整理与结果解读。", "technologies": ["共混法", "凯夫拉纤维增强改性", "耐磨性能评估"]}, {"name": "用于葡萄保鲜的具有协同抗菌和抗氧化活性的聚氨酯生物基薄膜的制备", "role": "独立负责", "start_date": "2023-09-01", "end_date": "2024-11-30", "description": "使用聚己内酯三醇合成生物基聚氨酯与绿原酸复合，精准定位“抗菌与抗氧化协同作用”为技术关键，通过分子复合与工艺优化成功解决问题，制备出符合设计要求的功能性薄膜。独立负责从技术方案设计、材料合成到性能测试的全项目流程，确保项目目标达成。", "technologies": ["聚己内酯三醇合成", "绿原酸复合", "分子复合", "工艺优化"]}, {"name": "用于肉类保鲜的具有协同抗菌和抗氧化活性的pH响应聚氨酯生物基薄膜的制备", "role": "主导", "start_date": "2024-12-01", "end_date": "", "description": "精准洞察肉类保鲜市场对“环境响应型”材料的特定需求，并据此设计技术路线与实验方案。尝试通过优化高分子配方与工艺参数，解决“pH响应”与“抑菌功能”协同的关键技术问题，制备出高性能智能薄膜。", "technologies": ["pH响应", "高分子配方优化", "工艺参数优化"]}]', '["以第二作者在《石化技术》(导师一作)(2024,31(10))发表论文《热固性聚氨酯改性材料的制备及其耐磨性能研究》。", "以第一作者撰写论文《ROS-Activating Antibacterial and Antioxidant Polyurethane Film Based on Chlorogenic Acid for High-Efficiency Grape Preservation》，已投递至Food Research International期刊 (under reviewer)。", "专利：一种全降解紫外阻隔薄膜材料及其制备方法和应用 CN119661796A。主导开发了一种可完全生物降解的高性能包装材料，核心技术在于其分子结构设计，能高效阻隔紫外线，解决传统塑料包装在光照下易导致内容物氧化变质的技术难题。", "专利：一种中草药抗菌生物基包装膜及其制备方法 CN119798734A。主导了抗菌剂的筛选、复合材料的制备工艺以及功能表征。通过体外抗菌实验证实其对多种常见菌有显著抑制效果，并同步完成材料的力学性能与生物降解性评估。"]', '["2024学年暨南大学研究生学业一等奖学金", "2023学年暨南大学研究生学业二等奖学金", "优秀班集体（担任班长期间）"]', '["语言技能：英语 (CET6)，能熟练查阅中英文文献；普通话二级乙等；精通粤语。", "软件技能：国家计算机二级 Msoffice应用证书；熟练使用SPSS、OriginLab、ChemDraw、Avantage软件。", "其他：C1驾照。"]', null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('fff', '男', '1970-01-01', null, 'sss', '本科', 'sfsdf', '20260208_114707_6f087ac0.pdf', '13380811013', 'aaa@abc.com', null, 'system', '2026-02-08 11:47:08', null, '2026-02-08 11:47:08', 0, 1, '1970-01-01', null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('fff', '男', '1970-01-01', null, 'sss', '本科', 'sfsdf', '20260208_114722_e1f1315d.pdf', '13380811013', 'aaa@abc.com', null, 'system', '2026-02-08 11:47:23', null, '2026-02-08 11:47:23', 0, 1, '1970-01-01', null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('fff', '男', '1970-01-01', null, 'sss', '本科', 'sfsdf', '20260208_114725_3f00ac85.pdf', '13380811013', 'aaa@abc.com', null, 'system', '2026-02-08 11:47:25', null, '2026-02-08 11:47:25', 0, 1, '1970-01-01', null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('吴祥锋', '男', null, '行行行', '苏州大学', '本科', '腐蚀科学与防护', '20260208_151406_20ab9a67.pdf', '15051518940', 'wuxf90@126.com', null, 'system', '2026-02-08 15:14:07', null, '2026-02-08 15:14:07', 0, 1, null, null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('吴祥锋', '男', null, '行行行', '苏州大学', '本科', '腐蚀科学与防护', '20260208_151705_b55b5fdf.pdf', '15051518940', 'wuxf90@126.com', null, 'system', '2026-02-08 15:19:08', null, '2026-02-08 15:19:08', 0, 1, null, null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('吴祥锋', '男', null, '行行行', '苏州大学', '本科', '腐蚀科学与防护', '20260208_151705_b55b5fdf.pdf', '15051518940', 'wuxf90@126.com', null, 'system', '2026-02-08 15:20:54', null, '2026-02-08 15:20:54', 0, 1, null, null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('吴祥锋', '男', null, '行行行', '苏州大学', '本科', '腐蚀科学与防护', '20260208_155333_69f94878.pdf', '15051518940', 'wuxf90@126.com', null, 'system', '2026-02-08 15:53:33', null, '2026-02-08 15:53:33', 0, 1, null, null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('吴祥锋', '男', null, '行行行', '苏州大学', '本科', '腐蚀科学与防护', '20260208_155502_851ed7de.pdf', '15051518940', 'wuxf90@126.com', null, 'system', '2026-02-08 15:55:03', null, '2026-02-08 15:55:03', 0, 1, null, null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('吴祥锋', '男', null, '行行行', '苏州大学', '本科', '腐蚀科学与防护', '20260208_155512_d36bd05b.pdf', '15051518940', 'wuxf90@126.com', null, 'system', '2026-02-08 15:56:27', null, '2026-02-08 15:56:27', 0, 1, null, null, null, null, null, null, null, null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('吴祥锋', '男', null, '行行行', '苏州大学', '本科', '腐蚀科学与防护', '20260208_155746_e0d524d6.pdf', '15051518940', 'wuxf90@126.com', null, 'system', '2026-02-08 15:57:49', null, '2026-02-08 15:57:49', 0, 1, null, null, null, null, null, null, null, 23);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('刘德杨', '男', null, null, '神州岛', '本科', '啊啊啊', '20260208_165906_f90bd358.docx', '13352855244', '111@qq.com', null, 'system', '2026-02-08 16:59:10', null, '2026-02-08 16:59:10', 0, 1, null, null, null, null, null, null, null, 4);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('吴祥锋', '男', null, '行行行', '苏州大学', '本科', '腐蚀科学与防护', '20260208_212441_226c9a32.pdf', '15051518940', 'wuxf90@126.com', null, 'system', '2026-02-08 21:24:42', null, '2026-02-08 21:24:42', 0, 1, null, null, null, null, null, null, null, 23);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('吴祥锋', '男', null, '行行行', '苏州大学', '本科', '腐蚀科学与防护', '20260208_212537_94bd7cfb.pdf', '15051518940', 'wuxf90@126.com', null, 'system', '2026-02-08 21:25:37', null, '2026-02-08 21:25:37', 0, 1, null, null, null, null, null, null, null, 23);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('郭嘉', '男', null, null, '国家打印机', '本科', '夫子庙我', '20260208_224156_39950f72.pdf', '18809100139', 'guojia@abc.com', null, 'system', '2026-02-08 22:41:57', null, '2026-02-08 22:41:57', 0, 1, null, null, null, null, null, null, null, 25);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('郭嘉', '男', null, null, '国家打印机', '本科', '夫子庙我', '20260208_224206_e439b7a9.pdf', '18809100139', 'guojia@abc.com', null, 'system', '2026-02-08 22:42:07', null, '2026-02-09 15:19:11', 0, 1, null, null, null, null, null, null, null, 27);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('sssssss', '男', '1970-01-01', null, 'xomommo', '本科', '什么吗', '20260215_171853_c42b6fe5.pdf', '13380811011', 'aa@abc.com', null, 'system', '2026-02-15 17:18:54', null, '2026-02-15 17:18:54', 0, 1, '1970-01-01', null, null, null, null, null, null, 3);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('sssssss', '男', '1970-01-01', null, 'xomommo', '本科', '什么吗', '20260215_172205_4e7dbe77.pdf', '13380811011', 'aa@abc.com', null, 'system', '2026-02-15 17:22:06', null, '2026-02-15 17:22:06', 0, 1, '1970-01-01', null, null, null, null, null, null, 3);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('sssssss', '男', '1970-01-01', null, 'xomommo', '本科', '什么吗', '20260215_172216_ad750239.pdf', '13380811011', 'aa@abc.com', null, 'system', '2026-02-15 17:22:16', null, '2026-02-15 17:22:16', 0, 1, '1970-01-01', null, null, null, null, null, null, 3);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('sssssss', '男', '1970-01-01', null, 'xomommo', '本科', '什么吗', '20260215_172551_4416a472.pdf', '13380811011', 'aa@abc.com', null, 'system', '2026-02-15 17:25:52', null, '2026-02-15 17:25:52', 0, 1, '1970-01-01', null, null, null, null, null, null, 3);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('sssssss', '男', '1970-01-01', null, 'xomommo', '本科', '什么吗', '20260216_112921_94f1ba95.pdf', '13380811011', 'aa@abc.com', null, 'system', '2026-02-16 11:29:22', null, '2026-02-16 11:29:22', 0, 1, '1970-01-01', null, null, null, null, null, null, 3);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('sssssss', '男', '1970-01-01', null, 'xomommo', '本科', '什么吗', '20260216_113013_ebd865e4.pdf', '13380811011', 'aa@abc.com', null, 'system', '2026-02-16 11:31:04', null, '2026-02-16 11:31:04', 0, 1, '1970-01-01', null, null, null, null, null, null, 3);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('sssssss', '男', '1970-01-01', '', '深圳技术大学', '本科', '计算机', '20260216_113458_0db9611e.pdf', '13380811011', 'aa@abc.com', null, 'system', '2026-02-16 11:34:59', 'system', '2026-03-14 12:33:31', 0, 1, '1970-01-01', null, null, null, null, null, null, 3);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('孙悟空', '男', null, null, null, null, '35变', '20260219_135432_29f57074.doc', '18898022014', 'sunwukong@123.com', null, 'system', '2026-02-19 13:54:33', null, '2026-02-19 13:54:33', 0, 1, null, null, null, null, null, null, null, 5);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('孙悟空', '男', null, null, null, null, 'fff', '20260219_135532_2cae23d6.doc', '13928399213', 'aa@abc.com', null, 'system', '2026-02-19 13:55:32', null, '2026-02-19 13:55:32', 0, 1, null, null, null, null, null, null, null, 5);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('熊骋伟', '女', null, '无', '长春理工大学', '本科', '机械设计制造及自动化', '20260223_213007_39a264a2.pdf', '13925282844', '1005053206@qq.com', null, 'system', '2026-02-23 14:21:12', 'system', '2026-02-23 21:32:15', 0, 1, '2016-06-30', '[{"company":"铭普光磁-广东美碳科技有限公司","position":"项目经理","duration":"~","start_date":"","end_date":""},{"company":"公牛集团-公牛新能源事业部","position":"项目经理","duration":"~","start_date":"","end_date":""},{"company":"高斯宝–能效电气技术有限公司","position":"项目经理","duration":"~","start_date":"","end_date":""},{"company":"创维集团–彩电事业部","position":"电源IE工程师/磁性器件工程师/项目主管","duration":"~","start_date":"","end_date":""}]', '[]', '[{"name":"储能产品英规300W产品项目","role":"项目经理","description":"为了满足公司新加坡分公司的业务需求，开发一款英规的300W功率储能电源。负责根据业务需求内部选品，跟进硬件和软件部分开发及试产计划排期，跟进CE认证派生。项目已完成开发并进入量产阶段，月度需求为1000pcs。","start_date":"","end_date":"","technologies":[]},{"name":"智能硬件类自行车码表产品项目","role":"项目经理","description":"公司为了拓展除了ToB业务外的新赛道，选择做骑行装备。负责外部ODM供应商开发管控，跟进产品开发及试产计划排期，负责产品定价、首单、售后政策等上市GTM相关事宜。项目预计在12月底进入PV试产阶段，年度销售额规划6500W。","start_date":"","end_date":"","technologies":[]},{"name":"欧标直流桩系列开发项目","role":"项目经理","description":"为了拓展海外市场，将公司的内部产品转化为欧标产品进行海外市场销售。负责欧标产品新增功能确定，目标客户和使用场景重新规划，跟进硬件和软件部分开发及试产计划排期。完成20kW，40kW和80kW系列产品的欧标量产供货。","start_date":"","end_date":"","technologies":[]},{"name":"车企7kW直流桩开发项目","role":"项目经理","description":"为了满足主机厂客户和公司内部的需求，开发一个200V-1000V输出电压且可用于私人场景的7kW直流充电桩。负责消化客户需求并转换成功能需求清单，跟进产品开发及试产计划排期，负责产品型式试验、计量检定和上海地标认证计划排期，确认客户差异项。已完成蓝牙版开发，项目当前进入PV阶段，即将量产。","start_date":"","end_date":"","technologies":[]},{"name":"内部1kW放电机开发项目","role":"项目经理","description":"公司内部市场调研，需要开发一款1kW的电动车放电机。负责整体项目把控，确认试产计划和备料，跟进开模件开模计划，确认产品成本并联合销售部确定市场推广和销售策略。项目转入PV阶段，即将量产。","start_date":"","end_date":"","technologies":[]}]', '[]', '["PMP证书","CET4证书","NCRE-二级C语言程序设计证书"]', '["结构设计","多语言开发逻辑（C/JAVA/Python）","产品全生命周期闭环管理","IPD开发流程搭建","项目管理","GTM（产品上市）","供应商管理","商务对接"]', null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('唐飞艺', '男', null, '项目经理/主管', '深圳技术大学', '本科', '电子科技与技术·微电子方向', '20260223_222210_e3330bfd.pdf', '13715128233', 'fynntong@163.com', null, 'system', '2026-02-23 17:48:55', 'system', '2026-02-23 22:23:56', 0, 1, '2017-07-01', '[{"company":"安克创新科技股份有限公司","position":"项目管理经理","duration":"~"},{"company":"星络家居云物联科技有限公司","position":"高级项目工程师","duration":"~"},{"company":"平安国际智慧城市科技有限公司","position":"高级项目经理","duration":"~"},{"company":"深圳市科陆电子科技股份有限公司","position":"项目经理","duration":"~"},{"company":"深圳软通动力信息技术有限公司","position":"解决方案工程师","duration":"~"},{"company":"富士康科技集团","position":"测试工程师","duration":"~"}]', '[]', '[{"name":"星络家居APP及物联网平台项目","role":"高级项目经理","description":"负责智能家居产品项目，以智能面板为中心连接多设备，实现手机、面板、语音多端控制。通过竞品调研、行业报告分析确定产品定义，重塑研发流程，采用SCRUM框架与KANBAN可视化需求工作流，完成产品从0到1建设与多个项目交付。","start_date":"","end_date":"","technologies":["SCRUM","KANBAN","智能家居平台"]},{"name":"环卫综合管理系统项目","role":"高级项目经理","description":"智慧城市项目，在18个月内完成8大模块的软件交付与硬件试点安装运行（合同额1905.8万元）。负责整体项目统筹，通过需求优先级管理、干系人沟通机制（敏捷五会、定期汇报、考核制度）确保项目按时交付与回款。","start_date":"","end_date":"","technologies":["项目管理","干系人管理","敏捷方法"]}]', '["太平洋贴砖"]', '["PMP证书","英语CET4"]', '["精通Scrum敏捷开发与IPD集成产品开发","熟练使用Axure、TAPD、Project、Omniplan、Excel","具备G端大型项目（千万级）管理经验","具备从0到1建立公司级项目管理体系经验","较好的自我驱动、时间管理与学习能力"]', 7);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('fff', '男', null, 'ffffffff', '啊啊啊', null, null, '20260301_220844_5f0bdcce.pdf', '13408022949', 'aa@abc.com', null, 'system', '2026-03-01 22:08:45', 'system', '2026-03-01 22:11:58', 0, 1, null, '[]', '[]', '[]', '[]', '[]', '[]', null);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('刘钦根', '男', null, null, null, null, '计算机', '20260308_204305_a66e6f92.pdf', '18938961978', 'aaa@abc.com', null, 'system', '2026-03-08 20:43:06', null, '2026-03-08 20:43:06', 0, 1, null, null, null, null, null, null, null, 7);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('小刘', '男', null, null, null, null, 'cs', '20260308_224206_579f4986.pdf', '18938961878', 'aaa@cmbchina.com', null, 'system', '2026-03-08 22:42:07', null, '2026-03-08 22:42:07', 0, 1, null, null, null, null, null, null, null, 6);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('水电费是的', '男', null, null, null, null, 'sssss', '20260309_232841_ef3fd576.docx', '11111111111', 'aa@abc.com', null, 'system', '2026-03-09 23:28:42', null, '2026-03-09 23:28:42', 0, 1, null, null, null, null, null, null, null, 15);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('xxxx', '男', null, null, null, null, 'xx', '20260312_223606_6c1b45c3.docx', 'ffff', 'xxxx', null, 'system', '2026-03-12 22:36:07', null, '2026-03-12 22:36:07', 0, 1, null, null, null, null, null, null, null, 28);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('刘钦根', '男', null, '', '学校', '本科', '专业', '20260312_224631_04a5a468.docx', '18938961878', '123@qq.com', null, 'system', '2026-03-12 22:46:32', 'system', '2026-03-12 23:59:31', 0, 1, null, null, null, null, null, null, null, 32);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('XXX', '男', null, null, null, null, 'ffff', '20260314_095333_5e217dc1.docx', '13308022833', 'abc@aaa.com', null, 'system', '2026-03-14 09:53:34', null, '2026-03-14 09:53:34', 0, 1, null, null, null, null, null, null, null, 33);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('张珊', '女', null, null, null, null, '专业111', '20260314_112842_ac9c69d9.docx', '18888888888', 'aa@abc.como', null, 'system', '2026-03-14 11:28:42', null, '2026-03-14 11:28:42', 0, 1, null, null, null, null, null, null, null, 36);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('李思', '男', null, null, null, null, '专业洗车', '20260314_115435_d95012e3.docx', '13385244677', '123@qq.com', null, 'system', '2026-03-14 11:54:36', null, '2026-03-14 11:54:36', 0, 1, null, null, null, null, null, null, null, 35);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('特朗普', '男', '1970-07-07', '', '家里蹲大学', '本科', '美国总统', '20260314_144947_a39c02e4.docx', '18808800888', 'aaa@abcd.com', null, 'system', '2026-03-14 14:49:47', 'system', '2026-03-14 15:05:35', 0, 1, '1975-04-01', null, null, null, null, null, null, 62);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('奥巴马', '男', null, null, null, null, '美国总统', '20260314_150907_adfe4b02.docx', '18787876467', 'aobama@meiguo.com', null, 'system', '2026-03-14 15:09:08', null, '2026-03-14 15:09:08', 0, 1, null, null, null, null, null, null, null, 63);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('奥巴马', '男', null, null, null, null, '美国总统', '20260314_152216_3501df5e.docx', '18787876467', 'aobama@meiguo.com', null, 'system', '2026-03-14 15:22:55', null, '2026-03-14 15:22:55', 0, 1, null, null, null, null, null, null, null, 63);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('奥巴马', '男', null, null, null, null, '美国总统', '20260314_152216_3501df5e.docx', '18787876467', 'aobama@meiguo.com', null, 'system', '2026-03-14 15:22:56', null, '2026-03-14 15:22:56', 0, 1, null, null, null, null, null, null, null, 63);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('奥巴马', '男', null, null, null, null, '美国总统', '20260314_152216_3501df5e.docx', '18787876467', 'aobama@meiguo.com', null, 'system', '2026-03-14 15:23:03', null, '2026-03-14 15:23:03', 0, 1, null, null, null, null, null, null, null, 63);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('奥巴马', '男', '1972-03-04', null, '窝里横大学', '博士', '美国总统', '20260314_153322_3164bbd3.docx', '18787876467', 'aobama@meiguo.com', null, 'system', '2026-03-14 15:33:37', null, '2026-03-14 15:33:37', 0, 1, '1980-05-11', null, null, null, null, null, null, 63);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('奥巴马', '男', '1972-03-04', null, '窝里横大学', '博士', '美国总统', '20260314_153401_4e072df3.docx', '18787876467', 'aobama@meiguo.com', null, 'system', '2026-03-14 15:34:05', null, '2026-03-14 15:34:05', 0, 1, '1980-05-11', null, null, null, null, null, null, 63);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('克林顿1', '男', '1970-02-02', '', '家里蹲大学', '本科', '美国总统', '20260314_160234_2bfb656e.docx', '19980820481', 'aa@abc.com.cn', null, 'system', '2026-03-14 16:02:35', 'system', '2026-03-14 16:09:24', 0, 1, '1975-09-09', null, null, null, null, null, null, 66);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('老布什111', '男', '1970-01-01', '', '窝里横大学', '本科', '美国总统', '20260314_171106_efd9ff6b.docx', '10080800811', 'bushi@abc.com', null, 'system', '2026-03-14 17:11:07', 'system', '2026-03-14 17:17:16', 0, 1, '2017-07-01', null, null, null, null, null, null, 69);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('本.拉登.穆罕穆德', '男', '1970-01-01', null, '恐怖主义集中营', '其他', '恐怖专业', '20260314_180707_c76f8fd9.pdf', '19980800100', 'ben@ladeng.com', null, 'system', '2026-03-14 18:07:08', null, '2026-03-14 18:07:08', 0, 1, '2026-07-01', null, null, null, null, null, null, 71);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('本.拉登.穆罕穆德', '男', '1970-01-01', null, '恐怖主义集中营', '其他', '恐怖专业', '20260314_180722_a6677f2c.pdf', '19980800100', 'ben@ladeng.com', null, 'system', '2026-03-14 18:07:23', null, '2026-03-14 18:07:23', 0, 1, '2026-07-01', null, null, null, null, null, null, 71);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('本.拉登.穆罕穆德', '男', '1970-01-01', null, '恐怖主义集中营', '其他', '恐怖专业', '20260314_180724_c747556e.pdf', '19980800100', 'ben@ladeng.com', null, 'system', '2026-03-14 18:07:25', null, '2026-03-14 18:07:25', 0, 1, '2026-07-01', null, null, null, null, null, null, 71);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('本.拉登.穆罕穆德', '男', '1970-01-01', null, '恐怖主义集中营', '其他', '恐怖专业', '20260314_180726_c3b65cab.pdf', '19980800100', 'ben@ladeng.com', null, 'system', '2026-03-14 18:07:26', null, '2026-03-14 18:07:26', 0, 1, '2026-07-01', null, null, null, null, null, null, 71);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('本.拉登.穆罕穆德', '男', '1970-01-01', null, '恐怖主义集中营', '其他', '恐怖专业', '20260314_180727_926b5957.pdf', '19980800100', 'ben@ladeng.com', null, 'system', '2026-03-14 18:07:27', null, '2026-03-14 18:07:27', 0, 1, '2026-07-01', null, null, null, null, null, null, 71);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('本.拉登.穆罕穆德', '男', '1970-01-01', null, '恐怖主义集中营', '其他', '恐怖专业', '20260314_180731_cc06ffd6.pdf', '19980800100', 'ben@ladeng.com', null, 'system', '2026-03-14 18:07:32', null, '2026-03-14 18:07:32', 0, 1, '2026-07-01', null, null, null, null, null, null, 71);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('本.拉登.穆罕穆德', '男', '1970-01-01', null, '恐怖主义集中营', '其他', '恐怖专业', '20260314_180733_b43b69ef.pdf', '19980800100', 'ben@ladeng.com', null, 'system', '2026-03-14 18:07:33', null, '2026-03-14 18:07:33', 0, 1, '2026-07-01', null, null, null, null, null, null, 71);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('本.拉登.穆罕穆德', '男', '1970-01-01', null, '恐怖主义集中营', '其他', '恐怖专业', '20260314_180810_a25e219a.pdf', '19980800100', 'ben@ladeng.com', null, 'system', '2026-03-14 18:08:10', null, '2026-03-14 18:08:10', 0, 1, '2026-07-01', null, null, null, null, null, null, 71);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('本.拉登.穆罕穆德', '男', '1970-01-01', null, '恐怖主义集中营', '其他', '恐怖专业', '20260314_181007_59c73089.pdf', '19980800100', 'ben@ladeng.com', null, 'system', '2026-03-14 18:10:08', null, '2026-03-14 18:10:08', 0, 1, '2026-07-01', null, null, null, null, null, null, 71);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('本.拉登.穆罕穆德', '男', '1970-01-01', null, '恐怖主义集中营', '其他', '恐怖专业', '20260314_181226_8864cc9d.pdf', '19980800100', 'ben@ladeng.com', null, 'system', '2026-03-14 18:12:26', null, '2026-03-14 18:12:26', 0, 1, '2026-07-01', null, null, null, null, null, null, 71);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('本.拉登.穆罕穆德', '男', '1970-01-01', null, '恐怖主义集中营', '其他', '恐怖专业', '20260314_181255_c4a250b2.pdf', '19980800100', 'ben@ladeng.com', null, 'system', '2026-03-14 18:12:55', null, '2026-03-14 18:12:55', 0, 1, '2026-07-01', null, null, null, null, null, null, 71);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('本.拉登.穆罕穆德', '男', '1970-01-01', '', '恐怖主义集中营', '其他', '恐怖专业', '20260314_181412_6d235d07.pdf', '19980800100', 'ben@ladeng.com', null, 'system', '2026-03-14 18:14:13', 'system', '2026-03-14 18:23:45', 0, 1, '2026-07-01', null, null, null, null, null, null, 71);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('郭嘉', '男', '1970-01-01', null, '三国学院', '本科', '谋略', '20260314_182449_f59bc6f0.pdf', '10080922942', 'guojia@abc.com', null, 'system', '2026-03-14 18:24:50', null, '2026-03-14 18:24:50', 0, 1, '2026-07-01', null, null, null, null, null, null, 72);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('吕布', '男', '1970-01-01', null, '武将学院', '本科', '武将', '20260314_182605_eb26c98b.pdf', '17707700199', 'lvbu@abc.com', null, 'system', '2026-03-14 18:26:05', null, '2026-03-14 18:26:05', 0, 1, '2026-07-01', null, null, null, null, null, null, 73);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('周瑜', '男', '1972-03-03', null, '周瑜学院', '本科', '周工解梦', '20260315_130527_054ef685.pdf', '100820892822', 'aa@abc.com', null, 'system', '2026-03-15 13:05:28', null, '2026-03-15 05:33:45', 0, 1, '1978-03-11', null, null, null, null, null, null, 76);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('xx', '男', '1970-01-01', null, 'ff', '本科', 'ss', '20260318_232645_4c74c51f.docx', 'qq', 'xx', null, 'system', '2026-03-18 23:26:46', null, '2026-03-18 23:26:46', 0, 1, '2026-07-01', null, null, null, null, null, null, 79);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('xx', '男', '1970-01-01', null, 'ff', '本科', 'ss', '20260319_233209_6206ffbe.docx', 'qq', 'xx', null, 'system', '2026-03-19 23:32:09', null, '2026-03-19 23:32:09', 0, 1, '2026-07-01', null, null, null, null, null, null, 79);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('测试用户', '男', '1992-05-20', '算法工程师', '中国科学技术大学', '博士', '人工智能', '20260320_000021_cc393f76.docx', '13800138004', 'zhaoliu@example.com', null, 'system', '2026-03-20 00:00:22', null, '2026-03-20 00:00:22', 0, 1, '2020-06-30', null, null, null, null, null, null, 5);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('测试用户', '男', '1992-05-20', '算法工程师', '中国科学技术大学', '博士', '人工智能', '20260320_000049_da080739.docx', '13800138004', 'zhaoliu@example.com', null, 'system', '2026-03-20 00:00:50', null, '2026-03-20 00:00:50', 0, 1, '2020-06-30', null, null, null, null, null, null, 5);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('测试用户', '男', '1992-05-20', '算法工程师', '中国科学技术大学', '博士', '人工智能', '20260320_000131_4339df76.docx', '13800138004', 'zhaoliu@example.com', null, 'system', '2026-03-20 00:01:32', null, '2026-03-20 00:01:32', 0, 1, '2020-06-30', null, null, null, null, null, null, 5);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('测试用户', '男', '1992-05-20', '算法工程师', '中国科学技术大学', '博士', '人工智能', '20260320_000516_0645abcf.docx', '13800138004', 'zhaoliu@example.com', null, 'system', '2026-03-20 00:05:17', null, '2026-03-20 00:05:17', 0, 1, '2020-06-30', null, null, null, null, null, null, 5);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('测试用户', '男', '1992-05-20', '算法工程师', '中国科学技术大学', '博士', '人工智能', '20260320_000721_bcacb085.docx', '13800138004', 'zhaoliu@example.com', null, 'system', '2026-03-20 00:07:22', null, '2026-03-20 00:07:22', 0, 1, '2020-06-30', null, null, null, null, null, null, 5);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('测试用户', '男', '1992-05-20', '算法工程师', '中国科学技术大学', '博士', '人工智能', '20260320_000918_ff385c32.docx', '13800138004', 'zhaoliu@example.com', null, 'system', '2026-03-20 00:09:40', null, '2026-03-20 00:09:40', 0, 1, '2020-06-30', null, null, null, null, null, null, 5);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('测试用户', '男', '1992-05-20', '算法工程师', '中国科学技术大学', '博士', '人工智能', '20260320_000918_ff385c32.docx', '13800138004', 'zhaoliu@example.com', null, 'system', '2026-03-20 00:09:44', null, '2026-03-20 00:09:44', 0, 1, '2020-06-30', null, null, null, null, null, null, 5);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('测试用户', '男', '1992-05-20', '算法工程师', '中国科学技术大学', '博士', '人工智能', '20260320_001150_2e76041a.docx', '13800138004', 'zhaoliu@example.com', null, 'system', '2026-03-20 00:11:51', null, '2026-03-20 00:11:51', 0, 1, '2020-06-30', null, null, null, null, null, null, 5);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('xx', '男', '1970-01-01', '', '2233', '本科', '44', '20260320_222811_f7ecd8e2.docx', '11', '22', null, 'system', '2026-03-20 22:28:11', 'system', '2026-03-20 22:41:19', 0, 1, '2026-07-01', null, null, null, null, null, null, 80);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('xx', '男', '1970-01-01', null, '2233', '本科', '44', '20260320_224136_77fc5689.pdf', '11', '22', null, 'system', '2026-03-20 22:41:37', null, '2026-03-20 22:41:37', 0, 1, '2026-07-01', null, null, null, null, null, null, 80);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('ss', '男', null, null, '33', '本科', '44', '20260320_224943_8bbc93bd.docx', '11', '22', null, 'system', '2026-03-20 22:49:43', null, '2026-03-20 22:49:43', 0, 1, '2026-07-01', null, null, null, null, null, null, 81);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('ss', '男', null, null, '33', '本科', '44', '20260320_225003_bafefc61.pdf', '11', '22', null, 'system', '2026-03-20 22:50:04', null, '2026-03-20 22:50:04', 0, 1, '2026-07-01', null, null, null, null, null, null, 81);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('sssssss', '男', '1970-01-01', null, '深圳技术大学', '本科', '计算机', '20260320_225114_4634e4bb.docx', '13380811011', 'aa@abc.com', null, 'system', '2026-03-20 22:51:15', null, '2026-03-20 22:51:15', 0, 1, '1970-01-01', null, null, null, null, null, null, 3);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('ss', '男', null, null, '33', '本科', '44', '20260320_225909_16db9cb4.docx', '11', '22', null, 'system', '2026-03-20 22:59:09', null, '2026-03-20 22:59:09', 0, 1, '2026-07-01', null, null, null, null, null, null, 81);
INSERT INTO recruit_resume (name, gender, birth_date, applied_position, graduate_school, education_level, major, resume_attachment, phone, email, inviter_id, creator, create_time, updater, update_time, deleted, tenant_id, graduation_date, work_experience, education, project_experience, research_achievements, certifications, skills, recruit_user_id) VALUES ('qq', '男', null, null, 'dd', '本科', 'gg', '20260320_232354_bccaef17.docx', '22', 'pp', null, 'system', '2026-03-20 23:23:55', null, '2026-03-20 23:23:55', 0, 1, '2026-07-01', null, null, null, null, null, null, 82);
INSERT INTO recruit_user_company (user_id, company_id, role, is_default, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (74, 7, 'xx', 1, 1, 'system', '2026-03-12 14:37:24', 'system', '2026-03-14 10:27:04', 0, 1);
INSERT INTO recruit_user_company (user_id, company_id, role, is_default, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (86, 18, 'owner', 0, 1, 'admin', '2026-03-21 11:55:10', 'system', '2026-03-21 06:48:03', 1, 1);
INSERT INTO recruit_user_company (user_id, company_id, role, is_default, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (87, 18, 'employee', 0, 1, 'admin', '2026-03-21 13:47:24', null, '2026-03-21 06:48:00', 1, 1);
INSERT INTO recruit_user_company (user_id, company_id, role, is_default, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (86, 14, 'employee', 1, 1, 'admin', '2026-03-21 13:48:23', 'system', '2026-03-22 13:16:00', 0, 1);
INSERT INTO recruit_user_company (user_id, company_id, role, is_default, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (89, 18, 'employee', 1, 1, 'admin', '2026-03-21 14:01:08', 'system', '2026-03-21 06:47:57', 1, 1);
INSERT INTO recruit_user_company (user_id, company_id, role, is_default, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (86, 18, 'employee', 0, 1, null, '2026-03-21 14:51:50', 'system', '2026-03-22 13:16:00', 0, 1);
INSERT INTO recruit_user_company (user_id, company_id, role, is_default, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (86, 13, 'employee', 0, 1, null, '2026-03-21 14:52:28', 'system', '2026-03-22 13:16:00', 0, 1);
INSERT INTO recruit_user_company (user_id, company_id, role, is_default, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (86, 1, 'employee', 0, 1, null, '2026-03-21 14:53:16', 'system', '2026-03-22 13:16:00', 0, 1);
INSERT INTO recruit_user_company (user_id, company_id, role, is_default, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (28, 18, 'employee', 0, 1, null, '2026-03-22 20:58:53', null, null, 0, 1);
INSERT INTO recruit_user_company (user_id, company_id, role, is_default, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (79, 18, 'employee', 0, 1, null, '2026-03-22 20:58:53', null, null, 0, 1);
INSERT INTO recruit_user_company (user_id, company_id, role, is_default, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (5, 18, 'employee', 0, 1, null, '2026-03-22 20:58:53', null, null, 0, 1);
INSERT INTO recruit_user_company (user_id, company_id, role, is_default, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 18, 'employee', 0, 1, null, '2026-03-22 20:58:53', null, null, 0, 1);
INSERT INTO recruit_user_company (user_id, company_id, role, is_default, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (33, 18, 'employee', 0, 1, null, '2026-03-22 20:58:53', null, null, 0, 1);
INSERT INTO recruit_user_company (user_id, company_id, role, is_default, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 18, 'employee', 0, 1, null, '2026-03-22 20:58:53', null, null, 0, 1);
INSERT INTO recruit_user_company (user_id, company_id, role, is_default, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (80, 18, 'employee', 0, 1, null, '2026-03-22 20:58:53', null, null, 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (3, 'mock_openid_1674003210', 'mock_unionid_1674003210', 'mock_session_key_1674003210', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-01-24 12:54:54', 'system', '2026-01-24 12:54:54', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (4, 'mock_openid_-131968709', 'mock_unionid_-131968709', 'mock_session_key_-131968709', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-01-24 13:17:15', 'system', '2026-01-24 13:17:15', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (5, 'mock_openid_-131968708', 'mock_unionid_-131968708', 'mock_session_key_-131968708', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-01-24 13:22:44', 'system', '2026-01-24 13:22:44', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (6, 'mock_openid_-477354085', 'mock_unionid_-477354085', 'mock_session_key_-477354085', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-01-24 13:22:59', 'system', '2026-01-24 13:22:59', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (7, 'mock_openid_-477354084', 'mock_unionid_-477354084', 'mock_session_key_-477354084', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-01-24 13:23:14', 'system', '2026-01-24 13:23:14', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (8, 'mock_openid_454111355', 'mock_unionid_454111355', 'mock_session_key_454111355', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-01-24 13:24:07', 'system', '2026-01-24 13:24:07', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (9, 'mock_openid_393503370', 'mock_unionid_393503370', 'mock_session_key_393503370', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-01-24 13:27:25', 'system', '2026-01-24 13:27:25', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (10, 'mock_openid_659274713', 'mock_unionid_659274713', 'mock_session_key_659274713', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-01-24 13:27:44', 'system', '2026-01-24 13:27:44', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (11, 'mock_openid_-2113043544', 'mock_unionid_-2113043544', 'mock_session_key_-2113043544', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-01-24 13:28:06', 'system', '2026-01-24 13:28:06', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (12, 'mock_openid_128953399', 'mock_unionid_128953399', 'mock_session_key_128953399', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-01-24 15:40:17', 'system', '2026-01-24 15:40:17', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (13, 'mock_openid_-477300353', 'mock_unionid_-477300353', 'mock_session_key_-477300353', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-01-24 15:50:52', 'system', '2026-01-24 15:50:52', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (14, 'mock_openid_-1911409005', 'mock_unionid_-1911409005', 'mock_session_key_-1911409005', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-01-24 15:51:34', 'system', '2026-01-24 15:51:34', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (15, 'mock_openid_-1911409004', 'mock_unionid_-1911409004', 'mock_session_key_-1911409004', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-01-24 15:53:18', 'system', '2026-01-24 15:53:18', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (16, 'mock_openid_875854944', 'mock_unionid_875854944', 'mock_session_key_875854944', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-01-24 16:01:12', 'system', '2026-01-24 16:01:12', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (17, 'mock_openid_1381699538', 'mock_unionid_1381699538', 'mock_session_key_1381699538', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-01-24 16:02:59', 'system', '2026-01-24 16:02:59', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (18, 'mock_openid_-202754757', 'mock_unionid_-202754757', 'mock_session_key_-202754757', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-01-24 18:51:03', 'system', '2026-01-24 18:51:03', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (19, 'mock_openid_623020037', 'mock_unionid_623020037', 'mock_session_key_623020037', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-01-24 18:51:09', 'system', '2026-01-24 18:51:09', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (20, 'mock_openid_-10799389', 'mock_unionid_-10799389', 'mock_session_key_-10799389', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-01-25 14:08:51', 'system', '2026-01-25 14:08:51', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (21, 'mock_openid_-648452428', 'mock_unionid_-648452428', 'mock_session_key_-648452428', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-01-25 20:01:13', 'system', '2026-01-25 20:01:13', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (22, 'mock_openid_-4896642', 'mock_unionid_-4896642', 'mock_session_key_-4896642', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-01-25 20:26:15', 'system', '2026-01-25 20:26:15', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (23, 'mock_openid_1680253825', 'mock_unionid_1680253825', 'mock_session_key_1680253825', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-02-01 21:40:17', 'system', '2026-02-01 21:40:17', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (24, 'mock_openid_-1791245390', 'mock_unionid_-1791245390', 'mock_session_key_-1791245390', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-02-01 22:27:43', 'system', '2026-02-01 22:27:43', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (25, 'mock_openid_-1468445208', 'mock_unionid_-1468445208', 'mock_session_key_-1468445208', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-02-08 22:18:23', 'system', '2026-02-08 22:18:23', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (26, 'mock_openid_1646639825', 'mock_unionid_1646639825', 'mock_session_key_1646639825', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-02-09 23:11:29', 'system', '2026-02-09 23:11:29', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (27, 'mock_openid_-1405962976', 'mock_unionid_-1405962976', 'mock_session_key_-1405962976', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-02-09 23:18:43', 'system', '2026-02-09 23:18:43', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (28, 'mock_openid_-397355722', 'mock_unionid_-397355722', 'mock_session_key_-397355722', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-12 22:34:09', 'system', '2026-03-12 22:34:09', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (29, 'mock_openid_1217633262', 'mock_unionid_1217633262', 'mock_session_key_1217633262', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-12 22:36:31', 'system', '2026-03-12 22:36:31', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (30, 'mock_openid_-423356962', 'mock_unionid_-423356962', 'mock_session_key_-423356962', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-12 22:37:30', 'system', '2026-03-12 22:37:30', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (31, 'mock_openid_801717595', 'mock_unionid_801717595', 'mock_session_key_801717595', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-12 22:37:41', 'system', '2026-03-12 22:37:41', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (32, 'mock_openid_-755439823', 'mock_unionid_-755439823', 'mock_session_key_-755439823', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-12 22:45:32', 'system', '2026-03-12 22:45:32', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (33, 'mock_openid_1681710154', 'mock_unionid_1681710154', 'mock_session_key_1681710154', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 09:52:28', 'system', '2026-03-14 09:52:28', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (34, 'mock_openid_1326072712', 'mock_unionid_1326072712', 'mock_session_key_1326072712', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 11:14:43', 'system', '2026-03-14 11:14:43', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (35, 'mock_openid_1983017892', 'mock_unionid_1983017892', 'mock_session_key_1983017892', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 11:15:07', 'system', '2026-03-14 11:15:07', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (36, 'mock_openid_1363500384', 'mock_unionid_1363500384', 'mock_session_key_1363500384', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 11:16:18', 'system', '2026-03-14 11:16:18', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (37, 'mock_openid_-115466512', 'mock_unionid_-115466512', 'mock_session_key_-115466512', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 11:49:38', 'system', '2026-03-14 11:49:38', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (38, 'mock_openid_-1777361518', 'mock_unionid_-1777361518', 'mock_session_key_-1777361518', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 11:51:43', 'system', '2026-03-14 11:51:43', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (39, 'mock_openid_351819960', 'mock_unionid_351819960', 'mock_session_key_351819960', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 13:42:24', 'system', '2026-03-14 13:42:24', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (40, 'mock_openid_-146920874', 'mock_unionid_-146920874', 'mock_session_key_-146920874', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 13:42:27', 'system', '2026-03-14 13:42:27', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (41, 'mock_openid_-1747974969', 'mock_unionid_-1747974969', 'mock_session_key_-1747974969', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 13:42:28', 'system', '2026-03-14 13:42:28', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (42, 'mock_openid_1545346927', 'mock_unionid_1545346927', 'mock_session_key_1545346927', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 13:42:28', 'system', '2026-03-14 13:42:28', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (43, 'mock_openid_95387667', 'mock_unionid_95387667', 'mock_session_key_95387667', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 13:42:29', 'system', '2026-03-14 13:42:29', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (44, 'mock_openid_1337876040', 'mock_unionid_1337876040', 'mock_session_key_1337876040', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 13:42:30', 'system', '2026-03-14 13:42:30', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (45, 'mock_openid_1326114293', 'mock_unionid_1326114293', 'mock_session_key_1326114293', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 13:42:31', 'system', '2026-03-14 13:42:31', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (46, 'mock_openid_602135716', 'mock_unionid_602135716', 'mock_session_key_602135716', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 13:42:32', 'system', '2026-03-14 13:42:32', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (47, 'mock_openid_399488693', 'mock_unionid_399488693', 'mock_session_key_399488693', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 13:42:33', 'system', '2026-03-14 13:42:33', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (48, 'mock_openid_407730179', 'mock_unionid_407730179', 'mock_session_key_407730179', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 13:42:34', 'system', '2026-03-14 13:42:34', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (49, 'mock_openid_-1573880301', 'mock_unionid_-1573880301', 'mock_session_key_-1573880301', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 13:42:34', 'system', '2026-03-14 13:42:34', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (50, 'mock_openid_-379258053', 'mock_unionid_-379258053', 'mock_session_key_-379258053', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 13:42:35', 'system', '2026-03-14 13:42:35', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (51, 'mock_openid_-2140845830', 'mock_unionid_-2140845830', 'mock_session_key_-2140845830', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 13:42:36', 'system', '2026-03-14 13:42:36', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (52, 'mock_openid_1587227485', 'mock_unionid_1587227485', 'mock_session_key_1587227485', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 13:42:37', 'system', '2026-03-14 13:42:37', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (53, 'mock_openid_-2014736443', 'mock_unionid_-2014736443', 'mock_session_key_-2014736443', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 13:42:38', 'system', '2026-03-14 13:42:38', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (54, 'mock_openid_1641574915', 'mock_unionid_1641574915', 'mock_session_key_1641574915', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 13:42:43', 'system', '2026-03-14 13:42:43', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (55, 'mock_openid_1529369225', 'mock_unionid_1529369225', 'mock_session_key_1529369225', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 13:42:45', 'system', '2026-03-14 13:42:45', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (56, 'mock_openid_-285778686', 'mock_unionid_-285778686', 'mock_session_key_-285778686', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 13:42:46', 'system', '2026-03-14 13:42:46', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (57, 'mock_openid_1949186322', 'mock_unionid_1949186322', 'mock_session_key_1949186322', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 13:42:46', 'system', '2026-03-14 13:42:47', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (58, 'mock_openid_-75047345', 'mock_unionid_-75047345', 'mock_session_key_-75047345', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 13:42:48', 'system', '2026-03-14 13:42:48', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (59, 'mock_openid_1032281144', 'mock_unionid_1032281144', 'mock_session_key_1032281144', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 13:42:49', 'system', '2026-03-14 13:42:49', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (60, 'mock_openid_674330571', 'mock_unionid_674330571', 'mock_session_key_674330571', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 13:43:11', 'system', '2026-03-14 13:43:11', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (61, 'mock_openid_-1198529212', 'mock_unionid_-1198529212', 'mock_session_key_-1198529212', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 14:01:23', 'system', '2026-03-14 14:01:23', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (62, 'mock_openid_2105021708', 'mock_unionid_2105021708', 'mock_session_key_2105021708', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 14:36:18', 'system', '2026-03-14 14:36:18', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (63, 'mock_openid_-1805884299', 'mock_unionid_-1805884299', 'mock_session_key_-1805884299', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 15:07:36', 'system', '2026-03-14 15:07:36', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (64, 'mock_openid_-2000974683', 'mock_unionid_-2000974683', 'mock_session_key_-2000974683', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 15:35:09', 'system', '2026-03-14 15:35:09', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (65, 'mock_openid_-896099174', 'mock_unionid_-896099174', 'mock_session_key_-896099174', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 15:35:44', 'system', '2026-03-14 15:35:44', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (66, 'mock_openid_-1619563273', 'mock_unionid_-1619563273', 'mock_session_key_-1619563273', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 16:00:56', 'system', '2026-03-14 16:00:56', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (67, 'mock_openid_231995530', 'mock_unionid_231995530', 'mock_session_key_231995530', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 16:28:33', 'system', '2026-03-14 16:28:33', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (68, 'mock_openid_1946395363', 'mock_unionid_1946395363', 'mock_session_key_1946395363', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 16:29:49', 'system', '2026-03-14 16:29:49', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (69, 'mock_openid_1220215257', 'mock_unionid_1220215257', 'mock_session_key_1220215257', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 16:37:35', 'system', '2026-03-14 16:37:35', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (70, 'mock_openid_-533348176', 'mock_unionid_-533348176', 'mock_session_key_-533348176', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 17:33:06', 'system', '2026-03-14 17:33:06', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (71, 'mock_openid_909429357', 'mock_unionid_909429357', 'mock_session_key_909429357', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 18:05:11', 'system', '2026-03-14 18:05:11', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (72, 'mock_openid_-1545586786', 'mock_unionid_-1545586786', 'mock_session_key_-1545586786', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 18:23:58', 'system', '2026-03-14 18:23:58', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (73, 'mock_openid_-506623479', 'mock_unionid_-506623479', 'mock_session_key_-506623479', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 18:25:23', 'system', '2026-03-14 18:25:23', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (74, 'mock_openid_128348282', 'mock_unionid_128348282', 'mock_session_key_128348282', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-14 18:27:14', 'system', '2026-03-14 18:27:14', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (75, 'mock_openid_133154537', 'mock_unionid_133154537', 'mock_session_key_133154537', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-15 13:03:13', 'system', '2026-03-15 13:03:13', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (76, 'mock_openid_1035019045', 'mock_unionid_1035019045', 'mock_session_key_1035019045', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-15 13:32:36', 'system', '2026-03-15 13:32:36', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (77, 'mock_openid_-325912522', 'mock_unionid_-325912522', 'mock_session_key_-325912522', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-15 16:12:35', 'system', '2026-03-15 16:12:35', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (78, 'mock_openid_-1376479874', 'mock_unionid_-1376479874', 'mock_session_key_-1376479874', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-15 16:14:02', 'system', '2026-03-15 16:14:02', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (79, 'mock_openid_-1426516620', 'mock_unionid_-1426516620', 'mock_session_key_-1426516620', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-18 23:25:22', 'system', '2026-03-18 23:25:22', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (80, 'mock_openid_2111807263', 'mock_unionid_2111807263', 'mock_session_key_2111807263', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-20 22:27:40', 'system', '2026-03-20 22:27:41', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (81, 'mock_openid_-540495291', 'mock_unionid_-540495291', 'mock_session_key_-540495291', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-20 22:49:13', 'system', '2026-03-20 22:49:13', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (82, 'mock_openid_-1958791744', 'mock_unionid_-1958791744', 'mock_session_key_-1958791744', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-20 23:23:18', 'system', '2026-03-20 23:23:18', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (83, 'mock_openid_-591448477', 'mock_unionid_-591448477', 'mock_session_key_-591448477', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-20 23:49:36', 'system', '2026-03-20 23:49:36', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (84, 'mock_openid_-1965936829', 'mock_unionid_-1965936829', 'mock_session_key_-1965936829', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-20 23:52:26', 'system', '2026-03-20 23:52:26', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (85, 'mock_openid_1146011161', 'mock_unionid_1146011161', 'mock_session_key_1146011161', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-21 11:54:19', 'system', '2026-03-21 11:54:19', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (86, 'mock_openid_-1784757705', 'mock_unionid_-1784757705', 'mock_session_key_-1784757705', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-21 11:55:10', 'system', '2026-03-21 11:55:10', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (87, 'mock_openid_-1271384791', 'mock_unionid_-1271384791', 'mock_session_key_-1271384791', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-21 13:47:12', 'system', '2026-03-21 13:47:13', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (88, 'mock_openid_-1864385636', 'mock_unionid_-1864385636', 'mock_session_key_-1864385636', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-21 13:48:16', 'system', '2026-03-21 13:48:16', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (89, 'mock_openid_-1760091212', 'mock_unionid_-1760091212', 'mock_session_key_-1760091212', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-21 14:00:38', 'system', '2026-03-21 14:00:39', 0, 1);
INSERT INTO recruit_user_wx (user_id, openid, unionid, session_key, nickname, avatar_url, country, province, city, gender, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (90, 'mock_openid_-1217935649', 'mock_unionid_-1217935649', 'mock_session_key_-1217935649', '微信用户', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', '中国', '北京', '北京', 1, 'system', '2026-03-22 21:16:42', 'system', '2026-03-22 21:16:42', 0, 1);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('测试用户1', '13800138001', 'test1@example.com', null, 1, 'system', '2026-01-24 04:40:23', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('测试用户2', '13800138002', 'test2@example.com', null, 1, 'system', '2026-01-24 04:40:23', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('sssssss', '13380811011', 'aa@abc.com', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-01-24 12:54:54', null, '2026-02-16 11:34:59', 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-01-24 13:17:15', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('测试用户', '13800138004', 'zhaoliu@example.com', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-01-24 13:22:44', null, '2026-03-20 00:00:22', 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('小刘', '18938961878', 'aaa@cmbchina.com', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-01-24 13:22:59', null, '2026-03-08 22:42:07', 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('刘钦根', '18938961978', 'aaa@abc.com', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-01-24 13:23:14', null, '2026-03-08 20:43:06', 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-01-24 13:24:07', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-01-24 13:27:25', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-01-24 13:27:44', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-01-24 13:28:06', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-01-24 15:40:17', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-01-24 15:50:52', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-01-24 15:51:34', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('水电费是的', '11111111111', 'aa@abc.com', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-01-24 15:53:18', null, '2026-03-09 23:28:42', 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-01-24 16:01:12', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-01-24 16:02:59', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-01-24 18:51:03', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-01-24 18:51:09', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-01-25 14:08:51', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-01-25 20:01:13', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-01-25 20:26:15', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-02-01 21:40:17', null, '2026-02-07 07:32:13', 0, 1, 40);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-02-01 22:27:43', null, '2026-02-07 07:31:42', 0, 1, 40);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-02-08 22:18:23', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-02-09 23:11:29', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-02-09 23:18:43', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('xxxx', 'ffff', 'xxxx', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-12 22:34:09', null, '2026-03-12 22:36:07', 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-12 22:36:31', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-12 22:37:30', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-12 22:37:41', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-12 22:45:32', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('XXX', '13308022833', 'abc@aaa.com', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 09:52:28', null, '2026-03-14 09:53:34', 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 11:14:43', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('李思', '13385244677', '123@qq.com', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 11:15:07', null, '2026-03-14 11:54:36', 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('张珊', '18888888888', 'aa@abc.como', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 11:16:18', null, '2026-03-14 11:28:42', 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 11:49:38', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 11:51:43', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 13:42:24', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 13:42:27', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 13:42:28', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 13:42:28', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 13:42:29', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 13:42:30', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 13:42:31', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 13:42:32', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 13:42:33', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 13:42:34', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 13:42:34', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 13:42:35', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 13:42:36', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 13:42:37', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 13:42:38', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 13:42:43', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 13:42:45', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 13:42:46', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 13:42:47', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 13:42:48', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 13:42:49', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 13:43:11', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 14:01:23', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('特朗普', '18808800888', 'aaa@abcd.com', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 14:36:18', null, '2026-03-14 14:49:47', 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('奥巴马', '18787876467', 'aobama@meiguo.com', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 15:07:36', null, '2026-03-14 15:09:08', 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 15:35:09', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 15:35:44', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('克林顿', '19980820481', 'aa@abc.com', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 16:00:56', null, '2026-03-14 16:02:35', 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 16:28:33', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 16:29:49', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('老布什111', '10080800811', 'bushi@abc.com', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 16:37:35', 'system', '2026-03-14 17:17:16', 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 17:33:06', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('本.拉登.穆罕穆德', '19980800100', 'ben@ladeng.com', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 18:05:11', 'system', '2026-03-14 18:23:45', 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('郭嘉', '10080922942', 'guojia@abc.com', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 18:23:58', null, '2026-03-14 18:24:50', 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('吕布', '17707700199', 'lvbu@abc.com', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 18:25:23', null, '2026-03-14 18:26:05', 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-14 18:27:14', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('周瑜', '100820892822', 'aa@abc.com', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-15 13:03:13', null, '2026-03-15 13:05:28', 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-15 13:32:36', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-15 16:12:35', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-15 16:14:02', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('xx', 'qq', 'xx', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-18 23:25:22', null, '2026-03-18 23:26:46', 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('xx', '11', '22', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-20 22:27:41', 'system', '2026-03-20 22:41:19', 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-20 22:49:13', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('qq', '22', 'pp', 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-20 23:23:18', null, '2026-03-20 23:23:55', 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-20 23:49:36', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-20 23:52:26', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-21 11:54:19', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-21 11:55:10', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-21 13:47:13', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-21 13:48:16', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-21 14:00:39', null, null, 0, 1, null);
INSERT INTO recruit_user (username, phone, email, avatar, status, creator, create_time, updater, update_time, deleted, tenant_id, resume_id) VALUES ('微信用户', null, null, 'https://thirdwx.qlogo.cn/mmopen/vi_32/POgEwh4mIHO4nibH0KlMECNjjGxQUq24ZEaGT4poC6icRiccVGKSyXwibcPq4BWmiaIGuG1icwxaQX6grC9VemZoJ8rg/132', 1, 'system', '2026-03-22 21:16:42', null, null, 0, 1, null);
-- 职位标签初始数据
INSERT INTO recruit_job_tag (id, name, color, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, '急招', '#F56C6C', '1', '2026-04-08 00:00:00', '1', '2026-04-08 00:00:00', 0, 1);
INSERT INTO recruit_job_tag (id, name, color, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, '高薪', '#E6A23C', '1', '2026-04-08 00:00:00', '1', '2026-04-08 00:00:00', 0, 1);
INSERT INTO recruit_job_tag (id, name, color, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (3, '远程办公', '#67C23A', '1', '2026-04-08 00:00:00', '1', '2026-04-08 00:00:00', 0, 1);
INSERT INTO recruit_job_tag (id, name, color, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (4, '弹性工作', '#409EFF', '1', '2026-04-08 00:00:00', '1', '2026-04-08 00:00:00', 0, 1);
INSERT INTO recruit_job_tag (id, name, color, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (5, '双休', '#909399', '1', '2026-04-08 00:00:00', '1', '2026-04-08 00:00:00', 0, 1);
-- 职位标签关联初始数据
-- job_id 1: job1 -> 急招、高薪
INSERT INTO recruit_job_tag_relation (job_id, tag_id, creator, create_time, deleted, tenant_id) VALUES (1, 1, '1', NOW(), 0, 1);
INSERT INTO recruit_job_tag_relation (job_id, tag_id, creator, create_time, deleted, tenant_id) VALUES (1, 2, '1', NOW(), 0, 1);
-- job_id 2: 前端开发工程师 -> 高薪、弹性工作
INSERT INTO recruit_job_tag_relation (job_id, tag_id, creator, create_time, deleted, tenant_id) VALUES (2, 2, '1', NOW(), 0, 1);
INSERT INTO recruit_job_tag_relation (job_id, tag_id, creator, create_time, deleted, tenant_id) VALUES (2, 4, '1', NOW(), 0, 1);
-- job_id 3: 后端开发工程师 -> 急招、高薪、双休
INSERT INTO recruit_job_tag_relation (job_id, tag_id, creator, create_time, deleted, tenant_id) VALUES (3, 1, '1', NOW(), 0, 1);
INSERT INTO recruit_job_tag_relation (job_id, tag_id, creator, create_time, deleted, tenant_id) VALUES (3, 2, '1', NOW(), 0, 1);
INSERT INTO recruit_job_tag_relation (job_id, tag_id, creator, create_time, deleted, tenant_id) VALUES (3, 5, '1', NOW(), 0, 1);
-- job_id 4: 产品经理 -> 远程办公、弹性工作
INSERT INTO recruit_job_tag_relation (job_id, tag_id, creator, create_time, deleted, tenant_id) VALUES (4, 3, '1', NOW(), 0, 1);
INSERT INTO recruit_job_tag_relation (job_id, tag_id, creator, create_time, deleted, tenant_id) VALUES (4, 4, '1', NOW(), 0, 1);
-- job_id 7: HRBP经理/主管 -> 急招
INSERT INTO recruit_job_tag_relation (job_id, tag_id, creator, create_time, deleted, tenant_id) VALUES (7, 1, '1', NOW(), 0, 1);
INSERT INTO system_dept (name, parent_id, sort, leader_user_id, phone, email, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('芋道源码', 0, 0, 1, '15888888888', 'ry@qq.com', 0, 'admin', '2021-01-05 17:03:47', '1', '2023-11-14 23:30:36', false, 1);
INSERT INTO system_dept (name, parent_id, sort, leader_user_id, phone, email, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('深圳总公司', 100, 1, 104, '15888888888', 'ry@qq.com', 0, 'admin', '2021-01-05 17:03:47', '1', '2023-12-02 09:53:35', false, 1);
INSERT INTO system_dept (name, parent_id, sort, leader_user_id, phone, email, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('长沙分公司', 100, 2, null, '15888888888', 'ry@qq.com', 0, 'admin', '2021-01-05 17:03:47', '', '2021-12-15 05:01:40', false, 1);
INSERT INTO system_dept (name, parent_id, sort, leader_user_id, phone, email, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('研发部门', 101, 1, 104, '15888888888', 'ry@qq.com', 0, 'admin', '2021-01-05 17:03:47', '1', '2024-03-24 20:56:04', false, 1);
INSERT INTO system_dept (name, parent_id, sort, leader_user_id, phone, email, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('市场部门', 101, 2, null, '15888888888', 'ry@qq.com', 0, 'admin', '2021-01-05 17:03:47', '', '2021-12-15 05:01:38', false, 1);
INSERT INTO system_dept (name, parent_id, sort, leader_user_id, phone, email, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('测试部门', 101, 3, null, '15888888888', 'ry@qq.com', 0, 'admin', '2021-01-05 17:03:47', '1', '2022-05-16 20:25:15', false, 1);
INSERT INTO system_dept (name, parent_id, sort, leader_user_id, phone, email, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('财务部门', 101, 4, 103, '15888888888', 'ry@qq.com', 0, 'admin', '2021-01-05 17:03:47', '103', '2022-01-15 21:32:22', false, 1);
INSERT INTO system_dept (name, parent_id, sort, leader_user_id, phone, email, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('运维部门', 101, 5, 1, '15888888888', 'ry@qq.com', 0, 'admin', '2021-01-05 17:03:47', '1', '2023-12-02 09:28:22', false, 1);
INSERT INTO system_dept (name, parent_id, sort, leader_user_id, phone, email, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('市场部门', 102, 1, null, '15888888888', 'ry@qq.com', 0, 'admin', '2021-01-05 17:03:47', '1', '2022-02-16 08:35:45', false, 1);
INSERT INTO system_dept (name, parent_id, sort, leader_user_id, phone, email, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('财务部门', 102, 2, null, '15888888888', 'ry@qq.com', 0, 'admin', '2021-01-05 17:03:47', '', '2021-12-15 05:01:29', false, 1);
INSERT INTO system_dept (name, parent_id, sort, leader_user_id, phone, email, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('新部门', 0, 1, null, null, null, 0, '110', '2022-02-23 20:46:30', '110', '2022-02-23 20:46:30', false, 121);
INSERT INTO system_dept (name, parent_id, sort, leader_user_id, phone, email, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('顶级部门', 0, 1, null, null, null, 0, '113', '2022-03-07 21:44:50', '113', '2022-03-07 21:44:50', false, 122);
INSERT INTO system_dept (name, parent_id, sort, leader_user_id, phone, email, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('产品部门', 101, 100, 1, null, null, 1, '1', '2023-12-02 09:45:13', '1', '2023-12-02 09:45:31', false, 1);
INSERT INTO system_dept (name, parent_id, sort, leader_user_id, phone, email, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('支持部门', 102, 3, 104, null, null, 1, '1', '2023-12-02 09:47:38', '1', '2023-12-02 09:47:38', false, 1);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '男', '1', 'system_user_sex', 0, 'default', 'A', '性别男', 'admin', '2021-01-05 17:03:48', '1', '2022-03-29 00:14:39', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '女', '2', 'system_user_sex', 0, 'success', '', '性别女', 'admin', '2021-01-05 17:03:48', '1', '2023-11-15 23:30:37', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '正常', '1', 'infra_job_status', 0, 'success', '', '正常状态', 'admin', '2021-01-05 17:03:48', '1', '2022-02-16 19:33:38', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '暂停', '2', 'infra_job_status', 0, 'danger', '', '停用状态', 'admin', '2021-01-05 17:03:48', '1', '2022-02-16 19:33:45', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '系统内置', '1', 'infra_config_type', 0, 'danger', '', '参数类型 - 系统内置', 'admin', '2021-01-05 17:03:48', '1', '2022-02-16 19:06:02', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '自定义', '2', 'infra_config_type', 0, 'primary', '', '参数类型 - 自定义', 'admin', '2021-01-05 17:03:48', '1', '2022-02-16 19:06:07', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '通知', '1', 'system_notice_type', 0, 'success', '', '通知', 'admin', '2021-01-05 17:03:48', '1', '2022-02-16 13:05:57', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '公告', '2', 'system_notice_type', 0, 'info', '', '公告', 'admin', '2021-01-05 17:03:48', '1', '2022-02-16 13:06:01', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '其它', '0', 'infra_operate_type', 0, 'default', '', '其它操作', 'admin', '2021-01-05 17:03:48', '1', '2024-03-14 12:44:19', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '查询', '1', 'infra_operate_type', 0, 'info', '', '查询操作', 'admin', '2021-01-05 17:03:48', '1', '2024-03-14 12:44:20', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '新增', '2', 'infra_operate_type', 0, 'primary', '', '新增操作', 'admin', '2021-01-05 17:03:48', '1', '2024-03-14 12:44:21', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '修改', '3', 'infra_operate_type', 0, 'warning', '', '修改操作', 'admin', '2021-01-05 17:03:48', '1', '2024-03-14 12:44:22', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (4, '删除', '4', 'infra_operate_type', 0, 'danger', '', '删除操作', 'admin', '2021-01-05 17:03:48', '1', '2024-03-14 12:44:23', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (5, '导出', '5', 'infra_operate_type', 0, 'default', '', '导出操作', 'admin', '2021-01-05 17:03:48', '1', '2024-03-14 12:44:24', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (6, '导入', '6', 'infra_operate_type', 0, 'default', '', '导入操作', 'admin', '2021-01-05 17:03:48', '1', '2024-03-14 12:44:25', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '开启', '0', 'common_status', 0, 'primary', '', '开启状态', 'admin', '2021-01-05 17:03:48', '1', '2022-02-16 08:00:39', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '关闭', '1', 'common_status', 0, 'info', '', '关闭状态', 'admin', '2021-01-05 17:03:48', '1', '2022-02-16 08:00:44', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '目录', '1', 'system_menu_type', 0, '', '', '目录', 'admin', '2021-01-05 17:03:48', '', '2022-02-01 16:43:45', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '菜单', '2', 'system_menu_type', 0, '', '', '菜单', 'admin', '2021-01-05 17:03:48', '', '2022-02-01 16:43:41', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '按钮', '3', 'system_menu_type', 0, '', '', '按钮', 'admin', '2021-01-05 17:03:48', '', '2022-02-01 16:43:39', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '内置', '1', 'system_role_type', 0, 'danger', '', '内置角色', 'admin', '2021-01-05 17:03:48', '1', '2022-02-16 13:02:08', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '自定义', '2', 'system_role_type', 0, 'primary', '', '自定义角色', 'admin', '2021-01-05 17:03:48', '1', '2022-02-16 13:02:12', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '全部数据权限', '1', 'system_data_scope', 0, '', '', '全部数据权限', 'admin', '2021-01-05 17:03:48', '', '2022-02-01 16:47:17', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '指定部门数据权限', '2', 'system_data_scope', 0, '', '', '指定部门数据权限', 'admin', '2021-01-05 17:03:48', '', '2022-02-01 16:47:18', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '本部门数据权限', '3', 'system_data_scope', 0, '', '', '本部门数据权限', 'admin', '2021-01-05 17:03:48', '', '2022-02-01 16:47:16', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (4, '本部门及以下数据权限', '4', 'system_data_scope', 0, '', '', '本部门及以下数据权限', 'admin', '2021-01-05 17:03:48', '', '2022-02-01 16:47:21', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (5, '仅本人数据权限', '5', 'system_data_scope', 0, '', '', '仅本人数据权限', 'admin', '2021-01-05 17:03:48', '', '2022-02-01 16:47:23', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '成功', '0', 'system_login_result', 0, 'success', '', '登陆结果 - 成功', '', '2021-01-18 06:17:36', '1', '2022-02-16 13:23:49', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '账号或密码不正确', '10', 'system_login_result', 0, 'primary', '', '登陆结果 - 账号或密码不正确', '', '2021-01-18 06:17:54', '1', '2022-02-16 13:24:27', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, '用户被禁用', '20', 'system_login_result', 0, 'warning', '', '登陆结果 - 用户被禁用', '', '2021-01-18 06:17:54', '1', '2022-02-16 13:23:57', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (30, '验证码不存在', '30', 'system_login_result', 0, 'info', '', '登陆结果 - 验证码不存在', '', '2021-01-18 06:17:54', '1', '2022-02-16 13:24:07', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (31, '验证码不正确', '31', 'system_login_result', 0, 'info', '', '登陆结果 - 验证码不正确', '', '2021-01-18 06:17:54', '1', '2022-02-16 13:24:11', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (100, '未知异常', '100', 'system_login_result', 0, 'danger', '', '登陆结果 - 未知异常', '', '2021-01-18 06:17:54', '1', '2022-02-16 13:24:23', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '是', 'true', 'infra_boolean_string', 0, 'danger', '', 'Boolean 是否类型 - 是', '', '2021-01-19 03:20:55', '1', '2022-03-15 23:01:45', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '否', 'false', 'infra_boolean_string', 0, 'info', '', 'Boolean 是否类型 - 否', '', '2021-01-19 03:20:55', '1', '2022-03-15 23:09:45', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '单表（增删改查）', '1', 'infra_codegen_template_type', 0, '', '', null, '', '2021-02-05 07:09:06', '', '2022-03-10 16:33:15', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '树表（增删改查）', '2', 'infra_codegen_template_type', 0, '', '', null, '', '2021-02-05 07:14:46', '', '2022-03-10 16:33:19', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '初始化中', '0', 'infra_job_status', 0, 'primary', '', null, '', '2021-02-07 07:46:49', '1', '2022-02-16 19:33:29', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '运行中', '0', 'infra_job_log_status', 0, 'primary', '', 'RUNNING', '', '2021-02-08 10:04:24', '1', '2022-02-16 19:07:48', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '成功', '1', 'infra_job_log_status', 0, 'success', '', null, '', '2021-02-08 10:06:57', '1', '2022-02-16 19:07:52', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '失败', '2', 'infra_job_log_status', 0, 'warning', '', '失败', '', '2021-02-08 10:07:38', '1', '2022-02-16 19:07:56', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '会员', '1', 'user_type', 0, 'primary', '', null, '', '2021-02-26 00:16:27', '1', '2022-02-16 10:22:19', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '管理员', '2', 'user_type', 0, 'success', '', null, '', '2021-02-26 00:16:34', '1', '2022-02-16 10:22:22', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '未处理', '0', 'infra_api_error_log_process_status', 0, 'primary', '', null, '', '2021-02-26 07:07:19', '1', '2022-02-16 20:14:17', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '已处理', '1', 'infra_api_error_log_process_status', 0, 'success', '', null, '', '2021-02-26 07:07:26', '1', '2022-02-16 20:14:08', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '已忽略', '2', 'infra_api_error_log_process_status', 0, 'danger', '', null, '', '2021-02-26 07:07:34', '1', '2022-02-16 20:14:14', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '阿里云', 'ALIYUN', 'system_sms_channel_code', 0, 'primary', '', null, '1', '2021-04-05 01:05:26', '1', '2022-02-16 10:09:52', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '验证码', '1', 'system_sms_template_type', 0, 'warning', '', null, '1', '2021-04-05 21:50:57', '1', '2022-02-16 12:48:30', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '通知', '2', 'system_sms_template_type', 0, 'primary', '', null, '1', '2021-04-05 21:51:08', '1', '2022-02-16 12:48:27', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '营销', '3', 'system_sms_template_type', 0, 'danger', '', null, '1', '2021-04-05 21:51:15', '1', '2022-02-16 12:48:22', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '初始化', '0', 'system_sms_send_status', 0, 'primary', '', null, '1', '2021-04-11 20:18:33', '1', '2022-02-16 10:26:07', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '发送成功', '10', 'system_sms_send_status', 0, 'success', '', null, '1', '2021-04-11 20:18:43', '1', '2022-02-16 10:25:56', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '发送失败', '20', 'system_sms_send_status', 0, 'danger', '', null, '1', '2021-04-11 20:18:49', '1', '2022-02-16 10:26:03', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '不发送', '30', 'system_sms_send_status', 0, 'info', '', null, '1', '2021-04-11 20:19:44', '1', '2022-02-16 10:26:10', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '等待结果', '0', 'system_sms_receive_status', 0, 'primary', '', null, '1', '2021-04-11 20:27:43', '1', '2022-02-16 10:28:24', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '接收成功', '10', 'system_sms_receive_status', 0, 'success', '', null, '1', '2021-04-11 20:29:25', '1', '2022-02-16 10:28:28', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '接收失败', '20', 'system_sms_receive_status', 0, 'danger', '', null, '1', '2021-04-11 20:29:31', '1', '2022-02-16 10:28:32', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '调试(钉钉)', 'DEBUG_DING_TALK', 'system_sms_channel_code', 0, 'info', '', null, '1', '2021-04-13 00:20:37', '1', '2022-02-16 10:10:00', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (100, '账号登录', '100', 'system_login_type', 0, 'primary', '', '账号登录', '1', '2021-10-06 00:52:02', '1', '2022-02-16 13:11:34', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (101, '社交登录', '101', 'system_login_type', 0, 'info', '', '社交登录', '1', '2021-10-06 00:52:17', '1', '2022-02-16 13:11:40', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (200, '主动登出', '200', 'system_login_type', 0, 'primary', '', '主动登出', '1', '2021-10-06 00:52:58', '1', '2022-02-16 13:11:49', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (202, '强制登出', '202', 'system_login_type', 0, 'danger', '', '强制退出', '1', '2021-10-06 00:53:41', '1', '2022-02-16 13:11:57', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '病假', '1', 'bpm_oa_leave_type', 0, 'primary', '', null, '1', '2021-09-21 22:35:28', '1', '2022-02-16 10:00:41', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '事假', '2', 'bpm_oa_leave_type', 0, 'info', '', null, '1', '2021-09-21 22:36:11', '1', '2022-02-16 10:00:49', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '婚假', '3', 'bpm_oa_leave_type', 0, 'warning', '', null, '1', '2021-09-21 22:36:38', '1', '2022-02-16 10:00:53', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '微信公众号支付', 'wx_pub', 'pay_channel_code', 0, 'success', '', '微信公众号支付', '1', '2021-12-03 10:40:24', '1', '2023-07-19 20:08:47', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '微信小程序支付', 'wx_lite', 'pay_channel_code', 0, 'success', '', '微信小程序支付', '1', '2021-12-03 10:41:06', '1', '2023-07-19 20:08:50', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '微信 App 支付', 'wx_app', 'pay_channel_code', 0, 'success', '', '微信 App 支付', '1', '2021-12-03 10:41:20', '1', '2023-07-19 20:08:56', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '支付宝 PC 网站支付', 'alipay_pc', 'pay_channel_code', 0, 'primary', '', '支付宝 PC 网站支付', '1', '2021-12-03 10:42:09', '1', '2023-07-19 20:09:12', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (11, '支付宝 Wap 网站支付', 'alipay_wap', 'pay_channel_code', 0, 'primary', '', '支付宝 Wap 网站支付', '1', '2021-12-03 10:42:26', '1', '2023-07-19 20:09:16', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (12, '支付宝 App 支付', 'alipay_app', 'pay_channel_code', 0, 'primary', '', '支付宝 App 支付', '1', '2021-12-03 10:42:55', '1', '2023-07-19 20:09:20', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (14, '支付宝扫码支付', 'alipay_qr', 'pay_channel_code', 0, 'primary', '', '支付宝扫码支付', '1', '2021-12-03 10:43:10', '1', '2023-07-19 20:09:28', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '通知成功', '10', 'pay_notify_status', 0, 'success', '', '通知成功', '1', '2021-12-03 11:02:41', '1', '2023-07-19 10:08:19', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, '通知失败', '20', 'pay_notify_status', 0, 'danger', '', '通知失败', '1', '2021-12-03 11:02:59', '1', '2023-07-19 10:08:21', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '等待通知', '0', 'pay_notify_status', 0, 'info', '', '未通知', '1', '2021-12-03 11:03:10', '1', '2023-07-19 10:08:24', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '支付成功', '10', 'pay_order_status', 0, 'success', '', '支付成功', '1', '2021-12-03 11:18:29', '1', '2023-07-19 18:04:28', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (30, '支付关闭', '30', 'pay_order_status', 0, 'info', '', '支付关闭', '1', '2021-12-03 11:18:42', '1', '2023-07-19 18:05:07', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '等待支付', '0', 'pay_order_status', 0, 'info', '', '未支付', '1', '2021-12-03 11:18:18', '1', '2023-07-19 18:04:15', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (5, '首页', '1', 'promotion_banner_position', 0, 'warning', '', '', '1', '2023-10-11 07:45:24', '1', '2023-10-11 07:45:38', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (4, '秒杀活动页', '2', 'promotion_banner_position', 0, 'warning', '', '', '1', '2023-10-11 07:45:24', '1', '2023-10-11 07:45:38', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '砍价活动页', '3', 'promotion_banner_position', 0, 'warning', '', '', '1', '2023-10-11 07:45:24', '1', '2023-10-11 07:45:38', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '限时折扣页', '4', 'promotion_banner_position', 0, 'warning', '', '', '1', '2023-10-11 07:45:24', '1', '2023-10-11 07:45:38', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '满减送页', '5', 'promotion_banner_position', 0, 'warning', '', '', '1', '2023-10-11 07:45:24', '1', '2023-10-11 07:45:38', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '等待退款', '0', 'pay_refund_status', 0, 'info', '', '等待退款', '1', '2021-12-10 16:44:59', '1', '2023-07-19 10:14:39', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, '退款失败', '20', 'pay_refund_status', 0, 'danger', '', '退款失败', '1', '2021-12-10 16:45:10', '1', '2023-07-19 10:15:10', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '退款成功', '10', 'pay_refund_status', 0, 'success', '', '退款成功', '1', '2021-12-10 16:46:26', '1', '2023-07-19 10:15:00', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '审批中', '1', 'bpm_process_instance_status', 0, 'default', '', '流程实例的状态 - 进行中', '1', '2022-01-07 23:47:22', '1', '2024-03-16 16:11:45', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '审批通过', '2', 'bpm_process_instance_status', 0, 'success', '', '流程实例的状态 - 已完成', '1', '2022-01-07 23:47:49', '1', '2024-03-16 16:11:54', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '审批中', '1', 'bpm_task_status', 0, 'primary', '', '流程实例的结果 - 处理中', '1', '2022-01-07 23:48:32', '1', '2024-03-08 22:41:37', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '审批通过', '2', 'bpm_task_status', 0, 'success', '', '流程实例的结果 - 通过', '1', '2022-01-07 23:48:45', '1', '2024-03-08 22:41:38', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '审批不通过', '3', 'bpm_task_status', 0, 'danger', '', '流程实例的结果 - 不通过', '1', '2022-01-07 23:48:55', '1', '2024-03-08 22:41:38', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (4, '已取消', '4', 'bpm_task_status', 0, 'info', '', '流程实例的结果 - 撤销', '1', '2022-01-07 23:49:06', '1', '2024-03-08 22:41:39', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '流程表单', '10', 'bpm_model_form_type', 0, '', '', '流程的表单类型 - 流程表单', '103', '2022-01-11 23:51:30', '103', '2022-01-11 23:51:30', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, '业务表单', '20', 'bpm_model_form_type', 0, '', '', '流程的表单类型 - 业务表单', '103', '2022-01-11 23:51:47', '103', '2022-01-11 23:51:47', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '角色', '10', 'bpm_task_candidate_strategy', 0, 'info', '', '任务分配规则的类型 - 角色', '103', '2022-01-12 23:21:22', '1', '2024-03-06 02:53:16', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, '部门的成员', '20', 'bpm_task_candidate_strategy', 0, 'primary', '', '任务分配规则的类型 - 部门的成员', '103', '2022-01-12 23:21:47', '1', '2024-03-06 02:53:17', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (21, '部门的负责人', '21', 'bpm_task_candidate_strategy', 0, 'primary', '', '任务分配规则的类型 - 部门的负责人', '103', '2022-01-12 23:33:36', '1', '2024-03-06 02:53:18', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (30, '用户', '30', 'bpm_task_candidate_strategy', 0, 'info', '', '任务分配规则的类型 - 用户', '103', '2022-01-12 23:34:02', '1', '2024-03-06 02:53:19', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (40, '用户组', '40', 'bpm_task_candidate_strategy', 0, 'warning', '', '任务分配规则的类型 - 用户组', '103', '2022-01-12 23:34:21', '1', '2024-03-06 02:53:20', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (60, '流程表达式', '60', 'bpm_task_candidate_strategy', 0, 'danger', '', '任务分配规则的类型 - 流程表达式', '103', '2022-01-12 23:34:43', '1', '2024-03-06 02:53:20', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (22, '岗位', '22', 'bpm_task_candidate_strategy', 0, 'success', '', '任务分配规则的类型 - 岗位', '103', '2022-01-14 18:41:55', '1', '2024-03-06 02:53:21', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '管理后台', '1', 'infra_codegen_scene', 0, '', '', '代码生成的场景枚举 - 管理后台', '1', '2022-02-02 13:15:06', '1', '2022-03-10 16:32:59', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '用户 APP', '2', 'infra_codegen_scene', 0, '', '', '代码生成的场景枚举 - 用户 APP', '1', '2022-02-02 13:15:19', '1', '2022-03-10 16:33:03', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '数据库', '1', 'infra_file_storage', 0, 'default', '', null, '1', '2022-03-15 00:25:28', '1', '2022-03-15 00:25:28', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '本地磁盘', '10', 'infra_file_storage', 0, 'default', '', null, '1', '2022-03-15 00:25:41', '1', '2022-03-15 00:25:56', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (11, 'FTP 服务器', '11', 'infra_file_storage', 0, 'default', '', null, '1', '2022-03-15 00:26:06', '1', '2022-03-15 00:26:10', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (12, 'SFTP 服务器', '12', 'infra_file_storage', 0, 'default', '', null, '1', '2022-03-15 00:26:22', '1', '2022-03-15 00:26:22', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, 'S3 对象存储', '20', 'infra_file_storage', 0, 'default', '', null, '1', '2022-03-15 00:26:31', '1', '2022-03-15 00:26:45', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (103, '短信登录', '103', 'system_login_type', 0, 'default', '', null, '1', '2022-05-09 23:57:58', '1', '2022-05-09 23:58:09', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, 'password', 'password', 'system_oauth2_grant_type', 0, 'default', '', '密码模式', '1', '2022-05-12 00:22:05', '1', '2022-05-11 16:26:01', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, 'authorization_code', 'authorization_code', 'system_oauth2_grant_type', 0, 'primary', '', '授权码模式', '1', '2022-05-12 00:22:59', '1', '2022-05-11 16:26:02', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, 'implicit', 'implicit', 'system_oauth2_grant_type', 0, 'success', '', '简化模式', '1', '2022-05-12 00:23:40', '1', '2022-05-11 16:26:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (4, 'client_credentials', 'client_credentials', 'system_oauth2_grant_type', 0, 'default', '', '客户端模式', '1', '2022-05-12 00:23:51', '1', '2022-05-11 16:26:08', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (5, 'refresh_token', 'refresh_token', 'system_oauth2_grant_type', 0, 'info', '', '刷新模式', '1', '2022-05-12 00:24:02', '1', '2022-05-11 16:26:11', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '销售中', '1', 'product_spu_status', 0, 'success', '', '商品 SPU 状态 - 销售中', '1', '2022-10-24 21:19:47', '1', '2022-10-24 21:20:38', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '仓库中', '0', 'product_spu_status', 0, 'info', '', '商品 SPU 状态 - 仓库中', '1', '2022-10-24 21:20:54', '1', '2022-10-24 21:21:22', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '回收站', '-1', 'product_spu_status', 0, 'default', '', '商品 SPU 状态 - 回收站', '1', '2022-10-24 21:21:11', '1', '2022-10-24 21:21:11', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '满减', '1', 'promotion_discount_type', 0, 'success', '', '优惠类型 - 满减', '1', '2022-11-01 12:46:41', '1', '2022-11-01 12:50:11', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '折扣', '2', 'promotion_discount_type', 0, 'primary', '', '优惠类型 - 折扣', '1', '2022-11-01 12:46:51', '1', '2022-11-01 12:50:08', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '固定日期', '1', 'promotion_coupon_template_validity_type', 0, 'default', '', '优惠劵模板的有限期类型 - 固定日期', '1', '2022-11-02 00:07:34', '1', '2022-11-04 00:07:49', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '领取之后', '2', 'promotion_coupon_template_validity_type', 0, 'default', '', '优惠劵模板的有限期类型 - 领取之后', '1', '2022-11-02 00:07:54', '1', '2022-11-04 00:07:52', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '通用劵', '1', 'promotion_product_scope', 0, 'default', '', '营销的商品范围 - 全部商品参与', '1', '2022-11-02 00:28:22', '1', '2023-09-28 00:27:42', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '商品劵', '2', 'promotion_product_scope', 0, 'default', '', '营销的商品范围 - 指定商品参与', '1', '2022-11-02 00:28:34', '1', '2023-09-28 00:27:44', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '未使用', '1', 'promotion_coupon_status', 0, 'primary', '', '优惠劵的状态 - 已领取', '1', '2022-11-04 00:15:08', '1', '2023-10-03 12:54:38', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '已使用', '2', 'promotion_coupon_status', 0, 'success', '', '优惠劵的状态 - 已使用', '1', '2022-11-04 00:15:21', '1', '2022-11-04 19:16:08', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '已过期', '3', 'promotion_coupon_status', 0, 'info', '', '优惠劵的状态 - 已过期', '1', '2022-11-04 00:15:43', '1', '2022-11-04 19:16:12', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '直接领取', '1', 'promotion_coupon_take_type', 0, 'primary', '', '优惠劵的领取方式 - 直接领取', '1', '2022-11-04 19:13:00', '1', '2022-11-04 19:13:25', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '指定发放', '2', 'promotion_coupon_take_type', 0, 'success', '', '优惠劵的领取方式 - 指定发放', '1', '2022-11-04 19:13:13', '1', '2022-11-04 19:14:48', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '未开始', '10', 'promotion_activity_status', 0, 'primary', '', '促销活动的状态枚举 - 未开始', '1', '2022-11-04 22:54:49', '1', '2022-11-04 22:55:53', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, '进行中', '20', 'promotion_activity_status', 0, 'success', '', '促销活动的状态枚举 - 进行中', '1', '2022-11-04 22:55:06', '1', '2022-11-04 22:55:20', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (30, '已结束', '30', 'promotion_activity_status', 0, 'info', '', '促销活动的状态枚举 - 已结束', '1', '2022-11-04 22:55:41', '1', '2022-11-04 22:55:41', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (40, '已关闭', '40', 'promotion_activity_status', 0, 'warning', '', '促销活动的状态枚举 - 已关闭', '1', '2022-11-04 22:56:10', '1', '2022-11-04 22:56:18', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '满 N 元', '10', 'promotion_condition_type', 0, 'primary', '', '营销的条件类型 - 满 N 元', '1', '2022-11-04 22:59:45', '1', '2022-11-04 22:59:45', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, '满 N 件', '20', 'promotion_condition_type', 0, 'success', '', '营销的条件类型 - 满 N 件', '1', '2022-11-04 23:00:02', '1', '2022-11-04 23:00:02', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '申请售后', '10', 'trade_after_sale_status', 0, 'primary', '', '交易售后状态 - 申请售后', '1', '2022-11-19 20:53:33', '1', '2022-11-19 20:54:42', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, '商品待退货', '20', 'trade_after_sale_status', 0, 'primary', '', '交易售后状态 - 商品待退货', '1', '2022-11-19 20:54:36', '1', '2022-11-19 20:58:58', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (30, '商家待收货', '30', 'trade_after_sale_status', 0, 'primary', '', '交易售后状态 - 商家待收货', '1', '2022-11-19 20:56:56', '1', '2022-11-19 20:59:20', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (40, '等待退款', '40', 'trade_after_sale_status', 0, 'primary', '', '交易售后状态 - 等待退款', '1', '2022-11-19 20:59:54', '1', '2022-11-19 21:00:01', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (50, '退款成功', '50', 'trade_after_sale_status', 0, 'default', '', '交易售后状态 - 退款成功', '1', '2022-11-19 21:00:33', '1', '2022-11-19 21:00:33', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (61, '买家取消', '61', 'trade_after_sale_status', 0, 'info', '', '交易售后状态 - 买家取消', '1', '2022-11-19 21:01:29', '1', '2022-11-19 21:01:29', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (62, '商家拒绝', '62', 'trade_after_sale_status', 0, 'info', '', '交易售后状态 - 商家拒绝', '1', '2022-11-19 21:02:17', '1', '2022-11-19 21:02:17', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (63, '商家拒收货', '63', 'trade_after_sale_status', 0, 'info', '', '交易售后状态 - 商家拒收货', '1', '2022-11-19 21:02:37', '1', '2022-11-19 21:03:07', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '售中退款', '10', 'trade_after_sale_type', 0, 'success', '', '交易售后的类型 - 售中退款', '1', '2022-11-19 21:05:05', '1', '2022-11-19 21:38:23', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, '售后退款', '20', 'trade_after_sale_type', 0, 'primary', '', '交易售后的类型 - 售后退款', '1', '2022-11-19 21:05:32', '1', '2022-11-19 21:38:32', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '仅退款', '10', 'trade_after_sale_way', 0, 'primary', '', '交易售后的方式 - 仅退款', '1', '2022-11-19 21:39:19', '1', '2022-11-19 21:39:19', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, '退货退款', '20', 'trade_after_sale_way', 0, 'success', '', '交易售后的方式 - 退货退款', '1', '2022-11-19 21:39:38', '1', '2022-11-19 21:39:49', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '微信小程序', '10', 'terminal', 0, 'default', '', '终端 - 微信小程序', '1', '2022-12-10 10:51:11', '1', '2022-12-10 10:51:57', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, 'H5 网页', '20', 'terminal', 0, 'default', '', '终端 - H5 网页', '1', '2022-12-10 10:51:30', '1', '2022-12-10 10:51:59', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (11, '微信公众号', '11', 'terminal', 0, 'default', '', '终端 - 微信公众号', '1', '2022-12-10 10:54:16', '1', '2022-12-10 10:52:01', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (31, '苹果 App', '31', 'terminal', 0, 'default', '', '终端 - 苹果 App', '1', '2022-12-10 10:54:42', '1', '2022-12-10 10:52:18', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (32, '安卓 App', '32', 'terminal', 0, 'default', '', '终端 - 安卓 App', '1', '2022-12-10 10:55:02', '1', '2022-12-10 10:59:17', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '普通订单', '0', 'trade_order_type', 0, 'default', '', '交易订单的类型 - 普通订单', '1', '2022-12-10 16:34:14', '1', '2022-12-10 16:34:14', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '秒杀订单', '1', 'trade_order_type', 0, 'default', '', '交易订单的类型 - 秒杀订单', '1', '2022-12-10 16:34:26', '1', '2022-12-10 16:34:26', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '拼团订单', '2', 'trade_order_type', 0, 'default', '', '交易订单的类型 - 拼团订单', '1', '2022-12-10 16:34:36', '1', '2022-12-10 16:34:36', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '砍价订单', '3', 'trade_order_type', 0, 'default', '', '交易订单的类型 - 砍价订单', '1', '2022-12-10 16:34:48', '1', '2022-12-10 16:34:48', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '待支付', '0', 'trade_order_status', 0, 'default', '', '交易订单状态 - 待支付', '1', '2022-12-10 16:49:29', '1', '2022-12-10 16:49:29', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '待发货', '10', 'trade_order_status', 0, 'primary', '', '交易订单状态 - 待发货', '1', '2022-12-10 16:49:53', '1', '2022-12-10 16:51:17', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, '已发货', '20', 'trade_order_status', 0, 'primary', '', '交易订单状态 - 已发货', '1', '2022-12-10 16:50:13', '1', '2022-12-10 16:51:31', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (30, '已完成', '30', 'trade_order_status', 0, 'success', '', '交易订单状态 - 已完成', '1', '2022-12-10 16:50:30', '1', '2022-12-10 16:51:06', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (40, '已取消', '40', 'trade_order_status', 0, 'danger', '', '交易订单状态 - 已取消', '1', '2022-12-10 16:50:50', '1', '2022-12-10 16:51:00', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '未售后', '0', 'trade_order_item_after_sale_status', 0, 'info', '', '交易订单项的售后状态 - 未售后', '1', '2022-12-10 20:58:42', '1', '2022-12-10 20:59:29', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '售后中', '1', 'trade_order_item_after_sale_status', 0, 'primary', '', '交易订单项的售后状态 - 售后中', '1', '2022-12-10 20:59:21', '1', '2022-12-10 20:59:21', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '已退款', '2', 'trade_order_item_after_sale_status', 0, 'success', '', '交易订单项的售后状态 - 已退款', '1', '2022-12-10 20:59:46', '1', '2022-12-10 20:59:46', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '完全匹配', '1', 'mp_auto_reply_request_match', 0, 'primary', '', '公众号自动回复的请求关键字匹配模式 - 完全匹配', '1', '2023-01-16 23:30:39', '1', '2023-01-16 23:31:00', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '半匹配', '2', 'mp_auto_reply_request_match', 0, 'success', '', '公众号自动回复的请求关键字匹配模式 - 半匹配', '1', '2023-01-16 23:30:55', '1', '2023-01-16 23:31:10', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '文本', 'text', 'mp_message_type', 0, 'default', '', '公众号的消息类型 - 文本', '1', '2023-01-17 22:17:32', '1', '2023-01-17 22:17:39', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '图片', 'image', 'mp_message_type', 0, 'default', '', '公众号的消息类型 - 图片', '1', '2023-01-17 22:17:32', '1', '2023-01-17 14:19:47', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '语音', 'voice', 'mp_message_type', 0, 'default', '', '公众号的消息类型 - 语音', '1', '2023-01-17 22:17:32', '1', '2023-01-17 14:20:08', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (4, '视频', 'video', 'mp_message_type', 0, 'default', '', '公众号的消息类型 - 视频', '1', '2023-01-17 22:17:32', '1', '2023-01-17 14:21:08', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (5, '小视频', 'shortvideo', 'mp_message_type', 0, 'default', '', '公众号的消息类型 - 小视频', '1', '2023-01-17 22:17:32', '1', '2023-01-17 14:19:59', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (6, '图文', 'news', 'mp_message_type', 0, 'default', '', '公众号的消息类型 - 图文', '1', '2023-01-17 22:17:32', '1', '2023-01-17 14:22:54', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (7, '音乐', 'music', 'mp_message_type', 0, 'default', '', '公众号的消息类型 - 音乐', '1', '2023-01-17 22:17:32', '1', '2023-01-17 14:22:54', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (8, '地理位置', 'location', 'mp_message_type', 0, 'default', '', '公众号的消息类型 - 地理位置', '1', '2023-01-17 22:17:32', '1', '2023-01-17 14:23:51', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (9, '链接', 'link', 'mp_message_type', 0, 'default', '', '公众号的消息类型 - 链接', '1', '2023-01-17 22:17:32', '1', '2023-01-17 14:24:49', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '事件', 'event', 'mp_message_type', 0, 'default', '', '公众号的消息类型 - 事件', '1', '2023-01-17 22:17:32', '1', '2023-01-17 14:24:49', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '初始化', '0', 'system_mail_send_status', 0, 'primary', '', '邮件发送状态 - 初始化
', '1', '2023-01-26 09:53:49', '1', '2023-01-26 16:36:14', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '发送成功', '10', 'system_mail_send_status', 0, 'success', '', '邮件发送状态 - 发送成功', '1', '2023-01-26 09:54:28', '1', '2023-01-26 16:36:22', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, '发送失败', '20', 'system_mail_send_status', 0, 'danger', '', '邮件发送状态 - 发送失败', '1', '2023-01-26 09:54:50', '1', '2023-01-26 16:36:26', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (30, '不发送', '30', 'system_mail_send_status', 0, 'info', '', '邮件发送状态 -  不发送', '1', '2023-01-26 09:55:06', '1', '2023-01-26 16:36:36', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '通知公告', '1', 'system_notify_template_type', 0, 'primary', '', '站内信模版的类型 - 通知公告', '1', '2023-01-28 10:35:59', '1', '2023-01-28 10:35:59', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '系统消息', '2', 'system_notify_template_type', 0, 'success', '', '站内信模版的类型 - 系统消息', '1', '2023-01-28 10:36:20', '1', '2023-01-28 10:36:25', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (13, '支付宝条码支付', 'alipay_bar', 'pay_channel_code', 0, 'primary', '', '支付宝条码支付', '1', '2023-02-18 23:32:24', '1', '2023-07-19 20:09:23', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, 'Vue2 Element UI 标准模版', '10', 'infra_codegen_front_type', 0, '', '', '', '1', '2023-04-13 00:03:55', '1', '2023-04-13 00:03:55', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, 'Vue3 Element Plus 标准模版', '20', 'infra_codegen_front_type', 0, '', '', '', '1', '2023-04-13 00:04:08', '1', '2023-04-13 00:04:08', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (21, 'Vue3 Element Plus Schema 模版', '21', 'infra_codegen_front_type', 0, '', '', '', '1', '2023-04-13 00:04:26', '1', '2023-04-13 00:04:26', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (30, 'Vue3 vben 模版', '30', 'infra_codegen_front_type', 0, '', '', '', '1', '2023-04-13 00:04:26', '1', '2023-04-13 00:04:26', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '按件', '1', 'trade_delivery_express_charge_mode', 0, '', '', '', '1', '2023-05-21 22:46:40', '1', '2023-05-21 22:46:40', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '按重量', '2', 'trade_delivery_express_charge_mode', 0, '', '', '', '1', '2023-05-21 22:46:58', '1', '2023-05-21 22:46:58', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '按体积', '3', 'trade_delivery_express_charge_mode', 0, '', '', '', '1', '2023-05-21 22:47:18', '1', '2023-05-21 22:47:18', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (11, '订单积分抵扣', '11', 'member_point_biz_type', 0, '', '', '', '1', '2023-06-10 12:15:27', '1', '2023-10-11 07:41:43', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '签到', '1', 'member_point_biz_type', 0, '', '', '', '1', '2023-06-10 12:15:48', '1', '2023-08-20 11:59:53', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, '已退款', '20', 'pay_order_status', 0, 'danger', '', '已退款', '1', '2023-07-19 18:05:37', '1', '2023-07-19 18:05:37', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (21, '请求成功，但是结果失败', '21', 'pay_notify_status', 0, 'warning', '', '请求成功，但是结果失败', '1', '2023-07-19 18:10:47', '1', '2023-07-19 18:11:38', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (22, '请求失败', '22', 'pay_notify_status', 0, 'warning', '', null, '1', '2023-07-19 18:11:05', '1', '2023-07-19 18:11:27', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (4, '微信扫码支付', 'wx_native', 'pay_channel_code', 0, 'success', '', '微信扫码支付', '1', '2023-07-19 20:07:47', '1', '2023-07-19 20:09:03', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (5, '微信条码支付', 'wx_bar', 'pay_channel_code', 0, 'success', '', '微信条码支付
', '1', '2023-07-19 20:08:06', '1', '2023-07-19 20:09:08', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '支付单', '1', 'pay_notify_type', 0, 'primary', '', '支付单', '1', '2023-07-20 12:23:17', '1', '2023-07-20 12:23:17', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '退款单', '2', 'pay_notify_type', 0, 'danger', '', null, '1', '2023-07-20 12:23:26', '1', '2023-07-20 12:23:26', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, '模拟支付', 'mock', 'pay_channel_code', 0, 'default', '', '模拟支付', '1', '2023-07-29 11:10:51', '1', '2023-07-29 03:14:10', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (12, '订单积分抵扣（整单取消）', '12', 'member_point_biz_type', 0, '', '', '', '1', '2023-08-20 12:00:03', '1', '2023-10-11 07:42:01', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '管理员调整', '0', 'member_experience_biz_type', 0, '', '', null, '', '2023-08-22 12:41:01', '', '2023-08-22 12:41:01', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '邀新奖励', '1', 'member_experience_biz_type', 0, '', '', null, '', '2023-08-22 12:41:01', '', '2023-08-22 12:41:01', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (11, '下单奖励', '11', 'member_experience_biz_type', 0, 'success', '', null, '', '2023-08-22 12:41:01', '1', '2023-10-11 07:45:09', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (12, '下单奖励（整单取消）', '12', 'member_experience_biz_type', 0, 'warning', '', null, '', '2023-08-22 12:41:01', '1', '2023-10-11 07:45:01', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (4, '签到奖励', '4', 'member_experience_biz_type', 0, '', '', null, '', '2023-08-22 12:41:01', '', '2023-08-22 12:41:01', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (5, '抽奖奖励', '5', 'member_experience_biz_type', 0, '', '', null, '', '2023-08-22 12:41:01', '', '2023-08-22 12:41:01', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '快递发货', '1', 'trade_delivery_type', 0, '', '', '', '1', '2023-08-23 00:04:55', '1', '2023-08-23 00:04:55', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '用户自提', '2', 'trade_delivery_type', 0, '', '', '', '1', '2023-08-23 00:05:05', '1', '2023-08-23 00:05:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '品类劵', '3', 'promotion_product_scope', 0, 'default', '', '', '1', '2023-09-01 23:43:07', '1', '2023-09-28 00:27:47', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '人人分销', '1', 'brokerage_enabled_condition', 0, '', '', '所有用户都可以分销', '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '指定分销', '2', 'brokerage_enabled_condition', 0, '', '', '仅可后台手动设置推广员', '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '首次绑定', '1', 'brokerage_bind_mode', 0, '', '', '只要用户没有推广人，随时都可以绑定推广关系', '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '注册绑定', '2', 'brokerage_bind_mode', 0, '', '', '仅新用户注册时才能绑定推广关系', '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '覆盖绑定', '3', 'brokerage_bind_mode', 0, '', '', '如果用户已经有推广人，推广人会被变更', '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '钱包', '1', 'brokerage_withdraw_type', 0, '', '', null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '银行卡', '2', 'brokerage_withdraw_type', 0, '', '', null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '微信', '3', 'brokerage_withdraw_type', 0, '', '', null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (4, '支付宝', '4', 'brokerage_withdraw_type', 0, '', '', null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '订单返佣', '1', 'brokerage_record_biz_type', 0, '', '', null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '申请提现', '2', 'brokerage_record_biz_type', 0, '', '', null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '申请提现驳回', '3', 'brokerage_record_biz_type', 0, '', '', null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '待结算', '0', 'brokerage_record_status', 0, '', '', null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '已结算', '1', 'brokerage_record_status', 0, '', '', null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '已取消', '2', 'brokerage_record_status', 0, '', '', null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '审核中', '0', 'brokerage_withdraw_status', 0, '', '', null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '审核通过', '10', 'brokerage_withdraw_status', 0, 'success', '', null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (11, '提现成功', '11', 'brokerage_withdraw_status', 0, 'success', '', null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, '审核不通过', '20', 'brokerage_withdraw_status', 0, 'danger', '', null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (21, '提现失败', '21', 'brokerage_withdraw_status', 0, 'danger', '', null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '工商银行', '0', 'brokerage_bank_name', 0, '', '', null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '建设银行', '1', 'brokerage_bank_name', 0, '', '', null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '农业银行', '2', 'brokerage_bank_name', 0, '', '', null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '中国银行', '3', 'brokerage_bank_name', 0, '', '', null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (4, '交通银行', '4', 'brokerage_bank_name', 0, '', '', null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (5, '招商银行', '5', 'brokerage_bank_name', 0, '', '', null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (21, '钱包', 'wallet', 'pay_channel_code', 0, 'primary', '', '', '1', '2023-10-01 21:46:19', '1', '2023-10-01 21:48:01', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '砍价中', '1', 'promotion_bargain_record_status', 0, 'default', '', '', '1', '2023-10-05 10:41:26', '1', '2023-10-05 10:41:26', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '砍价成功', '2', 'promotion_bargain_record_status', 0, 'success', '', '', '1', '2023-10-05 10:41:39', '1', '2023-10-05 10:41:39', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '砍价失败', '3', 'promotion_bargain_record_status', 0, 'warning', '', '', '1', '2023-10-05 10:41:57', '1', '2023-10-05 10:41:57', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '拼团中', '1', 'promotion_combination_record_status', 0, '', '', '', '1', '2023-10-08 07:24:44', '1', '2023-10-08 07:24:44', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '拼团成功', '2', 'promotion_combination_record_status', 0, 'success', '', '', '1', '2023-10-08 07:24:56', '1', '2023-10-08 07:24:56', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '拼团失败', '3', 'promotion_combination_record_status', 0, 'warning', '', '', '1', '2023-10-08 07:25:11', '1', '2023-10-08 07:25:11', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '管理员修改', '2', 'member_point_biz_type', 0, 'default', '', '', '1', '2023-10-11 07:41:34', '1', '2023-10-11 07:41:34', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (13, '订单积分抵扣（单个退款）', '13', 'member_point_biz_type', 0, '', '', '', '1', '2023-10-11 07:42:29', '1', '2023-10-11 07:42:29', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (21, '订单积分奖励', '21', 'member_point_biz_type', 0, 'default', '', '', '1', '2023-10-11 07:42:44', '1', '2023-10-11 07:42:44', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (22, '订单积分奖励（整单取消）', '22', 'member_point_biz_type', 0, 'default', '', '', '1', '2023-10-11 07:42:55', '1', '2023-10-11 07:43:01', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (23, '订单积分奖励（单个退款）', '23', 'member_point_biz_type', 0, 'default', '', '', '1', '2023-10-11 07:43:16', '1', '2023-10-11 07:43:16', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (13, '下单奖励（单个退款）', '13', 'member_experience_biz_type', 0, 'warning', '', '', '1', '2023-10-11 07:45:24', '1', '2023-10-11 07:45:38', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (5, '网上转账', '5', 'crm_receivable_return_type', 0, 'default', '', '', '1', '2023-10-18 21:55:24', '1', '2023-10-18 21:55:24', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (6, '支付宝', '6', 'crm_receivable_return_type', 0, 'default', '', '', '1', '2023-10-18 21:55:38', '1', '2023-10-18 21:55:38', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (7, '微信支付', '7', 'crm_receivable_return_type', 0, 'default', '', '', '1', '2023-10-18 21:55:53', '1', '2023-10-18 21:55:53', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (8, '其他', '8', 'crm_receivable_return_type', 0, 'default', '', '', '1', '2023-10-18 21:56:06', '1', '2023-10-18 21:56:06', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, 'IT', '1', 'crm_customer_industry', 0, 'default', '', '', '1', '2023-10-28 23:02:15', '1', '2024-02-18 23:30:38', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '金融业', '2', 'crm_customer_industry', 0, 'default', '', '', '1', '2023-10-28 23:02:29', '1', '2024-02-18 23:30:43', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '房地产', '3', 'crm_customer_industry', 0, 'default', '', '', '1', '2023-10-28 23:02:41', '1', '2024-02-18 23:30:48', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (4, '商业服务', '4', 'crm_customer_industry', 0, 'default', '', '', '1', '2023-10-28 23:02:54', '1', '2024-02-18 23:30:54', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (5, '运输/物流', '5', 'crm_customer_industry', 0, 'default', '', '', '1', '2023-10-28 23:03:03', '1', '2024-02-18 23:31:00', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (6, '生产', '6', 'crm_customer_industry', 0, 'default', '', '', '1', '2023-10-28 23:03:13', '1', '2024-02-18 23:31:08', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (7, '政府', '7', 'crm_customer_industry', 0, 'default', '', '', '1', '2023-10-28 23:03:27', '1', '2024-02-18 23:31:13', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (8, '文化传媒', '8', 'crm_customer_industry', 0, 'default', '', '', '1', '2023-10-28 23:03:37', '1', '2024-02-18 23:31:20', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, 'A （重点客户）', '1', 'crm_customer_level', 0, 'primary', '', '', '1', '2023-10-28 23:07:13', '1', '2023-10-28 23:07:13', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, 'B （普通客户）', '2', 'crm_customer_level', 0, 'info', '', '', '1', '2023-10-28 23:07:35', '1', '2023-10-28 23:07:35', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, 'C （非优先客户）', '3', 'crm_customer_level', 0, 'default', '', '', '1', '2023-10-28 23:07:53', '1', '2023-10-28 23:07:53', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '促销', '1', 'crm_customer_source', 0, 'default', '', '', '1', '2023-10-28 23:08:29', '1', '2023-10-28 23:08:29', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '搜索引擎', '2', 'crm_customer_source', 0, 'default', '', '', '1', '2023-10-28 23:08:39', '1', '2023-10-28 23:08:39', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '广告', '3', 'crm_customer_source', 0, 'default', '', '', '1', '2023-10-28 23:08:47', '1', '2023-10-28 23:08:47', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (4, '转介绍', '4', 'crm_customer_source', 0, 'default', '', '', '1', '2023-10-28 23:08:58', '1', '2023-10-28 23:08:58', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (5, '线上注册', '5', 'crm_customer_source', 0, 'default', '', '', '1', '2023-10-28 23:09:12', '1', '2023-10-28 23:09:12', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (6, '线上咨询', '6', 'crm_customer_source', 0, 'default', '', '', '1', '2023-10-28 23:09:22', '1', '2023-10-28 23:09:22', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (7, '预约上门', '7', 'crm_customer_source', 0, 'default', '', '', '1', '2023-10-28 23:09:39', '1', '2023-10-28 23:09:39', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (8, '陌拜', '8', 'crm_customer_source', 0, 'default', '', '', '1', '2023-10-28 23:10:04', '1', '2023-10-28 23:10:04', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (9, '电话咨询', '9', 'crm_customer_source', 0, 'default', '', '', '1', '2023-10-28 23:10:18', '1', '2023-10-28 23:10:18', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '邮件咨询', '10', 'crm_customer_source', 0, 'default', '', '', '1', '2023-10-28 23:10:33', '1', '2023-10-28 23:10:33', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, 'Gitee', '10', 'system_social_type', 0, '', '', '', '1', '2023-11-04 13:04:42', '1', '2023-11-04 13:04:42', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, '钉钉', '20', 'system_social_type', 0, '', '', '', '1', '2023-11-04 13:04:54', '1', '2023-11-04 13:04:54', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (30, '企业微信', '30', 'system_social_type', 0, '', '', '', '1', '2023-11-04 13:05:09', '1', '2023-11-04 13:05:09', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (31, '微信公众平台', '31', 'system_social_type', 0, '', '', '', '1', '2023-11-04 13:05:18', '1', '2023-11-04 13:05:18', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (32, '微信开放平台', '32', 'system_social_type', 0, '', '', '', '1', '2023-11-04 13:05:30', '1', '2023-11-04 13:05:30', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (34, '微信小程序', '34', 'system_social_type', 0, '', '', '', '1', '2023-11-04 13:05:38', '1', '2023-11-04 13:07:16', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '上架', '1', 'crm_product_status', 0, 'success', '', '', '1', '2023-10-30 21:49:34', '1', '2023-10-30 21:49:34', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '下架', '0', 'crm_product_status', 0, 'success', '', '', '1', '2023-10-30 21:49:13', '1', '2023-10-30 21:49:13', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (15, '子表', '15', 'infra_codegen_template_type', 0, 'default', '', '', '1', '2023-11-13 23:06:16', '1', '2023-11-13 23:06:16', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '主表（标准模式）', '10', 'infra_codegen_template_type', 0, 'default', '', '', '1', '2023-11-14 12:32:49', '1', '2023-11-14 12:32:49', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (11, '主表（ERP 模式）', '11', 'infra_codegen_template_type', 0, 'default', '', '', '1', '2023-11-14 12:33:05', '1', '2023-11-14 12:33:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (12, '主表（内嵌模式）', '12', 'infra_codegen_template_type', 0, '', '', '', '1', '2023-11-14 12:33:31', '1', '2023-11-14 12:33:31', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '负责人', '1', 'crm_permission_level', 0, 'default', '', '', '1', '2023-11-30 09:53:12', '1', '2023-11-30 09:53:12', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '只读', '2', 'crm_permission_level', 0, '', '', '', '1', '2023-11-30 09:53:29', '1', '2023-11-30 09:53:29', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '读写', '3', 'crm_permission_level', 0, '', '', '', '1', '2023-11-30 09:53:36', '1', '2023-11-30 09:53:36', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '未提交', '0', 'crm_audit_status', 0, '', '', '', '1', '2023-11-30 18:56:59', '1', '2023-11-30 18:56:59', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '审批中', '10', 'crm_audit_status', 0, '', '', '', '1', '2023-11-30 18:57:10', '1', '2023-11-30 18:57:10', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, '审核通过', '20', 'crm_audit_status', 0, '', '', '', '1', '2023-11-30 18:57:24', '1', '2023-11-30 18:57:24', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (30, '审核不通过', '30', 'crm_audit_status', 0, '', '', '', '1', '2023-11-30 18:57:32', '1', '2023-11-30 18:57:32', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (40, '已取消', '40', 'crm_audit_status', 0, '', '', '', '1', '2023-11-30 18:57:42', '1', '2023-11-30 18:57:42', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '支票', '1', 'crm_receivable_return_type', 0, 'default', '', '', '1', '2023-10-18 21:54:29', '1', '2023-10-18 21:54:29', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '现金', '2', 'crm_receivable_return_type', 0, 'default', '', '', '1', '2023-10-18 21:54:41', '1', '2023-10-18 21:54:41', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '邮政汇款', '3', 'crm_receivable_return_type', 0, 'default', '', '', '1', '2023-10-18 21:54:53', '1', '2023-10-18 21:54:53', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (4, '电汇', '4', 'crm_receivable_return_type', 0, 'default', '', '', '1', '2023-10-18 21:55:07', '1', '2023-10-18 21:55:07', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (5, '网上转账', '5', 'crm_receivable_return_type', 0, 'default', '', '', '1', '2023-10-18 21:55:24', '1', '2023-10-18 21:55:24', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '个', '1', 'crm_product_unit', 0, '', '', '', '1', '2023-12-05 23:02:26', '1', '2023-12-05 23:02:26', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '块', '2', 'crm_product_unit', 0, '', '', '', '1', '2023-12-05 23:02:34', '1', '2023-12-05 23:02:34', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '只', '3', 'crm_product_unit', 0, '', '', '', '1', '2023-12-05 23:02:57', '1', '2023-12-05 23:02:57', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (4, '把', '4', 'crm_product_unit', 0, '', '', '', '1', '2023-12-05 23:03:05', '1', '2023-12-05 23:03:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (5, '枚', '5', 'crm_product_unit', 0, '', '', '', '1', '2023-12-05 23:03:14', '1', '2023-12-05 23:03:14', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (6, '瓶', '6', 'crm_product_unit', 0, '', '', '', '1', '2023-12-05 23:03:20', '1', '2023-12-05 23:03:20', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (7, '盒', '7', 'crm_product_unit', 0, '', '', '', '1', '2023-12-05 23:03:30', '1', '2023-12-05 23:03:30', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (8, '台', '8', 'crm_product_unit', 0, '', '', '', '1', '2023-12-05 23:03:41', '1', '2023-12-05 23:03:41', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (9, '吨', '9', 'crm_product_unit', 0, '', '', '', '1', '2023-12-05 23:03:48', '1', '2023-12-05 23:03:48', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '千克', '10', 'crm_product_unit', 0, '', '', '', '1', '2023-12-05 23:04:03', '1', '2023-12-05 23:04:03', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (11, '米', '11', 'crm_product_unit', 0, '', '', '', '1', '2023-12-05 23:04:12', '1', '2023-12-05 23:04:12', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (12, '箱', '12', 'crm_product_unit', 0, '', '', '', '1', '2023-12-05 23:04:25', '1', '2023-12-05 23:04:25', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (13, '套', '13', 'crm_product_unit', 0, '', '', '', '1', '2023-12-05 23:04:34', '1', '2023-12-05 23:04:34', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '打电话', '1', 'crm_follow_up_type', 0, '', '', '', '1', '2024-01-15 20:48:20', '1', '2024-01-15 20:48:20', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '发短信', '2', 'crm_follow_up_type', 0, '', '', '', '1', '2024-01-15 20:48:31', '1', '2024-01-15 20:48:31', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '上门拜访', '3', 'crm_follow_up_type', 0, '', '', '', '1', '2024-01-15 20:49:07', '1', '2024-01-15 20:49:07', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (4, '微信沟通', '4', 'crm_follow_up_type', 0, '', '', '', '1', '2024-01-15 20:49:15', '1', '2024-01-15 20:49:15', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (4, '钱包余额', '4', 'pay_transfer_type', 0, 'info', '', '', '1', '2023-10-28 16:28:37', '1', '2023-10-28 16:28:37', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '银行卡', '3', 'pay_transfer_type', 0, 'default', '', '', '1', '2023-10-28 16:28:21', '1', '2023-10-28 16:28:21', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '微信余额', '2', 'pay_transfer_type', 0, 'info', '', '', '1', '2023-10-28 16:28:07', '1', '2023-10-28 16:28:07', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '支付宝余额', '1', 'pay_transfer_type', 0, 'default', '', '', '1', '2023-10-28 16:27:44', '1', '2023-10-28 16:27:44', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (4, '转账失败', '30', 'pay_transfer_status', 0, 'warning', '', '', '1', '2023-10-28 16:24:16', '1', '2023-10-28 16:24:16', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '转账成功', '20', 'pay_transfer_status', 0, 'success', '', '', '1', '2023-10-28 16:23:50', '1', '2023-10-28 16:23:50', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '转账进行中', '10', 'pay_transfer_status', 0, 'info', '', '', '1', '2023-10-28 16:23:12', '1', '2023-10-28 16:23:12', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '等待转账', '0', 'pay_transfer_status', 0, 'default', '', '', '1', '2023-10-28 16:21:43', '1', '2023-10-28 16:23:22', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '其它入库', '10', 'erp_stock_record_biz_type', 0, '', '', '', '1', '2024-02-05 18:07:25', '1', '2024-02-05 18:07:43', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (11, '其它入库（作废）', '11', 'erp_stock_record_biz_type', 0, 'danger', '', '', '1', '2024-02-05 18:08:07', '1', '2024-02-05 19:20:16', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, '其它出库', '20', 'erp_stock_record_biz_type', 0, '', '', '', '1', '2024-02-05 18:08:51', '1', '2024-02-05 18:08:51', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (21, '其它出库（作废）', '21', 'erp_stock_record_biz_type', 0, 'danger', '', '', '1', '2024-02-05 18:09:00', '1', '2024-02-05 19:20:10', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '未审核', '10', 'erp_audit_status', 0, 'default', '', '', '1', '2024-02-06 00:00:21', '1', '2024-02-06 00:00:21', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, '已审核', '20', 'erp_audit_status', 0, 'success', '', '', '1', '2024-02-06 00:00:35', '1', '2024-02-06 00:00:35', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (30, '调拨入库', '30', 'erp_stock_record_biz_type', 0, '', '', '', '1', '2024-02-07 20:34:19', '1', '2024-02-07 12:36:31', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (31, '调拨入库（作废）', '31', 'erp_stock_record_biz_type', 0, 'danger', '', '', '1', '2024-02-07 20:34:29', '1', '2024-02-07 20:37:11', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (32, '调拨出库', '32', 'erp_stock_record_biz_type', 0, '', '', '', '1', '2024-02-07 20:34:38', '1', '2024-02-07 12:36:33', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (33, '调拨出库（作废）', '33', 'erp_stock_record_biz_type', 0, 'danger', '', '', '1', '2024-02-07 20:34:49', '1', '2024-02-07 20:37:06', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (40, '盘盈入库', '40', 'erp_stock_record_biz_type', 0, '', '', '', '1', '2024-02-08 08:53:00', '1', '2024-02-08 08:53:09', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (41, '盘盈入库（作废）', '41', 'erp_stock_record_biz_type', 0, 'danger', '', '', '1', '2024-02-08 08:53:39', '1', '2024-02-16 19:40:54', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (42, '盘亏出库', '42', 'erp_stock_record_biz_type', 0, '', '', '', '1', '2024-02-08 08:54:16', '1', '2024-02-08 08:54:16', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (43, '盘亏出库（作废）', '43', 'erp_stock_record_biz_type', 0, 'danger', '', '', '1', '2024-02-08 08:54:31', '1', '2024-02-16 19:40:46', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (50, '销售出库', '50', 'erp_stock_record_biz_type', 0, '', '', '', '1', '2024-02-11 21:47:25', '1', '2024-02-11 21:50:40', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (51, '销售出库（作废）', '51', 'erp_stock_record_biz_type', 0, 'danger', '', '', '1', '2024-02-11 21:47:37', '1', '2024-02-11 21:51:12', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (60, '销售退货入库', '60', 'erp_stock_record_biz_type', 0, '', '', '', '1', '2024-02-12 06:51:05', '1', '2024-02-12 06:51:05', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (61, '销售退货入库（作废）', '61', 'erp_stock_record_biz_type', 0, 'danger', '', '', '1', '2024-02-12 06:51:18', '1', '2024-02-12 06:51:18', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (70, '采购入库', '70', 'erp_stock_record_biz_type', 0, '', '', '', '1', '2024-02-16 13:10:02', '1', '2024-02-16 13:10:02', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (71, '采购入库（作废）', '71', 'erp_stock_record_biz_type', 0, 'danger', '', '', '1', '2024-02-16 13:10:10', '1', '2024-02-16 19:40:40', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (80, '采购退货出库', '80', 'erp_stock_record_biz_type', 0, '', '', '', '1', '2024-02-16 13:10:17', '1', '2024-02-16 13:10:17', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (81, '采购退货出库（作废）', '81', 'erp_stock_record_biz_type', 0, 'danger', '', '', '1', '2024-02-16 13:10:26', '1', '2024-02-16 19:40:33', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '审批不通过', '3', 'bpm_process_instance_status', 0, 'danger', '', '', '1', '2024-03-16 16:12:06', '1', '2024-03-16 16:12:06', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (4, '已取消', '4', 'bpm_process_instance_status', 0, 'warning', '', '', '1', '2024-03-16 16:12:22', '1', '2024-03-16 16:12:22', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (5, '已退回', '5', 'bpm_task_status', 0, 'warning', '', '', '1', '2024-03-16 19:10:46', '1', '2024-03-08 22:41:40', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (6, '委派中', '6', 'bpm_task_status', 0, 'primary', '', '', '1', '2024-03-17 10:06:22', '1', '2024-03-08 22:41:40', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (7, '审批通过中', '7', 'bpm_task_status', 0, 'success', '', '', '1', '2024-03-17 10:06:47', '1', '2024-03-08 22:41:41', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '待审批', '0', 'bpm_task_status', 0, 'info', '', '', '1', '2024-03-17 10:07:11', '1', '2024-03-08 22:41:42', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (35, '发起人自选', '35', 'bpm_task_candidate_strategy', 0, '', '', '', '1', '2024-03-22 19:45:16', '1', '2024-03-22 19:45:16', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '执行监听器', 'execution', 'bpm_process_listener_type', 0, 'primary', '', '', '1', '2024-03-23 12:54:03', '1', '2024-03-23 19:14:19', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '任务监听器', 'task', 'bpm_process_listener_type', 0, 'success', '', '', '1', '2024-03-23 12:54:13', '1', '2024-03-23 19:14:24', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, 'Java 类', 'class', 'bpm_process_listener_value_type', 0, 'primary', '', '', '1', '2024-03-23 15:08:45', '1', '2024-03-23 19:14:32', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '表达式', 'expression', 'bpm_process_listener_value_type', 0, 'success', '', '', '1', '2024-03-23 15:09:06', '1', '2024-03-23 19:14:38', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '代理表达式', 'delegateExpression', 'bpm_process_listener_value_type', 0, 'info', '', '', '1', '2024-03-23 15:11:23', '1', '2024-03-23 19:14:41', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '天', '1', 'date_interval', 0, '', '', '', '1', '2024-03-29 22:50:26', '1', '2024-03-29 22:50:26', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '周', '2', 'date_interval', 0, '', '', '', '1', '2024-03-29 22:50:36', '1', '2024-03-29 22:50:36', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '月', '3', 'date_interval', 0, '', '', '', '1', '2024-03-29 22:50:46', '1', '2024-03-29 22:50:54', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (4, '季度', '4', 'date_interval', 0, '', '', '', '1', '2024-03-29 22:51:01', '1', '2024-03-29 22:51:01', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (5, '年', '5', 'date_interval', 0, '', '', '', '1', '2024-03-29 22:51:07', '1', '2024-03-29 22:51:07', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '赢单', '1', 'crm_business_end_status_type', 0, 'success', '', '', '1', '2024-04-13 23:26:57', '1', '2024-04-13 23:26:57', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '输单', '2', 'crm_business_end_status_type', 0, 'primary', '', '', '1', '2024-04-13 23:27:31', '1', '2024-04-13 23:27:31', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '无效', '3', 'crm_business_end_status_type', 0, 'info', '', '', '1', '2024-04-13 23:27:59', '1', '2024-04-13 23:27:59', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '全日制', 'FT', 'education_background_type', 0, '', '', 'Full-Time (常规高等教育，如统招本科/硕士)', '1', '2025-08-10 23:27:03', '1', '2025-08-10 23:27:17', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, '非全日制', 'PT', 'education_background_type', 0, '', '', 'Part-Time (在职教育，如成人高考/自考)', '1', '2025-08-10 23:28:26', '1', '2025-08-10 23:28:26', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (30, '网络教育', 'OL', 'education_background_type', 0, '', '', 'Online Learning (远程教育形式)', '1', '2025-08-10 23:29:22', '1', '2025-08-10 23:29:22', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (40, '开放大学', 'OU', 'education_background_type', 0, '', '', 'Open University (国家开放大学/电大)', '1', '2025-08-10 23:29:52', '1', '2025-08-10 23:29:52', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (50, '中外合作办学', 'CJ', 'education_background_type', 0, '', '', 'China-Foreign Joint (中外合作项目，如2+2/3+1)', '1', '2025-08-10 23:30:20', '1', '2025-08-10 23:30:20', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (60, '其他', 'OT', 'education_background_type', 0, '', '', 'Other (未涵盖的特殊类型)', '1', '2025-08-10 23:30:55', '1', '2025-08-10 23:30:55', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (10, '小学', 'PS', 'education_level', 0, '', '', 'Primary School', '1', '2025-08-11 09:18:57', '1', '2025-08-11 09:41:19', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (20, '初中', 'JS', 'education_level', 0, '', '', 'Junior Secondary School', '1', '2025-08-11 09:19:26', '1', '2025-08-11 09:19:26', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (30, '高中', 'HS', 'education_level', 0, '', '', 'High School(含中专/职高)', '1', '2025-08-11 09:19:58', '1', '2025-08-11 09:19:58', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (40, '专科', 'AD', 'education_level', 0, '', '', 'Associate Degree(高职/大专)', '1', '2025-08-11 09:20:31', '1', '2025-08-11 09:20:31', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (50, '本科', 'BA', 'education_level', 0, '', '', 'Bachelor''s Degree(普通本科)', '1', '2025-08-11 09:21:07', '1', '2025-08-11 09:21:07', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (60, '硕士', 'MA', 'education_level', 0, '', '', 'Master''s Degree(学术型硕士/专业硕士)', '1', '2025-08-11 09:21:48', '1', '2025-08-11 09:21:48', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (70, '博士', 'PHD', 'education_level', 0, '', '', 'Doctoral Degree', '1', '2025-08-11 09:22:18', '1', '2025-08-11 09:22:18', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '其他', 'OT', 'education_level', 0, '', '', 'Other(未分类的学历层次)', '1', '2025-08-11 09:22:50', '1', '2025-08-11 09:22:50', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '草稿', '0', 'recruit_job_publish_status', 0, '', '', '', '1', '2026-03-15 14:00:30', '1', '2026-03-15 14:00:30', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '待审核', '1', 'recruit_job_publish_status', 0, '', '', '', '1', '2026-03-15 14:00:45', '1', '2026-03-15 14:00:45', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '已发布', '2', 'recruit_job_publish_status', 0, '', '', '', '1', '2026-03-15 14:01:02', '1', '2026-03-15 14:01:02', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (1, '项目制（兼职）', '项目制（兼职）', 'recruit_position_type', 0, '', '', '', '1', '2026-03-15 14:04:13', '1', '2026-03-15 14:04:13', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (0, '全职', '全职', 'recruit_position_type', 0, '', '', '', '1', '2026-03-15 14:05:04', '1', '2026-03-15 14:05:04', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (2, '实习', '实习', 'recruit_position_type', 0, '', '', '', '1', '2026-03-15 14:05:16', '1', '2026-03-15 14:05:16', false);
INSERT INTO system_dict_data (sort, label, value, dict_type, status, color_type, css_class, remark, creator, create_time, updater, update_time, deleted) VALUES (3, '全职或项目制（兼职）', '全职或项目制（兼职）', 'recruit_position_type', 0, '', '', '', '1', '2026-03-15 14:05:34', '1', '2026-03-15 14:05:34', false);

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

INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('用户性别', 'system_user_sex', 0, null, 'admin', '2021-01-05 17:03:48', '1', '2022-05-16 20:29:32', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('参数类型', 'infra_config_type', 0, null, 'admin', '2021-01-05 17:03:48', '', '2022-02-01 16:36:54', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('通知类型', 'system_notice_type', 0, null, 'admin', '2021-01-05 17:03:48', '', '2022-02-01 16:35:26', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('操作类型', 'infra_operate_type', 0, null, 'admin', '2021-01-05 17:03:48', '1', '2024-03-14 12:44:01', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('系统状态', 'common_status', 0, null, 'admin', '2021-01-05 17:03:48', '', '2022-02-01 16:21:28', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('Boolean 是否类型', 'infra_boolean_string', 0, 'boolean 转是否', '', '2021-01-19 03:20:08', '', '2022-02-01 16:37:10', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('登陆结果', 'system_login_result', 0, '登陆结果', '', '2021-01-18 06:17:11', '', '2022-02-01 16:36:00', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('代码生成模板类型', 'infra_codegen_template_type', 0, null, '', '2021-02-05 07:08:06', '1', '2022-05-16 20:26:50', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('定时任务状态', 'infra_job_status', 0, null, '', '2021-02-07 07:44:16', '', '2022-02-01 16:51:11', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('定时任务日志状态', 'infra_job_log_status', 0, null, '', '2021-02-08 10:03:51', '', '2022-02-01 16:50:43', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('用户类型', 'user_type', 0, null, '', '2021-02-26 00:15:51', '', '2021-02-26 00:15:51', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('API 异常数据的处理状态', 'infra_api_error_log_process_status', 0, null, '', '2021-02-26 07:07:01', '', '2022-02-01 16:50:53', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('短信渠道编码', 'system_sms_channel_code', 0, null, '1', '2021-04-05 01:04:50', '1', '2022-02-16 02:09:08', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('短信模板的类型', 'system_sms_template_type', 0, null, '1', '2021-04-05 21:50:43', '1', '2022-02-01 16:35:06', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('短信发送状态', 'system_sms_send_status', 0, null, '1', '2021-04-11 20:18:03', '1', '2022-02-01 16:35:09', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('短信接收状态', 'system_sms_receive_status', 0, null, '1', '2021-04-11 20:27:14', '1', '2022-02-01 16:35:14', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('登陆日志的类型', 'system_login_type', 0, '登陆日志的类型', '1', '2021-10-06 00:50:46', '1', '2022-02-01 16:35:56', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('OA 请假类型', 'bpm_oa_leave_type', 0, null, '1', '2021-09-21 22:34:33', '1', '2022-01-22 10:41:37', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('支付渠道编码类型', 'pay_channel_code', 0, '支付渠道的编码', '1', '2021-12-03 10:35:08', '1', '2023-07-10 10:11:39', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('支付回调状态', 'pay_notify_status', 0, '支付回调状态（包括退款回调）', '1', '2021-12-03 10:53:29', '1', '2023-07-19 18:09:43', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('支付订单状态', 'pay_order_status', 0, '支付订单状态', '1', '2021-12-03 11:17:50', '1', '2021-12-03 11:17:50', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('退款订单状态', 'pay_refund_status', 0, '退款订单状态', '1', '2021-12-10 16:42:50', '1', '2023-07-19 10:13:17', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('流程实例的状态', 'bpm_process_instance_status', 0, '流程实例的状态', '1', '2022-01-07 23:46:42', '1', '2022-01-07 23:46:42', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('流程实例的结果', 'bpm_task_status', 0, '流程实例的结果', '1', '2022-01-07 23:48:10', '1', '2024-03-08 22:42:03', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('流程的表单类型', 'bpm_model_form_type', 0, '流程的表单类型', '103', '2022-01-11 23:50:45', '103', '2022-01-11 23:50:45', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('任务分配规则的类型', 'bpm_task_candidate_strategy', 0, 'BPM 任务的候选人的策略', '103', '2022-01-12 23:21:04', '103', '2024-03-06 02:53:59', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('代码生成的场景枚举', 'infra_codegen_scene', 0, '代码生成的场景枚举', '1', '2022-02-02 13:14:45', '1', '2022-03-10 16:33:46', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('角色类型', 'system_role_type', 0, '角色类型', '1', '2022-02-16 13:01:46', '1', '2022-02-16 13:01:46', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('文件存储器', 'infra_file_storage', 0, '文件存储器', '1', '2022-03-15 00:24:38', '1', '2022-03-15 00:24:38', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('OAuth 2.0 授权类型', 'system_oauth2_grant_type', 0, 'OAuth 2.0 授权类型（模式）', '1', '2022-05-12 00:20:52', '1', '2022-05-11 16:25:49', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('商品 SPU 状态', 'product_spu_status', 0, '商品 SPU 状态', '1', '2022-10-24 21:19:04', '1', '2022-10-24 21:19:08', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('优惠类型', 'promotion_discount_type', 0, '优惠类型', '1', '2022-11-01 12:46:06', '1', '2022-11-01 12:46:06', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('优惠劵模板的有限期类型', 'promotion_coupon_template_validity_type', 0, '优惠劵模板的有限期类型', '1', '2022-11-02 00:06:20', '1', '2022-11-04 00:08:26', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('营销的商品范围', 'promotion_product_scope', 0, '营销的商品范围', '1', '2022-11-02 00:28:01', '1', '2022-11-02 00:28:01', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('优惠劵的状态', 'promotion_coupon_status', 0, '优惠劵的状态', '1', '2022-11-04 00:14:49', '1', '2022-11-04 00:14:49', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('优惠劵的领取方式', 'promotion_coupon_take_type', 0, '优惠劵的领取方式', '1', '2022-11-04 19:12:27', '1', '2022-11-04 19:12:27', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('促销活动的状态', 'promotion_activity_status', 0, '促销活动的状态', '1', '2022-11-04 22:54:23', '1', '2022-11-04 22:54:23', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('营销的条件类型', 'promotion_condition_type', 0, '营销的条件类型', '1', '2022-11-04 22:59:23', '1', '2022-11-04 22:59:23', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('交易售后状态', 'trade_after_sale_status', 0, '交易售后状态', '1', '2022-11-19 20:52:56', '1', '2022-11-19 20:52:56', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('交易售后的类型', 'trade_after_sale_type', 0, '交易售后的类型', '1', '2022-11-19 21:04:09', '1', '2022-11-19 21:04:09', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('交易售后的方式', 'trade_after_sale_way', 0, '交易售后的方式', '1', '2022-11-19 21:39:04', '1', '2022-11-19 21:39:04', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('终端', 'terminal', 0, '终端', '1', '2022-12-10 10:50:50', '1', '2022-12-10 10:53:11', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('交易订单的类型', 'trade_order_type', 0, '交易订单的类型', '1', '2022-12-10 16:33:54', '1', '2022-12-10 16:33:54', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('交易订单的状态', 'trade_order_status', 0, '交易订单的状态', '1', '2022-12-10 16:48:44', '1', '2022-12-10 16:48:44', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('交易订单项的售后状态', 'trade_order_item_after_sale_status', 0, '交易订单项的售后状态', '1', '2022-12-10 20:58:08', '1', '2022-12-10 20:58:08', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('公众号自动回复的请求关键字匹配模式', 'mp_auto_reply_request_match', 0, '公众号自动回复的请求关键字匹配模式', '1', '2023-01-16 23:29:56', '1', '2023-01-16 23:29:56', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('公众号的消息类型', 'mp_message_type', 0, '公众号的消息类型', '1', '2023-01-17 22:17:09', '1', '2023-01-17 22:17:09', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('邮件发送状态', 'system_mail_send_status', 0, '邮件发送状态', '1', '2023-01-26 09:53:13', '1', '2023-01-26 09:53:13', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('站内信模版的类型', 'system_notify_template_type', 0, '站内信模版的类型', '1', '2023-01-28 10:35:10', '1', '2023-01-28 10:35:10', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('代码生成的前端类型', 'infra_codegen_front_type', 0, '', '1', '2023-04-12 23:57:52', '1', '2023-04-12 23:57:52', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('快递计费方式', 'trade_delivery_express_charge_mode', 0, '用于商城交易模块配送管理', '1', '2023-05-21 22:45:03', '1', '2023-05-21 22:45:03', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('积分业务类型', 'member_point_biz_type', 0, '', '1', '2023-06-10 12:15:00', '1', '2023-06-28 13:48:20', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('支付通知类型', 'pay_notify_type', 0, null, '1', '2023-07-20 12:23:03', '1', '2023-07-20 12:23:03', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('会员经验业务类型', 'member_experience_biz_type', 0, null, '', '2023-08-22 12:41:01', '', '2023-08-22 12:41:01', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('交易配送类型', 'trade_delivery_type', 0, '', '1', '2023-08-23 00:03:14', '1', '2023-08-23 00:03:14', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('分佣模式', 'brokerage_enabled_condition', 0, null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('分销关系绑定模式', 'brokerage_bind_mode', 0, null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('佣金提现类型', 'brokerage_withdraw_type', 0, null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('佣金记录业务类型', 'brokerage_record_biz_type', 0, null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('佣金记录状态', 'brokerage_record_status', 0, null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('佣金提现状态', 'brokerage_withdraw_status', 0, null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('佣金提现银行', 'brokerage_bank_name', 0, null, '', '2023-09-28 02:46:05', '', '2023-09-28 02:46:05', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('砍价记录的状态', 'promotion_bargain_record_status', 0, '', '1', '2023-10-05 10:41:08', '1', '2023-10-05 10:41:08', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('拼团记录的状态', 'promotion_combination_record_status', 0, '', '1', '2023-10-08 07:24:25', '1', '2023-10-08 07:24:25', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('回款-回款方式', 'crm_receivable_return_type', 0, '回款-回款方式', '1', '2023-10-18 21:54:10', '1', '2023-10-18 21:54:10', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('CRM 客户行业', 'crm_customer_industry', 0, 'CRM 客户所属行业', '1', '2023-10-28 22:57:07', '1', '2024-02-18 23:30:22', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('客户等级', 'crm_customer_level', 0, 'CRM 客户等级', '1', '2023-10-28 22:59:12', '1', '2023-10-28 15:11:16', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('客户来源', 'crm_customer_source', 0, 'CRM 客户来源', '1', '2023-10-28 23:00:34', '1', '2023-10-28 15:11:16', false, null);
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('Banner 位置', 'promotion_banner_position', 0, '', '1', '2023-10-08 07:24:25', '1', '2023-11-04 13:04:02', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('社交类型', 'system_social_type', 0, '', '1', '2023-11-04 13:03:54', '1', '2023-11-04 13:03:54', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('产品状态', 'crm_product_status', 0, '', '1', '2023-10-30 21:47:59', '1', '2023-10-30 21:48:45', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('CRM 数据权限的级别', 'crm_permission_level', 0, '', '1', '2023-11-30 09:51:59', '1', '2023-11-30 09:51:59', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('CRM 审批状态', 'crm_audit_status', 0, '', '1', '2023-11-30 18:56:23', '1', '2023-11-30 18:56:23', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('CRM 产品单位', 'crm_product_unit', 0, '', '1', '2023-12-05 23:01:51', '1', '2023-12-05 23:01:51', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('CRM 跟进方式', 'crm_follow_up_type', 0, '', '1', '2024-01-15 20:48:05', '1', '2024-01-15 20:48:05', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('支付转账类型', 'pay_transfer_type', 0, '', '1', '2023-10-28 16:27:18', '1', '2023-10-28 16:27:18', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('转账订单状态', 'pay_transfer_status', 0, '', '1', '2023-10-28 16:18:32', '1', '2023-10-28 16:18:32', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('ERP 库存明细的业务类型', 'erp_stock_record_biz_type', 0, 'ERP 库存明细的业务类型', '1', '2024-02-05 18:07:02', '1', '2024-02-05 18:07:02', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('ERP 审批状态', 'erp_audit_status', 0, '', '1', '2024-02-06 00:00:07', '1', '2024-02-06 00:00:07', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('BPM 监听器类型', 'bpm_process_listener_type', 0, '', '1', '2024-03-23 12:52:24', '1', '2024-03-09 15:54:28', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('BPM 监听器值类型', 'bpm_process_listener_value_type', 0, '', '1', '2024-03-23 13:00:31', '1', '2024-03-23 13:00:31', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('时间间隔', 'date_interval', 0, '', '1', '2024-03-29 22:50:09', '1', '2024-03-29 22:50:09', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('CRM 商机结束状态类型', 'crm_business_end_status_type', 0, '', '1', '2024-04-13 23:23:00', '1', '2024-04-13 23:23:00', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('学历类型', 'education_background_type', 0, '学历类型', '1', '2025-08-10 22:53:07', '1', '2025-08-10 23:31:42', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('学历', 'education_level', 0, '', '1', '2025-08-11 09:18:00', '1', '2025-08-11 09:18:00', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('职位状态', 'recruit_job_publish_status', 0, '', '1', '2026-03-15 13:59:50', '1', '2026-03-15 13:59:50', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('职位类型', 'recruit_position_type', 0, '', '1', '2026-03-15 14:00:11', '1', '2026-03-15 14:00:11', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('公司所属行业', 'recruit_company_industry', 0, '', '1', '2026-04-06 18:00:00', '1', '2026-04-06 18:00:00', false, '1970-01-01 00:00:00');
INSERT INTO system_dict_type (name, type, status, remark, creator, create_time, updater, update_time, deleted, deleted_time) VALUES ('公司规模', 'recruit_company_size', 0, '', '1', '2026-04-06 18:00:00', '1', '2026-04-06 18:00:00', false, '1970-01-01 00:00:00');
INSERT INTO system_mail_account (mail, username, password, host, port, ssl_enable, starttls_enable, creator, create_time, updater, update_time, deleted) VALUES ('7684413@qq.com', '7684413@qq.com', '1234576', '127.0.0.1', 8080, false, false, '1', '2023-01-25 17:39:52', '1', '2024-04-24 09:13:56', false);
INSERT INTO system_mail_account (mail, username, password, host, port, ssl_enable, starttls_enable, creator, create_time, updater, update_time, deleted) VALUES ('ydym_test@163.com', 'ydym_test@163.com', 'WBZTEINMIFVRYSOE', 'smtp.163.com', 465, true, false, '1', '2023-01-26 01:26:03', '1', '2023-04-12 22:39:38', false);
INSERT INTO system_mail_account (mail, username, password, host, port, ssl_enable, starttls_enable, creator, create_time, updater, update_time, deleted) VALUES ('76854114@qq.com', '3335', '11234', 'yunai1.cn', 466, false, false, '1', '2023-01-27 15:06:38', '1', '2023-01-27 07:08:36', true);
INSERT INTO system_mail_account (mail, username, password, host, port, ssl_enable, starttls_enable, creator, create_time, updater, update_time, deleted) VALUES ('7685413x@qq.com', '2', '3', '4', 5, true, false, '1', '2023-04-12 23:05:06', '1', '2023-04-12 15:05:11', true);
INSERT INTO system_mail_template (name, code, account_id, nickname, title, content, params, status, remark, creator, create_time, updater, update_time, deleted) VALUES ('后台用户短信登录', 'admin-sms-login', 1, '奥特曼', '你猜我猜', '<p>您的验证码是{code}，名字是{name}</p>', '["code","name"]', 0, '3', '1', '2021-10-11 08:10:00', '1', '2023-12-02 19:51:14', false);
INSERT INTO system_mail_template (name, code, account_id, nickname, title, content, params, status, remark, creator, create_time, updater, update_time, deleted) VALUES ('测试模版', 'test_01', 2, '芋艿', '一个标题', '<p>你是 {key01} 吗？</p><p><br></p><p>是的话，赶紧 {key02} 一下！</p>', '["key01","key02"]', 0, null, '1', '2023-01-26 01:27:40', '1', '2023-01-27 10:32:16', false);
INSERT INTO system_mail_template (name, code, account_id, nickname, title, content, params, status, remark, creator, create_time, updater, update_time, deleted) VALUES ('3', '2', 2, '7', '4', '<p>45</p>', '[]', 1, '80', '1', '2023-01-27 15:50:35', '1', '2023-01-27 16:34:49', false);
INSERT INTO system_notice (title, content, type, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('芋道的公众', '<p>新版本内容133</p>', 1, 0, 'admin', '2021-01-05 17:03:48', '1', '2022-05-04 21:00:20', false, 1);
INSERT INTO system_notice (title, content, type, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('维护通知：2018-07-01 系统凌晨维护', '<p><img src="http://test.yudao.iocoder.cn/b7cb3cf49b4b3258bf7309a09dd2f4e5.jpg" alt="" data-href="" style=""/>11112222</p>', 2, 1, 'admin', '2021-01-05 17:03:48', '1', '2023-12-02 20:07:26', false, 1);
INSERT INTO system_notice (title, content, type, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('我是测试标题', '<p>哈哈哈哈123</p>', 1, 0, '110', '2022-02-22 01:01:25', '110', '2022-02-22 01:01:46', false, 121);
INSERT INTO system_notify_message (user_id, user_type, template_id, template_code, template_nickname, template_content, template_type, template_params, read_status, read_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 2, 1, 'test', '123', '我是 1，我开始 2 了', 1, '{"name":"1","what":"2"}', true, '2023-02-10 00:47:04', '1', '2023-01-28 11:44:08', '1', '2023-02-10 00:47:04', false, 1);
INSERT INTO system_notify_message (user_id, user_type, template_id, template_code, template_nickname, template_content, template_type, template_params, read_status, read_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 2, 1, 'test', '123', '我是 1，我开始 2 了', 1, '{"name":"1","what":"2"}', true, '2023-02-10 00:47:04', '1', '2023-01-28 11:45:04', '1', '2023-02-10 00:47:04', false, 1);
INSERT INTO system_notify_message (user_id, user_type, template_id, template_code, template_nickname, template_content, template_type, template_params, read_status, read_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (103, 2, 2, 'register', '系统消息', '你好，欢迎 哈哈 加入大家庭！', 2, '{"name":"哈哈"}', false, null, '1', '2023-01-28 21:02:20', '1', '2023-01-28 21:02:20', false, 1);
INSERT INTO system_notify_message (user_id, user_type, template_id, template_code, template_nickname, template_content, template_type, template_params, read_status, read_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 2, 1, 'test', '123', '我是 芋艿，我开始 写代码 了', 1, '{"name":"芋艿","what":"写代码"}', true, '2023-02-10 00:47:04', '1', '2023-01-28 22:21:42', '1', '2023-02-10 00:47:04', false, 1);
INSERT INTO system_notify_message (user_id, user_type, template_id, template_code, template_nickname, template_content, template_type, template_params, read_status, read_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 2, 1, 'test', '123', '我是 芋艿，我开始 写代码 了', 1, '{"name":"芋艿","what":"写代码"}', true, '2023-01-29 10:52:06', '1', '2023-01-28 22:22:07', '1', '2023-01-29 10:52:06', false, 1);
INSERT INTO system_notify_message (user_id, user_type, template_id, template_code, template_nickname, template_content, template_type, template_params, read_status, read_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 2, 1, 'test', '123', '我是 2，我开始 3 了', 1, '{"name":"2","what":"3"}', true, '2023-01-29 10:52:06', '1', '2023-01-28 23:45:21', '1', '2023-01-29 10:52:06', false, 1);
INSERT INTO system_notify_message (user_id, user_type, template_id, template_code, template_nickname, template_content, template_type, template_params, read_status, read_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 2, 2, 'register', '系统消息', '你好，欢迎 123 加入大家庭！', 2, '{"name":"123"}', true, '2023-01-29 10:52:06', '1', '2023-01-28 23:50:21', '1', '2023-01-29 10:52:06', false, 1);
INSERT INTO system_notify_message (user_id, user_type, template_id, template_code, template_nickname, template_content, template_type, template_params, read_status, read_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (247, 1, 4, 'brokerage_withdraw_audit_approve', 'system', '您在2023-09-28 08:35:46提现￥0.09元的申请已通过审核', 2, '{"reason":null,"createTime":"2023-09-28 08:35:46","price":"0.09"}', false, null, '1', '2023-09-28 16:36:22', '1', '2023-09-28 16:36:22', false, 1);
INSERT INTO system_notify_message (user_id, user_type, template_id, template_code, template_nickname, template_content, template_type, template_params, read_status, read_time, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (247, 1, 4, 'brokerage_withdraw_audit_approve', 'system', '您在2023-09-30 20:59:40提现￥1.00元的申请已通过审核', 2, '{"reason":null,"createTime":"2023-09-30 20:59:40","price":"1.00"}', false, null, '1', '2023-10-03 12:11:34', '1', '2023-10-03 12:11:34', false, 1);
INSERT INTO system_oauth2_client (client_id, secret, name, logo, description, status, access_token_validity_seconds, refresh_token_validity_seconds, redirect_uris, authorized_grant_types, scopes, auto_approve_scopes, authorities, resource_ids, additional_information, creator, create_time, updater, update_time, deleted) VALUES ('default', 'admin123', '芋道源码', 'http://test.yudao.iocoder.cn/a5e2e244368878a366b516805a4aabf1.png', '我是描述', 0, 1800, 2592000, '["https://www.iocoder.cn","https://doc.iocoder.cn"]', '["password","authorization_code","implicit","refresh_token"]', '["user.read","user.write"]', '[]', '["user.read","user.write"]', '[]', '{}', '1', '2022-05-11 21:47:12', '1', '2024-02-22 16:31:52', false);
INSERT INTO system_oauth2_client (client_id, secret, name, logo, description, status, access_token_validity_seconds, refresh_token_validity_seconds, redirect_uris, authorized_grant_types, scopes, auto_approve_scopes, authorities, resource_ids, additional_information, creator, create_time, updater, update_time, deleted) VALUES ('test', 'test2', 'biubiu', 'http://test.yudao.iocoder.cn/277a899d573723f1fcdfb57340f00379.png', '啦啦啦啦', 0, 1800, 43200, '["https://www.iocoder.cn"]', '["password","authorization_code","implicit"]', '["user_info","projects"]', '["user_info"]', '[]', '[]', '{}', '1', '2022-05-12 00:28:20', '1', '2023-12-02 21:01:01', false);
INSERT INTO system_oauth2_client (client_id, secret, name, logo, description, status, access_token_validity_seconds, refresh_token_validity_seconds, redirect_uris, authorized_grant_types, scopes, auto_approve_scopes, authorities, resource_ids, additional_information, creator, create_time, updater, update_time, deleted) VALUES ('yudao-sso-demo-by-code', 'test', '基于授权码模式，如何实现 SSO 单点登录？', 'http://test.yudao.iocoder.cn/fe4ed36596adad5120036ef61a6d0153654544d44af8dd4ad3ffe8f759933d6f.png', null, 0, 1800, 43200, '["http://127.0.0.1:18080"]', '["authorization_code","refresh_token"]', '["user.read","user.write"]', '[]', '[]', '[]', null, '1', '2022-09-29 13:28:31', '1', '2022-09-29 13:28:31', false);
INSERT INTO system_oauth2_client (client_id, secret, name, logo, description, status, access_token_validity_seconds, refresh_token_validity_seconds, redirect_uris, authorized_grant_types, scopes, auto_approve_scopes, authorities, resource_ids, additional_information, creator, create_time, updater, update_time, deleted) VALUES ('yudao-sso-demo-by-password', 'test', '基于密码模式，如何实现 SSO 单点登录？', 'http://test.yudao.iocoder.cn/604bdc695e13b3b22745be704d1f2aa8ee05c5f26f9fead6d1ca49005afbc857.jpeg', null, 0, 1800, 43200, '["http://127.0.0.1:18080"]', '["password","refresh_token"]', '["user.read","user.write"]', '[]', '[]', '[]', null, '1', '2022-10-04 17:40:16', '1', '2022-10-04 20:31:21', false);
INSERT INTO system_post (code, name, sort, status, remark, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('ceo', '董事长', 1, 0, '', 'admin', '2021-01-06 17:03:48', '1', '2023-02-11 15:19:04', false, 1);
INSERT INTO system_post (code, name, sort, status, remark, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('se', '项目经理', 2, 0, '', 'admin', '2021-01-05 17:03:48', '1', '2023-11-15 09:18:20', false, 1);
INSERT INTO system_post (code, name, sort, status, remark, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('user', '普通员工', 4, 0, '111', 'admin', '2021-01-05 17:03:48', '1', '2023-12-02 10:04:37', false, 1);
INSERT INTO system_post (code, name, sort, status, remark, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('HR', '人力资源', 5, 0, '', '1', '2024-03-24 20:45:40', '1', '2024-03-24 20:45:40', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1, '1', '2022-02-22 00:56:14', '1', '2022-02-22 00:56:14', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1, '1', '2022-02-22 13:09:12', '1', '2022-02-22 13:09:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1093, '1', '2022-02-22 13:09:12', '1', '2022-02-22 13:09:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1094, '1', '2022-02-22 13:09:12', '1', '2022-02-22 13:09:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1100, '1', '2022-02-22 13:09:12', '1', '2022-02-22 13:09:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1107, '1', '2022-02-22 13:09:12', '1', '2022-02-22 13:09:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1117, '1', '2022-02-22 13:09:12', '1', '2025-11-11 13:40:07', true, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 100, '1', '2022-02-22 13:09:12', '1', '2022-02-22 13:09:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 101, '1', '2022-02-22 13:09:12', '1', '2022-02-22 13:09:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 102, '1', '2022-02-22 13:09:12', '1', '2022-02-22 13:09:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1126, '1', '2022-02-22 13:09:12', '1', '2022-02-22 13:09:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 103, '1', '2022-02-22 13:09:12', '1', '2022-02-22 13:09:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 104, '1', '2022-02-22 13:09:12', '1', '2022-02-22 13:09:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 105, '1', '2022-02-22 13:09:12', '1', '2022-02-22 13:09:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 107, '1', '2022-02-22 13:09:12', '1', '2022-02-22 13:09:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 108, '1', '2022-02-22 13:09:12', '1', '2022-02-22 13:09:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 109, '1', '2022-02-22 13:09:12', '1', '2022-02-22 13:09:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1138, '1', '2022-02-22 13:09:12', '1', '2022-02-22 13:09:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1224, '1', '2022-02-22 13:09:12', '1', '2022-02-22 13:09:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1225, '1', '2022-02-22 13:09:12', '1', '2022-02-22 13:09:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 500, '1', '2022-02-22 13:09:12', '1', '2022-02-22 13:09:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 501, '1', '2022-02-22 13:09:12', '1', '2022-02-22 13:09:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2, '1', '2022-02-22 13:16:57', '1', '2022-02-22 13:16:57', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1077, '1', '2022-02-22 13:16:57', '1', '2022-02-22 13:16:57', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1078, '1', '2022-02-22 13:16:57', '1', '2022-02-22 13:16:57', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1083, '1', '2022-02-22 13:16:57', '1', '2022-02-22 13:16:57', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1084, '1', '2022-02-22 13:16:57', '1', '2022-02-22 13:16:57', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1090, '1', '2022-02-22 13:16:57', '1', '2022-02-22 13:16:57', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 106, '1', '2022-02-22 13:16:57', '1', '2022-02-22 13:16:57', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 110, '1', '2022-02-22 13:16:57', '1', '2022-02-22 13:16:57', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 111, '1', '2022-02-22 13:16:57', '1', '2025-11-11 13:40:07', true, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 112, '1', '2022-02-22 13:16:57', '1', '2022-02-22 13:16:57', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 113, '1', '2022-02-22 13:16:57', '1', '2022-02-22 13:16:57', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (110, 1, '110', '2022-02-23 00:23:55', '110', '2022-02-23 00:23:55', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1, '1', '2022-03-07 21:37:58', '1', '2022-03-07 21:37:58', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1216, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1217, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1218, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1219, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1220, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1221, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 5, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1222, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1118, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1119, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1120, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1185, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1186, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1187, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1188, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1189, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1190, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1191, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1192, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1193, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1194, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1195, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1196, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1197, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1198, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1199, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1200, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1201, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1202, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1207, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1208, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1209, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1210, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1211, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1212, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1213, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1215, '1', '2022-03-19 21:45:52', '1', '2022-03-19 21:45:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2, '1', '2022-04-01 22:21:24', '1', '2022-04-01 22:21:24', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1031, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1032, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1033, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1034, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1035, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1050, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1051, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1052, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1053, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1054, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1056, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1057, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1058, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1059, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1060, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1066, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1067, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1070, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1075, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1077, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1078, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1082, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1083, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1084, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1085, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1086, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1087, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1088, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1089, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1237, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1238, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1239, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1240, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1241, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1242, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1243, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 106, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 110, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 111, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 112, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 113, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 114, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 115, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 116, '1', '2022-04-01 22:21:37', '1', '2022-04-01 22:21:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 100, '1', '2022-09-21 22:08:51', '1', '2022-09-21 22:08:51', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 101, '1', '2022-09-21 22:08:51', '1', '2022-09-21 22:08:51', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1063, '1', '2022-09-21 22:08:51', '1', '2022-09-21 22:08:51', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1064, '1', '2022-09-21 22:08:51', '1', '2022-09-21 22:08:51', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1001, '1', '2022-09-21 22:08:51', '1', '2022-09-21 22:08:51', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1065, '1', '2022-09-21 22:08:51', '1', '2022-09-21 22:08:51', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1002, '1', '2022-09-21 22:08:51', '1', '2022-09-21 22:08:51', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1003, '1', '2022-09-21 22:08:51', '1', '2022-09-21 22:08:51', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1004, '1', '2022-09-21 22:08:51', '1', '2022-09-21 22:08:51', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1005, '1', '2022-09-21 22:08:51', '1', '2022-09-21 22:08:51', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1006, '1', '2022-09-21 22:08:51', '1', '2022-09-21 22:08:51', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1007, '1', '2022-09-21 22:08:51', '1', '2022-09-21 22:08:51', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1008, '1', '2022-09-21 22:08:51', '1', '2022-09-21 22:08:51', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1009, '1', '2022-09-21 22:08:51', '1', '2022-09-21 22:08:51', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1010, '1', '2022-09-21 22:08:51', '1', '2022-09-21 22:08:51', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1011, '1', '2022-09-21 22:08:51', '1', '2022-09-21 22:08:51', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1012, '1', '2022-09-21 22:08:51', '1', '2022-09-21 22:08:51', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 100, '1', '2022-09-21 22:08:52', '1', '2022-09-21 22:08:52', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 101, '1', '2022-09-21 22:08:52', '1', '2022-09-21 22:08:52', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1063, '1', '2022-09-21 22:08:52', '1', '2022-09-21 22:08:52', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1064, '1', '2022-09-21 22:08:52', '1', '2022-09-21 22:08:52', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1001, '1', '2022-09-21 22:08:52', '1', '2022-09-21 22:08:52', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1065, '1', '2022-09-21 22:08:52', '1', '2022-09-21 22:08:52', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1002, '1', '2022-09-21 22:08:52', '1', '2022-09-21 22:08:52', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1003, '1', '2022-09-21 22:08:52', '1', '2022-09-21 22:08:52', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1004, '1', '2022-09-21 22:08:52', '1', '2022-09-21 22:08:52', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1005, '1', '2022-09-21 22:08:52', '1', '2022-09-21 22:08:52', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1006, '1', '2022-09-21 22:08:52', '1', '2022-09-21 22:08:52', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1007, '1', '2022-09-21 22:08:52', '1', '2022-09-21 22:08:52', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1008, '1', '2022-09-21 22:08:52', '1', '2022-09-21 22:08:52', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1009, '1', '2022-09-21 22:08:52', '1', '2022-09-21 22:08:52', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1010, '1', '2022-09-21 22:08:52', '1', '2022-09-21 22:08:52', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1011, '1', '2022-09-21 22:08:52', '1', '2022-09-21 22:08:52', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1012, '1', '2022-09-21 22:08:52', '1', '2022-09-21 22:08:52', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 100, '1', '2022-09-21 22:08:53', '1', '2022-09-21 22:08:53', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 101, '1', '2022-09-21 22:08:53', '1', '2022-09-21 22:08:53', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1063, '1', '2022-09-21 22:08:53', '1', '2022-09-21 22:08:53', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1064, '1', '2022-09-21 22:08:53', '1', '2022-09-21 22:08:53', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1001, '1', '2022-09-21 22:08:53', '1', '2022-09-21 22:08:53', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1065, '1', '2022-09-21 22:08:53', '1', '2022-09-21 22:08:53', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1002, '1', '2022-09-21 22:08:53', '1', '2022-09-21 22:08:53', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1003, '1', '2022-09-21 22:08:53', '1', '2022-09-21 22:08:53', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1004, '1', '2022-09-21 22:08:53', '1', '2022-09-21 22:08:53', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1005, '1', '2022-09-21 22:08:53', '1', '2022-09-21 22:08:53', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1006, '1', '2022-09-21 22:08:53', '1', '2022-09-21 22:08:53', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1007, '1', '2022-09-21 22:08:53', '1', '2022-09-21 22:08:53', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1008, '1', '2022-09-21 22:08:53', '1', '2022-09-21 22:08:53', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1009, '1', '2022-09-21 22:08:53', '1', '2022-09-21 22:08:53', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1010, '1', '2022-09-21 22:08:53', '1', '2022-09-21 22:08:53', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1011, '1', '2022-09-21 22:08:53', '1', '2022-09-21 22:08:53', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1012, '1', '2022-09-21 22:08:53', '1', '2022-09-21 22:08:53', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 100, '1', '2022-09-21 22:08:54', '1', '2022-09-21 22:08:54', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 101, '1', '2022-09-21 22:08:54', '1', '2022-09-21 22:08:54', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1063, '1', '2022-09-21 22:08:54', '1', '2022-09-21 22:08:54', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1064, '1', '2022-09-21 22:08:54', '1', '2022-09-21 22:08:54', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1001, '1', '2022-09-21 22:08:54', '1', '2022-09-21 22:08:54', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1065, '1', '2022-09-21 22:08:54', '1', '2022-09-21 22:08:54', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1002, '1', '2022-09-21 22:08:54', '1', '2022-09-21 22:08:54', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1003, '1', '2022-09-21 22:08:54', '1', '2022-09-21 22:08:54', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1004, '1', '2022-09-21 22:08:54', '1', '2022-09-21 22:08:54', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1005, '1', '2022-09-21 22:08:54', '1', '2022-09-21 22:08:54', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1006, '1', '2022-09-21 22:08:54', '1', '2022-09-21 22:08:54', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1007, '1', '2022-09-21 22:08:54', '1', '2022-09-21 22:08:54', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1008, '1', '2022-09-21 22:08:54', '1', '2022-09-21 22:08:54', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1009, '1', '2022-09-21 22:08:54', '1', '2022-09-21 22:08:54', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1010, '1', '2022-09-21 22:08:54', '1', '2022-09-21 22:08:54', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1011, '1', '2022-09-21 22:08:54', '1', '2022-09-21 22:08:54', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1012, '1', '2022-09-21 22:08:54', '1', '2022-09-21 22:08:54', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 100, '1', '2022-09-21 22:08:55', '1', '2022-09-21 22:08:55', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 101, '1', '2022-09-21 22:08:55', '1', '2022-09-21 22:08:55', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1063, '1', '2022-09-21 22:08:55', '1', '2022-09-21 22:08:55', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1064, '1', '2022-09-21 22:08:55', '1', '2022-09-21 22:08:55', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1001, '1', '2022-09-21 22:08:55', '1', '2022-09-21 22:08:55', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1065, '1', '2022-09-21 22:08:55', '1', '2022-09-21 22:08:55', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1002, '1', '2022-09-21 22:08:55', '1', '2022-09-21 22:08:55', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1003, '1', '2022-09-21 22:08:55', '1', '2022-09-21 22:08:55', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1004, '1', '2022-09-21 22:08:55', '1', '2022-09-21 22:08:55', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1005, '1', '2022-09-21 22:08:55', '1', '2022-09-21 22:08:55', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1006, '1', '2022-09-21 22:08:55', '1', '2022-09-21 22:08:55', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1007, '1', '2022-09-21 22:08:55', '1', '2022-09-21 22:08:55', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1008, '1', '2022-09-21 22:08:55', '1', '2022-09-21 22:08:55', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1009, '1', '2022-09-21 22:08:55', '1', '2022-09-21 22:08:55', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1010, '1', '2022-09-21 22:08:55', '1', '2022-09-21 22:08:55', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1011, '1', '2022-09-21 22:08:55', '1', '2022-09-21 22:08:55', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1012, '1', '2022-09-21 22:08:55', '1', '2022-09-21 22:08:55', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 100, '1', '2022-09-21 22:08:56', '1', '2022-09-21 22:08:56', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 101, '1', '2022-09-21 22:08:56', '1', '2022-09-21 22:08:56', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1063, '1', '2022-09-21 22:08:56', '1', '2022-09-21 22:08:56', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1064, '1', '2022-09-21 22:08:56', '1', '2022-09-21 22:08:56', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1001, '1', '2022-09-21 22:08:56', '1', '2022-09-21 22:08:56', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1065, '1', '2022-09-21 22:08:56', '1', '2022-09-21 22:08:56', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1002, '1', '2022-09-21 22:08:56', '1', '2022-09-21 22:08:56', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1003, '1', '2022-09-21 22:08:56', '1', '2022-09-21 22:08:56', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1004, '1', '2022-09-21 22:08:56', '1', '2022-09-21 22:08:56', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1005, '1', '2022-09-21 22:08:56', '1', '2022-09-21 22:08:56', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1006, '1', '2022-09-21 22:08:56', '1', '2022-09-21 22:08:56', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1007, '1', '2022-09-21 22:08:56', '1', '2022-09-21 22:08:56', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1008, '1', '2022-09-21 22:08:56', '1', '2022-09-21 22:08:56', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1009, '1', '2022-09-21 22:08:56', '1', '2022-09-21 22:08:56', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1010, '1', '2022-09-21 22:08:56', '1', '2022-09-21 22:08:56', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1011, '1', '2022-09-21 22:08:56', '1', '2022-09-21 22:08:56', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1012, '1', '2022-09-21 22:08:56', '1', '2022-09-21 22:08:56', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 103, '1', '2022-09-21 22:43:23', '1', '2022-09-21 22:43:23', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1017, '1', '2022-09-21 22:43:23', '1', '2022-09-21 22:43:23', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1018, '1', '2022-09-21 22:43:23', '1', '2022-09-21 22:43:23', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1019, '1', '2022-09-21 22:43:23', '1', '2022-09-21 22:43:23', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1020, '1', '2022-09-21 22:43:23', '1', '2022-09-21 22:43:23', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 103, '1', '2022-09-21 22:43:24', '1', '2022-09-21 22:43:24', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1017, '1', '2022-09-21 22:43:24', '1', '2022-09-21 22:43:24', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1018, '1', '2022-09-21 22:43:24', '1', '2022-09-21 22:43:24', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1019, '1', '2022-09-21 22:43:24', '1', '2022-09-21 22:43:24', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1020, '1', '2022-09-21 22:43:24', '1', '2022-09-21 22:43:24', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1036, '1', '2022-09-21 22:48:13', '1', '2022-09-21 22:48:13', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1037, '1', '2022-09-21 22:48:13', '1', '2022-09-21 22:48:13', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1038, '1', '2022-09-21 22:48:13', '1', '2022-09-21 22:48:13', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1039, '1', '2022-09-21 22:48:13', '1', '2022-09-21 22:48:13', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 107, '1', '2022-09-21 22:48:13', '1', '2022-09-21 22:48:13', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1036, '1', '2022-09-21 22:48:13', '1', '2022-09-21 22:48:13', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1037, '1', '2022-09-21 22:48:13', '1', '2022-09-21 22:48:13', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1038, '1', '2022-09-21 22:48:13', '1', '2022-09-21 22:48:13', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1039, '1', '2022-09-21 22:48:13', '1', '2022-09-21 22:48:13', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 107, '1', '2022-09-21 22:48:13', '1', '2022-09-21 22:48:13', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1024, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1025, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1026, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1027, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1028, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1029, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1030, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1031, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1032, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1033, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1034, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1035, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1036, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1037, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1038, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1039, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1040, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1042, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1043, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1045, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1046, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1048, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1050, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1051, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1052, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1053, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1054, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1056, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1057, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1058, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2083, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1059, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1060, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1063, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1064, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1065, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1066, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1067, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1070, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1075, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1082, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1085, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1086, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1087, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1088, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1089, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1091, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1092, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1095, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1096, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1097, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1098, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1101, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1102, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1103, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1104, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1105, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1106, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1108, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1109, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1127, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1128, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1129, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1130, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1132, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1133, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1134, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1135, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1136, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1137, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 114, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1139, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 115, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1140, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 116, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1141, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1142, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1143, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1150, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1161, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1162, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1163, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1164, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1165, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1166, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1173, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1174, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1175, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1176, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1177, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1178, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1226, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1227, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1228, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1229, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1237, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1238, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1239, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1240, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1241, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1242, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1243, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1254, '1', '2023-01-25 08:42:52', '1', '2025-07-12 07:05:17', true, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1255, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1256, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1257, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1258, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1259, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1260, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1261, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1263, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1264, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1265, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1266, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1267, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1001, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1002, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1003, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1004, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1005, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1006, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1007, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1008, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1009, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1010, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1011, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1012, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1013, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1014, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1015, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1016, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1017, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1018, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1019, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1020, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1021, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1022, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1023, '1', '2023-01-25 08:42:52', '1', '2023-01-25 08:42:52', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1281, '1', '2023-01-25 08:42:58', '1', '2023-01-25 08:42:58', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 1282, '1', '2023-01-25 08:42:58', '1', '2025-11-11 13:40:07', true, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2000, '1', '2023-01-25 08:42:58', '1', '2023-01-25 08:42:58', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2002, '1', '2023-01-25 08:42:58', '1', '2023-01-25 08:42:58', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2003, '1', '2023-01-25 08:42:58', '1', '2023-01-25 08:42:58', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2004, '1', '2023-01-25 08:42:58', '1', '2023-01-25 08:42:58', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2005, '1', '2023-01-25 08:42:58', '1', '2023-01-25 08:42:58', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2006, '1', '2023-01-25 08:42:58', '1', '2023-01-25 08:42:58', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2008, '1', '2023-01-25 08:42:58', '1', '2023-01-25 08:42:58', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2009, '1', '2023-01-25 08:42:58', '1', '2023-01-25 08:42:58', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2010, '1', '2023-01-25 08:42:58', '1', '2023-01-25 08:42:58', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2011, '1', '2023-01-25 08:42:58', '1', '2023-01-25 08:42:58', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2012, '1', '2023-01-25 08:42:58', '1', '2023-01-25 08:42:58', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2019, '1', '2023-01-25 08:42:58', '1', '2023-01-25 08:42:58', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2020, '1', '2023-01-25 08:42:58', '1', '2023-01-25 08:42:58', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2021, '1', '2023-01-25 08:42:58', '1', '2023-01-25 08:42:58', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2022, '1', '2023-01-25 08:42:58', '1', '2023-01-25 08:42:58', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2023, '1', '2023-01-25 08:42:58', '1', '2023-01-25 08:42:58', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2025, '1', '2023-01-25 08:42:58', '1', '2023-01-25 08:42:58', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2027, '1', '2023-01-25 08:42:58', '1', '2023-01-25 08:42:58', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2028, '1', '2023-01-25 08:42:58', '1', '2023-01-25 08:42:58', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2029, '1', '2023-01-25 08:42:58', '1', '2023-01-25 08:42:58', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2014, '1', '2023-01-25 08:43:12', '1', '2023-01-25 08:43:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2015, '1', '2023-01-25 08:43:12', '1', '2023-01-25 08:43:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2016, '1', '2023-01-25 08:43:12', '1', '2023-01-25 08:43:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2017, '1', '2023-01-25 08:43:12', '1', '2023-01-25 08:43:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2018, '1', '2023-01-25 08:43:12', '1', '2023-01-25 08:43:12', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1024, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1025, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1026, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1027, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1028, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1029, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1030, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1036, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1037, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1038, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1039, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1040, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1042, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1043, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1045, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1046, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1048, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2083, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1063, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1064, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1065, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1093, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1094, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1095, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1096, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1097, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1098, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1100, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1101, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1102, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1103, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1104, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1105, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1106, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2130, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1107, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2131, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1108, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2132, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1109, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2133, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2134, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2135, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2136, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2137, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2138, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2139, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2140, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2141, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2142, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2143, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2144, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2145, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2146, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2147, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 100, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2148, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 101, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2149, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 102, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2150, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 103, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2151, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 104, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2152, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 105, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 107, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 108, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 109, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1138, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1139, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1140, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1141, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1142, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1143, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1224, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1225, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1226, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1227, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1228, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1229, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1261, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1263, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1264, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1265, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1266, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1267, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1001, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1002, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1003, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1004, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1005, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1006, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1007, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1008, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1009, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1010, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1011, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1012, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 500, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1013, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 501, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1014, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1015, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1016, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1017, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1018, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1019, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1020, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1021, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1022, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 1023, '1', '2023-02-09 23:49:46', '1', '2023-02-09 23:49:46', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1224, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1225, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1226, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1227, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1228, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1229, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1138, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1139, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1140, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1141, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1142, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1143, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1224, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1225, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1226, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1227, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1228, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1229, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1138, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1139, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1140, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1141, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1142, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1143, '1', '2023-12-02 23:19:40', '1', '2023-12-02 23:19:40', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1031, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1032, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1033, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1034, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1035, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1050, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1051, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1052, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1053, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1054, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1056, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1057, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1058, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1059, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1060, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1066, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1067, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1070, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1075, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1076, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1077, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1078, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1082, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1083, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1084, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1085, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1086, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1087, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1088, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1089, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1090, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1091, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1092, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 106, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 110, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 111, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 112, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 113, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 114, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 115, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 116, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2472, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2478, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2479, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2480, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2481, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2482, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2483, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2484, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2485, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2486, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2487, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2488, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2489, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2490, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2491, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2492, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2493, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2494, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2495, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2497, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1237, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1238, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1239, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1240, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1241, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1242, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1243, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2525, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1255, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1256, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1257, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1258, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1259, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1260, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1031, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1032, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1033, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1034, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1035, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1050, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1051, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1052, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1053, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1054, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1056, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1057, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1058, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1059, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1060, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1066, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1067, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1070, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1075, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1076, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1077, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1078, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1082, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1083, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1084, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1085, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1086, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1087, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1088, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1089, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1090, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1091, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1092, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 106, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 110, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 111, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 112, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 113, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 114, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 115, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 116, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2472, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2478, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2479, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2480, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2481, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2482, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2483, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2484, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2485, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2486, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2487, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2488, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2489, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2490, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2491, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2492, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2493, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2494, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2495, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2497, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1237, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1238, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1239, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1240, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1241, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1242, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1243, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2525, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1255, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1256, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1257, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1258, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1259, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1260, '1', '2023-12-02 23:41:02', '1', '2023-12-02 23:41:02', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 102, '1', '2023-12-30 11:42:36', '1', '2023-12-30 11:42:36', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1013, '1', '2023-12-30 11:42:36', '1', '2023-12-30 11:42:36', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1014, '1', '2023-12-30 11:42:36', '1', '2023-12-30 11:42:36', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1015, '1', '2023-12-30 11:42:36', '1', '2023-12-30 11:42:36', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1016, '1', '2023-12-30 11:42:36', '1', '2023-12-30 11:42:36', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 102, '1', '2023-12-30 11:42:36', '1', '2023-12-30 11:42:36', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1013, '1', '2023-12-30 11:42:36', '1', '2023-12-30 11:42:36', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1014, '1', '2023-12-30 11:42:36', '1', '2023-12-30 11:42:36', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1015, '1', '2023-12-30 11:42:36', '1', '2023-12-30 11:42:36', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1016, '1', '2023-12-30 11:42:36', '1', '2023-12-30 11:42:36', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 5, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1118, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1119, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1120, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2713, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2714, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2715, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2716, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2717, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2718, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2720, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1185, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2721, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1186, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2722, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1187, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2723, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1188, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2724, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1189, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2725, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1190, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2726, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1191, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2727, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1192, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2728, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1193, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2729, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1194, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2730, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1195, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2731, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1196, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2732, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1197, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2733, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1198, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2734, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1199, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 2735, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1200, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1201, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1202, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1207, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1208, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1209, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1210, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1211, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1212, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1213, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1215, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1216, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1217, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1218, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1219, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1220, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1221, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (109, 1222, '1', '2024-03-30 17:53:17', '1', '2024-03-30 17:53:17', false, 121);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 5, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1118, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1119, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1120, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2713, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2714, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2715, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2716, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2717, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2718, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2720, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1185, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2721, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1186, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2722, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1187, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2723, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1188, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2724, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1189, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2725, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1190, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2726, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1191, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2727, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1192, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2728, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1193, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2729, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1194, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2730, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1195, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2731, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1196, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2732, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1197, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2733, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1198, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2734, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1199, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 2735, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1200, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1201, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1202, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1207, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1208, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1209, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1210, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1211, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1212, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1213, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1215, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1216, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1217, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1218, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1219, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1220, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1221, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 1222, '1', '2024-03-30 17:53:18', '1', '2024-03-30 17:53:18', false, 122);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2739, '1', '2024-04-30 09:38:37', '1', '2024-04-30 09:38:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (101, 2740, '1', '2024-04-30 09:38:37', '1', '2024-04-30 09:38:37', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2084, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2085, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2086, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2087, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2088, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2089, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2090, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2091, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2092, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2093, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2094, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2095, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2096, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2097, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2098, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2099, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2100, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2101, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2102, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2103, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2104, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2105, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2106, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role_menu (role_id, menu_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2107, '1', '2025-11-11 21:40:08', '1', '2025-11-11 21:40:08', false, 1);
INSERT INTO system_role (name, code, sort, data_scope, data_scope_dept_ids, status, type, remark, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('超级管理员', 'super_admin', 1, 1, '', 0, 1, '超级管理员', 'admin', '2021-01-05 17:03:48', '', '2022-02-22 05:08:21', false, 1);
INSERT INTO system_role (name, code, sort, data_scope, data_scope_dept_ids, status, type, remark, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('普通角色', 'common', 2, 2, '', 0, 1, '普通角色', 'admin', '2021-01-05 17:03:48', '', '2022-02-22 05:08:20', false, 1);
INSERT INTO system_role (name, code, sort, data_scope, data_scope_dept_ids, status, type, remark, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('CRM 管理员', 'crm_admin', 2, 1, '', 0, 1, 'CRM 专属角色', '1', '2024-02-24 10:51:13', '1', '2024-02-24 02:51:32', false, 1);
INSERT INTO system_role (name, code, sort, data_scope, data_scope_dept_ids, status, type, remark, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('测试账号', 'test', 0, 1, '[]', 0, 2, '我想测试', '', '2021-01-06 13:49:35', '1', '2024-03-24 22:22:45', false, 1);
INSERT INTO system_role (name, code, sort, data_scope, data_scope_dept_ids, status, type, remark, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('租户管理员', 'tenant_admin', 0, 1, '', 0, 1, '系统自动生成', '1', '2022-02-22 00:56:14', '1', '2022-02-22 00:56:14', false, 121);
INSERT INTO system_role (name, code, sort, data_scope, data_scope_dept_ids, status, type, remark, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('租户管理员', 'tenant_admin', 0, 1, '', 0, 1, '系统自动生成', '1', '2022-03-07 21:37:58', '1', '2022-03-07 21:37:58', false, 122);
INSERT INTO system_sms_channel (signature, code, status, remark, api_key, api_secret, callback_url, creator, create_time, updater, update_time, deleted) VALUES ('Ballcat', 'ALIYUN', 0, '你要改哦，只有我可以用！！！！', 'LTAI5tCnKso2uG3kJ5gRav88', 'fGJ5SNXL7P1NHNRmJ7DJaMJGPyE55C', null, '', '2021-03-31 11:53:10', '1', '2023-12-02 22:10:17', false);
INSERT INTO system_sms_channel (signature, code, status, remark, api_key, api_secret, callback_url, creator, create_time, updater, update_time, deleted) VALUES ('测试渠道', 'DEBUG_DING_TALK', 0, '123', '696b5d8ead48071237e4aa5861ff08dbadb2b4ded1c688a7b7c9afc615579859', 'SEC5c4e5ff888bc8a9923ae47f59e7ccd30af1f14d93c55b4e2c9cb094e35aeed67', null, '1', '2021-04-13 00:23:14', '1', '2022-03-27 20:29:49', false);
INSERT INTO system_sms_channel (signature, code, status, remark, api_key, api_secret, callback_url, creator, create_time, updater, update_time, deleted) VALUES ('测试演示', 'DEBUG_DING_TALK', 0, '仅测试', '696b5d8ead48071237e4aa5861ff08dbadb2b4ded1c688a7b7c9afc615579859', 'SEC5c4e5ff888bc8a9923ae47f59e7ccd30af1f14d93c55b4e2c9cb094e35aeed67', null, '1', '2022-04-10 23:07:59', '1', '2023-12-02 22:10:08', false);
INSERT INTO system_sms_template (type, status, code, name, content, params, remark, api_template_id, channel_id, channel_code, creator, create_time, updater, update_time, deleted) VALUES (1, 0, 'test_01', '测试验证码短信', '正在进行登录操作{operation}，您的验证码是{code}', '["operation","code"]', '测试备注', '4383920', 6, 'DEBUG_DING_TALK', '', '2021-03-31 10:49:38', '1', '2023-12-02 22:32:47', false);
INSERT INTO system_sms_template (type, status, code, name, content, params, remark, api_template_id, channel_id, channel_code, creator, create_time, updater, update_time, deleted) VALUES (1, 0, 'test_02', '公告通知', '您的验证码{code}，该验证码5分钟内有效，请勿泄漏于他人！', '["code"]', null, 'SMS_207945135', 2, 'ALIYUN', '', '2021-03-31 11:56:30', '1', '2021-04-10 01:22:02', false);
INSERT INTO system_sms_template (type, status, code, name, content, params, remark, api_template_id, channel_id, channel_code, creator, create_time, updater, update_time, deleted) VALUES (3, 0, 'test-01', '测试模板', '哈哈哈 {name}', '["name"]', 'f哈哈哈', '4383920', 6, 'DEBUG_DING_TALK', '1', '2021-04-10 01:07:21', '1', '2022-12-10 21:26:09', false);
INSERT INTO system_sms_template (type, status, code, name, content, params, remark, api_template_id, channel_id, channel_code, creator, create_time, updater, update_time, deleted) VALUES (3, 0, 'test-04', '测试下', '老鸡{name}，牛逼{code}', '["name","code"]', '哈哈哈哈', 'suibian', 4, 'DEBUG_DING_TALK', '1', '2021-04-13 00:29:53', '1', '2023-12-02 22:35:34', false);
INSERT INTO system_sms_template (type, status, code, name, content, params, remark, api_template_id, channel_id, channel_code, creator, create_time, updater, update_time, deleted) VALUES (1, 0, 'user-sms-login', '前台用户短信登录', '您的验证码是{code}', '["code"]', null, '4372216', 6, 'DEBUG_DING_TALK', '1', '2021-10-11 08:10:00', '1', '2022-12-10 21:25:59', false);
INSERT INTO system_sms_template (type, status, code, name, content, params, remark, api_template_id, channel_id, channel_code, creator, create_time, updater, update_time, deleted) VALUES (2, 0, 'bpm_task_assigned', '【工作流】任务被分配', '您收到了一条新的待办任务：{processInstanceName}-{taskName}，申请人：{startUserNickname}，处理链接：{detailUrl}', '["processInstanceName","taskName","startUserNickname","detailUrl"]', null, 'suibian', 4, 'DEBUG_DING_TALK', '1', '2022-01-21 22:31:19', '1', '2022-01-22 00:03:36', false);
INSERT INTO system_sms_template (type, status, code, name, content, params, remark, api_template_id, channel_id, channel_code, creator, create_time, updater, update_time, deleted) VALUES (2, 0, 'bpm_process_instance_reject', '【工作流】流程被不通过', '您的流程被审批不通过：{processInstanceName}，原因：{reason}，查看链接：{detailUrl}', '["processInstanceName","reason","detailUrl"]', null, 'suibian', 4, 'DEBUG_DING_TALK', '1', '2022-01-22 00:03:31', '1', '2022-05-01 12:33:14', false);
INSERT INTO system_sms_template (type, status, code, name, content, params, remark, api_template_id, channel_id, channel_code, creator, create_time, updater, update_time, deleted) VALUES (2, 0, 'bpm_process_instance_approve', '【工作流】流程被通过', '您的流程被审批通过：{processInstanceName}，查看链接：{detailUrl}', '["processInstanceName","detailUrl"]', null, 'suibian', 4, 'DEBUG_DING_TALK', '1', '2022-01-22 00:04:31', '1', '2022-03-27 20:32:21', false);
INSERT INTO system_sms_template (type, status, code, name, content, params, remark, api_template_id, channel_id, channel_code, creator, create_time, updater, update_time, deleted) VALUES (2, 0, 'demo', '演示模板', '我就是测试一下下', '[]', null, 'biubiubiu', 6, 'DEBUG_DING_TALK', '1', '2022-04-10 23:22:49', '1', '2023-03-24 23:45:07', false);
INSERT INTO system_sms_template (type, status, code, name, content, params, remark, api_template_id, channel_id, channel_code, creator, create_time, updater, update_time, deleted) VALUES (1, 0, 'user-update-mobile', '会员用户 - 修改手机', '您的验证码{code}，该验证码 5 分钟内有效，请勿泄漏于他人！', '["code"]', '', 'null', 4, 'DEBUG_DING_TALK', '1', '2023-08-19 18:58:01', '1', '2023-08-19 11:34:04', false);
INSERT INTO system_sms_template (type, status, code, name, content, params, remark, api_template_id, channel_id, channel_code, creator, create_time, updater, update_time, deleted) VALUES (1, 0, 'user-update-password', '会员用户 - 修改密码', '您的验证码{code}，该验证码 5 分钟内有效，请勿泄漏于他人！', '["code"]', '', 'null', 4, 'DEBUG_DING_TALK', '1', '2023-08-19 18:58:01', '1', '2023-08-19 11:34:18', false);
INSERT INTO system_sms_template (type, status, code, name, content, params, remark, api_template_id, channel_id, channel_code, creator, create_time, updater, update_time, deleted) VALUES (1, 0, 'user-reset-password', '会员用户 - 重置密码', '您的验证码{code}，该验证码 5 分钟内有效，请勿泄漏于他人！', '["code"]', '', 'null', 4, 'DEBUG_DING_TALK', '1', '2023-08-19 18:58:01', '1', '2023-12-02 22:35:27', false);
INSERT INTO system_social_client (name, social_type, user_type, client_id, client_secret, agent_id, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('钉钉', 20, 2, 'dingvrnreaje3yqvzhxg', 'i8E6iZyDvZj51JIb0tYsYfVQYOks9Cq1lgryEjFRqC79P3iJcrxEwT6Qk2QvLrLI', null, 0, '', '2023-10-18 11:21:18', '1', '2023-12-20 21:28:26', true, 1);
INSERT INTO system_social_client (name, social_type, user_type, client_id, client_secret, agent_id, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('钉钉（王土豆）', 20, 2, 'dingtsu9hpepjkbmthhw', 'FP_bnSq_HAHKCSncmJjw5hxhnzs6vaVDSZZn3egj6rdqTQ_hu5tQVJyLMpgCakdP', null, 0, '', '2023-10-18 11:21:18', '', '2023-12-20 21:28:26', true, 121);
INSERT INTO system_social_client (name, social_type, user_type, client_id, client_secret, agent_id, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('微信公众号', 31, 1, 'wx5b23ba7a5589ecbb', '2a7b3b20c537e52e74afd395eb85f61f', null, 0, '', '2023-10-18 16:07:46', '1', '2023-12-20 21:28:23', true, 1);
INSERT INTO system_social_client (name, social_type, user_type, client_id, client_secret, agent_id, status, creator, create_time, updater, update_time, deleted, tenant_id) VALUES ('微信小程序', 34, 1, 'wx63c280fe3248a3e7', '6f270509224a7ae1296bbf1c8cb97aed', null, 0, '', '2023-10-19 13:37:41', '1', '2023-12-20 21:28:25', true, 1);
INSERT INTO system_tenant_package (name, status, remark, menu_ids, creator, create_time, updater, update_time, deleted) VALUES ('普通套餐', 0, '小功能', '[1,2,5,1031,1032,1033,1034,1035,1036,1037,1038,1039,1050,1051,1052,1053,1054,1056,1057,1058,1059,1060,1063,1064,1065,1066,1067,1070,1075,1076,1077,1078,1082,1083,1084,1085,1086,1087,1088,1089,1090,1091,1092,1118,1119,1120,100,101,102,103,106,107,110,111,112,113,1138,114,1139,115,1140,116,1141,1142,1143,2713,2714,2715,2716,2717,2718,2720,1185,2721,1186,2722,1187,2723,1188,2724,1189,2725,1190,2726,1191,2727,2472,1192,2728,1193,2729,1194,2730,1195,2731,1196,2732,1197,2733,2478,1198,2734,2479,1199,2735,2480,1200,2481,1201,2482,1202,2483,2484,2485,2486,2487,1207,2488,1208,2489,1209,2490,1210,2491,1211,2492,1212,2493,1213,2494,2495,1215,1216,2497,1217,1218,1219,1220,1221,1222,1224,1225,1226,1227,1228,1229,1237,1238,1239,1240,1241,1242,1243,2525,1255,1256,1001,1257,1002,1258,1003,1259,1004,1260,1005,1006,1007,1008,1009,1010,1011,1012,1013,1014,1015,1016,1017,1018,1019,1020]', '1', '2022-02-22 00:54:00', '1', '2024-03-30 17:53:17', false);
INSERT INTO system_tenant (name, contact_user_id, contact_name, contact_mobile, status, website, package_id, expire_time, account_count, creator, create_time, updater, update_time, deleted) VALUES ('乔杨咨询', null, '杨琼娜', '17321315478', 0, 'joyangconsulting', 0, '2099-02-19 17:14:16', 9999, '1', '2021-01-05 17:03:47', '1', '2025-07-12 08:57:14', false);
INSERT INTO system_tenant (name, contact_user_id, contact_name, contact_mobile, status, website, package_id, expire_time, account_count, creator, create_time, updater, update_time, deleted) VALUES ('小租户', 110, '小王2', '15601691300', 0, 'zsxq.iocoder.cn', 111, '2024-03-11 00:00:00', 20, '1', '2022-02-22 00:56:14', '1', '2023-11-06 11:41:47', false);
INSERT INTO system_tenant (name, contact_user_id, contact_name, contact_mobile, status, website, package_id, expire_time, account_count, creator, create_time, updater, update_time, deleted) VALUES ('测试租户', 113, '芋道', '15601691300', 0, 'test.iocoder.cn', 111, '2022-04-30 00:00:00', 50, '1', '2022-03-07 21:37:58', '1', '2023-11-06 11:41:53', false);
INSERT INTO system_user_post (user_id, post_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 1, 'admin', '2022-05-02 07:25:24', 'admin', '2022-05-02 07:25:24', false, 1);
INSERT INTO system_user_post (user_id, post_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (100, 1, 'admin', '2022-05-02 07:25:24', 'admin', '2022-05-02 07:25:24', false, 1);
INSERT INTO system_user_post (user_id, post_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (104, 1, '1', '2022-05-16 19:36:28', '1', '2022-05-16 19:36:28', false, 1);
INSERT INTO system_user_post (user_id, post_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (117, 2, '1', '2022-07-09 17:40:26', '1', '2022-07-09 17:40:26', false, 1);
INSERT INTO system_user_post (user_id, post_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (118, 1, '1', '2022-07-09 17:44:44', '1', '2022-07-09 17:44:44', false, 1);
INSERT INTO system_user_post (user_id, post_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (114, 5, '1', '2024-03-24 20:45:51', '1', '2024-03-24 20:45:51', false, 1);
INSERT INTO system_user_post (user_id, post_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (115, 1, '1', '2024-04-04 09:37:14', '1', '2024-04-04 09:37:14', false, 1);
INSERT INTO system_user_post (user_id, post_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (115, 2, '1', '2024-04-04 09:37:14', '1', '2024-04-04 09:37:14', false, 1);
INSERT INTO system_user_role (user_id, role_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 1, '', '2022-01-11 13:19:45', '', '2022-05-12 12:35:17', false, 1);
INSERT INTO system_user_role (user_id, role_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (2, 2, '', '2022-01-11 13:19:45', '', '2022-05-12 12:35:13', false, 1);
INSERT INTO system_user_role (user_id, role_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (100, 101, '', '2022-01-11 13:19:45', '', '2022-05-12 12:35:13', false, 1);
INSERT INTO system_user_role (user_id, role_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (100, 1, '', '2022-01-11 13:19:45', '', '2022-05-12 12:35:12', false, 1);
INSERT INTO system_user_role (user_id, role_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (100, 2, '', '2022-01-11 13:19:45', '', '2022-05-12 12:35:11', false, 1);
INSERT INTO system_user_role (user_id, role_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (103, 1, '1', '2022-01-11 13:19:45', '1', '2022-01-11 13:19:45', false, 1);
INSERT INTO system_user_role (user_id, role_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (110, 109, '1', '2022-02-22 00:56:14', '1', '2022-02-22 00:56:14', false, 121);
INSERT INTO system_user_role (user_id, role_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (111, 110, '110', '2022-02-23 13:14:38', '110', '2022-02-23 13:14:38', false, 121);
INSERT INTO system_user_role (user_id, role_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (113, 111, '1', '2022-03-07 21:37:58', '1', '2022-03-07 21:37:58', false, 122);
INSERT INTO system_user_role (user_id, role_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (1, 2, '1', '2022-05-12 20:39:29', '1', '2022-05-12 20:39:29', false, 1);
INSERT INTO system_user_role (user_id, role_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (104, 101, '1', '2022-05-28 15:43:57', '1', '2022-05-28 15:43:57', false, 1);
INSERT INTO system_user_role (user_id, role_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (115, 2, '1', '2022-07-21 22:08:30', '1', '2022-07-21 22:08:30', false, 1);
INSERT INTO system_user_role (user_id, role_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (112, 1, '1', '2024-03-15 20:00:24', '1', '2024-03-15 20:00:24', false, 1);
INSERT INTO system_user_role (user_id, role_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (118, 1, '1', '2024-03-17 09:12:08', '1', '2024-03-17 09:12:08', false, 1);
INSERT INTO system_user_role (user_id, role_id, creator, create_time, updater, update_time, deleted, tenant_id) VALUES (114, 101, '1', '2024-03-24 22:23:03', '1', '2024-03-24 22:23:03', false, 1);
INSERT INTO system_users (username, password, nickname, remark, dept_id, post_ids, email, mobile, sex, avatar, status, login_ip, login_date, creator, create_time, updater, update_time, password_update_time, deleted, tenant_id) VALUES ('admin', '$2a$10$mRMIYLDtRHlf6.9ipiqH1.Z.bh/R9dO9d5iHiGYPigi6r5KOoR2Wm', '杨琼娜', '管理员', 103, '[1]', 'aoteman@126.com', '18818260277', 2, 'http://test.yudao.iocoder.cn/96c787a2ce88bf6d0ce3cd8b6cf5314e80e7703cd41bf4af8cd2e2909dbd6b6d.png', 0, '0:0:0:0:0:0:0:1', '2026-04-05 14:16:24', 'admin', '2021-01-05 17:03:47', null, '2026-04-05 14:16:24', '2026-04-05 06:16:24', false, 1);
INSERT INTO system_users (username, password, nickname, remark, dept_id, post_ids, email, mobile, sex, avatar, status, login_ip, login_date, creator, create_time, updater, update_time, password_update_time, deleted, tenant_id) VALUES ('yudao', '$2a$10$11U48RhyJ5pSBYWSn12AD./ld671.ycSzJHbyrtpeoMeYiw31eo8a', '芋道', '不要吓我', 104, '[1]', 'yudao@iocoder.cn', '15601691300', 1, '', 1, '127.0.0.1', '2022-07-09 23:03:33', '', '2021-01-07 09:07:17', null, '2022-07-09 23:03:33', '2025-07-12 06:21:20', false, 1);
INSERT INTO system_users (username, password, nickname, remark, dept_id, post_ids, email, mobile, sex, avatar, status, login_ip, login_date, creator, create_time, updater, update_time, password_update_time, deleted, tenant_id) VALUES ('yuanma', '$2a$10$YMpimV4T6BtDhIaA8jSW.u8UTGBeGhc/qwXP4oxoMr4mOw9.qttt6', '源码', null, 106, null, 'yuanma@iocoder.cn', '15601701300', 0, '', 0, '0:0:0:0:0:0:0:1', '2024-03-18 21:09:04', '', '2021-01-13 23:50:35', null, '2024-03-18 21:09:04', '2025-07-12 06:21:20', false, 1);
INSERT INTO system_users (username, password, nickname, remark, dept_id, post_ids, email, mobile, sex, avatar, status, login_ip, login_date, creator, create_time, updater, update_time, password_update_time, deleted, tenant_id) VALUES ('test', '$2a$04$KhExCYl7lx6eWWZYKsibKOZ8IBJRyuNuCcEOLQ11RYhJKgHmlSwK.', '测试号', null, 107, '[1,2]', '111@qq.com', '15601691200', 1, '', 0, '0:0:0:0:0:0:0:1', '2024-03-26 07:11:35', '', '2021-01-21 02:13:53', null, '2024-03-26 07:11:35', '2025-07-12 06:21:20', false, 1);
INSERT INTO system_users (username, password, nickname, remark, dept_id, post_ids, email, mobile, sex, avatar, status, login_ip, login_date, creator, create_time, updater, update_time, password_update_time, deleted, tenant_id) VALUES ('admin107', '$2a$10$dYOOBKMO93v/.ReCqzyFg.o67Tqk.bbc2bhrpyBGkIw9aypCtr2pm', '芋艿', null, null, null, '', '15601691300', 0, '', 0, '', null, '1', '2022-02-20 22:59:33', '1', '2022-02-27 08:26:51', '2025-07-12 06:21:20', false, 118);
INSERT INTO system_users (username, password, nickname, remark, dept_id, post_ids, email, mobile, sex, avatar, status, login_ip, login_date, creator, create_time, updater, update_time, password_update_time, deleted, tenant_id) VALUES ('admin108', '$2a$10$y6mfvKoNYL1GXWak8nYwVOH.kCWqjactkzdoIDgiKl93WN3Ejg.Lu', '芋艿', null, null, null, '', '15601691300', 0, '', 0, '', null, '1', '2022-02-20 23:00:50', '1', '2022-02-27 08:26:53', '2025-07-12 06:21:20', false, 119);
INSERT INTO system_users (username, password, nickname, remark, dept_id, post_ids, email, mobile, sex, avatar, status, login_ip, login_date, creator, create_time, updater, update_time, password_update_time, deleted, tenant_id) VALUES ('admin109', '$2a$10$JAqvH0tEc0I7dfDVBI7zyuB4E3j.uH6daIjV53.vUS6PknFkDJkuK', '芋艿', null, null, null, '', '15601691300', 0, '', 0, '', null, '1', '2022-02-20 23:11:50', '1', '2022-02-27 08:26:56', '2025-07-12 06:21:20', false, 120);
INSERT INTO system_users (username, password, nickname, remark, dept_id, post_ids, email, mobile, sex, avatar, status, login_ip, login_date, creator, create_time, updater, update_time, password_update_time, deleted, tenant_id) VALUES ('admin110', '$2a$10$mRMIYLDtRHlf6.9ipiqH1.Z.bh/R9dO9d5iHiGYPigi6r5KOoR2Wm', '小王', null, null, null, '', '15601691300', 0, '', 0, '127.0.0.1', '2022-09-25 22:47:33', '1', '2022-02-22 00:56:14', null, '2022-09-25 22:47:33', '2025-07-12 06:21:20', false, 121);
INSERT INTO system_users (username, password, nickname, remark, dept_id, post_ids, email, mobile, sex, avatar, status, login_ip, login_date, creator, create_time, updater, update_time, password_update_time, deleted, tenant_id) VALUES ('test', '$2a$10$mRMIYLDtRHlf6.9ipiqH1.Z.bh/R9dO9d5iHiGYPigi6r5KOoR2Wm', '测试用户', null, null, '[]', '', '', 0, '', 0, '0:0:0:0:0:0:0:1', '2023-12-30 11:42:17', '110', '2022-02-23 13:14:33', null, '2023-12-30 11:42:17', '2025-07-12 06:21:20', false, 121);
INSERT INTO system_users (username, password, nickname, remark, dept_id, post_ids, email, mobile, sex, avatar, status, login_ip, login_date, creator, create_time, updater, update_time, password_update_time, deleted, tenant_id) VALUES ('newobject', '$2a$04$dB0z8Q819fJWz0hbaLe6B.VfHCjYgWx6LFfET5lyz3JwcqlyCkQ4C', '新对象', null, 100, '[]', '', '15601691235', 1, '', 0, '0:0:0:0:0:0:0:1', '2024-03-16 23:11:38', '1', '2022-02-23 19:08:03', null, '2024-03-16 23:11:38', '2025-07-12 06:21:20', false, 1);
INSERT INTO system_users (username, password, nickname, remark, dept_id, post_ids, email, mobile, sex, avatar, status, login_ip, login_date, creator, create_time, updater, update_time, password_update_time, deleted, tenant_id) VALUES ('aoteman', '$2a$10$0acJOIk2D25/oC87nyclE..0lzeu9DtQ/n3geP4fkun/zIVRhHJIO', '芋道', null, null, null, '', '15601691300', 0, '', 0, '127.0.0.1', '2022-03-19 18:38:51', '1', '2022-03-07 21:37:58', null, '2022-03-19 18:38:51', '2025-07-12 06:21:20', false, 122);
INSERT INTO system_users (username, password, nickname, remark, dept_id, post_ids, email, mobile, sex, avatar, status, login_ip, login_date, creator, create_time, updater, update_time, password_update_time, deleted, tenant_id) VALUES ('hrmgr', '$2a$10$TR4eybBioGRhBmDBWkqWLO6NIh3mzYa8KBKDDB5woiGYFVlRAi.fu', 'hr 小姐姐', null, null, '[5]', '', '15601691236', 1, '', 0, '0:0:0:0:0:0:0:1', '2024-03-24 22:21:05', '1', '2022-03-19 21:50:58', null, '2024-03-24 22:21:05', '2025-07-12 06:21:20', false, 1);
INSERT INTO system_users (username, password, nickname, remark, dept_id, post_ids, email, mobile, sex, avatar, status, login_ip, login_date, creator, create_time, updater, update_time, password_update_time, deleted, tenant_id) VALUES ('aotemane', '$2a$04$GcyP0Vyzb2F2Yni5PuIK9ueGxM0tkZGMtDwVRwrNbtMvorzbpNsV2', '阿呆', '11222', 102, '[1,2]', '7648@qq.com', '15601691229', 2, '', 0, '', null, '1', '2022-04-30 02:55:43', '1', '2024-04-04 09:37:14', '2025-07-12 06:21:20', false, 1);
INSERT INTO system_users (username, password, nickname, remark, dept_id, post_ids, email, mobile, sex, avatar, status, login_ip, login_date, creator, create_time, updater, update_time, password_update_time, deleted, tenant_id) VALUES ('admin123', '$2a$10$WI8Gg/lpZQIrOEZMHqka7OdFaD4Nx.B/qY8ZGTTUKrOJwaHFqibaC', '测试号', '1111', 100, '[2]', '', '15601691234', 1, '', 0, '', null, '1', '2022-07-09 17:40:26', '1', '2022-07-09 17:40:26', '2025-07-12 06:21:20', false, 1);
INSERT INTO system_users (username, password, nickname, remark, dept_id, post_ids, email, mobile, sex, avatar, status, login_ip, login_date, creator, create_time, updater, update_time, password_update_time, deleted, tenant_id) VALUES ('goudan', '$2a$04$OB1SuphCdiLVRpiYRKeqH.8NYS7UIp5vmIv1W7U4w6toiFeOAATVK', '狗蛋', null, 103, '[1]', '', '15601691239', 1, '', 0, '0:0:0:0:0:0:0:1', '2024-03-17 09:10:27', '1', '2022-07-09 17:44:43', '1', '2024-04-04 09:48:05', '2025-07-12 06:21:20', false, 1);
INSERT INTO system_users (username, password, nickname, remark, dept_id, post_ids, email, mobile, sex, avatar, status, login_ip, login_date, creator, create_time, updater, update_time, password_update_time, deleted, tenant_id) VALUES ('hh', '$2a$04$jyH9h6.gaw8mpOjPfHIpx.8as2Rzfcmdlj5rlJFwgCw4rsv/MTb2K', '呵呵', null, 100, '[]', '777@qq.com', '15601882312', 1, '', 0, '', null, '1', '2024-04-27 08:45:56', '1', '2024-04-27 08:45:56', '2025-07-12 06:21:20', false, 1);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1, '系统管理', '', 1, 10, 0, '/system', 'ep:tools', null, null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 01:04:23', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2, '基础设施', '', 1, 20, 0, '/infra', 'ep:monitor', null, null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2024-03-01 08:28:40', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (5, 'OA 示例', '', 1, 40, 1185, 'oa', 'fa:road', null, null, 0, true, true, true, 'admin', '2021-09-20 16:26:19', '1', '2024-02-29 12:38:13', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (100, '用户管理', 'system:user:list', 2, 1, 1, 'user', 'ep:avatar', 'system/user/index', 'SystemUser', 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 01:02:04', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (101, '角色管理', '', 2, 2, 1, 'role', 'ep:user', 'system/role/index', 'SystemRole', 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 01:03:28', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (102, '菜单管理', '', 2, 3, 1, 'menu', 'ep:menu', 'system/menu/index', 'SystemMenu', 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 01:03:50', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (103, '部门管理', '', 2, 4, 1, 'dept', 'fa:address-card', 'system/dept/index', 'SystemDept', 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 01:06:28', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (104, '岗位管理', '', 2, 5, 1, 'post', 'fa:address-book-o', 'system/post/index', 'SystemPost', 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 01:06:39', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (105, '字典管理', '', 2, 6, 1, 'dict', 'ep:collection', 'system/dict/index', 'SystemDictType', 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 01:07:12', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (106, '配置管理', '', 2, 8, 2, 'config', 'fa:connectdevelop', 'infra/config/index', 'InfraConfig', 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2024-04-23 00:02:45', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (107, '通知公告', '', 2, 4, 2739, 'notice', 'ep:takeaway-box', 'system/notice/index', 'SystemNotice', 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2024-04-22 23:56:17', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (108, '审计日志', '', 1, 9, 1, 'log', 'ep:document-copy', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 01:08:30', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (109, '令牌管理', '', 2, 2, 1261, 'token', 'fa:key', 'system/oauth2/token/index', 'SystemTokenClient', 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 01:13:48', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (110, '定时任务', '', 2, 7, 2, 'job', 'fa-solid:tasks', 'infra/job/index', 'InfraJob', 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 08:57:36', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (111, 'MySQL 监控', '', 2, 1, 2740, 'druid', 'fa-solid:box', 'infra/druid/index', 'InfraDruid', 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2025-05-11 17:19:11', true);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (112, 'Java 监控', '', 2, 3, 2740, 'admin-server', 'ep:coffee-cup', 'infra/server/index', 'InfraAdminServer', 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2024-04-23 00:06:57', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (113, 'Redis 监控', '', 2, 2, 2740, 'redis', 'fa:reddit-square', 'infra/redis/index', 'InfraRedis', 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2024-04-23 00:06:09', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (114, '表单构建', 'infra:build:list', 2, 2, 2, 'build', 'fa:wpforms', 'infra/build/index', 'InfraBuild', 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 08:51:35', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (115, '代码生成', 'infra:codegen:query', 2, 1, 2, 'codegen', 'ep:document-copy', 'infra/codegen/index', 'InfraCodegen', 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 08:51:06', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (116, 'API 接口', 'infra:swagger:list', 2, 3, 2, 'swagger', 'fa:fighter-jet', 'infra/swagger/index', 'InfraSwagger', 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2024-04-23 00:01:24', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (500, '操作日志', '', 2, 1, 108, 'operate-log', 'ep:position', 'system/operatelog/index', 'SystemOperateLog', 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 01:09:59', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (501, '登录日志', '', 2, 2, 108, 'login-log', 'ep:promotion', 'system/loginlog/index', 'SystemLoginLog', 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 01:10:29', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1001, '用户查询', 'system:user:query', 3, 1, 100, '', '#', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1002, '用户新增', 'system:user:create', 3, 2, 100, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1003, '用户修改', 'system:user:update', 3, 3, 100, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1004, '用户删除', 'system:user:delete', 3, 4, 100, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1005, '用户导出', 'system:user:export', 3, 5, 100, '', '#', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1006, '用户导入', 'system:user:import', 3, 6, 100, '', '#', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1007, '重置密码', 'system:user:update-password', 3, 7, 100, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1008, '角色查询', 'system:role:query', 3, 1, 101, '', '#', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1009, '角色新增', 'system:role:create', 3, 2, 101, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1010, '角色修改', 'system:role:update', 3, 3, 101, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1011, '角色删除', 'system:role:delete', 3, 4, 101, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1012, '角色导出', 'system:role:export', 3, 5, 101, '', '#', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1013, '菜单查询', 'system:menu:query', 3, 1, 102, '', '#', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1014, '菜单新增', 'system:menu:create', 3, 2, 102, '', '#', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1015, '菜单修改', 'system:menu:update', 3, 3, 102, '', '#', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1016, '菜单删除', 'system:menu:delete', 3, 4, 102, '', '#', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1017, '部门查询', 'system:dept:query', 3, 1, 103, '', '#', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1018, '部门新增', 'system:dept:create', 3, 2, 103, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1019, '部门修改', 'system:dept:update', 3, 3, 103, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1020, '部门删除', 'system:dept:delete', 3, 4, 103, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1021, '岗位查询', 'system:post:query', 3, 1, 104, '', '#', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1022, '岗位新增', 'system:post:create', 3, 2, 104, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1023, '岗位修改', 'system:post:update', 3, 3, 104, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1024, '岗位删除', 'system:post:delete', 3, 4, 104, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1025, '岗位导出', 'system:post:export', 3, 5, 104, '', '#', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1026, '字典查询', 'system:dict:query', 3, 1, 105, '#', '#', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1027, '字典新增', 'system:dict:create', 3, 2, 105, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1028, '字典修改', 'system:dict:update', 3, 3, 105, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1029, '字典删除', 'system:dict:delete', 3, 4, 105, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1030, '字典导出', 'system:dict:export', 3, 5, 105, '#', '#', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1031, '配置查询', 'infra:config:query', 3, 1, 106, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1032, '配置新增', 'infra:config:create', 3, 2, 106, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1033, '配置修改', 'infra:config:update', 3, 3, 106, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1034, '配置删除', 'infra:config:delete', 3, 4, 106, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1035, '配置导出', 'infra:config:export', 3, 5, 106, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1036, '公告查询', 'system:notice:query', 3, 1, 107, '#', '#', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1037, '公告新增', 'system:notice:create', 3, 2, 107, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1038, '公告修改', 'system:notice:update', 3, 3, 107, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1039, '公告删除', 'system:notice:delete', 3, 4, 107, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1040, '操作查询', 'system:operate-log:query', 3, 1, 500, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1042, '日志导出', 'system:operate-log:export', 3, 2, 500, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1043, '登录查询', 'system:login-log:query', 3, 1, 501, '#', '#', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1045, '日志导出', 'system:login-log:export', 3, 3, 501, '#', '#', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1046, '令牌列表', 'system:oauth2-token:page', 3, 1, 109, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-05-09 23:54:42', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1048, '令牌删除', 'system:oauth2-token:delete', 3, 2, 109, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-05-09 23:54:53', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1050, '任务新增', 'infra:job:create', 3, 2, 110, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1051, '任务修改', 'infra:job:update', 3, 3, 110, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1052, '任务删除', 'infra:job:delete', 3, 4, 110, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1053, '状态修改', 'infra:job:update', 3, 5, 110, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1054, '任务导出', 'infra:job:export', 3, 7, 110, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1056, '生成修改', 'infra:codegen:update', 3, 2, 115, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1057, '生成删除', 'infra:codegen:delete', 3, 3, 115, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1058, '导入代码', 'infra:codegen:create', 3, 2, 115, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1059, '预览代码', 'infra:codegen:preview', 3, 4, 115, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1060, '生成代码', 'infra:codegen:download', 3, 5, 115, '', '', '', null, 0, true, true, true, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1063, '设置角色菜单权限', 'system:permission:assign-role-menu', 3, 6, 101, '', '', '', null, 0, true, true, true, '', '2021-01-06 17:53:44', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1064, '设置角色数据权限', 'system:permission:assign-role-data-scope', 3, 7, 101, '', '', '', null, 0, true, true, true, '', '2021-01-06 17:56:31', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1065, '设置用户角色', 'system:permission:assign-user-role', 3, 8, 101, '', '', '', null, 0, true, true, true, '', '2021-01-07 10:23:28', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1066, '获得 Redis 监控信息', 'infra:redis:get-monitor-info', 3, 1, 113, '', '', '', null, 0, true, true, true, '', '2021-01-26 01:02:31', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1067, '获得 Redis Key 列表', 'infra:redis:get-key-list', 3, 2, 113, '', '', '', null, 0, true, true, true, '', '2021-01-26 01:02:52', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1070, '代码生成案例', '', 1, 1, 2, 'demo', 'ep:aim', 'infra/testDemo/index', null, 0, true, true, true, '', '2021-02-06 12:42:49', '1', '2023-11-15 23:45:53', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1075, '任务触发', 'infra:job:trigger', 3, 8, 110, '', '', '', null, 0, true, true, true, '', '2021-02-07 13:03:10', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1077, '链路追踪', '', 2, 4, 2740, 'skywalking', 'fa:eye', 'infra/skywalking/index', 'InfraSkyWalking', 0, true, true, true, '', '2021-02-08 20:41:31', '1', '2024-04-23 00:07:15', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1078, '访问日志', '', 2, 1, 1083, 'api-access-log', 'ep:place', 'infra/apiAccessLog/index', 'InfraApiAccessLog', 0, true, true, true, '', '2021-02-26 01:32:59', '1', '2024-02-29 08:54:57', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1082, '日志导出', 'infra:api-access-log:export', 3, 2, 1078, '', '', '', null, 0, true, true, true, '', '2021-02-26 01:32:59', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1083, 'API 日志', '', 2, 4, 2, 'log', 'fa:tasks', null, null, 0, true, true, true, '', '2021-02-26 02:18:24', '1', '2024-04-22 23:58:36', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1084, '错误日志', 'infra:api-error-log:query', 2, 2, 1083, 'api-error-log', 'ep:warning-filled', 'infra/apiErrorLog/index', 'InfraApiErrorLog', 0, true, true, true, '', '2021-02-26 07:53:20', '1', '2024-02-29 08:55:17', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1085, '日志处理', 'infra:api-error-log:update-status', 3, 2, 1084, '', '', '', null, 0, true, true, true, '', '2021-02-26 07:53:20', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1086, '日志导出', 'infra:api-error-log:export', 3, 3, 1084, '', '', '', null, 0, true, true, true, '', '2021-02-26 07:53:20', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1087, '任务查询', 'infra:job:query', 3, 1, 110, '', '', '', null, 0, true, true, true, '1', '2021-03-10 01:26:19', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1088, '日志查询', 'infra:api-access-log:query', 3, 1, 1078, '', '', '', null, 0, true, true, true, '1', '2021-03-10 01:28:04', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1089, '日志查询', 'infra:api-error-log:query', 3, 1, 1084, '', '', '', null, 0, true, true, true, '1', '2021-03-10 01:29:09', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1090, '文件列表', '', 2, 5, 1243, 'file', 'ep:upload-filled', 'infra/file/index', 'InfraFile', 0, true, true, true, '', '2021-03-12 20:16:20', '1', '2024-02-29 08:53:02', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1091, '文件查询', 'infra:file:query', 3, 1, 1090, '', '', '', null, 0, true, true, true, '', '2021-03-12 20:16:20', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1092, '文件删除', 'infra:file:delete', 3, 4, 1090, '', '', '', null, 0, true, true, true, '', '2021-03-12 20:16:20', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1093, '短信管理', '', 1, 1, 2739, 'sms', 'ep:message', null, null, 0, true, true, true, '1', '2021-04-05 01:10:16', '1', '2024-04-22 23:56:03', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1094, '短信渠道', '', 2, 0, 1093, 'sms-channel', 'fa:stack-exchange', 'system/sms/channel/index', 'SystemSmsChannel', 0, true, true, true, '', '2021-04-01 11:07:15', '1', '2024-02-29 01:15:54', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1095, '短信渠道查询', 'system:sms-channel:query', 3, 1, 1094, '', '', '', null, 0, true, true, true, '', '2021-04-01 11:07:15', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1096, '短信渠道创建', 'system:sms-channel:create', 3, 2, 1094, '', '', '', null, 0, true, true, true, '', '2021-04-01 11:07:15', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1097, '短信渠道更新', 'system:sms-channel:update', 3, 3, 1094, '', '', '', null, 0, true, true, true, '', '2021-04-01 11:07:15', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1098, '短信渠道删除', 'system:sms-channel:delete', 3, 4, 1094, '', '', '', null, 0, true, true, true, '', '2021-04-01 11:07:15', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1100, '短信模板', '', 2, 1, 1093, 'sms-template', 'ep:connection', 'system/sms/template/index', 'SystemSmsTemplate', 0, true, true, true, '', '2021-04-01 17:35:17', '1', '2024-02-29 01:16:18', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1101, '短信模板查询', 'system:sms-template:query', 3, 1, 1100, '', '', '', null, 0, true, true, true, '', '2021-04-01 17:35:17', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1102, '短信模板创建', 'system:sms-template:create', 3, 2, 1100, '', '', '', null, 0, true, true, true, '', '2021-04-01 17:35:17', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1103, '短信模板更新', 'system:sms-template:update', 3, 3, 1100, '', '', '', null, 0, true, true, true, '', '2021-04-01 17:35:17', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1104, '短信模板删除', 'system:sms-template:delete', 3, 4, 1100, '', '', '', null, 0, true, true, true, '', '2021-04-01 17:35:17', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1105, '短信模板导出', 'system:sms-template:export', 3, 5, 1100, '', '', '', null, 0, true, true, true, '', '2021-04-01 17:35:17', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1106, '发送测试短信', 'system:sms-template:send-sms', 3, 6, 1100, '', '', '', null, 0, true, true, true, '1', '2021-04-11 00:26:40', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1107, '短信日志', '', 2, 2, 1093, 'sms-log', 'fa:edit', 'system/sms/log/index', 'SystemSmsLog', 0, true, true, true, '', '2021-04-11 08:37:05', '1', '2024-02-29 08:49:02', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1108, '短信日志查询', 'system:sms-log:query', 3, 1, 1107, '', '', '', null, 0, true, true, true, '', '2021-04-11 08:37:05', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1109, '短信日志导出', 'system:sms-log:export', 3, 5, 1107, '', '', '', null, 0, true, true, true, '', '2021-04-11 08:37:05', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1117, '支付管理', '', 1, 30, 0, '/pay', 'ep:money', null, null, 1, true, true, true, '1', '2021-12-25 16:43:41', '1', '2025-05-11 16:07:05', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1118, '请假查询', '', 2, 0, 5, 'leave', 'fa:leanpub', 'bpm/oa/leave/index', 'BpmOALeave', 0, true, true, true, '', '2021-09-20 08:51:03', '1', '2024-02-29 12:38:21', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1119, '请假申请查询', 'bpm:oa-leave:query', 3, 1, 1118, '', '', '', null, 0, true, true, true, '', '2021-09-20 08:51:03', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1120, '请假申请创建', 'bpm:oa-leave:create', 3, 2, 1118, '', '', '', null, 0, true, true, true, '', '2021-09-20 08:51:03', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1126, '应用信息', '', 2, 1, 1117, 'app', 'fa:apple', 'pay/app/index', 'PayApp', 0, true, true, true, '', '2021-11-10 01:13:30', '1', '2024-02-29 08:59:55', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1127, '支付应用信息查询', 'pay:app:query', 3, 1, 1126, '', '', '', null, 0, true, true, true, '', '2021-11-10 01:13:31', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1128, '支付应用信息创建', 'pay:app:create', 3, 2, 1126, '', '', '', null, 0, true, true, true, '', '2021-11-10 01:13:31', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1129, '支付应用信息更新', 'pay:app:update', 3, 3, 1126, '', '', '', null, 0, true, true, true, '', '2021-11-10 01:13:31', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1130, '支付应用信息删除', 'pay:app:delete', 3, 4, 1126, '', '', '', null, 0, true, true, true, '', '2021-11-10 01:13:31', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1132, '秘钥解析', 'pay:channel:parsing', 3, 6, 1129, '', '', '', null, 0, true, true, true, '1', '2021-11-08 15:15:47', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1133, '支付商户信息查询', 'pay:merchant:query', 3, 1, 1132, '', '', '', null, 0, true, true, true, '', '2021-11-10 01:13:41', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1134, '支付商户信息创建', 'pay:merchant:create', 3, 2, 1132, '', '', '', null, 0, true, true, true, '', '2021-11-10 01:13:41', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1135, '支付商户信息更新', 'pay:merchant:update', 3, 3, 1132, '', '', '', null, 0, true, true, true, '', '2021-11-10 01:13:41', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1136, '支付商户信息删除', 'pay:merchant:delete', 3, 4, 1132, '', '', '', null, 0, true, true, true, '', '2021-11-10 01:13:41', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1137, '支付商户信息导出', 'pay:merchant:export', 3, 5, 1132, '', '', '', null, 0, true, true, true, '', '2021-11-10 01:13:41', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1138, '租户列表', '', 2, 0, 1224, 'list', 'ep:house', 'system/tenant/index', 'SystemTenant', 0, true, true, true, '', '2021-12-14 12:31:43', '1', '2024-02-29 01:01:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1139, '租户查询', 'system:tenant:query', 3, 1, 1138, '', '', '', null, 0, true, true, true, '', '2021-12-14 12:31:44', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1140, '租户创建', 'system:tenant:create', 3, 2, 1138, '', '', '', null, 0, true, true, true, '', '2021-12-14 12:31:44', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1141, '租户更新', 'system:tenant:update', 3, 3, 1138, '', '', '', null, 0, true, true, true, '', '2021-12-14 12:31:44', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1142, '租户删除', 'system:tenant:delete', 3, 4, 1138, '', '', '', null, 0, true, true, true, '', '2021-12-14 12:31:44', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1143, '租户导出', 'system:tenant:export', 3, 5, 1138, '', '', '', null, 0, true, true, true, '', '2021-12-14 12:31:44', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1150, '秘钥解析', '', 3, 6, 1129, '', '', '', null, 0, true, true, true, '1', '2021-11-08 15:15:47', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1161, '退款订单', '', 2, 3, 1117, 'refund', 'fa:registered', 'pay/refund/index', 'PayRefund', 0, true, true, true, '', '2021-12-25 08:29:07', '1', '2024-02-29 08:59:20', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1162, '退款订单查询', 'pay:refund:query', 3, 1, 1161, '', '', '', null, 0, true, true, true, '', '2021-12-25 08:29:07', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1163, '退款订单创建', 'pay:refund:create', 3, 2, 1161, '', '', '', null, 0, true, true, true, '', '2021-12-25 08:29:07', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1164, '退款订单更新', 'pay:refund:update', 3, 3, 1161, '', '', '', null, 0, true, true, true, '', '2021-12-25 08:29:07', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1165, '退款订单删除', 'pay:refund:delete', 3, 4, 1161, '', '', '', null, 0, true, true, true, '', '2021-12-25 08:29:07', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1166, '退款订单导出', 'pay:refund:export', 3, 5, 1161, '', '', '', null, 0, true, true, true, '', '2021-12-25 08:29:07', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1173, '支付订单', '', 2, 2, 1117, 'order', 'fa:cc-paypal', 'pay/order/index', 'PayOrder', 0, true, true, true, '', '2021-12-25 08:49:43', '1', '2024-02-29 08:59:43', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1174, '支付订单查询', 'pay:order:query', 3, 1, 1173, '', '', '', null, 0, true, true, true, '', '2021-12-25 08:49:43', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1175, '支付订单创建', 'pay:order:create', 3, 2, 1173, '', '', '', null, 0, true, true, true, '', '2021-12-25 08:49:43', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1176, '支付订单更新', 'pay:order:update', 3, 3, 1173, '', '', '', null, 0, true, true, true, '', '2021-12-25 08:49:43', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1177, '支付订单删除', 'pay:order:delete', 3, 4, 1173, '', '', '', null, 0, true, true, true, '', '2021-12-25 08:49:43', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1178, '支付订单导出', 'pay:order:export', 3, 5, 1173, '', '', '', null, 0, true, true, true, '', '2021-12-25 08:49:43', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1185, '工作流程', '', 1, 50, 0, '/bpm', 'fa:medium', null, null, 0, true, true, true, '1', '2021-12-30 20:26:36', '140', '2025-05-11 17:02:18', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1186, '流程管理', '', 1, 10, 1185, 'manager', 'fa:dedent', null, null, 0, true, true, true, '1', '2021-12-30 20:28:30', '1', '2024-02-29 12:36:02', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1187, '流程表单', '', 2, 2, 1186, 'form', 'fa:hdd-o', 'bpm/form/index', 'BpmForm', 0, true, true, true, '', '2021-12-30 12:38:22', '1', '2024-03-19 12:25:25', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1188, '表单查询', 'bpm:form:query', 3, 1, 1187, '', '', '', null, 0, true, true, true, '', '2021-12-30 12:38:22', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1189, '表单创建', 'bpm:form:create', 3, 2, 1187, '', '', '', null, 0, true, true, true, '', '2021-12-30 12:38:22', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1190, '表单更新', 'bpm:form:update', 3, 3, 1187, '', '', '', null, 0, true, true, true, '', '2021-12-30 12:38:22', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1191, '表单删除', 'bpm:form:delete', 3, 4, 1187, '', '', '', null, 0, true, true, true, '', '2021-12-30 12:38:22', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1192, '表单导出', 'bpm:form:export', 3, 5, 1187, '', '', '', null, 0, true, true, true, '', '2021-12-30 12:38:22', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1193, '流程模型', '', 2, 1, 1186, 'model', 'fa-solid:project-diagram', 'bpm/model/index', 'BpmModel', 0, true, true, true, '1', '2021-12-31 23:24:58', '1', '2024-03-19 12:25:19', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1194, '模型查询', 'bpm:model:query', 3, 1, 1193, '', '', '', null, 0, true, true, true, '1', '2022-01-03 19:01:10', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1195, '模型创建', 'bpm:model:create', 3, 2, 1193, '', '', '', null, 0, true, true, true, '1', '2022-01-03 19:01:24', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1196, '模型导入', 'bpm:model:import', 3, 3, 1193, '', '', '', null, 0, true, true, true, '1', '2022-01-03 19:01:35', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1197, '模型更新', 'bpm:model:update', 3, 4, 1193, '', '', '', null, 0, true, true, true, '1', '2022-01-03 19:02:28', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1198, '模型删除', 'bpm:model:delete', 3, 5, 1193, '', '', '', null, 0, true, true, true, '1', '2022-01-03 19:02:43', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1199, '模型发布', 'bpm:model:deploy', 3, 6, 1193, '', '', '', null, 0, true, true, true, '1', '2022-01-03 19:03:24', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1200, '审批中心', '', 2, 20, 1185, 'task', 'fa:tasks', null, null, 0, true, true, true, '1', '2022-01-07 23:51:48', '1', '2024-03-21 00:33:15', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1201, '我的流程', '', 2, 1, 1200, 'my', 'fa-solid:book', 'bpm/processInstance/index', 'BpmProcessInstanceMy', 0, true, true, true, '', '2022-01-07 15:53:44', '1', '2024-03-21 23:52:12', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1202, '流程实例的查询', 'bpm:process-instance:query', 3, 1, 1201, '', '', '', null, 0, true, true, true, '', '2022-01-07 15:53:44', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1207, '待办任务', '', 2, 10, 1200, 'todo', 'fa:slack', 'bpm/task/todo/index', 'BpmTodoTask', 0, true, true, true, '1', '2022-01-08 10:33:37', '1', '2024-02-29 12:37:39', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1208, '已办任务', '', 2, 20, 1200, 'done', 'fa:delicious', 'bpm/task/done/index', 'BpmDoneTask', 0, true, true, true, '1', '2022-01-08 10:34:13', '1', '2024-02-29 12:37:54', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1209, '用户分组', '', 2, 4, 1186, 'user-group', 'fa:user-secret', 'bpm/group/index', 'BpmUserGroup', 0, true, true, true, '', '2022-01-14 02:14:20', '1', '2024-03-21 23:55:29', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1210, '用户组查询', 'bpm:user-group:query', 3, 1, 1209, '', '', '', null, 0, true, true, true, '', '2022-01-14 02:14:20', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1211, '用户组创建', 'bpm:user-group:create', 3, 2, 1209, '', '', '', null, 0, true, true, true, '', '2022-01-14 02:14:20', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1212, '用户组更新', 'bpm:user-group:update', 3, 3, 1209, '', '', '', null, 0, true, true, true, '', '2022-01-14 02:14:20', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1213, '用户组删除', 'bpm:user-group:delete', 3, 4, 1209, '', '', '', null, 0, true, true, true, '', '2022-01-14 02:14:20', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1215, '流程定义查询', 'bpm:process-definition:query', 3, 10, 1193, '', '', '', null, 0, true, true, true, '1', '2022-01-23 00:21:43', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1216, '流程任务分配规则查询', 'bpm:task-assign-rule:query', 3, 20, 1193, '', '', '', null, 0, true, true, true, '1', '2022-01-23 00:26:53', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1217, '流程任务分配规则创建', 'bpm:task-assign-rule:create', 3, 21, 1193, '', '', '', null, 0, true, true, true, '1', '2022-01-23 00:28:15', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1218, '流程任务分配规则更新', 'bpm:task-assign-rule:update', 3, 22, 1193, '', '', '', null, 0, true, true, true, '1', '2022-01-23 00:28:41', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1219, '流程实例的创建', 'bpm:process-instance:create', 3, 2, 1201, '', '', '', null, 0, true, true, true, '1', '2022-01-23 00:36:15', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1220, '流程实例的取消', 'bpm:process-instance:cancel', 3, 3, 1201, '', '', '', null, 0, true, true, true, '1', '2022-01-23 00:36:33', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1221, '流程任务的查询', 'bpm:task:query', 3, 1, 1207, '', '', '', null, 0, true, true, true, '1', '2022-01-23 00:38:52', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1222, '流程任务的更新', 'bpm:task:update', 3, 2, 1207, '', '', '', null, 0, true, true, true, '1', '2022-01-23 00:39:24', '1', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1224, '租户管理', '', 2, 0, 1, 'tenant', 'fa-solid:house-user', null, null, 0, true, true, true, '1', '2022-02-20 01:41:13', '1', '2025-05-11 17:04:18', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1225, '租户套餐', '', 2, 0, 1224, 'package', 'fa:bars', 'system/tenantPackage/index', 'SystemTenantPackage', 0, true, true, true, '', '2022-02-19 17:44:06', '1', '2024-02-29 01:01:43', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1226, '租户套餐查询', 'system:tenant-package:query', 3, 1, 1225, '', '', '', null, 0, true, true, true, '', '2022-02-19 17:44:06', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1227, '租户套餐创建', 'system:tenant-package:create', 3, 2, 1225, '', '', '', null, 0, true, true, true, '', '2022-02-19 17:44:06', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1228, '租户套餐更新', 'system:tenant-package:update', 3, 3, 1225, '', '', '', null, 0, true, true, true, '', '2022-02-19 17:44:06', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1229, '租户套餐删除', 'system:tenant-package:delete', 3, 4, 1225, '', '', '', null, 0, true, true, true, '', '2022-02-19 17:44:06', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1237, '文件配置', '', 2, 0, 1243, 'file-config', 'fa-solid:file-signature', 'infra/fileConfig/index', 'InfraFileConfig', 0, true, true, true, '', '2022-03-15 14:35:28', '1', '2024-02-29 08:52:54', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1238, '文件配置查询', 'infra:file-config:query', 3, 1, 1237, '', '', '', null, 0, true, true, true, '', '2022-03-15 14:35:28', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1239, '文件配置创建', 'infra:file-config:create', 3, 2, 1237, '', '', '', null, 0, true, true, true, '', '2022-03-15 14:35:28', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1240, '文件配置更新', 'infra:file-config:update', 3, 3, 1237, '', '', '', null, 0, true, true, true, '', '2022-03-15 14:35:28', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1241, '文件配置删除', 'infra:file-config:delete', 3, 4, 1237, '', '', '', null, 0, true, true, true, '', '2022-03-15 14:35:28', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1242, '文件配置导出', 'infra:file-config:export', 3, 5, 1237, '', '', '', null, 0, true, true, true, '', '2022-03-15 14:35:28', '', '2022-04-20 17:03:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1243, '文件管理', '', 2, 6, 2, 'file', 'ep:files', null, '', 0, true, true, true, '1', '2022-03-16 23:47:40', '1', '2024-04-23 00:02:11', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1254, '作者动态', '', 1, 0, 0, 'https://www.iocoder.cn', 'ep:avatar', null, null, 0, true, true, true, '1', '2022-04-23 01:03:15', '1', '2025-05-11 16:05:40', true);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1255, '数据源配置', '', 2, 1, 2, 'data-source-config', 'ep:data-analysis', 'infra/dataSourceConfig/index', 'InfraDataSourceConfig', 0, true, true, true, '', '2022-04-27 14:37:32', '1', '2024-02-29 08:51:25', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1256, '数据源配置查询', 'infra:data-source-config:query', 3, 1, 1255, '', '', '', null, 0, true, true, true, '', '2022-04-27 14:37:32', '', '2022-04-27 14:37:32', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1257, '数据源配置创建', 'infra:data-source-config:create', 3, 2, 1255, '', '', '', null, 0, true, true, true, '', '2022-04-27 14:37:32', '', '2022-04-27 14:37:32', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1258, '数据源配置更新', 'infra:data-source-config:update', 3, 3, 1255, '', '', '', null, 0, true, true, true, '', '2022-04-27 14:37:32', '', '2022-04-27 14:37:32', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1259, '数据源配置删除', 'infra:data-source-config:delete', 3, 4, 1255, '', '', '', null, 0, true, true, true, '', '2022-04-27 14:37:32', '', '2022-04-27 14:37:32', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1260, '数据源配置导出', 'infra:data-source-config:export', 3, 5, 1255, '', '', '', null, 0, true, true, true, '', '2022-04-27 14:37:32', '', '2022-04-27 14:37:32', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1261, 'OAuth 2.0', '', 2, 10, 1, 'oauth2', 'fa:dashcube', null, null, 0, true, true, true, '1', '2022-05-09 23:38:17', '1', '2024-02-29 01:12:08', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1263, '应用管理', '', 2, 0, 1261, 'oauth2/application', 'fa:hdd-o', 'system/oauth2/client/index', 'SystemOAuth2Client', 0, true, true, true, '', '2022-05-10 16:26:33', '1', '2024-02-29 01:13:14', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1264, '客户端查询', 'system:oauth2-client:query', 3, 1, 1263, '', '', '', null, 0, true, true, true, '', '2022-05-10 16:26:33', '1', '2022-05-11 00:31:06', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1265, '客户端创建', 'system:oauth2-client:create', 3, 2, 1263, '', '', '', null, 0, true, true, true, '', '2022-05-10 16:26:33', '1', '2022-05-11 00:31:23', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1266, '客户端更新', 'system:oauth2-client:update', 3, 3, 1263, '', '', '', null, 0, true, true, true, '', '2022-05-10 16:26:33', '1', '2022-05-11 00:31:28', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1267, '客户端删除', 'system:oauth2-client:delete', 3, 4, 1263, '', '', '', null, 0, true, true, true, '', '2022-05-10 16:26:33', '1', '2022-05-11 00:31:33', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1281, '报表管理', '', 2, 40, 0, '/report', 'ep:pie-chart', null, null, 0, true, true, true, '1', '2022-07-10 20:22:15', '1', '2024-02-29 12:33:03', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (1282, '报表设计器', '', 2, 1, 1281, 'jimu-report', 'ep:trend-charts', 'report/jmreport/index', 'GoView', 1, true, true, true, '1', '2022-07-10 20:26:36', '1', '2025-05-11 16:07:49', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2000, '商品中心', '', 1, 60, 2362, 'product', 'fa:product-hunt', null, null, 0, true, true, true, '', '2022-07-29 15:53:53', '1', '2023-09-30 11:52:36', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2002, '商品分类', '', 2, 2, 2000, 'category', 'ep:cellphone', 'mall/product/category/index', 'ProductCategory', 0, true, true, true, '', '2022-07-29 15:53:53', '1', '2023-08-21 10:27:15', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2003, '分类查询', 'product:category:query', 3, 1, 2002, '', '', '', null, 0, true, true, true, '', '2022-07-29 15:53:53', '', '2022-07-29 15:53:53', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2004, '分类创建', 'product:category:create', 3, 2, 2002, '', '', '', null, 0, true, true, true, '', '2022-07-29 15:53:53', '', '2022-07-29 15:53:53', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2005, '分类更新', 'product:category:update', 3, 3, 2002, '', '', '', null, 0, true, true, true, '', '2022-07-29 15:53:53', '', '2022-07-29 15:53:53', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2006, '分类删除', 'product:category:delete', 3, 4, 2002, '', '', '', null, 0, true, true, true, '', '2022-07-29 15:53:53', '', '2022-07-29 15:53:53', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2008, '商品品牌', '', 2, 3, 2000, 'brand', 'ep:chicken', 'mall/product/brand/index', 'ProductBrand', 0, true, true, true, '', '2022-07-30 13:52:44', '1', '2023-08-21 10:27:28', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2009, '品牌查询', 'product:brand:query', 3, 1, 2008, '', '', '', null, 0, true, true, true, '', '2022-07-30 13:52:44', '', '2022-07-30 13:52:44', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2010, '品牌创建', 'product:brand:create', 3, 2, 2008, '', '', '', null, 0, true, true, true, '', '2022-07-30 13:52:44', '', '2022-07-30 13:52:44', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2011, '品牌更新', 'product:brand:update', 3, 3, 2008, '', '', '', null, 0, true, true, true, '', '2022-07-30 13:52:44', '', '2022-07-30 13:52:44', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2012, '品牌删除', 'product:brand:delete', 3, 4, 2008, '', '', '', null, 0, true, true, true, '', '2022-07-30 13:52:44', '', '2022-07-30 13:52:44', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2014, '商品列表', '', 2, 1, 2000, 'spu', 'ep:apple', 'mall/product/spu/index', 'ProductSpu', 0, true, true, true, '', '2022-07-30 14:22:58', '1', '2023-08-21 10:27:01', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2015, '商品查询', 'product:spu:query', 3, 1, 2014, '', '', '', null, 0, true, true, true, '', '2022-07-30 14:22:58', '', '2022-07-30 14:22:58', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2016, '商品创建', 'product:spu:create', 3, 2, 2014, '', '', '', null, 0, true, true, true, '', '2022-07-30 14:22:58', '', '2022-07-30 14:22:58', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2017, '商品更新', 'product:spu:update', 3, 3, 2014, '', '', '', null, 0, true, true, true, '', '2022-07-30 14:22:58', '', '2022-07-30 14:22:58', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2018, '商品删除', 'product:spu:delete', 3, 4, 2014, '', '', '', null, 0, true, true, true, '', '2022-07-30 14:22:58', '', '2022-07-30 14:22:58', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2019, '商品属性', '', 2, 4, 2000, 'property', 'ep:cold-drink', 'mall/product/property/index', 'ProductProperty', 0, true, true, true, '', '2022-08-01 14:55:35', '1', '2023-08-26 11:01:05', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2020, '规格查询', 'product:property:query', 3, 1, 2019, '', '', '', null, 0, true, true, true, '', '2022-08-01 14:55:35', '', '2022-12-12 20:26:24', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2021, '规格创建', 'product:property:create', 3, 2, 2019, '', '', '', null, 0, true, true, true, '', '2022-08-01 14:55:35', '', '2022-12-12 20:26:30', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2022, '规格更新', 'product:property:update', 3, 3, 2019, '', '', '', null, 0, true, true, true, '', '2022-08-01 14:55:35', '', '2022-12-12 20:26:33', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2023, '规格删除', 'product:property:delete', 3, 4, 2019, '', '', '', null, 0, true, true, true, '', '2022-08-01 14:55:35', '', '2022-12-12 20:26:37', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2025, 'Banner', '', 2, 100, 2387, 'banner', 'fa:bandcamp', 'mall/promotion/banner/index', null, 0, true, true, true, '', '2022-08-01 14:56:14', '1', '2023-10-24 20:20:06', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2026, 'Banner查询', 'promotion:banner:query', 3, 1, 2025, '', '', '', '', 0, true, true, true, '', '2022-08-01 14:56:14', '1', '2023-10-24 20:20:18', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2027, 'Banner创建', 'promotion:banner:create', 3, 2, 2025, '', '', '', '', 0, true, true, true, '', '2022-08-01 14:56:14', '1', '2023-10-24 20:20:23', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2028, 'Banner更新', 'promotion:banner:update', 3, 3, 2025, '', '', '', '', 0, true, true, true, '', '2022-08-01 14:56:14', '1', '2023-10-24 20:20:28', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2029, 'Banner删除', 'promotion:banner:delete', 3, 4, 2025, '', '', '', '', 0, true, true, true, '', '2022-08-01 14:56:14', '1', '2023-10-24 20:20:36', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2030, '营销中心', '', 1, 70, 2362, 'promotion', 'ep:present', null, null, 0, true, true, true, '1', '2022-10-31 21:25:09', '1', '2023-09-30 11:54:27', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2032, '优惠劵列表', '', 2, 1, 2365, 'template', 'ep:discount', 'mall/promotion/coupon/template/index', 'PromotionCouponTemplate', 0, true, true, true, '', '2022-10-31 22:27:14', '1', '2023-10-03 12:40:06', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2033, '优惠劵模板查询', 'promotion:coupon-template:query', 3, 1, 2032, '', '', '', null, 0, true, true, true, '', '2022-10-31 22:27:14', '', '2022-10-31 22:27:14', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2034, '优惠劵模板创建', 'promotion:coupon-template:create', 3, 2, 2032, '', '', '', null, 0, true, true, true, '', '2022-10-31 22:27:14', '', '2022-10-31 22:27:14', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2035, '优惠劵模板更新', 'promotion:coupon-template:update', 3, 3, 2032, '', '', '', null, 0, true, true, true, '', '2022-10-31 22:27:14', '', '2022-10-31 22:27:14', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2036, '优惠劵模板删除', 'promotion:coupon-template:delete', 3, 4, 2032, '', '', '', null, 0, true, true, true, '', '2022-10-31 22:27:14', '', '2022-10-31 22:27:14', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2038, '领取记录', '', 2, 2, 2365, 'list', 'ep:collection-tag', 'mall/promotion/coupon/index', 'PromotionCoupon', 0, true, true, true, '', '2022-11-03 23:21:31', '1', '2023-10-03 12:55:30', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2039, '优惠劵查询', 'promotion:coupon:query', 3, 1, 2038, '', '', '', null, 0, true, true, true, '', '2022-11-03 23:21:31', '', '2022-11-03 23:21:31', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2040, '优惠劵删除', 'promotion:coupon:delete', 3, 4, 2038, '', '', '', null, 0, true, true, true, '', '2022-11-03 23:21:31', '', '2022-11-03 23:21:31', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2041, '满减送', '', 2, 10, 2390, 'reward-activity', 'ep:goblet-square-full', 'mall/promotion/rewardActivity/index', 'PromotionRewardActivity', 0, true, true, true, '', '2022-11-04 23:47:49', '1', '2023-10-21 19:24:46', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2042, '满减送活动查询', 'promotion:reward-activity:query', 3, 1, 2041, '', '', '', null, 0, true, true, true, '', '2022-11-04 23:47:49', '', '2022-11-04 23:47:49', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2043, '满减送活动创建', 'promotion:reward-activity:create', 3, 2, 2041, '', '', '', null, 0, true, true, true, '', '2022-11-04 23:47:49', '', '2022-11-04 23:47:49', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2044, '满减送活动更新', 'promotion:reward-activity:update', 3, 3, 2041, '', '', '', null, 0, true, true, true, '', '2022-11-04 23:47:50', '', '2022-11-04 23:47:50', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2045, '满减送活动删除', 'promotion:reward-activity:delete', 3, 4, 2041, '', '', '', null, 0, true, true, true, '', '2022-11-04 23:47:50', '', '2022-11-04 23:47:50', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2046, '满减送活动关闭', 'promotion:reward-activity:close', 3, 5, 2041, '', '', '', null, 0, true, true, true, '1', '2022-11-05 10:42:53', '1', '2022-11-05 10:42:53', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2047, '限时折扣', '', 2, 7, 2390, 'discount-activity', 'ep:timer', 'mall/promotion/discountActivity/index', 'PromotionDiscountActivity', 0, true, true, true, '', '2022-11-05 17:12:15', '1', '2023-10-21 19:24:21', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2048, '限时折扣活动查询', 'promotion:discount-activity:query', 3, 1, 2047, '', '', '', null, 0, true, true, true, '', '2022-11-05 17:12:15', '', '2022-11-05 17:12:15', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2049, '限时折扣活动创建', 'promotion:discount-activity:create', 3, 2, 2047, '', '', '', null, 0, true, true, true, '', '2022-11-05 17:12:15', '', '2022-11-05 17:12:15', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2050, '限时折扣活动更新', 'promotion:discount-activity:update', 3, 3, 2047, '', '', '', null, 0, true, true, true, '', '2022-11-05 17:12:16', '', '2022-11-05 17:12:16', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2051, '限时折扣活动删除', 'promotion:discount-activity:delete', 3, 4, 2047, '', '', '', null, 0, true, true, true, '', '2022-11-05 17:12:16', '', '2022-11-05 17:12:16', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2052, '限时折扣活动关闭', 'promotion:discount-activity:close', 3, 5, 2047, '', '', '', null, 0, true, true, true, '', '2022-11-05 17:12:16', '', '2022-11-05 17:12:16', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2059, '秒杀商品', '', 2, 2, 2209, 'activity', 'ep:basketball', 'mall/promotion/seckill/activity/index', 'PromotionSeckillActivity', 0, true, true, true, '', '2022-11-06 22:24:49', '1', '2023-06-24 18:57:25', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2060, '秒杀活动查询', 'promotion:seckill-activity:query', 3, 1, 2059, '', '', '', null, 0, true, true, true, '', '2022-11-06 22:24:49', '', '2022-11-06 22:24:49', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2061, '秒杀活动创建', 'promotion:seckill-activity:create', 3, 2, 2059, '', '', '', null, 0, true, true, true, '', '2022-11-06 22:24:49', '', '2022-11-06 22:24:49', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2062, '秒杀活动更新', 'promotion:seckill-activity:update', 3, 3, 2059, '', '', '', null, 0, true, true, true, '', '2022-11-06 22:24:49', '', '2022-11-06 22:24:49', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2063, '秒杀活动删除', 'promotion:seckill-activity:delete', 3, 4, 2059, '', '', '', null, 0, true, true, true, '', '2022-11-06 22:24:49', '', '2022-11-06 22:24:49', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2066, '秒杀时段', '', 2, 1, 2209, 'config', 'ep:baseball', 'mall/promotion/seckill/config/index', 'PromotionSeckillConfig', 0, true, true, true, '', '2022-11-15 19:46:50', '1', '2023-06-24 18:57:14', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2067, '秒杀时段查询', 'promotion:seckill-config:query', 3, 1, 2066, '', '', '', '', 0, true, true, true, '', '2022-11-15 19:46:51', '1', '2023-06-24 17:50:25', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2068, '秒杀时段创建', 'promotion:seckill-config:create', 3, 2, 2066, '', '', '', '', 0, true, true, true, '', '2022-11-15 19:46:51', '1', '2023-06-24 17:48:39', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2069, '秒杀时段更新', 'promotion:seckill-config:update', 3, 3, 2066, '', '', '', '', 0, true, true, true, '', '2022-11-15 19:46:51', '1', '2023-06-24 17:50:29', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2070, '秒杀时段删除', 'promotion:seckill-config:delete', 3, 4, 2066, '', '', '', '', 0, true, true, true, '', '2022-11-15 19:46:51', '1', '2023-06-24 17:50:32', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2072, '订单中心', '', 1, 65, 2362, 'trade', 'ep:eleme', null, null, 0, true, true, true, '1', '2022-11-19 18:57:19', '1', '2023-09-30 11:54:07', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2073, '售后退款', '', 2, 2, 2072, 'after-sale', 'ep:refrigerator', 'mall/trade/afterSale/index', 'TradeAfterSale', 0, true, true, true, '', '2022-11-19 20:15:32', '1', '2023-10-01 21:42:21', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2074, '售后查询', 'trade:after-sale:query', 3, 1, 2073, '', '', '', null, 0, true, true, true, '', '2022-11-19 20:15:33', '1', '2022-12-10 21:04:29', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2075, '秒杀活动关闭', 'promotion:seckill-activity:close', 3, 5, 2059, '', '', '', '', 0, true, true, true, '1', '2022-11-28 20:20:15', '1', '2023-10-03 18:34:28', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2076, '订单列表', '', 2, 1, 2072, 'order', 'ep:list', 'mall/trade/order/index', 'TradeOrder', 0, true, true, true, '1', '2022-12-10 21:05:44', '1', '2023-10-01 21:42:08', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2083, '地区管理', '', 2, 14, 1, 'area', 'fa:map-marker', 'system/area/index', 'SystemArea', 0, true, true, true, '1', '2022-12-23 17:35:05', '1', '2024-02-29 08:50:28', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2084, '公众号管理', '', 1, 100, 0, '/mp', 'ep:compass', null, null, 0, true, true, true, '1', '2023-01-01 20:11:04', '1', '2025-11-10 22:35:06', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2085, '账号管理', '', 2, 1, 2084, 'account', 'fa:user', 'mp/account/index', 'MpAccount', 0, true, true, true, '1', '2023-01-01 20:13:31', '1', '2024-02-29 12:42:10', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2086, '新增账号', 'mp:account:create', 3, 1, 2085, '', '', '', null, 0, true, true, true, '1', '2023-01-01 20:21:40', '1', '2023-01-07 17:32:53', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2087, '修改账号', 'mp:account:update', 3, 2, 2085, '', '', '', null, 0, true, true, true, '1', '2023-01-07 17:32:46', '1', '2023-01-07 17:32:46', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2088, '查询账号', 'mp:account:query', 3, 0, 2085, '', '', '', null, 0, true, true, true, '1', '2023-01-07 17:33:07', '1', '2023-01-07 17:33:07', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2089, '删除账号', 'mp:account:delete', 3, 3, 2085, '', '', '', null, 0, true, true, true, '1', '2023-01-07 17:33:21', '1', '2023-01-07 17:33:21', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2090, '生成二维码', 'mp:account:qr-code', 3, 4, 2085, '', '', '', null, 0, true, true, true, '1', '2023-01-07 17:33:58', '1', '2023-01-07 17:33:58', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2091, '清空 API 配额', 'mp:account:clear-quota', 3, 5, 2085, '', '', '', null, 0, true, true, true, '1', '2023-01-07 18:20:32', '1', '2023-01-07 18:20:59', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2092, '数据统计', 'mp:statistics:query', 2, 2, 2084, 'statistics', 'ep:trend-charts', 'mp/statistics/index', 'MpStatistics', 0, true, true, true, '1', '2023-01-07 20:17:36', '1', '2024-02-29 12:42:21', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2093, '标签管理', '', 2, 3, 2084, 'tag', 'ep:collection-tag', 'mp/tag/index', 'MpTag', 0, true, true, true, '1', '2023-01-08 11:37:32', '1', '2024-02-29 12:42:29', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2094, '查询标签', 'mp:tag:query', 3, 0, 2093, '', '', '', null, 0, true, true, true, '1', '2023-01-08 11:59:03', '1', '2023-01-08 11:59:03', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2095, '新增标签', 'mp:tag:create', 3, 1, 2093, '', '', '', null, 0, true, true, true, '1', '2023-01-08 11:59:23', '1', '2023-01-08 11:59:23', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2096, '修改标签', 'mp:tag:update', 3, 2, 2093, '', '', '', null, 0, true, true, true, '1', '2023-01-08 11:59:41', '1', '2023-01-08 11:59:41', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2097, '删除标签', 'mp:tag:delete', 3, 3, 2093, '', '', '', null, 0, true, true, true, '1', '2023-01-08 12:00:04', '1', '2023-01-08 12:00:13', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2098, '同步标签', 'mp:tag:sync', 3, 4, 2093, '', '', '', null, 0, true, true, true, '1', '2023-01-08 12:00:29', '1', '2023-01-08 12:00:29', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2099, '粉丝管理', '', 2, 4, 2084, 'user', 'fa:user-secret', 'mp/user/index', 'MpUser', 0, true, true, true, '1', '2023-01-08 16:51:20', '1', '2024-02-29 12:42:39', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2100, '查询粉丝', 'mp:user:query', 3, 0, 2099, '', '', '', null, 0, true, true, true, '1', '2023-01-08 17:16:59', '1', '2023-01-08 17:17:23', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2101, '修改粉丝', 'mp:user:update', 3, 1, 2099, '', '', '', null, 0, true, true, true, '1', '2023-01-08 17:17:11', '1', '2023-01-08 17:17:11', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2102, '同步粉丝', 'mp:user:sync', 3, 2, 2099, '', '', '', null, 0, true, true, true, '1', '2023-01-08 17:17:40', '1', '2023-01-08 17:17:40', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2103, '消息管理', '', 2, 5, 2084, 'message', 'ep:message', 'mp/message/index', 'MpMessage', 0, true, true, true, '1', '2023-01-08 18:44:19', '1', '2024-02-29 12:42:50', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2104, '图文发表记录', '', 2, 10, 2084, 'free-publish', 'ep:edit-pen', 'mp/freePublish/index', 'MpFreePublish', 0, true, true, true, '1', '2023-01-13 00:30:50', '1', '2025-11-11 21:59:19', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2105, '查询发布列表', 'mp:freePublish:query', 3, 1, 2104, '', '', '', '', 0, true, true, true, '1', '2023-01-13 07:19:17', '1', '2025-11-11 21:59:48', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2106, '发布草稿', 'mp:freePublish:submit', 3, 2, 2104, '', '', '', '', 0, true, true, true, '1', '2023-01-13 07:19:46', '1', '2025-11-11 21:59:57', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2107, '删除发布记录', 'mp:freePublish:delete', 3, 3, 2104, '', '', '', '', 0, true, true, true, '1', '2023-01-13 07:20:01', '1', '2025-11-11 22:00:03', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2108, '图文草稿箱', '', 2, 9, 2084, 'draft', 'ep:edit', 'mp/draft/index', 'MpDraft', 0, true, true, true, '1', '2023-01-13 07:40:21', '1', '2024-02-29 12:43:26', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2109, '新建草稿', 'mp:draft:create', 3, 1, 2108, '', '', '', null, 0, true, true, true, '1', '2023-01-13 23:15:30', '1', '2023-01-13 23:15:44', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2110, '修改草稿', 'mp:draft:update', 3, 2, 2108, '', '', '', null, 0, true, true, true, '1', '2023-01-14 10:08:47', '1', '2023-01-14 10:08:47', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2111, '查询草稿', 'mp:draft:query', 3, 0, 2108, '', '', '', null, 0, true, true, true, '1', '2023-01-14 10:09:01', '1', '2023-01-14 10:09:01', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2112, '删除草稿', 'mp:draft:delete', 3, 3, 2108, '', '', '', null, 0, true, true, true, '1', '2023-01-14 10:09:19', '1', '2023-01-14 10:09:19', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2113, '素材管理', '', 2, 8, 2084, 'material', 'ep:basketball', 'mp/material/index', 'MpMaterial', 0, true, true, true, '1', '2023-01-14 14:12:07', '1', '2024-02-29 12:43:18', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2114, '上传临时素材', 'mp:material:upload-temporary', 3, 1, 2113, '', '', '', null, 0, true, true, true, '1', '2023-01-14 15:33:55', '1', '2023-01-14 15:33:55', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2115, '上传永久素材', 'mp:material:upload-permanent', 3, 2, 2113, '', '', '', null, 0, true, true, true, '1', '2023-01-14 15:34:14', '1', '2023-01-14 15:34:14', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2116, '删除素材', 'mp:material:delete', 3, 3, 2113, '', '', '', null, 0, true, true, true, '1', '2023-01-14 15:35:37', '1', '2023-01-14 15:35:37', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2117, '上传图文图片', 'mp:material:upload-news-image', 3, 4, 2113, '', '', '', null, 0, true, true, true, '1', '2023-01-14 15:36:31', '1', '2023-01-14 15:36:31', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2118, '查询素材', 'mp:material:query', 3, 5, 2113, '', '', '', null, 0, true, true, true, '1', '2023-01-14 15:39:22', '1', '2023-01-14 15:39:22', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2772, '用人宝', '', 2, 1, 0, '/assistant/index', 'fa-solid:robot', 'assistant/index', 'QA', 0, true, true, true, '1', '2025-05-11 16:17:57', '1', '2025-07-20 22:08:03', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2773, '外包管理', '', 1, 3, 0, '/labor', 'fa-solid:child', '', '', 0, true, true, true, '1', '2025-05-11 17:18:32', '1', '2025-05-11 17:24:57', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2774, '派遣单位管理', '', 2, 1, 2773, 'employer', '', 'labor/employer', 'LaborEmployer', 0, true, true, true, '1', '2025-05-11 17:21:01', '1', '2025-05-11 17:22:47', true);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2775, '用工单位管理', '', 2, 2, 2773, 'employer', 'ep:office-building', 'employer/index', 'LaborEmployer', 0, true, true, true, '1', '2025-05-11 17:22:27', '1', '2025-05-11 17:37:51', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2776, '派遣员工管理', '', 2, 3, 2773, 'employee?type=leave', 'ep:avatar', 'employee/index', 'LaborEmployee', 0, true, true, true, '1', '2025-05-11 17:23:38', '1', '2025-06-28 23:43:01', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2777, '员工离职清单', '', 2, 5, 2773, 'leave', 'ep:bicycle', 'employee/index?xx', 'LaborEmployee', 0, true, true, true, '1', '2025-05-11 17:26:12', '1', '2025-06-28 23:28:14', true);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2778, '考勤管理', '', 2, 6, 2773, 'attendance', 'ep:alarm-clock', 'attendance/index', 'LaborAttendance', 0, true, true, true, '1', '2025-05-11 17:28:20', '1', '2025-05-11 17:55:19', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2779, '薪资管理', '', 2, 7, 2773, 'salary', 'ep:bowl', 'salary/index', 'LaborSalary', 0, true, true, true, '1', '2025-05-11 17:29:29', '1', '2025-05-11 17:55:43', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2780, '社保管理', '', 2, 8, 2773, 'insurance', 'ep:suitcase', 'insurance/index', 'LaborInsurance', 0, true, true, true, '1', '2025-05-11 17:31:12', '1', '2025-05-11 17:56:17', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2781, '招聘管理', '', 1, 80, 0, '/recruit', 'ep:briefcase', '', '', 0, true, true, true, '1', '2025-05-31 15:13:03', '1', '2025-11-05 23:57:18', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2782, '职位管理', 'recruit:jd:query', 2, 1, 2781, 'jd', 'ep:avatar', 'recruit/jd/index', 'RecruitJD', 0, true, true, true, '1', '2025-05-31 15:14:15', '1', '2025-11-16 15:16:38', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2783, '新增职位', 'recruit:job-requirement:create', 2, 2, 2781, 'recruit/jd/create', '', 'recruit/jd/[id]', 'RecruitJDCreate', 0, false, true, true, '1', '2025-05-31 15:18:05', '1', '2025-11-05 23:58:20', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2784, '雇主管理', 'recruit:company:query', 2, 3, 2781, 'company', '', 'recruit/company/index', 'RecruitCompany', 0, true, true, true, '1', '2025-05-31 15:28:09', '1', '2026-03-15 21:55:05', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2785, '简历管理', '', 2, 4, 2781, 'resume', '', 'recruit/resume/index', 'RecruitResume', 0, true, true, true, '1', '2025-05-31 15:29:16', '1', '2025-11-05 23:58:58', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2786, '求职者管理', '', 2, 5, 2781, 'job-seeker', '', 'recruit/job-seeker/index', 'RecruitJobSeeker', 0, true, true, true, '1', '2025-05-31 15:30:05', '1', '2025-11-05 23:59:16', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2787, '创建用工单位', 'labor:company:create', 3, 1, 2775, '', '', '', '', 0, true, true, true, '1', '2025-06-29 11:27:40', '1', '2025-06-29 11:27:40', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2788, '修改用工单位', 'labor:company:update', 3, 2, 2775, '', '', '', '', 0, true, true, true, '1', '2025-06-29 11:29:40', '1', '2025-06-29 11:29:40', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2789, '创建派遣员工', 'labor:employee:create', 3, 1, 2776, '', '', '', '', 0, true, true, true, '1', '2025-06-29 11:32:20', '1', '2025-06-29 11:32:20', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2790, '修改派遣员工基本信息', 'labor:employee:update', 3, 5, 2776, '', '', '', '', 0, true, true, true, '1', '2025-06-29 11:32:50', '1', '2025-06-29 11:32:50', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2791, '删除派遣员工', 'labor:employee:delete', 3, 80, 2776, '', '', '', '', 0, true, true, true, '1', '2025-06-29 11:34:12', '1', '2025-06-29 11:34:12', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2792, '创建考勤记录', 'labor:attendance:create', 3, 1, 2778, '', '', '', '', 0, true, true, true, '1', '2025-06-29 11:34:42', '1', '2025-06-29 11:34:42', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2793, '创建薪酬记录', 'labor:salary:create', 3, 1, 2779, '', '', '', '', 0, true, true, true, '1', '2025-06-29 11:35:12', '1', '2025-06-29 11:35:12', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2794, '创建社保信息', 'labor:insurance:create', 3, 1, 2780, '', '', '', '', 0, true, true, true, '1', '2025-06-29 11:35:45', '1', '2025-06-29 11:35:45', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2795, '批量导入派遣员工', 'labor:employee:import', 3, 3, 2776, '', '', '', '', 0, true, true, true, '1', '2025-06-29 18:16:08', '1', '2025-06-29 18:16:08', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2796, '发送消息', 'recruit:user:send-message', 3, 1, 2786, '', '', '', '', 0, true, true, true, '1', '2026-02-08 22:15:47', '1', '2026-02-08 22:15:47', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2797, '删除公司', 'recruit:company-info:delete', 3, 4, 2784, '', '', '', '', 0, true, true, true, '1', '2026-03-15 11:27:32', '1', '2026-03-15 11:27:32', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2798, '删除职位', 'recruit:job-requirement:delete', 3, 4, 2782, '', '', '', '', 0, true, true, true, '1', '2026-03-15 11:58:30', '1', '2026-03-15 11:58:30', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2799, '修改公司信息', 'recruit:company-info:update', 3, 2, 2784, '', '', '', '', 0, true, true, true, '1', '2026-03-15 21:54:33', '1', '2026-03-15 21:54:33', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2800, '投递管理', 'recruit:application:query', 2, 1, 2781, 'application', 'ep:sold-out', 'recruit/application/index', 'RecruitApplication', 0, true, true, true, '1', '2026-03-16 23:21:44', '1', '2026-03-16 23:21:44', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2801, '投递审核', 'recruit:application:update', 3, 1, 2800, '', '', '', '', 0, true, true, true, '1', '2026-03-16 23:26:36', '1', '2026-03-16 23:26:36', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2802, '新增雇主', 'recruit:company:create', 3, 1, 2784, '', '', '', '', 0, true, true, true, '1', '2026-03-16 23:30:58', '1', '2026-03-16 23:30:58', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2803, '新增简历', 'recruit:resume:create', 3, 2, 2785, '', '', '', '', 0, true, true, true, '1', '2026-03-16 23:30:58', '1', '2026-03-16 23:30:58', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2804, '导入简历', 'recruit:resume:import', 3, 3, 2785, '', '', '', '', 0, true, true, true, '1', '2026-03-16 23:30:58', '1', '2026-03-16 23:30:58', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2805, '职位标签', 'recruit:job-tag:query', 2, 6, 2781, 'job-tag', 'ep:price-tag', 'recruit/job-tag/index', 'RecruitJobTag', 0, true, true, true, '1', '2026-04-08 00:00:00', '1', '2026-04-08 00:00:00', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2806, '新增标签', 'recruit:job-tag:create', 3, 1, 2805, '', '', '', '', 0, true, true, true, '1', '2026-04-08 00:00:00', '1', '2026-04-08 00:00:00', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2807, '修改标签', 'recruit:job-tag:update', 3, 2, 2805, '', '', '', '', 0, true, true, true, '1', '2026-04-08 00:00:00', '1', '2026-04-08 00:00:00', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2808, '删除标签', 'recruit:job-tag:delete', 3, 3, 2805, '', '', '', '', 0, true, true, true, '1', '2026-04-08 00:00:00', '1', '2026-04-08 00:00:00', false);
INSERT INTO system_menu (id, name, permission, type, sort, parent_id, path, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted) VALUES (2809, '更新职位', 'recruit:job-requirement:update', 3, 5, 2782, '', '', '', '', 0, true, true, true, '1', '2026-03-15 11:58:30', '1', '2026-03-15 11:58:30', false);
