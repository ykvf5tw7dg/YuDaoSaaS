package cn.iocoder.yudao.module.business.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;

import java.util.concurrent.*;

/**
 * 图片扩展异步任务配置
 *
 * @author 大红薯
 */
@Configuration
@EnableAsync
public class ImageExpandAsyncConfig {

    /**
     * 创建图片扩展专用线程池
     */
    @Bean("imageExpandExecutor")
    public ThreadPoolExecutor imageExpandExecutor() {
        int corePoolSize = 5;  // 核心线程数
        int maxPoolSize = 10;  // 最大线程数
        long keepAliveTime = 60L;  // 空闲线程存活时间
        int queueCapacity = 100;  // 队列容量
        
        return new ThreadPoolExecutor(
                corePoolSize,
                maxPoolSize,
                keepAliveTime,
                TimeUnit.SECONDS,
                new LinkedBlockingQueue<>(queueCapacity),
                new ThreadFactory() {
                    private int count = 0;
                    @Override
                    public Thread newThread(Runnable r) {
                        return new Thread(r, "image-expand-executor-" + count++);
                    }
                },
                new ThreadPoolExecutor.CallerRunsPolicy()  // 拒绝策略：由调用线程执行
        );
    }
}

