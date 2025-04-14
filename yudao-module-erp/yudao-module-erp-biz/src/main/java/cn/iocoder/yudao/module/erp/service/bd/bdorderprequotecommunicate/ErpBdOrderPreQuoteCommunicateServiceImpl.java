package cn.iocoder.yudao.module.erp.service.bd.bdorderprequotecommunicate;

import cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequotecommunicate.vo.ErpBdOrderPreQuoteCommunicatePageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequotecommunicate.vo.ErpBdOrderPreQuoteCommunicateSaveReqVO;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdorderprequotecommunicate.ErpBdOrderPreQuoteCommunicateDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.bd.bdorderprequotecommunicate.ErpBdOrderPreQuoteCommunicateMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * erp商务预报价沟通 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class ErpBdOrderPreQuoteCommunicateServiceImpl implements ErpBdOrderPreQuoteCommunicateService {

    @Resource
    private ErpBdOrderPreQuoteCommunicateMapper bdOrderPreQuoteCommunicateMapper;

    @Override
    public String createBdOrderPreQuoteCommunicate(ErpBdOrderPreQuoteCommunicateSaveReqVO createReqVO) {
        // 插入
        ErpBdOrderPreQuoteCommunicateDO bdOrderPreQuoteCommunicate = BeanUtils.toBean(createReqVO, ErpBdOrderPreQuoteCommunicateDO.class);
        Long loginUserId = getLoginUserId();
        bdOrderPreQuoteCommunicate.setSpeakerId(loginUserId);
        bdOrderPreQuoteCommunicateMapper.insert(bdOrderPreQuoteCommunicate);
        // 返回
        return bdOrderPreQuoteCommunicate.getOrderId();
    }

    @Override
    public void updateBdOrderPreQuoteCommunicate(ErpBdOrderPreQuoteCommunicateSaveReqVO updateReqVO) {
        // 校验存在
        validateBdOrderPreQuoteCommunicateExists(updateReqVO.getOrderId());
        // 更新
        ErpBdOrderPreQuoteCommunicateDO updateObj = BeanUtils.toBean(updateReqVO, ErpBdOrderPreQuoteCommunicateDO.class);
        bdOrderPreQuoteCommunicateMapper.updateById(updateObj);
    }

    @Override
    public void deleteBdOrderPreQuoteCommunicate(String id) {
        // 校验存在
        validateBdOrderPreQuoteCommunicateExists(id);
        // 删除
        bdOrderPreQuoteCommunicateMapper.deleteById(id);
    }

    private void validateBdOrderPreQuoteCommunicateExists(String id) {
        if (bdOrderPreQuoteCommunicateMapper.selectById(id) == null) {
            throw exception(BD_ORDER_PRE_QUOTE_COMMUNICATE_NOT_EXISTS);
        }
    }

    @Override
    public ErpBdOrderPreQuoteCommunicateDO getBdOrderPreQuoteCommunicate(String id) {
        return bdOrderPreQuoteCommunicateMapper.selectById(id);
    }

    @Override
    public PageResult<ErpBdOrderPreQuoteCommunicateDO> getBdOrderPreQuoteCommunicatePage(ErpBdOrderPreQuoteCommunicatePageReqVO pageReqVO) {
        return bdOrderPreQuoteCommunicateMapper.selectPage(pageReqVO);
    }

}