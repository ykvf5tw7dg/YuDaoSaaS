package cn.iocoder.yudao.module.haoka.api;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ApiFrom {
    LianTong(1L,"联通Api"),
    GuangZhouDX(2L,"广州电信Api"),
    HaiNanDX(3L,"海南电信Api"),
    HuNanDX(3L,"海南电信Api");
    private final Long id;
    private final String name;
}
