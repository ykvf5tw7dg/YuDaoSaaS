package cn.iocoder.yudao.module.fire.dal.tdengine;

import cn.iocoder.yudao.module.fire.controller.admin.firelog.vo.FireFaultLogPageReqVO;
import cn.iocoder.yudao.module.fire.dal.dataobject.firelog.FireFaultLogDO;
import cn.iocoder.yudao.module.fire.framework.tdengine.core.annotation.TDengineDS;
import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 消防故障日志 {@link FireFaultLogDO} Mapper 接口
 *
 * @author eli
 */
@Deprecated // 已切换到 MySQL 方案（dal/mysql/hitchlog/HitchlogMapper），保留供未来时序库聚合统计场景参考
@Mapper
@TDengineDS
@InterceptorIgnore(tenantLine = "true") // 避免 SQL 解析，因为 JSqlParser 对 TDengine 的 SQL 解析会报错
public interface FireFaultLogMapper {

    /**
     * 创建消防故障日志超级表
     */
    void createSTable();

    /**
     * 查询消防故障日志超级表是否存在
     *
     * @return 存在则返回表名；不存在则返回 null
     */
    String showSTable();

    /**
     * 设置超级表数据保留策略
     */
    void alterSTableKeep();

    /**
     * 插入消防故障日志数据
     *
     * 如果子表不存在，会自动创建子表
     *
     * @param log 故障日志数据
     */
    void insert(FireFaultLogDO log);

    /**
     * 获得消防故障日志分页
     *
     * @param page 分页参数
     * @param reqVO 分页查询条件
     * @return 故障日志分页
     */
    IPage<FireFaultLogDO> selectPage(IPage<FireFaultLogDO> page,
                                     @Param("reqVO") FireFaultLogPageReqVO reqVO);

    /**
     * 按照设备和时间范围查询故障日志
     *
     * @param deviceId 设备编号
     * @param startTime 开始时间（毫秒时间戳）
     * @param endTime 结束时间（毫秒时间戳）
     * @return 故障日志列表
     */
    List<FireFaultLogDO> selectListByDeviceIdAndTimeRange(@Param("deviceId") Long deviceId,
                                                          @Param("startTime") Long startTime,
                                                          @Param("endTime") Long endTime);

    /**
     * 聚合查询故障日志
     *
     * 按 device_addr + loop_addr + point_addr + ctrl_no 分组，
     * 取 MIN(ts) as first_report_time, MAX(ts) as last_report_time, COUNT(*) as report_count
     *
     * @param deviceId 设备编号
     * @param startTime 开始时间（毫秒时间戳）
     * @param endTime 结束时间（毫秒时间戳）
     * @return 聚合结果列表
     */
    List<Map<String, Object>> selectAggregateList(@Param("deviceId") Long deviceId,
                                                   @Param("startTime") Long startTime,
                                                   @Param("endTime") Long endTime);

    /**
     * 查询某设备某点位最新一条故障记录
     *
     * 用于故障聚合后，取每个聚合组最后一条上报记录的详情。
     *
     * @param deviceId 设备编号
     * @param deviceAddr 控制器号
     * @param loopAddr 回路号
     * @param pointAddr 点位号
     * @param ctrlNo 控制编号（可空）
     * @return 最新一条故障记录
     */
    FireFaultLogDO selectLatestByDeviceAndPoint(@Param("deviceId") Long deviceId,
                                                 @Param("deviceAddr") Integer deviceAddr,
                                                 @Param("loopAddr") Integer loopAddr,
                                                 @Param("pointAddr") Integer pointAddr,
                                                 @Param("ctrlNo") Integer ctrlNo);

}
