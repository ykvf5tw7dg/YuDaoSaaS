package cn.iocoder.yudao.module.haoka.api;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ApiFrom {
    Unknown(0L, "未知道接口", "Unknown"),
    LianTong(1L, "联通Api", ApiFrom.LianTongApiDealStrategy),
    GuangZhouDX(2L, "广州电信Api", ApiFrom.GuangZhouDXApiDealStrategy),
    HaiNanDX(3L, "海南电信Api", ApiFrom.HaiNanDXApiDealStrategy),
    HuNanDX(4L, "湖南电信Api", ApiFrom.HuNanDXApiDealStrategy),
    LiangHao(5L,"靓号Api",ApiFrom.LiangHaoApiDealStrategy);
    private final Long id;
    private final String name;
    private final String apiDealStrategy;


    public static final String ApiDealStrategyImpl = "ApiDealStrategyImpl";
    public static final String LianTongApiDealStrategy = "LianTongApiDealStrategy";
    public static final String GuangZhouDXApiDealStrategy = "GuangZhouDXApiDealStrategy";
    public static final String HaiNanDXApiDealStrategy = "HaiNanDXApiDealStrategy";
    public static final String HuNanDXApiDealStrategy = "HuNanDXApiDealStrategy";
    public static final String LiangHaoApiDealStrategy = "LiangHaoApiDealStrategy";

    public static ApiFrom fromId(Long id) {
        ApiFrom[] values = values();
        for (ApiFrom value : values) {
            if (value.id.equals(id)) {
                return value;
            }
        }
        return Unknown;
    }
}
