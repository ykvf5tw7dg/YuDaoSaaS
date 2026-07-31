package cn.iocoder.yudao.module.fire.firelog;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import cn.iocoder.yudao.module.fire.controller.admin.alarmlog.vo.AlarmlogPageReqVO;
import cn.iocoder.yudao.module.fire.controller.admin.feedbacklog.vo.FeedbacklogPageReqVO;
import cn.iocoder.yudao.module.fire.controller.admin.hitchlog.vo.HitchlogAggregateRespVO;
import cn.iocoder.yudao.module.fire.dal.dataobject.alarmlog.AlarmlogDO;
import cn.iocoder.yudao.module.fire.dal.dataobject.feedbacklog.FeedbacklogDO;
import cn.iocoder.yudao.module.fire.dal.dataobject.hitchlog.HitchlogDO;
import cn.iocoder.yudao.module.fire.dal.mysql.alarmlog.AlarmlogMapper;
import cn.iocoder.yudao.module.fire.dal.mysql.feedbacklog.FeedbacklogMapper;
import cn.iocoder.yudao.module.fire.dal.mysql.hitchlog.HitchlogMapper;
import cn.iocoder.yudao.module.fire.service.alarmlog.AlarmlogService;
import cn.iocoder.yudao.module.fire.service.feedbacklog.FeedbacklogService;
import cn.iocoder.yudao.module.fire.service.hitchlog.HitchlogService;
import cn.iocoder.yudao.server.YudaoServerApplication;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.boot.test.context.SpringBootTest;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 消防设备日志集成测试（MySQL 版本）
 *
 * 测试内容：
 * 1. 报文 body 构造（模拟 V1.0.7 协议事件上报帧）
 * 2. 报警日志写入和查询（fire_alarmlog 表）
 * 3. 故障日志写入和聚合查询（fire_hitchlog 表，按点位分组聚合）
 * 4. 反馈日志写入和查询（fire_feedbacklog 表）
 * 5. 报警消警（confirmAlarmlog：alarm_status 0->1）
 * 6. 报警人工确认（handleAlarmlog：confirm_status 0->1）
 * 7. 故障人工处理（handleHitchlog：hitch_status 0->1）
 * 8. 故障详情查询（按设备+点位展开所有上报记录）
 *
 * 前置条件：
 * - MySQL 数据源已配置（application-local.yaml 指向 116.62.164.79:3306，schema='ruoyi-vue-pro'）
 * - 三张 MySQL 表（fire_alarmlog / fire_hitchlog / fire_feedbacklog）已建表
 * - fire_alarmlog 表需有 tenant_id 列（参考 alarmlog.sql 中的 ALTER TABLE）
 * - 测试使用的 deviceId=117 需要是 iot_device 表中存在的设备 ID
 */
@SpringBootTest(classes = YudaoServerApplication.class)
@Disabled // 默认禁用，需要启动完整应用上下文 + MySQL 连接，手动启用
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Slf4j
public class FireDeviceLogIntegrationTest {

    // MySQL Mapper（用于测试数据写入）
    @Resource
    private AlarmlogMapper alarmlogMapper;
    @Resource
    private HitchlogMapper hitchlogMapper;
    @Resource
    private FeedbacklogMapper feedbacklogMapper;

    // MySQL Service（用于业务验证）
    @Resource
    private AlarmlogService alarmlogService;
    @Resource
    private HitchlogService hitchlogService;
    @Resource
    private FeedbacklogService feedbacklogService;

    // 测试用的设备 ID 和租户 ID（需要根据实际数据库调整）
    private static final Long TEST_DEVICE_ID = 117L;  // iot_device 表中"测试数据"设备
    private static final Long TEST_TENANT_ID = 1L;

    @BeforeEach
    void setUp() {
        // MySQL 表有 tenant_id 列，MyBatis-Plus 租户拦截器会自动追加 tenant_id 条件
        TenantContextHolder.setTenantId(TEST_TENANT_ID);
    }

    @AfterEach
    void tearDown() {
        TenantContextHolder.clear();
    }

    // ==================== 报文构造辅助方法 ====================

    /**
     * 构造事件上报帧的 body（模拟 V1.0.7 协议动作码 0x02 的 body）
     * body = 事件类型(2B大端) + 设备地址(2B大端) + 上报内容(变长)
     */
    private byte[] buildEventBody(short eventType, short deviceAddress, byte[] content) {
        byte[] body = new byte[4 + (content != null ? content.length : 0)];
        body[0] = (byte) ((eventType >> 8) & 0xFF);
        body[1] = (byte) (eventType & 0xFF);
        body[2] = (byte) ((deviceAddress >> 8) & 0xFF);
        body[3] = (byte) (deviceAddress & 0xFF);
        if (content != null) {
            System.arraycopy(content, 0, body, 4, content.length);
        }
        return body;
    }

