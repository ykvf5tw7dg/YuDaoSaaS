package cn.iocoder.yudao.module.mes.dal.mysql.report;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * MES 报表 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface MesReportMapper {

    List<Map<String, Object>> selectWorkOrderCountGroupByStatus();

    Map<String, BigDecimal> selectFeedbackSummary(@Param("beginTime") LocalDateTime beginTime,
                                                  @Param("endTime") LocalDateTime endTime);

    List<Map<String, Object>> selectMachineryCountGroupByStatus();

    Long selectAndonActiveCount();

    Long selectRepairActiveCount();

    List<Map<String, Object>> selectDailyFeedbackTrend(@Param("beginTime") LocalDateTime beginTime,
                                                       @Param("endTime") LocalDateTime endTime);

    List<Map<String, Object>> selectDailyQualityTrend(@Param("beginTime") LocalDateTime beginTime,
                                                       @Param("endTime") LocalDateTime endTime);

    Map<String, BigDecimal> selectFeedbackTotalQuantity(@Param("beginTime") LocalDateTime beginTime,
                                                         @Param("endTime") LocalDateTime endTime);

    // === 新增：OEE 能效分析 ===

    List<Map<String, Object>> selectDailyOeeTrend(@Param("beginTime") LocalDateTime beginTime,
                                                   @Param("endTime") LocalDateTime endTime);

    List<Map<String, Object>> selectAndonReasonGroupCount(@Param("beginTime") LocalDateTime beginTime,
                                                           @Param("endTime") LocalDateTime endTime);

    List<Map<String, Object>> selectEquipmentOeeList(@Param("beginTime") LocalDateTime beginTime,
                                                      @Param("endTime") LocalDateTime endTime);

    // === 新增：共担状态分布 ===

    List<Map<String, Object>> selectWorkOrderStatusByWorkshop();

    List<Map<String, Object>> selectSharedWorkOrderList();

    // === 新增：生产趋势详情 ===

    List<Map<String, Object>> selectPlanActualDaily(@Param("beginTime") LocalDateTime beginTime,
                                                     @Param("endTime") LocalDateTime endTime);

    List<Map<String, Object>> selectWorkOrderGanttData(@Param("beginTime") LocalDateTime beginTime,
                                                        @Param("endTime") LocalDateTime endTime);

    List<Map<String, Object>> selectBottleneckProcesses();

    // === 新增：质量趋势详情 ===

    List<Map<String, Object>> selectDailyQualityStats(@Param("beginTime") LocalDateTime beginTime,
                                                       @Param("endTime") LocalDateTime endTime);

    List<Map<String, Object>> selectDefectGroupCount(@Param("beginTime") LocalDateTime beginTime,
                                                      @Param("endTime") LocalDateTime endTime);

    List<Map<String, Object>> selectDefectByWorkstation(@Param("beginTime") LocalDateTime beginTime,
                                                         @Param("endTime") LocalDateTime endTime);

    // === 新增：设备详情 ===

    List<Map<String, Object>> selectAllMachineryDetail();

    List<Map<String, Object>> selectMachineryDailyOutput(@Param("machineryId") Long machineryId,
                                                          @Param("beginTime") LocalDateTime beginTime,
                                                          @Param("endTime") LocalDateTime endTime);

}
