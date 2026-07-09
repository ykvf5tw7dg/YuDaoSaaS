CREATE TABLE fire_alarmlog (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '报警日志主键',
  device_id bigint NOT NULL COMMENT '关联设备ID',
  device_name varchar(100) DEFAULT '' COMMENT '设备名称冗余',
  device_sn varchar(100) DEFAULT '' COMMENT '设备SN冗余',
  device_type_name varchar(100) DEFAULT '' COMMENT '设备型号',
  company_name varchar(100) DEFAULT '' COMMENT '企业名称冗余',
  place_id bigint DEFAULT NULL COMMENT '场所ID',
  place_name varchar(100) DEFAULT '' COMMENT '场所名称冗余',
  alarm_type_code varchar(64) DEFAULT '' COMMENT '报警类型编码（关联字典fire_alarm_type）',
  alarm_type_name varchar(50) DEFAULT '' COMMENT '报警类型名称冗余',
  alarm_big_type tinyint DEFAULT 1 COMMENT '1火警 2故障报警 3预警',
  device_addr int DEFAULT 1 COMMENT '控制器号',
  loop_addr int DEFAULT 1 COMMENT '回路号',
  point_addr int DEFAULT NULL COMMENT '点位号',
  device_code varchar(50) DEFAULT '' COMMENT '点位二次码',
  alarm_content varchar(255) DEFAULT '' COMMENT '报警详细内容',
  alarm_time datetime NOT NULL COMMENT '报警发生时间',
  alarm_status tinyint DEFAULT 0 COMMENT '消警状态 0未消警 1已消警，关联字典fire_alarm_status',
  confirm_status tinyint DEFAULT 0 COMMENT '处置确认状态 0未确认 1已确认 2核实中 9主机复位，关联fire_alarm_confirm_status',
  confirm_result tinyint DEFAULT NULL COMMENT '处置结果 2误报 4测试等',
  hand_time datetime DEFAULT NULL COMMENT '消警/处理完成时间',
  confirm_person varchar(50) DEFAULT '' COMMENT '确认人账号/手机号',
  latitude varchar(20) DEFAULT '' COMMENT '报警位置纬度',
  longitude varchar(20) DEFAULT '' COMMENT '报警位置经度',
  address varchar(255) DEFAULT '' COMMENT '报警详细地址',
  remark varchar(500) DEFAULT '' COMMENT '处理备注',
  create_time datetime DEFAULT CURRENT_TIMESTAMP COMMENT '记录生成时间',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除 0未删 1已删',
  creator varchar(64) DEFAULT '' COMMENT '创建人账号',
  updater varchar(64) DEFAULT '' COMMENT '更新人账号',
  update_time datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (id),
  KEY idx_device_id (device_id),
  KEY idx_alarm_time (alarm_time),
  KEY idx_alarm_status (alarm_status),
  KEY idx_confirm_status (confirm_status),
  KEY idx_place_id (place_id),
  KEY idx_alarm_big_type (alarm_big_type)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='报警日志主表';


-- 菜单 SQL
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status, component_name
)
VALUES (
    '报警日志', '', 2, 0, 6735,
    'alarmlog', '', 'fire/alarmlog/index', 0, 'Alarmlog'
);

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '报警日志查询', 'fire:alarmlog:query', 3, 1, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '报警日志创建', 'fire:alarmlog:create', 3, 2, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '报警日志更新', 'fire:alarmlog:update', 3, 3, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '报警日志删除', 'fire:alarmlog:delete', 3, 4, @parentId,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '报警日志导出', 'fire:alarmlog:export', 3, 5, @parentId,
    '', '', '', 0
);