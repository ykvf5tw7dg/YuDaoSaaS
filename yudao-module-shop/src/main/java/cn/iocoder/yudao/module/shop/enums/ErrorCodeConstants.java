package cn.iocoder.yudao.module.shop.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

/**
 * Shop 错误码枚举类。
 *
 * shop 系统，使用 1-080-000-000 段。
 */
public interface ErrorCodeConstants {

    // ========== 商品分类 1-080-001-000 ==========
    ErrorCode SHOP_CATEGORY_NOT_EXISTS = new ErrorCode(1_080_001_000, "商品分类不存在");
    ErrorCode SHOP_CATEGORY_EXISTS_CHILDREN = new ErrorCode(1_080_001_001, "存在子分类，无法删除");
    ErrorCode SHOP_CATEGORY_USED_BY_PRODUCT = new ErrorCode(1_080_001_002, "商品分类已被商品使用，无法删除");
    ErrorCode SHOP_CATEGORY_NAME_DUPLICATE = new ErrorCode(1_080_001_003, "商品分类名称【{}】已存在");

    // ========== 商品信息 1-080-002-000 ==========
    ErrorCode SHOP_PRODUCT_NOT_EXISTS = new ErrorCode(1_080_002_000, "商品不存在");
    ErrorCode SHOP_PRODUCT_STOCK_NOT_ENOUGH = new ErrorCode(1_080_002_001, "商品【{}】库存不足");
    ErrorCode SHOP_PRODUCT_DISABLED = new ErrorCode(1_080_002_002, "商品【{}】已停用");
    ErrorCode SHOP_PRODUCT_PICTURE_INVALID = new ErrorCode(1_080_002_003, "商品图片必须是有效图片文件");

    // ========== 会员 1-080-003-000 ==========
    ErrorCode SHOP_MEMBER_NOT_EXISTS = new ErrorCode(1_080_003_000, "会员不存在");
    ErrorCode SHOP_MEMBER_MOBILE_DUPLICATE = new ErrorCode(1_080_003_001, "手机号【{}】已经存在会员");
    ErrorCode SHOP_MEMBER_DISABLED = new ErrorCode(1_080_003_002, "会员【{}】已停用");
    ErrorCode SHOP_MEMBER_POINT_NOT_ENOUGH = new ErrorCode(1_080_003_003, "会员积分不足，无法扣减");
    ErrorCode SHOP_MEMBER_POINT_DELTA_ZERO = new ErrorCode(1_080_003_004, "积分变动值不能为 0");

    // ========== 积分规则 1-080-004-000 ==========
    ErrorCode SHOP_POINT_RULE_NOT_EXISTS = new ErrorCode(1_080_004_000, "积分规则不存在");
    ErrorCode SHOP_POINT_RULE_ENABLED_DUPLICATE = new ErrorCode(1_080_004_001, "同一时间只能启用一个积分规则");
    ErrorCode SHOP_POINT_RULE_EFFECTIVE_TIME_INVALID = new ErrorCode(1_080_004_002, "积分规则生效结束时间不能早于开始时间");

    // ========== 出售订单 1-080-005-000 ==========
    ErrorCode SHOP_SALE_ORDER_NOT_EXISTS = new ErrorCode(1_080_005_000, "出售订单不存在");
    ErrorCode SHOP_SALE_ORDER_ITEM_EMPTY = new ErrorCode(1_080_005_001, "出售订单商品明细不能为空");
    ErrorCode SHOP_SALE_ORDER_CANCELLED = new ErrorCode(1_080_005_002, "出售订单已经取消");
    ErrorCode SHOP_SALE_ORDER_PAID_ADJUSTMENT_REASON_REQUIRED = new ErrorCode(1_080_005_003, "调整实付金额时必须填写改价原因");

    // ========== 供应商 1-080-006-000 ==========
    ErrorCode SHOP_SUPPLIER_NOT_EXISTS = new ErrorCode(1_080_006_000, "供应商不存在");
    ErrorCode SHOP_SUPPLIER_DISABLED = new ErrorCode(1_080_006_001, "供应商【{}】已停用");

    // ========== 进货订单 1-080-007-000 ==========
    ErrorCode SHOP_PURCHASE_ORDER_NOT_EXISTS = new ErrorCode(1_080_007_000, "进货单不存在");
    ErrorCode SHOP_PURCHASE_ORDER_ITEM_EMPTY = new ErrorCode(1_080_007_001, "进货商品明细不能为空");
    ErrorCode SHOP_PURCHASE_ORDER_CANCELLED = new ErrorCode(1_080_007_002, "进货单已经取消");
    ErrorCode SHOP_PURCHASE_ORDER_PAYMENT_AMOUNT_INVALID = new ErrorCode(1_080_007_003, "还款金额不能大于进货单欠款金额");
    ErrorCode SHOP_PURCHASE_ORDER_ITEM_PRODUCT_INVALID = new ErrorCode(1_080_007_004, "请选择已有商品或填写完整的新商品信息");
    ErrorCode SHOP_PURCHASE_PAYMENT_NOT_EXISTS = new ErrorCode(1_080_007_005, "进货还款记录不存在");

    // ========== 数据安全 1-080-008-000 ==========
    ErrorCode SHOP_BACKUP_NOT_EXISTS = new ErrorCode(1_080_008_000, "备份记录不存在");
    ErrorCode SHOP_BACKUP_CREATE_FAILED = new ErrorCode(1_080_008_001, "数据备份失败：{}");
    ErrorCode SHOP_BACKUP_FILE_NOT_EXISTS = new ErrorCode(1_080_008_002, "备份文件不存在");
    ErrorCode SHOP_RESTORE_BACKUP_NOT_SUCCESS = new ErrorCode(1_080_008_003, "只能恢复成功状态的备份");
    ErrorCode SHOP_RESTORE_FAILED = new ErrorCode(1_080_008_004, "数据恢复失败：{}");
    ErrorCode SHOP_SENSITIVE_ACCESS_DENIED = new ErrorCode(1_080_008_005, "敏感数据访问密码错误");
    ErrorCode SHOP_BACKUP_FILE_LIST_FAILED = new ErrorCode(1_080_008_006, "读取备份文件列表失败：{}");
    ErrorCode SHOP_BACKUP_DELETE_ONLY_MANUAL = new ErrorCode(1_080_008_007, "只能清理用户手动触发的备份文件");
    ErrorCode SHOP_BACKUP_RECENT_MANUAL_NEEDS_PASSWORD = new ErrorCode(1_080_008_008, "6 小时内已存在未删除的手动备份，备份文件是：{}，请输入数据库密码后再创建备份");
    ErrorCode SHOP_BACKUP_FILE_PATH_INVALID = new ErrorCode(1_080_008_009, "备份文件路径不合法");
    ErrorCode SHOP_BACKUP_FORMAT_UNSUPPORTED = new ErrorCode(1_080_008_010, "备份文件格式版本不支持：{}");
    ErrorCode SHOP_BACKUP_SYSTEM_PERMISSION_DENIED = new ErrorCode(1_080_008_011, "缺少完整系统备份权限");

}
