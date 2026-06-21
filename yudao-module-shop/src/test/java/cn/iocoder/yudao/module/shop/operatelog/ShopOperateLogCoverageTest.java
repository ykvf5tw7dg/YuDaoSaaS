package cn.iocoder.yudao.module.shop.operatelog;

import cn.iocoder.yudao.module.shop.service.category.ShopCategoryServiceImpl;
import cn.iocoder.yudao.module.shop.service.member.ShopMemberServiceImpl;
import cn.iocoder.yudao.module.shop.service.point.ShopPointRuleServiceImpl;
import cn.iocoder.yudao.module.shop.service.product.ShopProductServiceImpl;
import cn.iocoder.yudao.module.shop.service.purchase.ShopPurchaseOrderServiceImpl;
import cn.iocoder.yudao.module.shop.service.sale.ShopSaleOrderServiceImpl;
import cn.iocoder.yudao.module.shop.service.security.ShopBackupServiceImpl;
import cn.iocoder.yudao.module.shop.service.security.ShopRestoreServiceImpl;
import cn.iocoder.yudao.module.shop.service.setting.ShopSettingServiceImpl;
import cn.iocoder.yudao.module.shop.service.supplier.ShopSupplierServiceImpl;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;

class ShopOperateLogCoverageTest {

    @Test
    void shopWriteOperations_haveOperateLogRecord() {
        List<MethodRef> methods = List.of(
                method(ShopCategoryServiceImpl.class, "createCategory"),
                method(ShopCategoryServiceImpl.class, "updateCategory"),
                method(ShopCategoryServiceImpl.class, "deleteCategory"),
                method(ShopCategoryServiceImpl.class, "deleteCategoryList"),
                method(ShopProductServiceImpl.class, "createProduct"),
                method(ShopProductServiceImpl.class, "updateProduct"),
                method(ShopProductServiceImpl.class, "updateProductPicture"),
                method(ShopProductServiceImpl.class, "deleteProductPicture"),
                method(ShopProductServiceImpl.class, "deleteProduct"),
                method(ShopProductServiceImpl.class, "deleteProductList"),
                method(ShopMemberServiceImpl.class, "createMember"),
                method(ShopMemberServiceImpl.class, "updateMember"),
                method(ShopMemberServiceImpl.class, "adjustMemberPoint"),
                method(ShopMemberServiceImpl.class, "deleteMember"),
                method(ShopMemberServiceImpl.class, "deleteMemberList"),
                method(ShopPointRuleServiceImpl.class, "createPointRule"),
                method(ShopPointRuleServiceImpl.class, "updatePointRule"),
                method(ShopPointRuleServiceImpl.class, "deletePointRule"),
                method(ShopPointRuleServiceImpl.class, "deletePointRuleList"),
                method(ShopSaleOrderServiceImpl.class, "createSaleOrder"),
                method(ShopSaleOrderServiceImpl.class, "cancelSaleOrder"),
                method(ShopPurchaseOrderServiceImpl.class, "createPurchaseOrder"),
                method(ShopPurchaseOrderServiceImpl.class, "cancelPurchaseOrder"),
                method(ShopPurchaseOrderServiceImpl.class, "createPurchasePayment"),
                method(ShopPurchaseOrderServiceImpl.class, "updatePurchasePayment"),
                method(ShopPurchaseOrderServiceImpl.class, "deletePurchasePayment"),
                method(ShopSupplierServiceImpl.class, "createSupplier"),
                method(ShopSupplierServiceImpl.class, "updateSupplier"),
                method(ShopSupplierServiceImpl.class, "deleteSupplier"),
                method(ShopSupplierServiceImpl.class, "deleteSupplierList"),
                method(ShopBackupServiceImpl.class, "createBackup"),
                method(ShopBackupServiceImpl.class, "deleteBackup"),
                method(ShopBackupServiceImpl.class, "deleteBackupList"),
                method(ShopBackupServiceImpl.class, "deleteBackupFile"),
                method(ShopBackupServiceImpl.class, "cleanupExpiredBackupFiles"),
                method(ShopRestoreServiceImpl.class, "createRestore"),
                method(ShopSettingServiceImpl.class, "updateSetting")
        );

        for (MethodRef method : methods) {
            LogRecord logRecord = findLogRecord(method);
            assertFalse(logRecord.type().isBlank(), method + " should define type");
            assertFalse(logRecord.subType().isBlank(), method + " should define subType");
            assertFalse(logRecord.bizNo().isBlank(), method + " should define bizNo");
            assertFalse(logRecord.success().isBlank(), method + " should define success message");
        }
    }

    private static MethodRef method(Class<?> type, String name) {
        return new MethodRef(type, name);
    }

    private static LogRecord findLogRecord(MethodRef method) {
        for (Method candidate : method.type().getDeclaredMethods()) {
            if (candidate.getName().equals(method.name())) {
                LogRecord logRecord = candidate.getAnnotation(LogRecord.class);
                if (logRecord != null) {
                    return logRecord;
                }
            }
        }
        throw new AssertionError(method + " should have @LogRecord");
    }

    private record MethodRef(Class<?> type, String name) {
        @Override
        public String toString() {
            return type.getSimpleName() + "#" + name;
        }
    }

}
