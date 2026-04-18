package cn.iocoder.yudao.module.iot.mcp.config;

import cn.iocoder.yudao.module.iot.mcp.tool.alert.IotAlertMcpTool;
import cn.iocoder.yudao.module.iot.mcp.tool.device.IotDeviceMcpTool;
import cn.iocoder.yudao.module.iot.mcp.tool.product.IotProductMcpTool;
import cn.iocoder.yudao.module.iot.mcp.tool.thingmodel.IotThingModelMcpTool;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanDefinitionRegistryPostProcessor;
import org.springframework.beans.factory.support.RootBeanDefinition;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * IoT MCP 工具自动配置，注册 ToolCallback Bean 供 MCP Server 自动发现。
 * MCP Server 通过 getBeansOfType(ToolCallback.class) 发现工具，因此将每个 ToolCallback 注册为独立 Bean。
 * <p>
 * 每个 Tool 的 callbacks 由单独 @Bean 创建，保证该 Tool 由 Spring 注入后再被 ToolCallbacks.from(tool) 包装。
 * 新增工具类时，新增一个 @Bean 方法返回 ToolCallbacks.from(xxxTool)，PostProcessor 会自动把数组中每个 callback 注册为独立 Bean。
 * </p>
 */
@Configuration
@EnableConfigurationProperties(IotMcpProperties.class)
public class IotMcpAutoConfiguration {

    /**
     * 注册到容器时的 Bean 名前缀，工具名已含 iot_ 命名空间，多模块可区分
     */
    private static final String TOOL_CALLBACK_BEAN_NAME_PREFIX = "iotToolCallback_";

    @Bean
    public ApplicationRunner iotMcpControlToolsStartupLogger(IotMcpProperties mcpProperties) {
        return args -> {
            if (mcpProperties.isEnableControlTools()) {
                org.slf4j.LoggerFactory.getLogger(IotMcpAutoConfiguration.class)
                        .warn("[iotMcpControlToolsStartupLogger][控制类工具已开启，生产环境建议关闭] yudao.iot.mcp.enable-control-tools=true");
            }
        };
    }

    @Bean
    public ToolCallback[] iotProductToolCallbacks(IotProductMcpTool productTool) {
        return ToolCallbacks.from(productTool);
    }

    @Bean
    public ToolCallback[] iotDeviceToolCallbacks(IotDeviceMcpTool deviceTool) {
        return ToolCallbacks.from(deviceTool);
    }

    @Bean
    public ToolCallback[] iotAlertToolCallbacks(IotAlertMcpTool alertTool) {
        return ToolCallbacks.from(alertTool);
    }

    @Bean
    public ToolCallback[] iotThingModelToolCallbacks(IotThingModelMcpTool thingModelTool) {
        return ToolCallbacks.from(thingModelTool);
    }

    /**
     * 将各 ToolCallback[] 数组中的每个 ToolCallback 注册为独立 Bean，使 MCP Server 能通过 getBeansOfType(ToolCallback.class) 发现。
     */
    @Bean
    public static BeanDefinitionRegistryPostProcessor iotToolCallbackRegistryPostProcessor() {
        return new BeanDefinitionRegistryPostProcessor() {
            @Override
            public void postProcessBeanDefinitionRegistry(BeanDefinitionRegistry registry) throws BeansException {
                // 保留空实现以满足 BeanDefinitionRegistryPostProcessor 接口，实际注册在 postProcessBeanFactory 中完成
            }

            @Override
            public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) throws BeansException {
                if (!(beanFactory instanceof BeanDefinitionRegistry registry)) {
                    return;
                }
                String[] arrayBeanNames = beanFactory.getBeanNamesForType(ToolCallback[].class);
                for (String arrayBeanName : arrayBeanNames) {
                    // 此处会触发 ToolCallback[] 的早期初始化，MCP Server 需在启动时发现所有工具
                    ToolCallback[] callbacks = (ToolCallback[]) beanFactory.getBean(arrayBeanName);
                    for (ToolCallback cb : callbacks) {
                        final ToolCallback callback = cb;
                        String toolName = callback.getToolDefinition().name();
                        String beanName = TOOL_CALLBACK_BEAN_NAME_PREFIX + toolName;
                        if (registry.containsBeanDefinition(beanName)) {
                            continue;
                        }
                        RootBeanDefinition def = new RootBeanDefinition(ToolCallback.class, () -> callback);
                        def.setScope(BeanDefinition.SCOPE_SINGLETON);
                        registry.registerBeanDefinition(beanName, def);
                    }
                }
            }
        };
    }
}
