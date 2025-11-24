package cn.iocoder.yudao.module.system.util.async;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.*;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * 异步任务工具类
 * @author binny1024
 * {@code @datetime} 2025/6/11 17:51
 */
public class AsyncTaskUtil {
    // 默认线程池配置
    private static final int DEFAULT_CORE_POOL_SIZE = Runtime.getRuntime().availableProcessors();
    private static final int DEFAULT_MAX_POOL_SIZE = Runtime.getRuntime().availableProcessors() * 2;
    private static final long DEFAULT_KEEP_ALIVE_TIME = 60L;
    private static final int DEFAULT_QUEUE_CAPACITY = 1000;
    
    // 默认线程池
    private static volatile ExecutorService defaultExecutor;
    
    // 私有构造方法，防止实例化
    private AsyncTaskUtil() {}
    
    /**
     * 获取默认线程池
     */
    public static ExecutorService getDefaultExecutor() {
        if (defaultExecutor == null) {
            synchronized (AsyncTaskUtil.class) {
                if (defaultExecutor == null) {
                    defaultExecutor = new ThreadPoolExecutor(
                            DEFAULT_CORE_POOL_SIZE,
                            DEFAULT_MAX_POOL_SIZE,
                            DEFAULT_KEEP_ALIVE_TIME,
                            TimeUnit.SECONDS,
                            new LinkedBlockingQueue<>(DEFAULT_QUEUE_CAPACITY),
                            new ThreadPoolExecutor.CallerRunsPolicy());
                }
            }
        }
        return defaultExecutor;
    }
    
    /**
     * 设置自定义线程池
     */
    public static void setDefaultExecutor(ExecutorService executor) {
        defaultExecutor = executor;
    }
    
    /**
     * 执行无返回值的异步任务
     * @param task 要执行的任务
     */
    public static void execute(Runnable task) {
        execute(task, getDefaultExecutor());
    }
    
    /**
     * 执行无返回值的异步任务（指定线程池）
     * @param task 要执行的任务
     * @param executor 指定的线程池
     */
    public static void execute(Runnable task, ExecutorService executor) {
        executor.execute(wrapRunnable(task));
    }
    
    /**
     * 执行有返回值的异步任务
     * @param task 要执行的任务
     * @return Future对象，可用于获取结果或取消任务
     */
    public static <T> Future<T> submit(Callable<T> task) {
        return submit(task, getDefaultExecutor());
    }
    
    /**
     * 执行有返回值的异步任务（指定线程池）
     * @param task 要执行的任务
     * @param executor 指定的线程池
     * @return Future对象，可用于获取结果或取消任务
     */
    public static <T> Future<T> submit(Callable<T> task, ExecutorService executor) {
        return executor.submit(wrapCallable(task));
    }
    
    /**
     * 执行异步任务并处理结果（使用默认线程池）
     * @param task 要执行的任务
     * @param successHandler 成功处理器
     * @param failureHandler 失败处理器
     */
    public static <T> void submit(Callable<T> task, 
                                 Consumer<T> successHandler, 
                                 Consumer<Exception> failureHandler) {
        submit(task, successHandler, failureHandler, getDefaultExecutor());
    }
    
