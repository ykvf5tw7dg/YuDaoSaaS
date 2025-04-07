package cn.iocoder.yudao.module.erp.service.bd.bdrecycle;

import cn.iocoder.yudao.module.erp.controller.admin.bd.bdrecycle.vo.ErpBdRecyclePageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.bd.bdrecycle.vo.ErpBdRecycleSaveReqVO;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdrecycle.ErpBdRecycleDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.bd.bdrecycle.ErpBdRecycleMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * ERP 回收单 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class ErpBdRecycleServiceImpl implements ErpBdRecycleService {

    @Resource
    private ErpBdRecycleMapper bdRecycleMapper;

    @Override
    public Long createBdRecycle(ErpBdRecycleSaveReqVO createReqVO) {
        // 插入
        ErpBdRecycleDO bdRecycle = BeanUtils.toBean(createReqVO, ErpBdRecycleDO.class);
        bdRecycleMapper.insert(bdRecycle);
        // 返回
        return bdRecycle.getId();
    }

    @Override
    public void updateBdRecycle(ErpBdRecycleSaveReqVO updateReqVO) {
        // 校验存在
        validateBdRecycleExists(updateReqVO.getId());
        // 更新
        ErpBdRecycleDO updateObj = BeanUtils.toBean(updateReqVO, ErpBdRecycleDO.class);
        bdRecycleMapper.updateById(updateObj);
    }

    @Override
    public void deleteBdRecycle(Long id) {
        // 校验存在
        validateBdRecycleExists(id);
        // 删除
        bdRecycleMapper.deleteById(id);
    }

    private void validateBdRecycleExists(Long id) {
        if (bdRecycleMapper.selectById(id) == null) {
            throw exception(BD_RECYCLE_NOT_EXISTS);
        }
    }

    @Override
    public ErpBdRecycleDO getBdRecycle(Long id) {
        return bdRecycleMapper.selectById(id);
    }

    @Override
    public PageResult<ErpBdRecycleDO> getBdRecyclePage(ErpBdRecyclePageReqVO pageReqVO) {
        return bdRecycleMapper.selectPage(pageReqVO);
    }

}