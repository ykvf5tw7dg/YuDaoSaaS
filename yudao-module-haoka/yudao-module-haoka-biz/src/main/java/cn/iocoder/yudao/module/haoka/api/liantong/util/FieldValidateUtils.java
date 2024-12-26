package cn.iocoder.yudao.module.haoka.api.liantong.util;

import cn.iocoder.yudao.module.haoka.api.liantong.base.annotation.FieldValidate;
import cn.iocoder.yudao.module.haoka.api.liantong.base.exception.ApiException;
import cn.iocoder.yudao.module.haoka.api.liantong.base.constant.RspCodeConstant;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 字段校验工具类
 *
 * @author yandq
 * @since 2022-03-29
 */
public class FieldValidateUtils {

    private final static String LANG_OBJECT = "java.lang.object";

    private static void validateDetail(Field field, Object object) throws ApiException {
        FieldValidate fnn = field.getAnnotation(FieldValidate.class);
        if (fnn == null) {
            return;
        }
        Object value;
        try {
            value = field.get(object);
        } catch (IllegalAccessException e) {
            throw new ApiException(RspCodeConstant.ERROR_9, "IllegalAccessException", e);
        }
        if (fnn != null && fnn.notNull()) {
            if (value == null || StringUtils.isBlank(value.toString())) {
                throw new ApiException(RspCodeConstant.ERROR_1, "字段" + field.getName() + "的值不能为空");
            }
        }

        if (value != null) {
            if (fnn.fixLen() != 0 && value.toString().length() != fnn.fixLen()) {
                throw new ApiException(RspCodeConstant.ERROR_2, "节点[" + field.getName() + "]的值的长度不等于" + fnn.fixLen());
            }

            if (fnn.maxLen() != 0 && value.toString().length() > fnn.maxLen()) {
                throw new ApiException(RspCodeConstant.ERROR_3, "节点[" + field.getName() + "]的值的长度不能超过" + fnn.maxLen());
            }

            if (fnn.minLen() != 0 && value.toString().length() < fnn.minLen()) {
                throw new ApiException(RspCodeConstant.ERROR_4, "节点[" + field.getName() + "]的值的长度不能小于" + fnn.minLen());
            }

            if (!"".equals(fnn.matches()) && !value.toString().matches(fnn.matches())) {
                throw new ApiException(RspCodeConstant.ERROR_5, "节点[" + field.getName() + "]的值不符合传值规范");
            }

            if (fnn.cert() && !isCard(value.toString())) {
                throw new ApiException(RspCodeConstant.ERROR_6, "节点[" + field.getName() + "]非二代身份证件");
            }
            if (!isPrimitive(value.getClass())) {
                validateField(value);
            }
        }
    }

    private static boolean isPrimitive(Class<?> clazz) {
        return clazz.isPrimitive()
                || clazz == Boolean.class
                || clazz == Character.class
                || clazz == Byte.class
                || clazz == Short.class
                || clazz == Integer.class
                || clazz == Long.class
                || clazz == Float.class
                || clazz == Double.class
                || clazz == BigInteger.class
                || clazz == BigDecimal.class
                || clazz == String.class
                || clazz == java.util.Date.class
                || clazz == java.sql.Date.class
                || clazz == java.sql.Time.class
                || clazz == java.sql.Timestamp.class
                || clazz.isEnum()
                ;
    }

    public static void validateField(Object object) throws ApiException {
        if (object == null) {
            throw new ApiException(RspCodeConstant.ERROR_0, "本次请求参数为空!");
        }
        Class<? extends Object> clazz = object.getClass();
        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) {
            field.setAccessible(true);
            validateDetail(field, object);
            field.setAccessible(false);
        }
    }

    public static void validateAllField(Object object) throws ApiException {
        if (object == null) {
            throw new ApiException(RspCodeConstant.ERROR_0, "本次请求参数为空!");
        }
        Class<? extends Object> clazz = object.getClass();

        List<Field> fieldList = new ArrayList<>();
        while (clazz != null && !LANG_OBJECT.equals(clazz.getName().toLowerCase())) {
            fieldList.addAll(Arrays.asList(clazz.getDeclaredFields()));
            clazz = clazz.getSuperclass();
        }

        for (Field field : fieldList) {
            field.setAccessible(true);
            validateDetail(field, object);
            field.setAccessible(false);
        }
    }

    private static int[] w = {7, 9, 10, 5, 8, 4, 2, 1, 6, 3, 7, 9, 10, 5, 8, 4, 2};

    public static boolean isCard(String id) {
        char[] c = id.toCharArray();
        int sum = 0;
        for (int i = 0; i < w.length; i++) {
            sum += (c[i] - '0') * w[i];
        }
        char[] verifyCode = "10X98765432".toCharArray();
        char ch = verifyCode[sum % 11];
        return c[17] == ch;

    }
}
