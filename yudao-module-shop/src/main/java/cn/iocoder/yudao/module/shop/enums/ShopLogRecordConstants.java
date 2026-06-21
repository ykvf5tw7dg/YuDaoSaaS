package cn.iocoder.yudao.module.shop.enums;

/**
 * Shop 操作日志常量。
 */
public interface ShopLogRecordConstants {

    String SHOP_CATEGORY_TYPE = "SHOP 商品分类";
    String SHOP_CATEGORY_CREATE_SUB_TYPE = "创建商品分类";
    String SHOP_CATEGORY_UPDATE_SUB_TYPE = "修改商品分类";
    String SHOP_CATEGORY_DELETE_SUB_TYPE = "删除商品分类";
    String SHOP_CATEGORY_DELETE_LIST_SUB_TYPE = "批量删除商品分类";

    String SHOP_PRODUCT_TYPE = "SHOP 商品";
    String SHOP_PRODUCT_CREATE_SUB_TYPE = "创建商品";
    String SHOP_PRODUCT_UPDATE_SUB_TYPE = "修改商品";
    String SHOP_PRODUCT_UPDATE_PICTURE_SUB_TYPE = "上传商品图片";
    String SHOP_PRODUCT_DELETE_PICTURE_SUB_TYPE = "删除商品图片";
    String SHOP_PRODUCT_DELETE_SUB_TYPE = "删除商品";
    String SHOP_PRODUCT_DELETE_LIST_SUB_TYPE = "批量删除商品";

    String SHOP_MEMBER_TYPE = "SHOP 会员";
    String SHOP_MEMBER_CREATE_SUB_TYPE = "创建会员";
    String SHOP_MEMBER_UPDATE_SUB_TYPE = "修改会员";
    String SHOP_MEMBER_ADJUST_POINT_SUB_TYPE = "调整会员积分";
    String SHOP_MEMBER_DELETE_SUB_TYPE = "删除会员";
    String SHOP_MEMBER_DELETE_LIST_SUB_TYPE = "批量删除会员";

    String SHOP_POINT_RULE_TYPE = "SHOP 积分规则";
    String SHOP_POINT_RULE_CREATE_SUB_TYPE = "创建积分规则";
    String SHOP_POINT_RULE_UPDATE_SUB_TYPE = "修改积分规则";
    String SHOP_POINT_RULE_DELETE_SUB_TYPE = "删除积分规则";
    String SHOP_POINT_RULE_DELETE_LIST_SUB_TYPE = "批量删除积分规则";

    String SHOP_SALE_ORDER_TYPE = "SHOP 出售订单";
    String SHOP_SALE_ORDER_CREATE_SUB_TYPE = "创建出售订单";
    String SHOP_SALE_ORDER_CANCEL_SUB_TYPE = "取消出售订单";

    String SHOP_PURCHASE_ORDER_TYPE = "SHOP 进货订单";
    String SHOP_PURCHASE_ORDER_CREATE_SUB_TYPE = "创建进货订单";
    String SHOP_PURCHASE_ORDER_CANCEL_SUB_TYPE = "取消进货订单";

    String SHOP_PURCHASE_PAYMENT_TYPE = "SHOP 进货还款";
    String SHOP_PURCHASE_PAYMENT_CREATE_SUB_TYPE = "新增进货还款";
    String SHOP_PURCHASE_PAYMENT_UPDATE_SUB_TYPE = "修改进货还款";
    String SHOP_PURCHASE_PAYMENT_DELETE_SUB_TYPE = "删除进货还款";

    String SHOP_SUPPLIER_TYPE = "SHOP 供应商";
    String SHOP_SUPPLIER_CREATE_SUB_TYPE = "创建供应商";
    String SHOP_SUPPLIER_UPDATE_SUB_TYPE = "修改供应商";
    String SHOP_SUPPLIER_DELETE_SUB_TYPE = "删除供应商";
    String SHOP_SUPPLIER_DELETE_LIST_SUB_TYPE = "批量删除供应商";

    String SHOP_BACKUP_TYPE = "SHOP 数据备份";
    String SHOP_BACKUP_CREATE_SUB_TYPE = "创建数据备份";
    String SHOP_BACKUP_DELETE_SUB_TYPE = "删除备份记录";
    String SHOP_BACKUP_DELETE_LIST_SUB_TYPE = "批量删除备份记录";
    String SHOP_BACKUP_DELETE_FILE_SUB_TYPE = "删除备份文件";
    String SHOP_BACKUP_CLEANUP_EXPIRED_SUB_TYPE = "清理过期备份文件";

    String SHOP_RESTORE_TYPE = "SHOP 数据恢复";
    String SHOP_RESTORE_CREATE_SUB_TYPE = "创建数据恢复";

    String SHOP_SETTING_TYPE = "SHOP 业务设置";
    String SHOP_SETTING_UPDATE_SUB_TYPE = "修改业务设置";

}
