package com.ruoyi.mes.common.rest;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

public class TaskExecutor {

    private static final ThreadPoolExecutor threadPool = (ThreadPoolExecutor) Executors.newFixedThreadPool(3);

    public static void submitTask(Runnable task) {
        threadPool.submit(task);
    }


    public static boolean isTerminated(){
        while (!threadPool.isTerminated()) {
            // 可以在这里做其他事情，比如打印状态信息
            System.out.println("线程池还没有完全关闭...");
            // 等待一段时间再次检查
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        return true;
    }


    // 如果你需要关闭线程池，可以添加一个静态方法
    public static void shutdownPool() {
        threadPool.shutdown(); // 优雅地关闭线程池，不再接受新任务，但会处理完现有任务
        // 如果需要立即停止，可以使用threadPool.shutdownNow();
    }


    public static boolean isThreadPoolIdle() {
        // 获取线程池的状态
        int activeCount = threadPool.getActiveCount();
        if (activeCount == 0) { // 如果没有活跃线程，则可以认为是空闲的
            return true;
        } else {
            return false;
        }
    }

}
