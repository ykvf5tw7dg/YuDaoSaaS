package cn.iocoder.yudao.module.report.enums;

import lombok.Getter;

/**
 * GoView 回收站类型枚举
 */
@Getter
public enum GoViewRecycleTypeEnum {
    PROJECT("project", "项目"),
    FOLDER("folder", "文件夹");

    private final String type;
    private final String name;

    GoViewRecycleTypeEnum(String type, String name) {
        this.type = type;
        this.name = name;
    }
}
