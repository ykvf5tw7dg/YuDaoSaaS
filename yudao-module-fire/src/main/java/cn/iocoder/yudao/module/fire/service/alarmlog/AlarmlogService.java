package cn.iocoder.yudao.module.fire.service.alarmlog;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.fire.controller.admin.alarmlog.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.alarmlog.AlarmlogDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 报警日志 Service 接口
 *
 * @author albert
 */
@Deprecated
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

}