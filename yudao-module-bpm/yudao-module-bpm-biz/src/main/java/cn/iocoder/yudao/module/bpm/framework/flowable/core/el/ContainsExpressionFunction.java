package cn.iocoder.yudao.module.bpm.framework.flowable.core.el;

import org.flowable.common.engine.api.variable.VariableContainer;
import org.flowable.common.engine.impl.el.function.AbstractFlowableVariableExpressionFunction;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ContainsExpressionFunction extends AbstractFlowableVariableExpressionFunction {

    public ContainsExpressionFunction() {
        super("contains");
    }

    public static boolean contains(VariableContainer variableContainer, String variableName, Object paramValue) {
        Object variable = variableContainer.getVariable(variableName);
        if (variable instanceof List<?> list) {
            Object convertedValue = convertParamValue(list, paramValue);
            return list.contains(convertedValue);
        }
        return false;
    }

    private static Object convertParamValue(List<?> list, Object paramValue) {
        if (list.isEmpty()) {
            return paramValue;
        }
        Object firstElement = list.get(0);
        if (firstElement instanceof String) {
            return paramValue.toString();
        } else if (firstElement instanceof Number) {
            try {
                if (firstElement instanceof Integer) {
                    return Integer.parseInt(paramValue.toString());
                } else if (firstElement instanceof Long) {
                    return Long.parseLong(paramValue.toString());
                }
                // 其他数值类型处理...
            } catch (NumberFormatException e) {
                return paramValue; // 转换失败，保持原样
            }
        }
        return paramValue;
    }
}