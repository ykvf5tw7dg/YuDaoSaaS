-- ============================================================
-- 消防模块 TDengine 超级表 Schema 文档（纯参考，不被应用读取）
-- 对应 DO:
--   cn.iocoder.yudao.module.fire.dal.dataobject.firelog.FireAlarmLogDO
--   cn.iocoder.yudao.module.fire.dal.dataobject.firelog.FireFaultLogDO
--   cn.iocoder.yudao.module.fire.dal.dataobject.firelog.FireFeedbackLogDO
-- 数据库: fire_iot_tsdb
-- 子表命名规则: fire_{type}_log_${deviceId}
-- ============================================================

-- 1. 消防报警日志超级表（KEEP 1825 天 = 5 年）
CREATE STABLE IF NOT EXISTS fire_alarm_log (
    ts TIMESTAMP,
    event_id NCHAR(50),
    event_type NCHAR(10),
    event_label NCHAR(50),
    device_address NCHAR(10),
    device_addr INT,
    loop_addr INT,
    point_addr INT,
    device_code NCHAR(20),
    alarm_content NCHAR(512),
    device_name NCHAR(100),
    device_sn NCHAR(100),
    device_type_name NCHAR(100),
    company_name NCHAR(100),
    place_name NCHAR(100),
    raw_hex NCHAR(500)
) TAGS (
    device_id BIGINT,
    tenant_id BIGINT
);
-- 设置数据保留策略（TDengine CREATE STABLE 不支持 KEEP，需用 ALTER STABLE）
ALTER STABLE fire_alarm_log KEEP 1825d;

-- 2. 消防故障日志超级表（保留 5 年）
CREATE STABLE IF NOT EXISTS fire_fault_log (
    ts TIMESTAMP,
    event_id NCHAR(50),
    event_type NCHAR(10),
    event_label NCHAR(50),
    device_address NCHAR(10),
    device_addr INT,
    loop_addr INT,
    point_addr INT,
    ctrl_no INT,
    device_code NCHAR(20),
    fault_content NCHAR(512),
    device_name NCHAR(100),
    device_sn NCHAR(100),
    device_type_name NCHAR(100),
    company_name NCHAR(100),
    place_name NCHAR(100),
    raw_hex NCHAR(500)
) TAGS (
    device_id BIGINT,
    tenant_id BIGINT
);
-- 设置数据保留策略
ALTER STABLE fire_fault_log KEEP 1825d;

-- 3. 消防反馈日志超级表（保留 1 年）
CREATE STABLE IF NOT EXISTS fire_feedback_log (
    ts TIMESTAMP,
    event_id NCHAR(50),
    event_type NCHAR(20),
    event_label NCHAR(50),
    event_source NCHAR(10),
    operator NCHAR(50),
    handle_result NCHAR(20),
    device_address NCHAR(10),
    device_addr INT,
    loop_addr INT,
    point_addr INT,
    device_code NCHAR(20),
    feedback_content NCHAR(512),
    device_name NCHAR(100),
    device_sn NCHAR(100),
    device_type_name NCHAR(100),
    company_name NCHAR(100),
    place_name NCHAR(100),
    raw_hex NCHAR(500)
) TAGS (
    device_id BIGINT,
    tenant_id BIGINT
);
-- 设置数据保留策略
ALTER STABLE fire_feedback_log KEEP 365d;
