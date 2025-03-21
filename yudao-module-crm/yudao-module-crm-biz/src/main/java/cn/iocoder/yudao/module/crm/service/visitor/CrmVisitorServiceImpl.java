package cn.iocoder.yudao.module.crm.service.visitor;

import cn.iocoder.yudao.module.bpm.api.task.BpmProcessInstanceApi;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.*;
import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.crm.dal.mysql.visitor.CrmVisitorMapper;

import java.util.HashMap;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import static cn.iocoder.yudao.module.crm.enums.ErrorCodeConstants.*;

/**
 * CRM 访客 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class CrmVisitorServiceImpl implements CrmVisitorService {

    @Resource
    private CrmVisitorMapper visitorMapper;


    @Resource
    private BpmProcessInstanceApi processInstanceApi;

    public static final String PROCESS_KEY = "crm_visitor";


    /**
     * 状态变更CRM 访客
     *
     * @param changeStatusReqVO
     * @return
     */
    @Override
    public boolean changeStatus(CrmVisitorChangeStatusReqVO changeStatusReqVO) {
        // 校验存在
        validateVisitorExists(changeStatusReqVO.getId());
        // 更新
        CrmVisitorDO updateObj = new CrmVisitorDO();
        updateObj.setId(changeStatusReqVO.getId());
        updateObj.setStatus(changeStatusReqVO.getStatus());
        visitorMapper.updateById(updateObj);
        return true;
    }

    @Override
    public Long createVisitor(CrmVisitorSaveReqVO createReqVO) {
        // 插入
        CrmVisitorDO visitor = BeanUtils.toBean(createReqVO, CrmVisitorDO.class);
        visitorMapper.insert(visitor);


        // 发起 BPM 流程
        Map<String, Object> processInstanceVariables = new HashMap<>();
        String processInstanceId = processInstanceApi.createProcessInstance(getLoginUserId(),
                new BpmProcessInstanceCreateReqDTO().setProcessDefinitionKey(PROCESS_KEY)
                        .setVariables(processInstanceVariables).setBusinessKey(String.valueOf(visitor.getId()))

                        );

        // 将工作流的编号，更新到 OA 请假单中
        visitorMapper.updateById(new CrmVisitorDO().setId(visitor.getId()).setProcessInstanceId(processInstanceId));

        // 返回
        return visitor.getId();
    }

    @Override
    public void updateVisitor(CrmVisitorSaveReqVO updateReqVO) {
        // 校验存在
        validateVisitorExists(updateReqVO.getId());
        // 更新
        CrmVisitorDO updateObj = BeanUtils.toBean(updateReqVO, CrmVisitorDO.class);
        visitorMapper.updateById(updateObj);
    }

    @Override
    public void deleteVisitor(Long id) {
        // 校验存在
        validateVisitorExists(id);
        // 删除
        visitorMapper.deleteById(id);
    }

    private void validateVisitorExists(Long id) {
        if (visitorMapper.selectById(id) == null) {
            throw exception(VISITOR_NOT_EXISTS);
        }
    }

    @Override
    public CrmVisitorDO getVisitor(Long id) {
        return visitorMapper.selectById(id);
    }

    @Override
    public PageResult<CrmVisitorDO> getVisitorPage(CrmVisitorPageReqVO pageReqVO) {
        return visitorMapper.selectPage(pageReqVO);
    }

}