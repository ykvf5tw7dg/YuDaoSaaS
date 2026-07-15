package cn.iocoder.yudao.module.cms.enums.content.article;

import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

/**
 * CMS 文章状态枚举。
 */
@Getter
@RequiredArgsConstructor
public enum CmsArticleStatusEnum implements ArrayValuable<Integer> {

    PUBLISHED(0, "已发布"),
    ARCHIVED(1, "已归档"),
    WAITING_PUBLISH(5, "待发布"),
    DRAFT(10, "草稿"),
    PENDING_AUDIT(11, "待审核"),
    AUDITING(12, "审核中"),
    DELETED(20, "已删除"),
    OFFLINE(21, "已下线"),
    REJECTED(22, "已退回");

    public static final Integer[] ARRAYS = Arrays.stream(values())
            .map(CmsArticleStatusEnum::getStatus).toArray(Integer[]::new);

    /**
     * 状态值
     */
    private final Integer status;
    /**
     * 状态名称
     */
    private final String name;

    public static String getNameByStatus(Integer status) {
        return Arrays.stream(values())
                .filter(value -> value.status.equals(status))
                .findFirst().map(CmsArticleStatusEnum::getName).orElse(null);
    }

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

}
