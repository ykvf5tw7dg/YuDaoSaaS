package cn.iocoder.yudao.module.business.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

public interface ErrorCodeConstants {
    // ========== 产品管理 1_001_100_000 ==========
    ErrorCode PRODUCT_NOT_EXISTS = new ErrorCode(1_001_100_000, "产品管理不存在");
    ErrorCode PRODUCT_NAME_EXISTS = new ErrorCode(1_001_100_001, "产品名称已存在");

    // ========== 店铺信息 1_001_200_000 ==========
    ErrorCode SHOP_NOT_EXISTS = new ErrorCode(1_001_200_000, "店铺信息不存在");
    ErrorCode VOLCENGINE_API_KEY_ERROR = new ErrorCode(1_001_200_001, "获取火山引擎API密钥错误");

    // ========== 店铺商品 1_001_300_000 ==========
    ErrorCode SHOP_PRODUCT_NOT_EXISTS = new ErrorCode(1_001_300_000, "店铺商品不存在");
    ErrorCode TENANT_NOT_EXISTS = new ErrorCode(1_001_300_001, "租户不存在");
    ErrorCode NOTE_COUNT_NOT_ENOUGH = new ErrorCode(1_001_300_002, "笔记数量不足");

    // ========== 产品分类 1_001_400_000 ==========
    ErrorCode PRODUCT_TYPE_NOT_EXISTS = new ErrorCode(1_001_400_000, "产品分类不存在");

    // ========== 订单 1_001_500_000 ==========
    ErrorCode ORDER_NOT_EXISTS = new ErrorCode(1_001_500_000, "订单不存在");
    ErrorCode ORDER_BILL_OF_LADING_PARAM_ERROR = new ErrorCode(1_001_500_001, "请选择支付时间/创建时间/发货时间之一");
    ErrorCode ORDER_DEFAULT_SETTLEMENT_PRICE_CONFIG_NOT_EXISTS = new ErrorCode(1_001_500_002, "订单默认结算价格配置不存在");

    // ========== 订单条目 1_001_600_000 ==========
    ErrorCode ORDER_ITEM_NOT_EXISTS = new ErrorCode(1_001_600_000, "订单条目不存在");   

    // ========== 结算 1_001_700_000 ==========
    ErrorCode SETTLEMENT_NOT_EXISTS = new ErrorCode(1_001_700_000, "结算不存在");
    ErrorCode SETTLEMENT_CREATE_PARAM_ERROR = new ErrorCode(1_001_700_001, "结算创建参数错误");

    // ========== 图片扩展 1_001_800_000 ==========
    ErrorCode IMAGE_EXPAND_NOT_EXISTS = new ErrorCode(1_001_800_000, "图片扩展失败");
}