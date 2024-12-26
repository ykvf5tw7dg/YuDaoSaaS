package cn.iocoder.yudao.module.haoka.api;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ApiFrom {
    LianTong(1L,"联通Api");
    private final Long id;
    private final String name;
}
