package cn.iocoder.yudao.module.fire.service.hitchlog;

import java.time.LocalDateTime;
import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.fire.controller.admin.hitchlog.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.hitchlog.HitchlogDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 主机点位故障日志 Service 接口
 *
 * @author eli
 */
public interface HitchlogService {

    /**
     * 创建主机点位故障日志
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createHitchlog(@Valid HitchlogSaveReqVO createReqVO);

    /**
     * 更新主机点位故障日志
     *
     * @param updateReqVO 更新信息
     */
    void updateHitchlog(@Valid HitchlogSaveReqVO updateReqVO);

    /**
     * 删除主机点位故障日志
     *
     * @param id 编号
     */
    void deleteHitchlog(Long id);

    /**
     * 批量删除主机点位故障日志
     *
     * @param ids 编号
     */
    void deleteHitchlogListByIds(List<Long> ids);

    /**
     * 获得主机点位故障日志
     *
     * @param id 编号
     * @return 主机点位故障日志
     */
    HitchlogDO getHitchlog(Long id);

    /**
     * 获得主机点位故障日志分页
     *
     * @param pageReqVO 分页查询
     * @return 主机点位故障日志分页
     */
    PageResult<HitchlogDO> getHitchlogPage(HitchlogPageReqVO pageReqVO);

    /**
     * 故障聚合查询：按 device_addr + loop_addr + point_addr + ctrl_no 分组
     *
     * @param deviceId 设备编号（可空，空则查全部设备）
     * @param startTime 开始时间（可空）
     * @param endTime 结束时间（可空）
     * @return 聚合后的故障列表（含首次/最后上报时间、上报次数）
     */
    List<HitchlogAggregateRespVO> getHitchlogAggregateList(Long deviceId, LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 人工处理故障：UPDATE hitch_status=1, hand_time=NOW()
     *
     * @param id 故障日志编号
     */
    void handleHitchlog(Long id);

    /**
     * 故障详情查询（按设备+点位查询所有上报记录）
     *
     * @param deviceId 设备编号
     * @param deviceAddr 控制器号
     * @param loopAddr 回路号
     * @param pointAddr 点位号
     * @param ctrlNo 控制编号
     * @return 故障日志列表
     */
    List<HitchlogDO> getHitchlogDetail(Long deviceId, Integer deviceAddr, Integer loopAddr, Integer pointAddr, Integer ctrlNo);

}
