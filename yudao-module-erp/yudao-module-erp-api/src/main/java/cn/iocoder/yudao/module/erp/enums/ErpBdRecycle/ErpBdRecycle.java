package cn.iocoder.yudao.module.erp.enums.ErpBdRecycle;

import cn.iocoder.yudao.module.erp.enums.ErpProductCategoryPropertie.ErpProductCategoryPropertie;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

//a).methodName = ‘pick_up’,接单：记录pick_order_time
//b).methodName = ‘arrive’,到场：记录到场时间 arrive_time
//c).methodName = 'startRecycleTime',开始回收： 记录开始回收时间 start_recycle_time
//d).methodName = 'endRecycleTime',结束回收：记录结束回收时间 end_recycle_time
@RequiredArgsConstructor
@Getter
public enum ErpBdRecycle {
    ERP_BD_RECYCLE_PICK_UP("pick_up", "接单"),
    ERP_BD_RECYCLE_ARRIVE("arrive", "到场"),
    ERP_BD_RECYCLE_START_RECYCLE_TIME("startRecycleTime", "开始回收"),
    ERP_BD_RECYCLE_END_RECYCLE_TIME("endRecycleTime", "结束回收"),
    ;

    /**
     * 名字
     */
    private final String name;
    /**
     * 备注
     */
    private final String remake;


}
