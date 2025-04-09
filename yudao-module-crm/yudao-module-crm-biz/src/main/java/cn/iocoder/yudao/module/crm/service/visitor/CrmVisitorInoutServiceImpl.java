package cn.iocoder.yudao.module.crm.service.visitor;

import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorInoutPageReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorInoutSaveReqVO;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorInoutDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.crm.dal.mysql.visitor.CrmVisitorInoutMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.crm.enums.ErrorCodeConstants.*;

/**
 * CRM 访客出入记录 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class CrmVisitorInoutServiceImpl implements CrmVisitorInoutService {

    @Resource
    private CrmVisitorInoutMapper visitorInoutMapper;

    @Override
    public Long createVisitorInout(CrmVisitorInoutSaveReqVO createReqVO) {
        // 插入
        CrmVisitorInoutDO visitorInout = BeanUtils.toBean(createReqVO, CrmVisitorInoutDO.class);
        visitorInoutMapper.insert(visitorInout);
        // 返回
        return visitorInout.getId();
    }

    @Override
    public void updateVisitorInout(CrmVisitorInoutSaveReqVO updateReqVO) {
        // 校验存在
        validateVisitorInoutExists(updateReqVO.getId());
        // 更新
        CrmVisitorInoutDO updateObj = BeanUtils.toBean(updateReqVO, CrmVisitorInoutDO.class);
        visitorInoutMapper.updateById(updateObj);
    }

    @Override
    public void deleteVisitorInout(Long id) {
        // 校验存在
        validateVisitorInoutExists(id);
        // 删除
        visitorInoutMapper.deleteById(id);
    }

    private void validateVisitorInoutExists(Long id) {
        if (visitorInoutMapper.selectById(id) == null) {
            throw exception(VISITOR_INOUT_NOT_EXISTS);
        }
    }

    @Override
    public CrmVisitorInoutDO getVisitorInout(Long id) {
        return visitorInoutMapper.selectById(id);
    }

    @Override
    public PageResult<CrmVisitorInoutDO> getVisitorInoutPage(CrmVisitorInoutPageReqVO pageReqVO) {
        return visitorInoutMapper.selectPage(pageReqVO);
    }

}