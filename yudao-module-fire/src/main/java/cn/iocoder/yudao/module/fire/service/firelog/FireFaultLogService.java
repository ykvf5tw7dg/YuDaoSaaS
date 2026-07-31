package cn.iocoder.yudao.module.fire.service.firelog;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.fire.controller.admin.firelog.vo.FireFaultLogPageReqVO;
import cn.iocoder.yudao.module.fire.controller.admin.firelog.vo.FireFaultLogRespVO;
import cn.iocoder.yudao.module.fire.dal.dataobject.firelog.FireFaultLogDO;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

/**
 * 消防故障日志 Service 接口
 *
 * 数据存储在 TDengine。故障按 device_addr + loop_addr + point_addr + ctrl_no 聚合展示。
 * 处理状态通过 feedback_log 推导。
 *
 * @author eli
 */
@Deprecated // 已切换到 MySQL 方案（service/hitchlog/HitchlogService），保留供未来时序库聚合统计场景参考
public interface FireFaultLogService {

    /**
     * 获得故障日志分页（聚合）
     *
     * 按 device_addr + loop_addr + point_addr + ctrl_no 聚合，每行代表一个反复上报的故障点位。
     * 处理状态通过 feedback_log 中 event_type IN ('0001','PLATFORM_HANDLE') 推导。
     *
     * @param reqVO 分页查询条件
     * @return 故障日志分页
     */
    PageResult<FireFaultLogRespVO> getFaultLogPage(FireFaultLogPageReqVO reqVO);

    /**
     * 按设备查询故障日志列表（限制条数）
     *
     * @param deviceId 设备编号
     * @param limit 限制条数
     * @return 故障日志列表
     */
    List<FireFaultLogRespVO> getFaultLogListByDeviceId(Long deviceId, Integer limit);

    /**
     * 导出故障日志 Excel
     *
     * @param reqVO 查询条件
     * @param response 响应
     */
    void exportFaultLogExcel(FireFaultLogPageReqVO reqVO, HttpServletResponse response) throws IOException;

    /**
     * 人工处理故障
     *
     * 向 feedback_log 写入一条 event_type='PLATFORM_HANDLE'、event_source='platform' 的记录。
     *
     * @param deviceId 设备编号
     * @param faultTs 故障时间戳
     * @param operator 操作人（登录账号）
     */
    void handleFault(Long deviceId, Long faultTs, String operator);

    /**
     * 获得某聚合故障的所有上报记录明细
     *
     * @param deviceId 设备编号
     * @param deviceAddr 控制器号
     * @param loopAddr 回路号
     * @param pointAddr 点位号
     * @param tsRange 时间范围（毫秒时间戳）
     * @return 故障日志明细列表
     */
    List<FireFaultLogDO> getFaultDetail(Long deviceId, Integer deviceAddr, Integer loopAddr,
                                        Integer pointAddr, Long[] tsRange);

}
