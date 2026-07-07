package cn.iocoder.yudao.module.fire.service.companyplace;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.fire.controller.admin.companyplace.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.companyplace.CompanyplaceDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.fire.dal.mysql.companyplace.CompanyplaceMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.fire.enums.ErrorCodeConstants.*;

/**
 * 场所 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class CompanyplaceServiceImpl implements CompanyplaceService {

    @Resource
    private CompanyplaceMapper companyplaceMapper;

    @Override
    public Long createCompanyplace(CompanyplaceSaveReqVO createReqVO) {
        // 插入
        CompanyplaceDO companyplace = BeanUtils.toBean(createReqVO, CompanyplaceDO.class);
        companyplaceMapper.insert(companyplace);

        // 返回
        return companyplace.getId();
    }

    @Override
    public void updateCompanyplace(CompanyplaceSaveReqVO updateReqVO) {
        // 校验存在
        validateCompanyplaceExists(updateReqVO.getId());
        // 更新
        CompanyplaceDO updateObj = BeanUtils.toBean(updateReqVO, CompanyplaceDO.class);
        companyplaceMapper.updateById(updateObj);
    }

    @Override
    public void deleteCompanyplace(Long id) {
        // 校验存在
        validateCompanyplaceExists(id);
        // 删除
        companyplaceMapper.deleteById(id);
    }

    @Override
        public void deleteCompanyplaceListByIds(List<Long> ids) {
        // 删除
        companyplaceMapper.deleteByIds(ids);
        }


    private void validateCompanyplaceExists(Long id) {
        if (companyplaceMapper.selectById(id) == null) {
            throw exception(COMPANYPLACE_NOT_EXISTS);
        }
    }

    @Override
    public CompanyplaceDO getCompanyplace(Long id) {
        return companyplaceMapper.selectById(id);
    }

    @Override
    public PageResult<CompanyplaceDO> getCompanyplacePage(CompanyplacePageReqVO pageReqVO) {
        return companyplaceMapper.selectPage(pageReqVO);
    }

}