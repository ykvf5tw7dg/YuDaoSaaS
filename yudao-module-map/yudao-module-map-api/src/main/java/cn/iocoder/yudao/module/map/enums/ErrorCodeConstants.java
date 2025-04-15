package cn.iocoder.yudao.module.map.enums;
import cn.iocoder.yudao.framework.common.exception.ErrorCode;
public interface ErrorCodeConstants {

    // ========== 高德关键字搜索记录  1-050-000-000 ==========
    // ========== 高德关键字搜索记录 TODO 补充编号 ==========

    ErrorCode POIS_DATA_REQUEST = new ErrorCode(1_050_001_000, "POI信息获取");
    ErrorCode POIS_KEYS_EXISTS = new ErrorCode(1_050_001_001, "高德Key不存在");
    ErrorCode KEYWORD_SEARCH_NOT_EXISTS = new ErrorCode(1_050_001_001, "搜索记录不存在");

    ErrorCode POIS_NOT_EXISTS = new ErrorCode(1_050_002_001, "高德POI基础信息不存在");

    ErrorCode POI_TYPES_NOT_EXISTS = new ErrorCode(1_050_003_001, "POI类型不存在");

    ErrorCode POI_REQUEST_SUCCESS = new ErrorCode(1_050_001_002, "POI 请求失败");

    ErrorCode POI_REQUEST_ERROR = new ErrorCode(1_050_001_003, "POI 请求失败");

    ErrorCode POI_REQUEST_NO_MEMBER = new ErrorCode(1_050_001_004, "未能获取到登录用户");
    ErrorCode POI_SAVE_NO_MEMBER = new ErrorCode(1_050_001_005, "POI数据保存未能获取到登录用户");

    ErrorCode POI_Trans_ERROR = new ErrorCode(1_050_001_006, "POI数据转换失败");
    ErrorCode POI_ID_EMPTY = new ErrorCode(1_050_001_007, "POI_ID为空");


}
