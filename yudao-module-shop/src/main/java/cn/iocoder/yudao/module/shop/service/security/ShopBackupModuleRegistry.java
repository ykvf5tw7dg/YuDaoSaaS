package cn.iocoder.yudao.module.shop.service.security;

import java.util.List;

/**
 * Shop 备份恢复模块表清单。
 */
final class ShopBackupModuleRegistry {

    static final List<String> SHOP_BUSINESS_TABLES = List.of(
            "shop_category",
            "shop_product",
            "shop_stock_record",
            "shop_member",
            "shop_point_rule",
            "shop_setting",
            "shop_supplier",
            "shop_sale_order",
            "shop_sale_order_item",
            "shop_purchase_order",
            "shop_purchase_order_item",
            "shop_purchase_payment_record",
            "shop_member_point_record"
    );

    static final List<String> SHOP_SECURITY_TABLES = List.of(
            "shop_backup_record",
            "shop_backup_delete_record",
            "shop_restore_record"
    );

    static final List<String> SHOP_SYSTEM_TABLES = List.of(
            "system_menu",
            "system_role_menu",
            "infra_job"
    );

    static final List<String> SYSTEM_IDENTITY_TABLES = List.of(
            "system_tenant",
            "system_users",
            "system_user_role",
            "system_user_post",
            "system_role",
            "system_dept",
            "system_post"
    );

    static final List<String> SYSTEM_DICT_TABLES = List.of(
            "system_dict_type",
            "system_dict_data"
    );

    static final List<String> INFRA_BASE_TABLES = List.of(
            "infra_config",
            "infra_file",
            "infra_file_config",
            "infra_file_content"
    );

    static final List<String> SYSTEM_AUDIT_TABLES = List.of(
            "system_operate_log",
            "system_login_log",
            "infra_api_access_log",
            "infra_api_error_log",
            "infra_job_log"
    );

    private ShopBackupModuleRegistry() {
    }

}