    /**
     * 构造青鸟/其他主机的内容（ASCII 文本，如 "L01P0001" 表示回路1点位1）
     */
    private byte[] buildOtherContent(String loop, String point) {
        String text = "L" + loop + "P" + point;
        return text.getBytes(StandardCharsets.US_ASCII);
    }

    /**
     * 构造海湾主机的内容（二次码3B + 部件类型1B）
     */
    private byte[] buildHaiwanContent(byte[] secondaryCode, byte partType) {
        byte[] content = new byte[4];
        System.arraycopy(secondaryCode, 0, content, 0, 3);
        content[3] = partType;
        return content;
    }

    // ==================== 日志写入辅助方法 ====================

    /**
     * 构造并写入一条报警日志到 fire_alarmlog 表
     */
    private AlarmlogDO writeAlarmLog(LocalDateTime alarmTime, String alarmTypeCode, String alarmTypeName,
                                     Integer deviceAddr, Integer loopAddr, Integer pointAddr, String alarmContent) {
        AlarmlogDO log = AlarmlogDO.builder()
                .deviceId(TEST_DEVICE_ID)
                .deviceName("测试设备")
                .deviceSn("TEST-SN-001")
                .deviceTypeName("测试型号")
                .companyName("测试企业")
                .placeName("测试场所")
                .alarmTypeCode(alarmTypeCode)
                .alarmTypeName(alarmTypeName)
                .alarmBigType(1) // 1=火警
                .deviceAddr(deviceAddr)
                .loopAddr(loopAddr)
                .pointAddr(pointAddr)
                .alarmContent(alarmContent)
                .alarmTime(alarmTime)
                .alarmStatus(0)   // 0=未消警
                .confirmStatus(0) // 0=未确认
                .build();
        alarmlogMapper.insert(log);
        return log;
    }

    /**
     * 构造并写入一条故障日志到 fire_hitchlog 表
     * 注：HitchlogDO 的 createTime 继承自 BaseDO，需通过 setter 设置
     */
    private HitchlogDO writeHitchLog(LocalDateTime createTime, Integer deviceAddr, Integer loopAddr,
                                     Integer pointAddr, Integer ctrlNo, String hitchContent) {
        HitchlogDO log = HitchlogDO.builder()
                .deviceId(TEST_DEVICE_ID)
                .deviceName("测试设备")
                .deviceSn("TEST-SN-001")
                .deviceTypeName("测试型号")
                .companyName("测试企业")
                .placeName("测试场所")
                .deviceAddr(deviceAddr)
                .loopAddr(loopAddr)
                .pointAddr(pointAddr)
                .ctrlNo(ctrlNo)
                .hitchContent(hitchContent)
                .hitchStatus(0) // 0=未处理
                .build();
        log.setCreateTime(createTime);
        hitchlogMapper.insert(log);
        return log;
    }

    /**
     * 构造并写入一条反馈日志到 fire_feedbacklog 表
     */
    private FeedbacklogDO writeFeedbackLog(LocalDateTime feedbackTime, String feedbackType,
                                           String feedbackContent, Integer deviceAddr) {
        FeedbacklogDO log = FeedbacklogDO.builder()
                .deviceId(TEST_DEVICE_ID)
                .deviceName("测试设备")
                .deviceSn("TEST-SN-001")
                .deviceTypeName("测试型号")
                .companyName("测试企业")
                .placeName("测试场所")
                .deviceAddr(deviceAddr)
                .feedbackType(feedbackType)
                .feedbackContent(feedbackContent)
                .feedbackTime(feedbackTime)
                .source(0) // 0=设备上报
                .build();
        feedbacklogMapper.insert(log);
        return log;
    }

    // ==================== 测试方法 ====================

    /**
     * 测试1：报文 body 构造（验证 V1.0.7 协议事件上报帧的 body 拼装）
     */
    @Test
    @Order(1)
    @DisplayName("测试报文body构造 - 火警事件")
    void testBuildAlarmEventBody() {
        // 构造火警事件 body：事件类型 0x0000 + 设备地址 0x0001 + 内容 "L01P0001"
        byte[] content = buildOtherContent("01", "0001");
        byte[] body = buildEventBody((short) 0x0000, (short) 0x0001, content);

        // 验证 body 长度 = 4 + 内容长度
        assertEquals(4 + content.length, body.length);

        // 验证事件类型
        assertEquals(0x00, body[0]);
        assertEquals(0x00, body[1]);

        // 验证设备地址
        assertEquals(0x00, body[2]);
        assertEquals(0x01, body[3]);

        // 验证内容
        String contentStr = new String(body, 4, body.length - 4, StandardCharsets.US_ASCII);
        assertEquals("L01P0001", contentStr);

        log.info("[testBuildAlarmEventBody][火警事件body构造成功: {}]", bytesToHex(body));
    }

