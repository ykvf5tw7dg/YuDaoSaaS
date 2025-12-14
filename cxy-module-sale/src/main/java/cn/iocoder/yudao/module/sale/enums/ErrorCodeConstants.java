package cn.iocoder.yudao.module.sale.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

/**
 * System 错误码枚举类
 *
 * system 系统，使用 1-002-000-000 段
 */
public interface ErrorCodeConstants {

    ErrorCode CUSTOMER_NOT_EXISTS = new ErrorCode(1_050_000_001, "集团不存在");
    ErrorCode CUSTOMER_IMPORT_LIST_IS_EMPTY = new ErrorCode(1_050_000_002, "导入集团客户数据不能为空！");
    ErrorCode CUSTOMER_CREATE_ID_AND_NAME_NOT_NULL = new ErrorCode(1_050_000_003, "客户ID和名称均不能为空！");
    ErrorCode CUSTOMER_NAME_EXISTS = new ErrorCode(1_050_000_004, "已存在名为【{}】的客户！");
}
