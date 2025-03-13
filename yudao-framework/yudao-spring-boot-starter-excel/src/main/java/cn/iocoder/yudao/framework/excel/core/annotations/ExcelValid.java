package cn.iocoder.yudao.framework.excel.core.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;


/**
 * @USER: LiLiang
 * @DATE: 2022/11/5 11:03
 * @DESCRIPTION: excel导入自定义校验注解
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface ExcelValid {
    String message() default "此列数据不能为空";
}
