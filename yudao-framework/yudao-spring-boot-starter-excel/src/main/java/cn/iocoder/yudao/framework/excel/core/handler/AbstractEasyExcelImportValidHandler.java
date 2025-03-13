package cn.iocoder.yudao.framework.excel.core.handler;



import cn.iocoder.yudao.framework.common.exception.CustomException;
import cn.iocoder.yudao.framework.excel.core.annotations.ExcelValid;

import java.lang.reflect.Field;
import java.util.Objects;

/**
 * @author liliang
 * @DATE: 2022/11/5 11:03
 * @DESCRIPTION: 自定义导入校验抽象类
 */
public abstract class AbstractEasyExcelImportValidHandler<T>{
    /**
     * Excel导入基础校验
     */
    public void baseValid(T t) throws IllegalAccessException {
        Field[] fields = t.getClass().getDeclaredFields();
        for (Field field : fields) {
            //设置可访问
            field.setAccessible(true);
            //属性的值
            Object fieldValue = field.get(t);
            //是否包含必填校验注解
            boolean isExcelValid = field.isAnnotationPresent(ExcelValid.class);
            if (isExcelValid && Objects.isNull(fieldValue)) {
                throw new CustomException(field.getAnnotation(ExcelValid.class).message());
            }
        }
    }

    /**
     * Excel导入自定义校验(请勿在此方法中进行数据库连接操作)
     * @param t
     */
    public abstract void valid(T t) throws Exception;
}
