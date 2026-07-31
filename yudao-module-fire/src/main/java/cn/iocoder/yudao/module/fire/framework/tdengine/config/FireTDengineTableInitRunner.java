package cn.iocoder.yudao.module.fire.framework.tdengine.config;

import cn.iocoder.yudao.module.fire.dal.tdengine.FireAlarmLogMapper;
import cn.iocoder.yudao.module.fire.dal.tdengine.FireFaultLogMapper;
import cn.iocoder.yudao.module.fire.dal.tdengine.FireFeedbackLogMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;

/**
 * 消防模块 TDengine 表初始化的 Configuration
 *
 * @author eli
 * @deprecated 已切换到 MySQL 方案（fire_alarmlog / fire_hitchlog / fire_feedbacklog 三张 MySQL 表）。
 *             本类不再被 Spring 装配（已移除 @Component 注解），启动时不再执行 TDengine 超级表初始化。
 *             代码保留供未来时序库聚合统计场景参考（阶段三 TDengine 异步同步 CQRS 模式启用时去除 @Deprecated）。
 */
@Deprecated
@RequiredArgsConstructor
@Slf4j
public class FireTDengineTableInitRunner implements ApplicationRunner {

    private final FireAlarmLogMapper alarmLogMapper;
    private final FireFaultLogMapper faultLogMapper;
    private final FireFeedbackLogMapper feedbackLogMapper;

    @Override
    public void run(ApplicationArguments args) {
        try {
            // #region debug-point showSTable-check
            // 初始化消防报警日志超级表
            String alarmShow = alarmLogMapper.showSTable();
            log.info("[debug][fire_alarm_log] showSTable() 返回值: '{}'", alarmShow);
            if (alarmShow == null) {
                log.info("[debug][fire_alarm_log] 即将执行 createSTable()");
                alarmLogMapper.createSTable();
                log.info("[debug][fire_alarm_log] createSTable() 执行完毕，即将执行 alterSTableKeep()");
                alarmLogMapper.alterSTableKeep();
                log.info("[run][fire_alarm_log 超级表创建成功]");
            } else {
                log.info("[debug][fire_alarm_log] 超级表已存在，跳过创建");
            }
            // #endregion

            // #region debug-point showSTable-check
            // 初始化消防故障日志超级表
            String faultShow = faultLogMapper.showSTable();
            log.info("[debug][fire_fault_log] showSTable() 返回值: '{}'", faultShow);
            if (faultShow == null) {
                log.info("[debug][fire_fault_log] 即将执行 createSTable()");
                faultLogMapper.createSTable();
                log.info("[debug][fire_fault_log] createSTable() 执行完毕，即将执行 alterSTableKeep()");
                faultLogMapper.alterSTableKeep();
                log.info("[run][fire_fault_log 超级表创建成功]");
            } else {
                log.info("[debug][fire_fault_log] 超级表已存在，跳过创建");
            }
            // #endregion

            // #region debug-point showSTable-check
            // 初始化消防反馈日志超级表
            String feedbackShow = feedbackLogMapper.showSTable();
            log.info("[debug][fire_feedback_log] showSTable() 返回值: '{}'", feedbackShow);
            if (feedbackShow == null) {
                log.info("[debug][fire_feedback_log] 即将执行 createSTable()");
                feedbackLogMapper.createSTable();
                log.info("[debug][fire_feedback_log] createSTable() 执行完毕，即将执行 alterSTableKeep()");
                feedbackLogMapper.alterSTableKeep();
                log.info("[run][fire_feedback_log 超级表创建成功]");
            } else {
                log.info("[debug][fire_feedback_log] 超级表已存在，跳过创建");
            }
            // #endregion
        } catch (Exception ex) {
            // #region debug-point exception-detail
            log.error("[debug][TDengine初始化失败] 异常类型: {}, 异常消息: {}", ex.getClass().getName(), ex.getMessage());
            log.error("[debug][TDengine初始化失败] 异常原因链:", ex);
            if (ex.getCause() != null) {
                log.error("[debug][TDengine初始化失败] cause 类型: {}, cause 消息: {}",
                        ex.getCause().getClass().getName(), ex.getCause().getMessage());
                log.error("[debug][TDengine初始化失败] cause 完整堆栈:", ex.getCause());
            }
            // #endregion
            log.error("[run][TDengine初始化消防日志表结构失败，系统无法正常运行，即将退出]", ex);
            System.exit(1);
        }
    }

}
