package cn.iocoder.yudao.module.fire.service.alarmlog;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.fire.controller.admin.alarmlog.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.alarmlog.AlarmlogDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 报警日志 Service 接口
 *
 * @author albert
 */
public interface AlarmlogService {

    /**
     * 创建报警日志
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAlarmlog(@Valid AlarmlogSaveReqVO createReqVO);

    /**
     * 更新报警日志
     *
     * @param updateReqVO 更新信息
     */
    void updateAlarmlog(@Valid AlarmlogSaveReqVO updateReqVO);

    /**
     * 删除报警日志
     *
     * @param id 编号
     */
    void deleteAlarmlog(Long id);

    /**
    * 批量删除报警日志
    *
    * @param ids 编号
    */
    void deleteAlarmlogListByIds(List<Long> ids);

    /**
     * 获得报警日志
     *
     * @param id 编号
     * @return 报警日志
     */
    AlarmlogDO getAlarmlog(Long id);

    /**
     * 获得报警日志分页
     *
     * @param pageReqVO 分页查询
     * @return 报警日志分页
     */
    PageResult<AlarmlogDO> getAlarmlogPage(AlarmlogPageReqVO pageReqVO);

    /**
     * 按设备查询报警日志列表（设备详情 tab 用）
     *
     * @param deviceId 设备编号
     * @return 报警日志列表
     */
    List<AlarmlogDO> getAlarmlogListByDeviceId(Long deviceId);

    /**
     * 消警：UPDATE alarm_status=1, hand_time=NOW()
     *
     * @param id 报警日志编号
     */
    void confirmAlarmlog(Long id);

    /**
     * 人工确认（处置）：UPDATE confirm_status=1, confirm_result, confirm_person, hand_time=NOW(), remark
     *
     * @param id 报警日志编号
     * @param confirmResult 处置结果（2误报 4测试等）
     * @param confirmPerson 确认人
     * @param remark 处理备注
     */
    void handleAlarmlog(Long id, Integer confirmResult, String confirmPerson, String remark);

}
