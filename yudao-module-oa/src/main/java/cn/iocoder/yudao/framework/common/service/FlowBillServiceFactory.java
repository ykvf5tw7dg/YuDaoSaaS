package cn.iocoder.yudao.framework.common.service;

import cn.iocoder.yudao.framework.common.enums.BillTypeEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.InitializingBean;

import jakarta.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 流程表单服务工厂类
 *
 * @author gnomeshgh
 */
@Slf4j
public abstract class FlowBillServiceFactory<T extends BillTypeEnum> implements InitializingBean {

    @Resource
    private List<FlowBillService<T>> flowBillServices;

    private final Map<T, FlowBillService<T>> serviceMap = new HashMap<>();

    @Override
    public void afterPropertiesSet() {
        for (FlowBillService<T> service : flowBillServices) {
            T billType = service.getSupportedBillType();
            serviceMap.put(billType, service);
            log.info("注册流程表单服务: {} -> {}", billType.getTypeName(), service.getClass().getSimpleName());
        }
    }

    public FlowBillService<T> getService(T billType) {
        FlowBillService<T> service = serviceMap.get(billType);
        if (service == null) {
            throw new IllegalArgumentException("不支持的单据类型: " + billType);
        }
        return service;
    }

    public FlowBillService<T> getServiceByProcessKey(String processDefinitionKey) {
        T[] billTypes = getBillTypeValues();
        for (T billType : billTypes) {
            if (billType.getProcessDefinitionKey().equals(processDefinitionKey)) {
                return getService(billType);
            }
        }
        throw new IllegalArgumentException("未找到对应的单据类型，流程定义Key: " + processDefinitionKey);
    }

    protected abstract T[] getBillTypeValues();
}
