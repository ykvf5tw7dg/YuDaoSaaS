package cn.iocoder.yudao.module.haoka.service.orderCatch;

import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;
import cn.iocoder.yudao.module.haoka.controller.admin.orderCatch.po.Message;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.doudian.open.api.order_logisticsCompanyList.data.DataItem;
import com.doudian.open.api.order_orderDetail.data.OrderOrderDetailData;
import com.doudian.open.gson.Gson;
import com.doudian.open.msg.refund_RefundCreated.param.RefundRefundCreatedParam;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import java.util.List;

@Import(DouDianOrderCatchServiceImpl.class)
public class DouDianOrderCatchServiceImplTest extends BaseDbUnitTest {
    @Resource
    private DouDianOrderCatchServiceImpl orderCatchService;
    @Test
    public void syncOrder() {
//        long createTimeStart, long createTimeEnd
//        orderCatchService.syncOrder();
    }

    @Test
    public void testOrderDetail() {
        // 创建 DouDianOrderCatchServiceImpl 对象
        DouDianOrderCatchServiceImpl service = new DouDianOrderCatchServiceImpl();

        // 模拟传入的 shopOrderId
        String shopOrderId = "6939514703116113670";

        // 调用 orderDetail 方法
        OrderOrderDetailData data = service.orderDetail(shopOrderId);

        // 进行断言，检查返回的数据是否符合预期
        System.out.println(data);
        // 可以根据具体的业务逻辑添加更多的断言
    }

    @Test
    public void testOrderDetail1() {
String orderString = "[{\"tag\":\"xxx\",\"msgId\":\"0443477XXXXXXX48874::xxx:1618990587:6837374XXXXXXX89128\",\"data\":{\"aftersale_id\":7000893114000949000,\"aftersale_status\":6,\"aftersale_type\":2,\"apply_time\":1630022518,\"p_id\":4835804142146757000,\"reason_code\":1,\"refund_amount\":8900,\"refund_post_amount\":0,\"refund_voucher_num\":0,\"return_book_info\":{\"encrypt_addr\":\"北京市海淀区海淀街道海淀街道海淀大街x号xx大厦x楼xxx室\",\"send_type\":1,\"time_begin\":\"09:00\",\"time_end\":\"11:00\"},\"s_id\":4835804142146757000,\"shop_id\":10437917,\"update_time\":\"2022-09-02T10:27:50+08:00\"}}]";
        Gson gson = new Gson();
        List<Message> parse = JSON.parseArray(orderString, Message.class);
        for (Message message : parse) {
            RefundRefundCreatedParam refundRefundCreatedParam = gson.fromJson(message.getData()+"", RefundRefundCreatedParam.class);
            System.out.println();
        }
    }

    @Test
    public void logisticsCompanyList() {
        // 创建 DouDianOrderCatchServiceImpl 对象
        DouDianOrderCatchServiceImpl service = new DouDianOrderCatchServiceImpl();

        List<DataItem> dataItems = orderCatchService.logisticsCompanyList();
        System.out.println(dataItems);

    }


}