    /**
     * 执行异步任务并处理结果（指定线程池）
     * @param task 要执行的任务
     * @param successHandler 成功处理器
     * @param failureHandler 失败处理器
     * @param executor 指定的线程池
     */
    public static <T> void submit(Callable<T> task, 
                                 Consumer<T> successHandler, 
                                 Consumer<Exception> failureHandler,
                                 ExecutorService executor) {
        Future<T> future = executor.submit(wrapCallable(task));
        
        executor.execute(() -> {
            try {
                T result = future.get();
                if (successHandler != null) {
                    successHandler.accept(result);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                if (failureHandler != null) {
                    failureHandler.accept(e);
                }
            } catch (ExecutionException e) {
                if (failureHandler != null) {
                    failureHandler.accept(e.getCause() instanceof Exception ? 
                                        (Exception) e.getCause() : new Exception(e.getCause()));
                }
            } catch (Exception e) {
                if (failureHandler != null) {
                    failureHandler.accept(e);
                }
            }
        });
    }
    
    /**
     * 执行多个异步任务并等待所有完成
     * @param tasks 任务集合
     */
    public static void executeAll(Runnable... tasks) {
        executeAll(getDefaultExecutor(), tasks);
    }
    
    /**
     * 执行多个异步任务并等待所有完成（指定线程池）
     * @param executor 指定的线程池
     * @param tasks 任务集合
     */
    public static void executeAll(ExecutorService executor, Runnable... tasks) {
        if (tasks == null || tasks.length == 0) {
            return;
        }
        
        CountDownLatch latch = new CountDownLatch(tasks.length);
        
        for (Runnable task : tasks) {
            executor.execute(() -> {
                try {
                    task.run();
                } finally {
                    latch.countDown();
                }
            });
        }
        
        try {
            latch.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("等待任务完成时被中断", e);
        }
    }
    
    /**
     * 执行多个异步任务并收集结果
     * @param tasks 任务集合
     * @return 结果列表，顺序与任务顺序一致
     */
    public static <T> List<T> submitAll(Callable<T>... tasks) {
        return submitAll(getDefaultExecutor(), tasks);
    }
    
    /**
     * 执行多个异步任务并收集结果（指定线程池）
     * @param executor 指定的线程池
     * @param tasks 任务集合
     * @return 结果列表，顺序与任务顺序一致
     */
    public static <T> List<T> submitAll(ExecutorService executor, Callable<T>... tasks) {
        if (tasks == null || tasks.length == 0) {
            return Collections.emptyList();
        }
        
        List<Future<T>> futures = new ArrayList<>(tasks.length);
        for (Callable<T> task : tasks) {
            futures.add(executor.submit(wrapCallable(task)));
        }
        
        List<T> results = new ArrayList<>(tasks.length);
        for (Future<T> future : futures) {
            try {
                results.add(future.get());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("获取结果时被中断", e);
            } catch (ExecutionException e) {
                throw new RuntimeException("任务执行失败", e.getCause());
            }
        }
        
        return results;
    }
    
    /**
     * 异步执行任务链
     * @param firstTask 第一个任务
     * @param thenFunction 后续处理函数
     * @return 最终结果的Future
     */
    public static <T, R> CompletableFuture<R> thenApplyAsync(Callable<T> firstTask, 
                                                           Function<T, R> thenFunction) {
        return thenApplyAsync(firstTask, thenFunction, getDefaultExecutor());
    }
    
    /**
     * 异步执行任务链（指定线程池）
     * @param firstTask 第一个任务
     * @param thenFunction 后续处理函数
     * @param executor 指定的线程池
     * @return 最终结果的Future
     */
    public static <T, R> CompletableFuture<R> thenApplyAsync(Callable<T> firstTask, 
                                                           Function<T, R> thenFunction,
                                                           ExecutorService executor) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                return firstTask.call();
            } catch (Exception e) {
                throw new CompletionException(e);
            }
        }, executor).thenApplyAsync(thenFunction, executor);
    }
    
    /**
     * 关闭线程池
     */
    public static void shutdown() {
        if (defaultExecutor != null && !defaultExecutor.isShutdown()) {
            defaultExecutor.shutdown();
            try {
                if (!defaultExecutor.awaitTermination(60, TimeUnit.SECONDS)) {
                    defaultExecutor.shutdownNow();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                defaultExecutor.shutdownNow();
            }
        }
    }
    
    // 包装Runnable，添加异常处理
    private static Runnable wrapRunnable(Runnable task) {
        return () -> {
            try {
                task.run();
            } catch (Exception e) {
                Thread.currentThread().getUncaughtExceptionHandler()
                      .uncaughtException(Thread.currentThread(), e);
            }
        };
    }
    
    // 包装Callable，添加异常处理
    private static <T> Callable<T> wrapCallable(Callable<T> task) {
        return () -> {
            try {
                return task.call();
            } catch (Exception e) {
                Thread.currentThread().getUncaughtExceptionHandler()
                      .uncaughtException(Thread.currentThread(), e);
                throw e;
            }
        };
    }
}