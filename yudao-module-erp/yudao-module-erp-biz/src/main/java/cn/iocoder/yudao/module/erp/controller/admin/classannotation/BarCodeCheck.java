package cn.iocoder.yudao.module.erp.controller.admin.classannotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import jakarta.validation.constraints.NotEmpty;

import java.lang.annotation.Documented;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * 判断值是否在枚举中
 *
 */
@Documented
@Constraint(validatedBy = {InEnumValidator.class })
@Target({ METHOD, FIELD, ANNOTATION_TYPE, CONSTRUCTOR, PARAMETER, TYPE_USE })
@Retention(RUNTIME)
@Repeatable(BarCodeCheck.List.class)
public @interface BarCodeCheck {
    /**
     * 提示信息
     * @return
     */
    String message() default "条形码数据不符合规范";

    /**
     * 分组
     * @return
     */
    Class<?>[] groups() default { };

    /**
     * 一定要有，不管是否用到。
     * payload 是一种用于将额外信息传递到验证约束的机制。
     * 实际上，payload 本身并不具有具体的功能，它只是一个用于携带额外信息的容器。
     * @return
     */
    Class<? extends Payload>[] payload() default { };

    /**
     * 枚举类(需要实现)
     * @return
     */
    Class<?> value();

    /**
     * Defines several {@code @NotEmpty} constraints on the same element.
     *
     * @see NotEmpty
     */
    @Target({ METHOD, FIELD, ANNOTATION_TYPE, CONSTRUCTOR, PARAMETER, TYPE_USE })
    @Retention(RUNTIME)
    @Documented
    public @interface List {
        BarCodeCheck[] value();
    }
}
