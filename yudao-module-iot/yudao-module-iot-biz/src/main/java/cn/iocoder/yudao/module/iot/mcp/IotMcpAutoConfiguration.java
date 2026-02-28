package cn.iocoder.yudao.module.iot.mcp;

import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanDefinitionRegistryPostProcessor;
import org.springframework.beans.factory.support.RootBeanDefinition;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.stream.Stream;

// TODO @AI: 现在和 别的 Tool 在同一级目录，该怎么设计下？是不是不合适
/**
 * IoT MCP 工具自动配置，注册 ToolCallback Bean 供 MCP Server 自动发现。
 * MCP Server 通过 getBeansOfType(ToolCallback.class) 发现工具，因此将每个 ToolCallback 注册为独立 Bean。
 * <p>
 * 当前工具类清单：IotDeviceMcpTool、IotAlertMcpTool、IotThingModelMcpTool、IotProductMcpTool。
 * 新增工具类时，须在 {@link #iotToolCallbacks} 方法入参中注入，并在 Stream.of 中追加 ToolCallbacks.from(xxxTool)。
 * </p>
 */
@Configuration
public class IotMcpAutoConfiguration {

    @Bean("iotToolCallbacks")
    public ToolCallback[] iotToolCallbacks(
            IotDeviceMcpTool deviceTool,
            IotAlertMcpTool alertTool,
            IotThingModelMcpTool thingModelTool,
            IotProductMcpTool productTool) {
        return Stream.of(
                ToolCallbacks.from(deviceTool),
                ToolCallbacks.from(alertTool),
                ToolCallbacks.from(thingModelTool),
                ToolCallbacks.from(productTool)
        ).flatMap(Arrays::stream).toArray(ToolCallback[]::new);
    }

    /**
     * 将 iotToolCallbacks 数组中的每个 ToolCallback 注册为独立 Bean，使 MCP Server 能通过 getBeansOfType(ToolCallback.class) 发现。
     */
    @Bean
    public static BeanDefinitionRegistryPostProcessor iotToolCallbackRegistryPostProcessor() {
        return new BeanDefinitionRegistryPostProcessor() {
            @Override
            public void postProcessBeanDefinitionRegistry(BeanDefinitionRegistry registry) throws BeansException {
                // 不做处理，在 postProcessBeanFactory 时再注册（此时 iotToolCallbacks 已创建）
            }

            @Override
            public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) throws BeansException {
                if (!(beanFactory instanceof BeanDefinitionRegistry registry)) {
                    return;
                }
                String[] arrayBeanNames = beanFactory.getBeanNamesForType(ToolCallback[].class);
                for (String arrayBeanName : arrayBeanNames) {
                    if (!"iotToolCallbacks".equals(arrayBeanName)) {
                        continue;
                    }
                    ToolCallback[] callbacks = (ToolCallback[]) beanFactory.getBean(arrayBeanName);
                    for (ToolCallback cb : callbacks) {
                        final ToolCallback callback = cb;
                        String toolName = callback.getToolDefinition().name();
                        // TODO @AI: 多模块时 toolName 可能冲突，建议统一命名空间前缀（如 iot_）；评估是否用 @Bean 逐个声明替代 PostProcessor 注册
                        String beanName = "iotToolCallback_" + toolName;
                        if (registry.containsBeanDefinition(beanName)) {
                            continue;
                        }
                        RootBeanDefinition def = new RootBeanDefinition(ToolCallback.class, () -> callback);
                        def.setScope(BeanDefinition.SCOPE_SINGLETON);
                        registry.registerBeanDefinition(beanName, def);
                    }
                    break;
                }
            }
        };
    }
}
