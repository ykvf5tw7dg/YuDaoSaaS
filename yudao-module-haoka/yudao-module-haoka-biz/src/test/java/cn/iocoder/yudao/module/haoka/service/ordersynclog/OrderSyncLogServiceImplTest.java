package cn.iocoder.yudao.module.haoka.service.ordersynclog;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import jakarta.annotation.Resource;

import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;

import cn.iocoder.yudao.module.haoka.controller.admin.ordersynclog.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.ordersynclog.OrderSyncLogDO;
import cn.iocoder.yudao.module.haoka.dal.mysql.ordersynclog.OrderSyncLogMapper;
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
 * {@link OrderSyncLogServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(OrderSyncLogServiceImpl.class)
public class OrderSyncLogServiceImplTest extends BaseDbUnitTest {

    @Resource
    private OrderSyncLogServiceImpl orderSyncLogService;

    @Resource
    private OrderSyncLogMapper orderSyncLogMapper;

    @Test
    public void testCreateOrderSyncLog_success() {
        // 准备参数
        OrderSyncLogSaveReqVO createReqVO = randomPojo(OrderSyncLogSaveReqVO.class).setId(null);

        // 调用
        Long orderSyncLogId = orderSyncLogService.createOrderSyncLog(createReqVO);
        // 断言
        assertNotNull(orderSyncLogId);
        // 校验记录的属性是否正确
        OrderSyncLogDO orderSyncLog = orderSyncLogMapper.selectById(orderSyncLogId);
        assertPojoEquals(createReqVO, orderSyncLog, "id");
    }

    @Test
    public void testUpdateOrderSyncLog_success() {
        // mock 数据
        OrderSyncLogDO dbOrderSyncLog = randomPojo(OrderSyncLogDO.class);
        orderSyncLogMapper.insert(dbOrderSyncLog);// @Sql: 先插入出一条存在的数据
        // 准备参数
        OrderSyncLogSaveReqVO updateReqVO = randomPojo(OrderSyncLogSaveReqVO.class, o -> {
            o.setId(dbOrderSyncLog.getId()); // 设置更新的 ID
        });

        // 调用
        orderSyncLogService.updateOrderSyncLog(updateReqVO);
        // 校验是否更新正确
        OrderSyncLogDO orderSyncLog = orderSyncLogMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, orderSyncLog);
    }

    @Test
    public void testUpdateOrderSyncLog_notExists() {
        // 准备参数
        OrderSyncLogSaveReqVO updateReqVO = randomPojo(OrderSyncLogSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> orderSyncLogService.updateOrderSyncLog(updateReqVO), ORDER_SYNC_LOG_NOT_EXISTS);
    }

    @Test
    public void testDeleteOrderSyncLog_success() {
        // mock 数据
        OrderSyncLogDO dbOrderSyncLog = randomPojo(OrderSyncLogDO.class);
        orderSyncLogMapper.insert(dbOrderSyncLog);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbOrderSyncLog.getId();

        // 调用
        orderSyncLogService.deleteOrderSyncLog(id);
       // 校验数据不存在了
       assertNull(orderSyncLogMapper.selectById(id));
    }

    @Test
    public void testDeleteOrderSyncLog_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> orderSyncLogService.deleteOrderSyncLog(id), ORDER_SYNC_LOG_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetOrderSyncLogPage() {
       // mock 数据
       OrderSyncLogDO dbOrderSyncLog = randomPojo(OrderSyncLogDO.class, o -> { // 等会查询到
           o.setSyncType(null);
           o.setSyncShopId(null);
           o.setSyncEndTime(null);
           o.setSyncCreateTime(null);
           o.setCreateTime(null);
       });
       orderSyncLogMapper.insert(dbOrderSyncLog);
       // 测试 syncType 不匹配
       orderSyncLogMapper.insert(cloneIgnoreId(dbOrderSyncLog, o -> o.setSyncType(null)));
       // 测试 syncShopId 不匹配
       orderSyncLogMapper.insert(cloneIgnoreId(dbOrderSyncLog, o -> o.setSyncShopId(null)));
       // 测试 syncEndTime 不匹配
       orderSyncLogMapper.insert(cloneIgnoreId(dbOrderSyncLog, o -> o.setSyncEndTime(null)));
       // 测试 syncCreateTime 不匹配
       orderSyncLogMapper.insert(cloneIgnoreId(dbOrderSyncLog, o -> o.setSyncCreateTime(null)));
       // 测试 createTime 不匹配
       orderSyncLogMapper.insert(cloneIgnoreId(dbOrderSyncLog, o -> o.setCreateTime(null)));
       // 准备参数
       OrderSyncLogPageReqVO reqVO = new OrderSyncLogPageReqVO();
       reqVO.setSyncType(null);
       reqVO.setSyncShopId(null);
//       reqVO.setSyncEndTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
//       reqVO.setSyncCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<OrderSyncLogDO> pageResult = orderSyncLogService.getOrderSyncLogPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbOrderSyncLog, pageResult.getList().get(0));
    }

}