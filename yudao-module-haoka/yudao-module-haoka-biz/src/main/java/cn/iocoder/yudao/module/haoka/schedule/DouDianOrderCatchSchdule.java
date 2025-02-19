package cn.iocoder.yudao.module.haoka.schedule;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.haoka.controller.admin.ordersynclog.vo.OrderSyncLogPageReqVO;
import cn.iocoder.yudao.module.haoka.controller.admin.ordersynclog.vo.OrderSyncLogSaveReqVO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.ordersynclog.OrderSyncLogDO;
import cn.iocoder.yudao.module.haoka.service.orderCatch.OrderCatchService;
import cn.iocoder.yudao.module.haoka.service.ordersynclog.OrderSyncLogService;
import com.doudian.open.core.AccessToken;
import com.doudian.open.core.AccessTokenBuilder;
import com.doudian.open.core.GlobalConfig;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;

/**
 * 抖音抓单
 */
@Slf4j
@Component
public class DouDianOrderCatchSchdule {

    private static final String SYNC_APP_KEY = "7381306825771091495"; // initAppKey
    private static final String SYNC_APP_SECRET = "09c06553-b77c-4712-aed9-84cbfe16ca13"; // initAppSecret
    /**
     * 天猫	0
     * 快手	1
     * 抖音	2
     * 拼多多 3
     * 京东	4
     */
    private static final String SYNC_TYPE = "2"; // 同步类型 抖音
    private static final Long SYNC_SHOP_ID = 20811777L; // 抖店店铺id
    @Resource
    OrderCatchService orderCatchService;

    @Resource
    private OrderSyncLogService orderSyncLogService;
    /**
     * 每20分钟执行一次
     */
//    @Scheduled(cron = "0 */20 * * * ?")
    public void catchOrder() {
        //        refreshToken();
        GlobalConfig.initAppKey(SYNC_APP_KEY);
        GlobalConfig.initAppSecret(SYNC_APP_SECRET);
//入参为code
        AccessToken accessToken= AccessTokenBuilder.build(SYNC_SHOP_ID);
        // 从数据库获取上一次同步的结束时间
        Long lastSyncTime = getLatestSyncTime();

        // 获取当前时间
        LocalDateTime now = LocalDateTime.now();
        long currentTimestamp = now.atZone(ZoneId.systemDefault()).toEpochSecond();

        // 如果没有同步记录，初始化为1天前
        LocalDateTime startDateTime;
        if (lastSyncTime == null) {
            startDateTime = now.minus(1, ChronoUnit.DAYS);
        } else {
            startDateTime = Instant.ofEpochSecond(lastSyncTime).atZone(ZoneId.systemDefault()).toLocalDateTime();
        }

        // 将LocalDateTime转换为秒级时间戳
        long createTimeStart = startDateTime.atZone(ZoneId.systemDefault()).toEpochSecond();
        long createTimeEnd = currentTimestamp;
        orderCatchService.syncOrder(accessToken, createTimeStart, createTimeEnd);
        log.info("结束-----------抖音--更新订单结束--------------------");
    }

    /**
     * 从数据库获取上一次同步的结束时间
     *
     * @return 上一次同步的结束时间戳
     */
    private Long getLatestSyncTime() {
        // 示例代码，实际需要通过你的数据库操作类获取
        OrderSyncLogPageReqVO orderSyncLogPageReqVO = new OrderSyncLogPageReqVO();
        orderSyncLogPageReqVO.setSyncType(SYNC_TYPE);
        orderSyncLogPageReqVO.setSyncShopId(String.valueOf(SYNC_SHOP_ID));
        PageResult<OrderSyncLogDO> orderSyncLogPage = orderSyncLogService.getOrderSyncLogPage(orderSyncLogPageReqVO);
        Long total = orderSyncLogPage.getTotal();
        if(total>0){
            return orderSyncLogPage.getList().get(0).getSyncEndTime();
        }
        return null;
    }

    /**
     * 保存同步记录到数据库
     *
     * @param createTimeEnd 同步结束时间
     * @param createTimeStart 同步开始时间
     */
    private void saveSyncLog(long createTimeEnd,long createTimeStart) {
        OrderSyncLogSaveReqVO saveReqVO = new OrderSyncLogSaveReqVO();
        saveReqVO.setSyncType(SYNC_TYPE);
        saveReqVO.setSyncEndTime(createTimeEnd);
        saveReqVO.setSyncCreateTime(createTimeStart); // 当前时间戳
        orderSyncLogService.createOrderSyncLog(saveReqVO); // 插入同步记录
    }
}
