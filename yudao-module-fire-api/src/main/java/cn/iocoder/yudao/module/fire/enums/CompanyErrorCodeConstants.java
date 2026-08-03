package cn.iocoder.yudao.module.fire.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

/**
 * 企业/场所相关错误码常量
 *
 * 供 fire 和 system 模块共同引用，避免与 fire 模块自身的 ErrorCodeConstants 冲突。
 * 使用 1-002-029-xxx 和 1-002-030-xxx 段。
 */
public interface CompanyErrorCodeConstants {

    // ========== 企业 1-002-029-000 ==========
    ErrorCode COMPANY_NOT_EXISTS = new ErrorCode(1_002_029_000, "企业不存在");
    ErrorCode COMPANY_NOT_OPERATOR_TENANT = new ErrorCode(1_002_029_001, "只有运营商类型的租户才能创建企业");
    ErrorCode COMPANY_NAME_DUPLICATE = new ErrorCode(1_002_029_002, "已经存在该名字的企业");
    ErrorCode COMPANY_TENANT_CODE_EMPTY = new ErrorCode(1_002_029_003, "当前租户未设置租户代码，无法生成企业编码");
    ErrorCode COMPANY_HAS_PLACE = new ErrorCode(1_002_029_004, "该企业下存在场所，无法删除");

    // ========== 场所 1-002-030-000 ==========
    ErrorCode COMPANY_PLACE_NOT_EXISTS = new ErrorCode(1_002_030_000, "场所不存在");
    ErrorCode COMPANY_PLACE_NAME_DUPLICATE = new ErrorCode(1_002_030_001, "已经存在该名称的场所");
    ErrorCode COMPANY_PLACE_HAS_DEVICE = new ErrorCode(1_002_030_002, "该场所下存在设备，无法删除");

}
