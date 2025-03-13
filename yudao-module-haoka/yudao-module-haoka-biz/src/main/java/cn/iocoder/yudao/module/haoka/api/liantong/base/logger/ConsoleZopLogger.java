package cn.iocoder.yudao.module.haoka.api.liantong.base.logger;

import static cn.iocoder.yudao.module.haoka.api.liantong.base.constant.LogConstant.*;

/**
 * 日志输出
 *
 * @author yandq
 * @since 2022-03-29
 */
public class ConsoleZopLogger implements ZopLogger {
    /**
     * OFF --> 0
     * ERROR -->2
     * INFO  --->4
     * DEBUG --->8
     */
    private static final int OFF_LEVEL = 0;
    private static final int ERROR_LEVEL = 2;
    private static final int INFO_LEVEL = 4;
    private static final int DEBUG_LEVEL = 8;

    /**
     * 默认是 INFO
     */
    private static int openLevel = 4;

    public ConsoleZopLogger() {
        String level = System.getProperty(LOG_LEVEL, INFO);
        if (OFF.equals(level.toUpperCase())) {
            openLevel = OFF_LEVEL;
        }
        if (ERROR.equals(level.toUpperCase())) {
            openLevel = ERROR_LEVEL;
        }
        if (INFO.equals(level.toUpperCase())) {
            openLevel = INFO_LEVEL;
        }
        if (DEBUG.equals(level.toUpperCase())) {
            openLevel = DEBUG_LEVEL;
        }
    }

    @Override
    public void info(String msg) {
        if (openLevel >= INFO_LEVEL) {
            System.out.println(msg);
        }
    }

    @Override
    public void info(String msg, Throwable t) {
        if (openLevel >= INFO_LEVEL) {
            System.out.println(msg);
            t.printStackTrace(System.out);
        }
    }

    @Override
    public void debug(String msg) {
        if (openLevel >= DEBUG_LEVEL) {
            System.out.println(msg);
        }

    }

    @Override
    public void debug(String msg, Throwable t) {
        if (openLevel >= DEBUG_LEVEL) {
            System.out.println(msg);
            t.printStackTrace(System.out);
        }
    }

    @Override
    public void error(String msg) {
        if (openLevel >= ERROR_LEVEL) {
            System.err.println(msg);
        }

    }

    @Override
    public void error(String msg, Throwable t) {
        if (openLevel >= ERROR_LEVEL) {
            System.err.println(msg);
            t.printStackTrace(System.err);
        }
    }
}