    /**
     * 测试2：报文 body 构造 - 故障事件
     */
    @Test
    @Order(2)
    @DisplayName("测试报文body构造 - 故障事件")
    void testBuildFaultEventBody() {
        byte[] content = buildOtherContent("02", "0003");
        byte[] body = buildEventBody((short) 0x0002, (short) 0x0001, content);

        // 验证事件类型 0x0002
        assertEquals(0x00, body[0]);
        assertEquals(0x02, body[1]);

        log.info("[testBuildFaultEventBody][故障事件body构造成功: {}]", bytesToHex(body));
    }

    /**
     * 测试3：报警日志写入和查询
     * 写入一条报警日志到 fire_alarmlog，通过 getAlarmlog 和 getAlarmlogListByDeviceId 验证
     */
    @Test
    @Order(10)
    @DisplayName("测试报警日志写入和查询 - MySQL")
    void testAlarmLogWriteAndQuery() {
        LocalDateTime alarmTime = LocalDateTime.now();
        AlarmlogDO inserted = writeAlarmLog(alarmTime, "0000", "火警", 1, 2, 146, "测试火警报警-MySQL");

        assertNotNull(inserted.getId(), "插入后应有主键 ID");

        // 1. 按 ID 查询验证
        AlarmlogDO byId = alarmlogService.getAlarmlog(inserted.getId());
        assertNotNull(byId, "按 ID 查询应返回记录");
        assertEquals("0000", byId.getAlarmTypeCode());
        assertEquals("火警", byId.getAlarmTypeName());
        assertEquals("测试火警报警-MySQL", byId.getAlarmContent());
        assertEquals(0, byId.getAlarmStatus(), "消警状态应为未消警(0)");
        assertEquals(0, byId.getConfirmStatus(), "确认状态应为未确认(0)");

        // 2. 按设备 ID 查询验证
        List<AlarmlogDO> deviceList = alarmlogService.getAlarmlogListByDeviceId(TEST_DEVICE_ID);
        assertTrue(deviceList.stream().anyMatch(a -> Objects.equals(a.getId(), inserted.getId())),
                "按设备查询应包含刚写入的记录");

        // 3. 分页查询验证（AlarmlogPageReqVO 按 alarmTime 范围查询）
        AlarmlogPageReqVO pageReqVO = new AlarmlogPageReqVO();
        pageReqVO.setPageNo(1);
        pageReqVO.setPageSize(100);
        pageReqVO.setAlarmTime(new LocalDateTime[]{alarmTime.minusMinutes(1), alarmTime.plusMinutes(1)});
        PageResult<AlarmlogDO> page = alarmlogService.getAlarmlogPage(pageReqVO);

        assertNotNull(page);
        assertTrue(page.getList().stream().anyMatch(a -> Objects.equals(a.getId(), inserted.getId())),
                "分页查询应包含刚写入的记录");

        log.info("[testAlarmLogWriteAndQuery][报警日志写入查询成功, id={}, total={}]", inserted.getId(), page.getTotal());
    }

    /**
     * 测试4：故障日志写入和聚合查询
     * 写入3条相同点位的故障（模拟设备持续上报），验证聚合为1条，reportCount=3
     */
    @Test
    @Order(20)
    @DisplayName("测试故障日志写入和聚合查询 - MySQL")
    void testHitchlogWriteAndAggregate() {
        LocalDateTime baseTime = LocalDateTime.now();
        Integer deviceAddr = 1;
        Integer loopAddr = 2;
        Integer pointAddr = 3;
        Integer ctrlNo = 1;

        // 写入3条相同点位的故障（模拟3秒/30秒上报一次）
        writeHitchLog(baseTime, deviceAddr, loopAddr, pointAddr, ctrlNo, "测试故障-第1次");
        writeHitchLog(baseTime.plusSeconds(3), deviceAddr, loopAddr, pointAddr, ctrlNo, "测试故障-第2次");
        writeHitchLog(baseTime.plusSeconds(30), deviceAddr, loopAddr, pointAddr, ctrlNo, "测试故障-第3次");

        // 查询聚合结果
        List<HitchlogAggregateRespVO> aggregateList = hitchlogService.getHitchlogAggregateList(
                TEST_DEVICE_ID, baseTime.minusMinutes(1), baseTime.plusMinutes(2));

        assertNotNull(aggregateList);
        assertTrue(aggregateList.size() > 0);

        // 找到刚写入的聚合故障
        HitchlogAggregateRespVO aggregated = aggregateList.stream()
                .filter(f -> deviceAddr.equals(f.getDeviceAddr())
                        && loopAddr.equals(f.getLoopAddr())
                        && pointAddr.equals(f.getPointAddr()))
                .findFirst()
                .orElse(null);

        assertNotNull(aggregated, "应找到聚合故障记录");
        assertEquals(3, aggregated.getReportCount(), "上报次数应为3");
        assertNotNull(aggregated.getFirstTime(), "首次上报时间不应为空");
        assertNotNull(aggregated.getLastTime(), "最后上报时间不应为空");

        log.info("[testHitchlogWriteAndAggregate][故障聚合查询成功, reportCount={}, firstTime={}, lastTime={}]",
                aggregated.getReportCount(), aggregated.getFirstTime(), aggregated.getLastTime());
    }

