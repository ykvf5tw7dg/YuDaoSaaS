package cn.iocoder.yudao.module.haoka.api;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ApiFrom {
    Unknown(0L, "未知道接口"),
    LianTong(1L, "联通Api"),
    GuangZhouDX(2L, "广州电信Api"),
    HaiNanDX(3L, "海南电信Api"),
    HuNanDX(4L, "湖南电信Api");
    private final Long id;
    private final String name;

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
