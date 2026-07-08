package cn.iocoder.yudao.framework.quartz.config;

import cn.iocoder.yudao.framework.quartz.core.scheduler.SchedulerManager;
import com.alibaba.druid.pool.DruidDataSource;
import com.baomidou.dynamic.datasource.DynamicRoutingDataSource;
import lombok.extern.slf4j.Slf4j;
import org.quartz.Scheduler;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.quartz.QuartzDataSource;
import org.springframework.boot.autoconfigure.quartz.SchedulerFactoryBeanCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

import javax.sql.DataSource;
import java.util.Optional;

/**
 * 定时任务 Configuration
 * @author rb
 */
@AutoConfiguration
@EnableScheduling // 开启 Spring 自带的定时任务
@Slf4j
public class YudaoQuartzAutoConfiguration {

    @Bean
    public SchedulerManager schedulerManager(Optional<Scheduler> scheduler) {
        if (!scheduler.isPresent()) {
            log.info("[定时任务 - 已禁用][参考 https://doc.iocoder.cn/job/ 开启]");
            return new SchedulerManager(null);
        }
        return new SchedulerManager(scheduler.get());
    }

    /**
     * Quartz 独立数据源（quartz 库）。
     * <p>
     * 直接从 DynamicRoutingDataSource 获取已由 dynamic-datasource 管理的 quartz 数据源，
     * 而不是 new DruidDataSource()。这样能复用 druid-spring-boot-3-starter 的全局配置：
     * <ul>
     *   <li>Filter 配置（StatFilter 统计、WallFilter 防火墙）</li>
     *   <li>连接池参数（initial-size、max-active 等）</li>
     *   <li>Druid 监控页面统计（/druid/）</li>
     * </ul>
     * <p>
     * 条件：
     * 1. classpath 存在 Druid + dynamic-datasource
     * 2. 配置了 spring.datasource.dynamic.datasource.quartz.url
     */
    @Bean("quartzDataSource")
    @QuartzDataSource
    @ConditionalOnClass({DruidDataSource.class, DynamicRoutingDataSource.class})
    @ConditionalOnProperty(prefix = "spring.datasource.dynamic.datasource.quartz", name = "url")
    public DataSource quartzDataSource(DataSource dataSource) {
        if (dataSource instanceof DynamicRoutingDataSource ds) {
            log.info("[定时任务 - 使用独立数据源][来源: dynamic-datasource.quartz]");
            return ds.getDataSource("quartz");
        }
        throw new IllegalStateException("主数据源不是 DynamicRoutingDataSource，无法获取 Quartz 独立数据源");
    }

    /**
     * 将独立数据源注入 SchedulerFactoryBean。
     * <p>
     * Spring Boot 3.x 的 QuartzAutoConfiguration 默认注入主数据源，
     * 不会自动识别 @QuartzDataSource 注解的 Bean，
     * 因此通过 Customizer 显式覆盖 SchedulerFactoryBean 使用的 DataSource。
     */
    @Bean
    @ConditionalOnClass({DruidDataSource.class, DynamicRoutingDataSource.class})
    @ConditionalOnProperty(prefix = "spring.datasource.dynamic.datasource.quartz", name = "url")
    public SchedulerFactoryBeanCustomizer quartzSchedulerCustomizer(
            //@QuartzDataSource  用下面方法自定也行 用QuartzDataSource 标记也行
            @Qualifier("quartzDataSource")
            DataSource quartzDataSource) {
        return factory -> {
            log.info("[定时任务 - 注册独立数据源到 SchedulerFactoryBean]");
            factory.setDataSource(quartzDataSource);
        };
    }

}
