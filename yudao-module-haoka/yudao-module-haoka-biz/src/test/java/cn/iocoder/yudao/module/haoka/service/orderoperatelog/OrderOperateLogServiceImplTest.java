package cn.iocoder.yudao.module.haoka.service.orderoperatelog;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import jakarta.annotation.Resource;

import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;

import cn.iocoder.yudao.module.haoka.controller.admin.orderoperatelog.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.orderoperatelog.OrderOperateLogDO;
import cn.iocoder.yudao.module.haoka.dal.mysql.orderoperatelog.OrderOperateLogMapper;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

import jakarta.annotation.Resource;
import org.springframework.context.annotation.Import;
import java.util.*;
import java.time.LocalDateTime;

import static cn.hutool.core.util.RandomUtil.*;
import static cn.iocoder.yudao.module.haoka.enums.ErrorCodeConstants.*;
import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.*;
import static cn.iocoder.yudao.framework.test.core.util.RandomUtils.*;
import static cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils.*;
import static cn.iocoder.yudao.framework.common.util.object.ObjectUtils.*;
import static cn.iocoder.yudao.framework.common.util.date.DateUtils.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * {@link OrderOperateLogServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(OrderOperateLogServiceImpl.class)
public class OrderOperateLogServiceImplTest extends BaseDbUnitTest {

    @Resource
    private OrderOperateLogServiceImpl orderOperateLogService;

    @Resource
    private OrderOperateLogMapper orderOperateLogMapper;

    @Test
    public void testCreateOrderOperateLog_success() {
        // 准备参数
        OrderOperateLogSaveReqVO createReqVO = randomPojo(OrderOperateLogSaveReqVO.class).setId(null);

        // 调用
        Long orderOperateLogId = orderOperateLogService.createOrderOperateLog(createReqVO);
        // 断言
        assertNotNull(orderOperateLogId);
        // 校验记录的属性是否正确
        OrderOperateLogDO orderOperateLog = orderOperateLogMapper.selectById(orderOperateLogId);
        assertPojoEquals(createReqVO, orderOperateLog, "id");
    }

    @Test
    public void testUpdateOrderOperateLog_success() {
        // mock 数据
        OrderOperateLogDO dbOrderOperateLog = randomPojo(OrderOperateLogDO.class);
        orderOperateLogMapper.insert(dbOrderOperateLog);// @Sql: 先插入出一条存在的数据
        // 准备参数
        OrderOperateLogSaveReqVO updateReqVO = randomPojo(OrderOperateLogSaveReqVO.class, o -> {
            o.setId(dbOrderOperateLog.getId()); // 设置更新的 ID
        });

        // 调用
        orderOperateLogService.updateOrderOperateLog(updateReqVO);
        // 校验是否更新正确
        OrderOperateLogDO orderOperateLog = orderOperateLogMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, orderOperateLog);
    }

    @Test
    public void testUpdateOrderOperateLog_notExists() {
        // 准备参数
        OrderOperateLogSaveReqVO updateReqVO = randomPojo(OrderOperateLogSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> orderOperateLogService.updateOrderOperateLog(updateReqVO), ORDER_OPERATE_LOG_NOT_EXISTS);
    }

    @Test
    public void testDeleteOrderOperateLog_success() {
        // mock 数据
        OrderOperateLogDO dbOrderOperateLog = randomPojo(OrderOperateLogDO.class);
        orderOperateLogMapper.insert(dbOrderOperateLog);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbOrderOperateLog.getId();

        // 调用
        orderOperateLogService.deleteOrderOperateLog(id);
       // 校验数据不存在了
       assertNull(orderOperateLogMapper.selectById(id));
    }

    @Test
    public void testDeleteOrderOperateLog_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> orderOperateLogService.deleteOrderOperateLog(id), ORDER_OPERATE_LOG_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetOrderOperateLogPage() {
       // mock 数据
       OrderOperateLogDO dbOrderOperateLog = randomPojo(OrderOperateLogDO.class, o -> { // 等会查询到
           o.setOrderId(null);
           o.setMsg(null);
           o.setMsgSource(null);
           o.setMsgType(null);
           o.setRemark(null);
           o.setDeptId(null);
           o.setCreateTime(null);
       });
       orderOperateLogMapper.insert(dbOrderOperateLog);
       // 测试 orderId 不匹配
       orderOperateLogMapper.insert(cloneIgnoreId(dbOrderOperateLog, o -> o.setOrderId(null)));
       // 测试 msg 不匹配
       orderOperateLogMapper.insert(cloneIgnoreId(dbOrderOperateLog, o -> o.setMsg(null)));
       // 测试 msgSource 不匹配
       orderOperateLogMapper.insert(cloneIgnoreId(dbOrderOperateLog, o -> o.setMsgSource(null)));
       // 测试 msgType 不匹配
       orderOperateLogMapper.insert(cloneIgnoreId(dbOrderOperateLog, o -> o.setMsgType(null)));
       // 测试 remark 不匹配
       orderOperateLogMapper.insert(cloneIgnoreId(dbOrderOperateLog, o -> o.setRemark(null)));
       // 测试 deptId 不匹配
       orderOperateLogMapper.insert(cloneIgnoreId(dbOrderOperateLog, o -> o.setDeptId(null)));
       // 测试 createTime 不匹配
       orderOperateLogMapper.insert(cloneIgnoreId(dbOrderOperateLog, o -> o.setCreateTime(null)));
       // 准备参数
       OrderOperateLogPageReqVO reqVO = new OrderOperateLogPageReqVO();
       reqVO.setOrderId(null);
       reqVO.setMsg(null);
       reqVO.setMsgSource(null);
       reqVO.setMsgType(null);
       reqVO.setRemark(null);
       reqVO.setDeptId(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<OrderOperateLogDO> pageResult = orderOperateLogService.getOrderOperateLogPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbOrderOperateLog, pageResult.getList().get(0));
    }

}