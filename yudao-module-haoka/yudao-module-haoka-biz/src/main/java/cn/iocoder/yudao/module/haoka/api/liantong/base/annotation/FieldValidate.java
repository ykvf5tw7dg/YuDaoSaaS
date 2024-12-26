package cn.iocoder.yudao.module.haoka.api.liantong.base.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 字段校验
 *
 * @author yandq
 * @since 2022-03-28
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER})
public @interface FieldValidate {
    /**
     * 不为空
     */
    boolean notNull() default false;

    /**
     * 定长
     *
     * @return
     */
    int fixLen() default 0;

    /**
     * 最大长度
     *
     * @return
     */
    int maxLen() default 0;

    /**
     * 最小长度
     *
     * @return
     */
    int minLen() default 0;

    String matches() default "";

    boolean cert() default false;

}
