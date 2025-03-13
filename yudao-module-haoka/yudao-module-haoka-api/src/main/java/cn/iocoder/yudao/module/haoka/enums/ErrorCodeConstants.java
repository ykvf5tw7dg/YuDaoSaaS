package cn.iocoder.yudao.module.haoka.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

/**
 * haoka 错误码枚举类
 * <p>
 * haoka 系统，使用 1-910-000-000 段
 */
public interface ErrorCodeConstants {

    // ========== Demo 1_910_001_000 ==========
    ErrorCode DEMO_NOT_EXISTS = new ErrorCode(1_910_001_001, "好卡案例不存在");

    // ========== Product 1_801_001_000 ==========
    ErrorCode SUPERIOR_API_NOT_EXISTS = new ErrorCode(1_801_001_001, "上游API接口不存在");
    ErrorCode SUPERIOR_API_DEV_CONFIG_NOT_EXISTS = new ErrorCode(1_801_001_002, "上游API接口开发配置不存在");
    ErrorCode SUPERIOR_API_SKU_CONFIG_NOT_EXISTS = new ErrorCode(1_801_001_003, "上游API接口SKU要求配置不存在");
    ErrorCode SUPERIOR_PRODUCT_CONFIG_NOT_EXISTS = new ErrorCode(1_801_001_004, "产品对接上游配置不存在");
    ErrorCode PRODUCT_NOT_EXISTS = new ErrorCode(1_801_001_005, "产品/渠道不存在");
    ErrorCode PRODUCT_CHANNEL_NOT_EXISTS = new ErrorCode(1_801_001_005, "产品的渠道不存在");
    ErrorCode PRODUCT_LIMIT_CARD_NOT_EXISTS = new ErrorCode(1_801_001_005, "产品身份证限制不存在");
    ErrorCode PRODUCT_LIMIT_NOT_EXISTS = new ErrorCode(1_801_001_005, "产品限制条件不存在");
    ErrorCode PRODUCT_LIMIT_AREA_NOT_EXISTS = new ErrorCode(1_801_001_005, "产品区域配置不存在");
    ErrorCode PRODUCT_TYPE_NOT_EXISTS = new ErrorCode(1_801_001_005, "产品类型不存在");


    ErrorCode HAO_KA_PRODUCT_NOT_EXISTS = new ErrorCode(1_801_001_005, "产品/渠道不存在");

    ErrorCode ON_SALE_PRODUCT_NOT_EXISTS = new ErrorCode(1_801_001_021, "在售产品不存在");
    ErrorCode ORDERS_NOT_EXISTS = new ErrorCode(1_805_001_001, "订单不存在");
    ErrorCode ORDERS_NOT_AUDIT = new ErrorCode(1_805_001_001, "订单不能进行审核");
    ErrorCode ORDER_SOURCE_NOT_EXISTS = new ErrorCode(1_805_002_001, "订单来源配置不存在");
    ErrorCode ORDER_SOURCE_LIVE_NOT_EXISTS = new ErrorCode(1_805_003_001, "订单来源-直播间配置不存在");


    ErrorCode ADDRESS_VILLAGE_NOT_EXISTS = new ErrorCode(1_825_003_001, "乡村不存在");
    ErrorCode ADDRESS_PROVINCE_NOT_EXISTS = new ErrorCode(1_825_003_002, "省不存在");

    ErrorCode ADDRESS_STREET_NOT_EXISTS = new ErrorCode(1_825_003_003, "街道/镇不存在");

    ErrorCode ADDRESS_CITY_NOT_EXISTS = new ErrorCode(1_825_003_004, "市不存在");

    ErrorCode ADDRESS_AREA_NOT_EXISTS = new ErrorCode(1_825_003_005, "区县不存在");


    ErrorCode SUPERIOR_API_LOG_NOT_EXISTS = new ErrorCode(1_823_003_005, "订单接口记录不存在");
    ErrorCode BLACK_LIST_NOT_EXISTS = new ErrorCode(1_824_003_005, "黑名单不存在");
    ErrorCode SMS_TASK_NOT_EXISTS = new ErrorCode(1_824_123_005, "短信任务不存在");
    ErrorCode ORDER_OPERATE_LOG_NOT_EXISTS = new ErrorCode(1_826_001_001, "订单操作日志不存在");

    ErrorCode ORDER_SYNC_LOG_NOT_EXISTS = new ErrorCode(1_827_001_001, "抓单记录不存在");


    ErrorCode PRODUCT_EXITS = new ErrorCode(1_827_001_021, "产品已经存在");

    ErrorCode ADDRESS_MAPPER_NOT_EXISTS = new ErrorCode(1_822_022_021, "地址关系不存在");

    ErrorCode ADDRESS_MAPPER_NOT_CF = new ErrorCode(1_822_022_021, "地址关系重复");
}
