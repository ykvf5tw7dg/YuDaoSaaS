package cn.iocoder.yudao.module.map.enums;
import cn.iocoder.yudao.framework.common.exception.ErrorCode;
public interface ErrorCodeConstants {

    // ========== 高德关键字搜索记录  1-050-000-000 ==========
    // ========== 高德关键字搜索记录 TODO 补充编号 ==========
    ErrorCode KEYWORD_SEARCH_NOT_EXISTS = new ErrorCode(1_050_001_000, "高德关键字搜索记录不存在");

    ErrorCode POIS_NOT_EXISTS = new ErrorCode(1_050_002_000, "高德POI基础信息不存在");
}
