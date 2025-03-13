package cn.iocoder.yudao.module.haoka.api.liantong.model.response;

import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopResponse;

import java.util.List;

/**
 * 消息获取接口响应类
 *
 * @author yandq
 * @since 2022-04-07
 */
public class KingMessageGetResponse extends ZopResponse {

    private List<KingMessageGetBody> body;

    public List<KingMessageGetBody> getBody() {
        return body;
    }

    public void setBody(List<KingMessageGetBody> body) {
        this.body = body;
    }

    public static class KingMessageGetBody {
        /**
         * 消息ID
         */
        private String id;
        /**
         * 商城订单号
         */
        private String order;
        /**
         * 创建时间：yyyy-MM-dd HH:mm:ss
         */
        private String time;
        /**
         * 下单选占号码
         */
        private String mobile;
        /**
         * 商城统一产品编码
         */
        private String product;
        /**
         * 合作方用户标识
         */
        private String openId;
        /**
         * 联系电话(个别接入方特有)
         */
        private String contactNumber;
        /**
         * 三级渠道(个别接入方特有)
         */
        private String threeChannels;
        /**
         * 公司编码(个别接入方特有)
         */
        private String randomCode;
        /**
         * 通用参数1，根据合作方特定业务特定落值
         */
        private String value1;
        /**
         * 通用参数2，根据合作方特定业务特定落值
         */
        private String value2;
        /**
         * 通用参数2，根据合作方特定业务特定落值
         */
        private String value3;
        /**
         * 通用参数2，根据合作方特定业务特定落值
         */
        private String value4;
        /**
         * 通用参数2，根据合作方特定业务特定落值
         */
        private String value5;
        /**
         * 通用参数2，根据合作方特定业务特定落值
         */
        private String value6;
        /**
         * 下单触点编码(也就是下单链接里带的channel参数，如08-1234-5678-9999)
         */
        private String touchApplyId;

        /**
         * 订单变更类型：1：激活,2：退单(激活前),3:转套餐(要根据产品id判断是否为享有特权的套餐),4：销户(激活后),6:首充数据同步,
         * C1：开户完成,E0：发货,SX:未支付超期,AX:未支付用户取消，SX和AX状态目前仅支持3.27接口同步订单
         */
        private String state;

        /**
         * SIM卡号/ICCID
         */
        private String sim;
        /**
         * state=6, 为首充金额,单位是分;state=E0,为物流商编码
         */
        private String lgtsId;
        /**
         * QQ号(个别接入方特有)
         */
        private String uin;
        /**
         * 合作方订单ID(个别接入方特有)
         */
        private String payOrderId;
        /**
         * CB订单号,激活时必传
         */
        private String cborder;
        /**
         * 物流单号 发货时必传
         */
        private String trackingNumber;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getOrder() {
            return order;
        }

        public void setOrder(String order) {
            this.order = order;
        }

        public String getTime() {
            return time;
        }

        public void setTime(String time) {
            this.time = time;
        }

        public String getMobile() {
            return mobile;
        }

        public void setMobile(String mobile) {
            this.mobile = mobile;
        }

        public String getProduct() {
            return product;
        }

        public void setProduct(String product) {
            this.product = product;
        }

        public String getOpenId() {
            return openId;
        }

        public void setOpenId(String openId) {
            this.openId = openId;
        }

        public String getContactNumber() {
            return contactNumber;
        }

        public void setContactNumber(String contactNumber) {
            this.contactNumber = contactNumber;
        }

        public String getThreeChannels() {
            return threeChannels;
        }

        public void setThreeChannels(String threeChannels) {
            this.threeChannels = threeChannels;
        }

        public String getRandomCode() {
            return randomCode;
        }

        public void setRandomCode(String randomCode) {
            this.randomCode = randomCode;
        }

        public String getValue1() {
            return value1;
        }

        public void setValue1(String value1) {
            this.value1 = value1;
        }

        public String getValue2() {
            return value2;
        }

        public void setValue2(String value2) {
            this.value2 = value2;
        }

        public String getValue3() {
            return value3;
        }

        public void setValue3(String value3) {
            this.value3 = value3;
        }

        public String getValue4() {
            return value4;
        }

        public void setValue4(String value4) {
            this.value4 = value4;
        }

        public String getValue5() {
            return value5;
        }

        public void setValue5(String value5) {
            this.value5 = value5;
        }

        public String getValue6() {
            return value6;
        }

        public void setValue6(String value6) {
            this.value6 = value6;
        }

        public String getTouchApplyId() {
            return touchApplyId;
        }

        public void setTouchApplyId(String touchApplyId) {
            this.touchApplyId = touchApplyId;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getSim() {
            return sim;
        }

        public void setSim(String sim) {
            this.sim = sim;
        }

        public String getLgtsId() {
            return lgtsId;
        }

        public void setLgtsId(String lgtsId) {
            this.lgtsId = lgtsId;
        }

        public String getUin() {
            return uin;
        }

        public void setUin(String uin) {
            this.uin = uin;
        }

        public String getPayOrderId() {
            return payOrderId;
        }

        public void setPayOrderId(String payOrderId) {
            this.payOrderId = payOrderId;
        }

        public String getCborder() {
            return cborder;
        }

        public void setCborder(String cborder) {
            this.cborder = cborder;
        }

        public String getTrackingNumber() {
            return trackingNumber;
        }

        public void setTrackingNumber(String trackingNumber) {
            this.trackingNumber = trackingNumber;
        }
    }
}
