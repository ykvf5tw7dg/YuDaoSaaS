package cn.iocoder.yudao.module.crm.service.visitor;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.module.bpm.api.task.BpmProcessInstanceApi;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorQrDO;
import cn.iocoder.yudao.module.crm.enums.common.CrmAuditStatusEnum;
import cn.iocoder.yudao.module.crm.enums.common.CrmVisitorQrStatusEnum;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.*;
import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.crm.dal.mysql.visitor.CrmVisitorMapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
    private CrmVisitorQrService crmVisitorQrService;


    @Resource
    private BpmProcessInstanceApi processInstanceApi;

    public static final String PROCESS_KEY = "crm_visitor";


    /**
     * 通过ids批量查询访客id的map
     */
    @Override
    public Map<Long,CrmVisitorDO> getCrmVisitorListByIds(List<Long> ids) {
        List<CrmVisitorDO> crmVisitorDOS = visitorMapper.selectBatchIds(ids);
        Map<Long, CrmVisitorDO> crmVisitorDOMap = crmVisitorDOS.stream().collect(Collectors.toMap(CrmVisitorDO::getId, a -> a));
        return crmVisitorDOMap;

    }

    /**
     * 状态变更CRM 访客
     *
     * @param changeStatusReqVO
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean changeStatus(CrmVisitorChangeStatusReqVO changeStatusReqVO) {
        // 校验存在
        validateVisitorExists(changeStatusReqVO.getId());
        // 更新
        CrmVisitorDO updateObj = new CrmVisitorDO();
        updateObj.setId(changeStatusReqVO.getId());
        updateObj.setStatus(changeStatusReqVO.getStatus());
        visitorMapper.updateById(updateObj);
        //如果是审核通过，则创建访客码
        if (CrmAuditStatusEnum.APPROVE.getStatus().equals(changeStatusReqVO.getStatus())) {
            CrmVisitorDO crmVisitorDO = visitorMapper.selectById(changeStatusReqVO.getId());
            CrmVisitorQrSaveReqVO crmVisitorQrSaveReqVO = new CrmVisitorQrSaveReqVO();
            crmVisitorQrSaveReqVO.setVisitorId(changeStatusReqVO.getId());
            crmVisitorQrSaveReqVO.setExpiredTime(crmVisitorDO.getVisitorEndTime());
            crmVisitorQrSaveReqVO.setStatus(CrmVisitorQrStatusEnum.NOT_EXPIRED.getStatus());
            //获取当前时间戳
            long currentTime = System.currentTimeMillis();
            //使用时间戳作为随机数拼接#再加上访客id作为二维码内容
            String qrContent = currentTime + "-" + crmVisitorDO.getId();
            crmVisitorQrSaveReqVO.setQrUrl(qrContent);

            crmVisitorQrService.createCrmVisitorQr(crmVisitorQrSaveReqVO);

        } else if (CrmAuditStatusEnum.CANCEL.getStatus().equals(changeStatusReqVO.getStatus())) {
            //构建查询条件
            CrmVisitorQrPageReqVO crmVisitorQrSaveReqVO = new CrmVisitorQrPageReqVO();
            crmVisitorQrSaveReqVO.setVisitorId(changeStatusReqVO.getId());
            crmVisitorQrSaveReqVO.setStatus(CrmVisitorQrStatusEnum.CANCEL.getStatus());
            PageResult<CrmVisitorQrDO> crmVisitorQrPage = crmVisitorQrService.getCrmVisitorQrPage(crmVisitorQrSaveReqVO);
            List<CrmVisitorQrDO> crmVisitorQrPageList = crmVisitorQrPage.getList();
            if (CollUtil.isEmpty(crmVisitorQrPageList)) {
                return Boolean.TRUE;
            }
            List<Long> ids = crmVisitorQrPageList.stream().map(CrmVisitorQrDO::getId).toList();
            if (CollUtil.isEmpty(ids)) {
                return Boolean.TRUE;
            }
            ids.forEach(id -> {
                // 构建取消状态对象
                CrmVisitorQrChangeStatusReqVO crmVisitorQrChangeStatusReqVO = new CrmVisitorQrChangeStatusReqVO();
                crmVisitorQrChangeStatusReqVO.setId(id);
                crmVisitorQrChangeStatusReqVO.setStatus(CrmVisitorQrStatusEnum.CANCEL.getStatus());
                crmVisitorQrService.changeStatus(crmVisitorQrChangeStatusReqVO);
            });
        }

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