    /**
     * 测试5：反馈日志写入和查询
     */
    @Test
    @Order(30)
    @DisplayName("测试反馈日志写入和查询 - MySQL")
    void testFeedbackLogWriteAndQuery() {
        LocalDateTime feedbackTime = LocalDateTime.now();
        FeedbacklogDO inserted = writeFeedbackLog(feedbackTime, "0011", "系统复位", 1);

        assertNotNull(inserted.getId(), "插入后应有主键 ID");

        // 按设备 ID 分页查询验证
        FeedbacklogPageReqVO pageReqVO = new FeedbacklogPageReqVO();
        pageReqVO.setDeviceId(TEST_DEVICE_ID);
        pageReqVO.setPageNo(1);
        pageReqVO.setPageSize(100);
        pageReqVO.setFeedbackTime(new LocalDateTime[]{feedbackTime.minusMinutes(1), feedbackTime.plusMinutes(1)});
        PageResult<FeedbacklogDO> page = feedbacklogService.getFeedbacklogPage(pageReqVO);

        assertNotNull(page);
        assertTrue(page.getList().stream().anyMatch(f -> Objects.equals(f.getId(), inserted.getId())),
                "分页查询应包含刚写入的记录");

        // 验证字段
        FeedbacklogDO found = page.getList().stream()
                .filter(f -> Objects.equals(f.getId(), inserted.getId()))
                .findFirst()
                .orElse(null);
        assertNotNull(found);
        assertEquals("0011", found.getFeedbackType());
        assertEquals("系统复位", found.getFeedbackContent());
        assertEquals(0, found.getSource(), "来源应为设备上报(0)");

        log.info("[testFeedbackLogWriteAndQuery][反馈日志写入查询成功, id={}, total={}]", inserted.getId(), page.getTotal());
    }

    /**
     * 测试6：报警消警（confirmAlarmlog）
     * 1. 写入一条报警（alarmStatus=0）
     * 2. 调用 confirmAlarmlog 消警
     * 3. 查询验证 alarmStatus=1，handTime 不为空
     */
    @Test
    @Order(40)
    @DisplayName("测试报警消警 - confirmAlarmlog")
    void testConfirmAlarmlog() {
        LocalDateTime alarmTime = LocalDateTime.now();
        AlarmlogDO inserted = writeAlarmLog(alarmTime, "0000", "火警", 10, 20, 30, "测试消警-报警");

        // 消警前验证
        AlarmlogDO before = alarmlogService.getAlarmlog(inserted.getId());
        assertEquals(0, before.getAlarmStatus(), "消警前应为未消警(0)");

        // 执行消警
        alarmlogService.confirmAlarmlog(inserted.getId());

        // 消警后验证
        AlarmlogDO after = alarmlogService.getAlarmlog(inserted.getId());
        assertEquals(1, after.getAlarmStatus(), "消警后应为已消警(1)");
        assertNotNull(after.getHandTime(), "消警时间不应为空");

        log.info("[testConfirmAlarmlog][消警成功, id={}, alarmStatus={}, handTime={}]",
                inserted.getId(), after.getAlarmStatus(), after.getHandTime());
    }

