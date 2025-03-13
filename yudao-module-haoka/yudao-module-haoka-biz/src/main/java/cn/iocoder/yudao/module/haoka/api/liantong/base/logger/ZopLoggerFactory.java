package cn.iocoder.yudao.module.haoka.api.liantong.base.logger;

import java.util.Iterator;
import java.util.ServiceLoader;

/**
 * Zop日志工厂类
 *
 * @author yandq
 * @since 2022-03-29
 */
public class ZopLoggerFactory {

    public static ZopLogger getLogger(Class c) {
        ServiceLoader<ZopLogger> zopLoggers = ServiceLoader.load(ZopLogger.class);
        Iterator<ZopLogger> it = zopLoggers.iterator();
        while (it != null && it.hasNext()) {
            ZopLogger logger = it.next();
            if (null != logger) {
                return logger;
            }
        }
        String loggerClazz = System.getProperty("logger.class");
        if (loggerClazz != null) {
            try {
                Class<?> aClazz = Class.forName(loggerClazz);
                return (ZopLogger) aClazz.getConstructor().newInstance();
            } catch (Exception e) {
                System.err.println("自定义日志实现类加载失败 : " + loggerClazz);
                e.printStackTrace(System.err);
                return new ConsoleZopLogger();
            }
        }
        return new ConsoleZopLogger();
    }
}
