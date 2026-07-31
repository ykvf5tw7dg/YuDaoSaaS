package cn.iocoder.yudao.module.fire.service.firelog;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.fire.controller.admin.firelog.vo.FireAlarmLogPageReqVO;
import cn.iocoder.yudao.module.fire.controller.admin.firelog.vo.FireAlarmLogRespVO;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

/**
 * 消防报警日志 Service 接口
 *
 * 数据存储在 TDengine。消警状态、处理状态通过 feedback_log 推导。
 *
 * @author eli
 */
@Deprecated // 已切换到 MySQL 方案（service/alarmlog/AlarmlogService），保留供未来时序库聚合统计场景参考
public interface FireAlarmLogService {

    /**
     * 获得报警日志分页
     *
     * 每条报警会推导消警状态（feedback_log 中 event_type='0011' 且 event_source='device'）
     * 与处理状态（feedback_log 中 event_type='PLATFORM_CONFIRM' 且 event_source='platform'）
     *
     * @param reqVO 分页查询条件
     * @return 报警日志分页
     */
    PageResult<FireAlarmLogRespVO> getAlarmLogPage(FireAlarmLogPageReqVO reqVO);

    /**
     * 按设备查询报警日志列表（限制条数）
     *
     * @param deviceId 设备编号
     * @param limit 限制条数
     * @return 报警日志列表
     */
    List<FireAlarmLogRespVO> getAlarmLogListByDeviceId(Long deviceId, Integer limit);

    /**
     * 导出报警日志 Excel
     *
     * @param reqVO 查询条件
     * @param response 响应
     */
    void exportAlarmLogExcel(FireAlarmLogPageReqVO reqVO, HttpServletResponse response) throws IOException;

    /**
     * 人工确认报警
     *
     * 向 feedback_log 写入一条 event_type='PLATFORM_CONFIRM'、event_source='platform' 的记录。
     *
     * @param deviceId 设备编号
     * @param alarmTs 报警时间戳
     * @param handleResult 处理结果：真实/误报/测试
     * @param operator 操作人（登录账号）
     */
    void confirmAlarm(Long deviceId, Long alarmTs, String handleResult, String operator);

}
