package cn.iocoder.yudao.module.fire.dal.tdengine;

import cn.iocoder.yudao.module.fire.controller.admin.firelog.vo.FireAlarmLogPageReqVO;
import cn.iocoder.yudao.module.fire.dal.dataobject.firelog.FireAlarmLogDO;
import cn.iocoder.yudao.module.fire.framework.tdengine.core.annotation.TDengineDS;
import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 消防报警日志 {@link FireAlarmLogDO} Mapper 接口
 *
 * @author eli
 */
@Deprecated // 已切换到 MySQL 方案（dal/mysql/alarmlog/AlarmlogMapper），保留供未来时序库聚合统计场景参考
@Mapper
@TDengineDS
@InterceptorIgnore(tenantLine = "true") // 避免 SQL 解析，因为 JSqlParser 对 TDengine 的 SQL 解析会报错
public interface FireAlarmLogMapper {

    /**
     * 创建消防报警日志超级表
     */
    void createSTable();

    /**
     * 查询消防报警日志超级表是否存在
     *
     * @return 存在则返回表名；不存在则返回 null
     */
    String showSTable();

    /**
     * 设置超级表数据保留策略
     */
    void alterSTableKeep();

    /**
     * 插入消防报警日志数据
     *
     * 如果子表不存在，会自动创建子表
     *
     * @param log 报警日志数据
     */
    void insert(FireAlarmLogDO log);

    /**
     * 获得消防报警日志分页
     *
     * @param page 分页参数
     * @param reqVO 分页查询条件
     * @return 报警日志分页
     */
    IPage<FireAlarmLogDO> selectPage(IPage<FireAlarmLogDO> page,
                                     @Param("reqVO") FireAlarmLogPageReqVO reqVO);

    /**
     * 按照设备和时间范围查询报警日志
     *
     * @param deviceId 设备编号
     * @param startTime 开始时间（毫秒时间戳）
     * @param endTime 结束时间（毫秒时间戳）
     * @return 报警日志列表
     */
    List<FireAlarmLogDO> selectListByDeviceIdAndTimeRange(@Param("deviceId") Long deviceId,
                                                          @Param("startTime") Long startTime,
                                                          @Param("endTime") Long endTime);

}
