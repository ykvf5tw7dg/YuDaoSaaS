package cn.iocoder.yudao.module.haoka.api.liantong.base.logger;

/**
 * Isv可通过ISP的方式接入个性化的SDK日志实现类
 * 或者通过设置启动参数 -Dlogger.class 指定日志实现类的全路径
 * 注意：日志实现类必须实现com.ai.zop.sdk.api.base.logger.ZopLogger接口，并提供默认的无参构造器
 *
 * @author yandq
 * @since 2022-03-29
 */
public interface ZopLogger {
    /**
     * info级别日志输出
     *
     * @param msg
     */
    void info(String msg);

    /**
     * info级别日志输出
     *
     * @param msg
     * @param t
     */
    void info(String msg, Throwable t);

    /**
     * debug级别日志输出
     *
     * @param msg
     */
    void debug(String msg);

    /**
     * debug级别日志输出
     *
     * @param msg
     * @param t
     */
    void debug(String msg, Throwable t);

    /**
     * error级别日志输出
     *
     * @param msg
     */
    void error(String msg);

    /**
     * error级别日志输出
     *
     * @param msg
     * @param t
     */
    void error(String msg, Throwable t);
}