    /**
     * 测试7：报警人工确认（handleAlarmlog）
     * 1. 写入一条报警（confirmStatus=0）
     * 2. 调用 handleAlarmlog 人工确认
     * 3. 查询验证 confirmStatus=1，confirmResult/confirmPerson/remark 匹配
     */
    @Test
    @Order(50)
    @DisplayName("测试报警人工确认 - handleAlarmlog")
    void testHandleAlarmlog() {
        LocalDateTime alarmTime = LocalDateTime.now();
        AlarmlogDO inserted = writeAlarmLog(alarmTime, "0000", "火警", 100, 200, 300, "测试人工确认-报警");

        // 确认前验证
        AlarmlogDO before = alarmlogService.getAlarmlog(inserted.getId());
        assertEquals(0, before.getConfirmStatus(), "确认前应为未确认(0)");

        // 执行人工确认（confirmResult=2 误报）
        alarmlogService.handleAlarmlog(inserted.getId(), 2, "测试操作员", "测试备注-误报");

        // 确认后验证
        AlarmlogDO after = alarmlogService.getAlarmlog(inserted.getId());
        assertEquals(1, after.getConfirmStatus(), "确认后应为已确认(1)");
        assertEquals(2, after.getConfirmResult(), "处置结果应为误报(2)");
        assertEquals("测试操作员", after.getConfirmPerson(), "确认人应匹配");
        assertEquals("测试备注-误报", after.getRemark(), "备注应匹配");
        assertNotNull(after.getHandTime(), "处理时间不应为空");

        log.info("[testHandleAlarmlog][人工确认成功, id={}, confirmStatus={}, confirmResult={}, operator={}]",
                inserted.getId(), after.getConfirmStatus(), after.getConfirmResult(), after.getConfirmPerson());
    }

    /**
     * 测试8：故障人工处理（handleHitchlog）
     * 1. 写入一条故障（hitchStatus=0）
     * 2. 调用 handleHitchlog 人工处理
     * 3. 查询验证 hitchStatus=1，handTime 不为空
     */
    @Test
    @Order(60)
    @DisplayName("测试故障人工处理 - handleHitchlog")
    void testHandleHitchlog() {
        LocalDateTime createTime = LocalDateTime.now();
        HitchlogDO inserted = writeHitchLog(createTime, 50, 60, 70, 1, "测试人工处理-故障");

        // 处理前验证
        HitchlogDO before = hitchlogService.getHitchlog(inserted.getId());
        assertEquals(0, before.getHitchStatus(), "处理前应为未处理(0)");

        // 执行人工处理
        hitchlogService.handleHitchlog(inserted.getId());

        // 处理后验证
        HitchlogDO after = hitchlogService.getHitchlog(inserted.getId());
        assertEquals(1, after.getHitchStatus(), "处理后应为已处理(1)");
        assertNotNull(after.getHandTime(), "处理时间不应为空");

        log.info("[testHandleHitchlog][人工处理故障成功, id={}, hitchStatus={}, handTime={}]",
                inserted.getId(), after.getHitchStatus(), after.getHandTime());
    }

    /**
     * 测试9：故障详情查询（展开聚合故障的所有上报记录）
     * 写入3条相同点位的故障，调用 getHitchlogDetail 验证返回 >= 3 条记录
     */
    @Test
    @Order(70)
    @DisplayName("测试故障详情查询 - 按设备+点位展开所有上报记录")
    void testGetHitchlogDetail() {
        LocalDateTime baseTime = LocalDateTime.now();
        Integer deviceAddr = 200;
        Integer loopAddr = 300;
        Integer pointAddr = 400;
        Integer ctrlNo = 1;

        // 写入3条相同点位的故障
        writeHitchLog(baseTime, deviceAddr, loopAddr, pointAddr, ctrlNo, "详情测试-第1次");
        writeHitchLog(baseTime.plusSeconds(5), deviceAddr, loopAddr, pointAddr, ctrlNo, "详情测试-第2次");
        writeHitchLog(baseTime.plusSeconds(10), deviceAddr, loopAddr, pointAddr, ctrlNo, "详情测试-第3次");

        // 查询故障详情
        List<HitchlogDO> details = hitchlogService.getHitchlogDetail(
                TEST_DEVICE_ID, deviceAddr, loopAddr, pointAddr, ctrlNo);

        assertNotNull(details);
        assertTrue(details.size() >= 3, "应至少返回3条上报记录");

        // 验证按时间降序排列（selectListByDeviceAndPoint 按 createTime DESC）
        for (int i = 1; i < details.size(); i++) {
            assertTrue(!details.get(i).getCreateTime().isAfter(details.get(i - 1).getCreateTime()),
                    "应按创建时间降序排列");
        }

        log.info("[testGetHitchlogDetail][故障详情查询成功, 记录数={}]", details.size());
    }

    // ==================== 工具方法 ====================

    /**
     * 字节数组转 HEX 字符串
     */
    private String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02X", b));
        }
        return sb.toString();
    }
}
