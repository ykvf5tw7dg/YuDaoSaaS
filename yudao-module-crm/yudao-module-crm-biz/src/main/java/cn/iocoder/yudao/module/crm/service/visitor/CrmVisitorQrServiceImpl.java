package cn.iocoder.yudao.module.crm.service.visitor;

import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorQrChangeStatusReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorQrChangeTimeReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorQrPageReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorQrSaveReqVO;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorQrDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.crm.dal.mysql.visitor.CrmVisitorQrMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.crm.enums.ErrorCodeConstants.*;

/**
 * CRM 访客码 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class CrmVisitorQrServiceImpl implements CrmVisitorQrService {

    @Resource
    private CrmVisitorQrMapper crmVisitorQrMapper;

    /**
     * 续期
     * @param crmVisitorQrChangeTimeReqVO
     * @return
     */
    @Override
    public Boolean xq(CrmVisitorQrChangeTimeReqVO crmVisitorQrChangeTimeReqVO) {
        //判断新的时间是否大于老的过期时间
        if(crmVisitorQrChangeTimeReqVO.getExpiredTimeNew().isBefore(crmVisitorQrChangeTimeReqVO.getExpiredTime())){
            throw exception(CRM_VISITOR_QR_EXPIRED_TIME_TOO_EARLY);
        }
        crmVisitorQrChangeTimeReqVO.setExpiredTime(crmVisitorQrChangeTimeReqVO.getExpiredTimeNew());

//        构建更新对象
        CrmVisitorQrDO updateObj = BeanUtils.toBean(crmVisitorQrChangeTimeReqVO, CrmVisitorQrDO.class);
        int i = crmVisitorQrMapper.updateById(updateObj);
        return i > 0;
    }

    @Override
    public Boolean changeStatus(CrmVisitorQrChangeStatusReqVO changeStatusReqVO) {

//        构建更新对象
        CrmVisitorQrDO updateObj = BeanUtils.toBean(changeStatusReqVO, CrmVisitorQrDO.class);
        int i = crmVisitorQrMapper.updateById(updateObj);
        return i > 0;
    }

    @Override
    public Long createCrmVisitorQr(CrmVisitorQrSaveReqVO createReqVO) {
        // 插入
        CrmVisitorQrDO crmVisitorQr = BeanUtils.toBean(createReqVO, CrmVisitorQrDO.class);
        crmVisitorQrMapper.insert(crmVisitorQr);
        // 返回
        return crmVisitorQr.getId();
    }

    @Override
    public void updateCrmVisitorQr(CrmVisitorQrSaveReqVO updateReqVO) {
        // 校验存在
        validateCrmVisitorQrExists(updateReqVO.getId());
        // 更新
        CrmVisitorQrDO updateObj = BeanUtils.toBean(updateReqVO, CrmVisitorQrDO.class);
        crmVisitorQrMapper.updateById(updateObj);
    }

    @Override
    public void deleteCrmVisitorQr(Long id) {
        // 校验存在
        validateCrmVisitorQrExists(id);
        // 删除
        crmVisitorQrMapper.deleteById(id);
    }

    private void validateCrmVisitorQrExists(Long id) {
        if (crmVisitorQrMapper.selectById(id) == null) {
            throw exception(CRM_VISITOR_QR_NOT_EXISTS);
        }
    }

    @Override
    public CrmVisitorQrDO getCrmVisitorQr(Long id) {
        return crmVisitorQrMapper.selectById(id);
    }

    @Override
    public PageResult<CrmVisitorQrDO> getCrmVisitorQrPage(CrmVisitorQrPageReqVO pageReqVO) {
        return crmVisitorQrMapper.selectPage(pageReqVO);
    }

}