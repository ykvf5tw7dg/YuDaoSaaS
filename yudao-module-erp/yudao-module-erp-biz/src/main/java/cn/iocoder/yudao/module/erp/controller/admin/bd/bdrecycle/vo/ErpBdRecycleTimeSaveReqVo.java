package cn.iocoder.yudao.module.erp.controller.admin.bd.bdrecycle.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - ERP 回收单时间 Request VO")
@Data
public class ErpBdRecycleTimeSaveReqVo {
    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "14231")
    @NotNull(message = "回收单id不能为空")
    private Long id;
    @Schema(description = "回收单编号")
    @NotNull(message = "回收单号不能为空")
    private String no;
    //a).methodName = ‘pick_up’,接单：记录pick_order_time
    //b).methodName = ‘arrive’,到场：记录到场时间 arrive_time
    //c).methodName = 'startRecycleTime',开始回收： 记录开始回收时间 start_recycle_time
    //d).methodName = 'endRecycleTime',结束回收：记录结束回收时间 end_recycle_time
    @Schema(description = "方法参数")
    @NotNull(message = "methodName不能为空")
    private String methodName;

}
