package com.jyc.module.labor.dal.dataobject;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.jyc.module.labor.controller.admin.dto.request.CompanyPageRequest;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CompanyMapper extends BaseMapperX<CompanyDO> {
    default PageResult<CompanyDO> selectPage(CompanyPageRequest pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapper<CompanyDO>()
            .like(pageReqVO.getName() != null, CompanyDO::getName, pageReqVO.getName())
            .orderByDesc(CompanyDO::getId));
    }
}
