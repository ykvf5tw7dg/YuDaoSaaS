package cn.iocoder.yudao.framework.common.service;

import cn.iocoder.yudao.framework.common.enums.BillTypeEnum;

/**
 * 流程表单服务接口
 *
 * @author gnomeshgh
 */
public interface FlowBillService<T extends BillTypeEnum> {

    T getSupportedBillType();

    void updateProcessStatus(String businessKey, Integer status);

    default void onProcessApproved(String businessKey) {
    }

    default void onProcessRejected(String businessKey) {
    }

    default void onProcessCancelled(String businessKey) {
    }
}
