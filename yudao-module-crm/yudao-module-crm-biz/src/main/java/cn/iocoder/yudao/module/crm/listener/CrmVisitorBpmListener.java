package cn.iocoder.yudao.module.crm.listener;

import cn.iocoder.yudao.module.bpm.enums.task.BpmProcessInstanceStatusEnum;
import cn.iocoder.yudao.module.bpm.event.BpmProcessInstanceStatusEvent;
import cn.iocoder.yudao.module.bpm.event.BpmProcessInstanceStatusEventListener;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorChangeStatusReqVO;
import cn.iocoder.yudao.module.crm.enums.common.CrmAuditStatusEnum;
import cn.iocoder.yudao.module.crm.service.visitor.CrmVisitorService;
import cn.iocoder.yudao.module.crm.service.visitor.CrmVisitorServiceImpl;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class CrmVisitorBpmListener extends BpmProcessInstanceStatusEventListener {

    @Resource
   private CrmVisitorService crmVisitorService;

    @Override
    protected String getProcessDefinitionKey() {
        return CrmVisitorServiceImpl.PROCESS_KEY;
    }

    @Override
    protected void onEvent(BpmProcessInstanceStatusEvent event) {
        //监听
        CrmVisitorChangeStatusReqVO changeStatusReqVO = new CrmVisitorChangeStatusReqVO();
        changeStatusReqVO.setId(Long.parseLong(event.getBusinessKey()));
        if(BpmProcessInstanceStatusEnum.APPROVE.getStatus().equals(event.getStatus())){

            changeStatusReqVO.setStatus(CrmAuditStatusEnum.APPROVE.getStatus());
        }else if(BpmProcessInstanceStatusEnum.REJECT.getStatus().equals(event.getStatus())){
            changeStatusReqVO.setStatus(CrmAuditStatusEnum.REJECT.getStatus());
        }else if(BpmProcessInstanceStatusEnum.CANCEL.getStatus().equals(event.getStatus())){
            changeStatusReqVO.setStatus(CrmAuditStatusEnum.CANCEL.getStatus());
        }else {
            return;
        }
        crmVisitorService.changeStatus(changeStatusReqVO);
        log.info("crm_visitor 流程实例状态变更，{}",changeStatusReqVO);
    }

}
