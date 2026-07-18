package cn.iocoder.yudao.module.bpm.util;

import java.util.HashMap;
import java.util.Map;

/**
 * BPM 流程变量工具类
 *
 * @author gnomeshgh
 */
public class BpmProcessVariableUtils {

    /**
     * 构建表单变量
     *
     * @param input 输入对象
     * @return 流程变量 Map
     */
    public static Map<String, Object> buildBillVariables(Object input) {
        Map<String, Object> variables = new HashMap<>();
        if (input != null) {
            try {
                for (java.lang.reflect.Field field : input.getClass().getDeclaredFields()) {
                    field.setAccessible(true);
                    Object value = field.get(input);
                    if (value != null) {
                        variables.put(field.getName(), value);
                    }
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException("构建流程变量失败", e);
            }
        }
        return variables;
    }

    public static Map<String, Object> buildBillVariables(Object input, Map<String, Object> additionalVariables) {
        Map<String, Object> variables = buildBillVariables(input);
        if (additionalVariables != null) {
            variables.putAll(additionalVariables);
        }
        return variables;
    }

}
