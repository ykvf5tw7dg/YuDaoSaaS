package cn.iocoder.yudao.module.haoka.service.orderCatch;

import cn.iocoder.yudao.module.haoka.controller.admin.orderCatch.po.Message;
import com.doudian.open.core.AccessToken;

import java.util.List;

public interface OrderCatchService {
    /**
     * 查询订单列表
     */
    void syncOrder(AccessToken accessToken, long createTimeStart, long createTimeEnd);

    void catchOrders(List<Message<String>> catchRepVO);
}
