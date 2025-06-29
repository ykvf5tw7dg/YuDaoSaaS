package com.jyc.module.labor.dal.mysql;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.jyc.module.labor.controller.admin.dto.request.ClientCompanyPageRequest;
import com.jyc.module.labor.dal.dataobject.ClientCompanyDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ClientCompanyMapper extends BaseMapperX<ClientCompanyDO> {
    default PageResult<ClientCompanyDO> selectPage(ClientCompanyPageRequest pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapper<ClientCompanyDO>()
            .like(pageReqVO.getName() != null, ClientCompanyDO::getName, pageReqVO.getName())
            .orderByDesc(ClientCompanyDO::getId));
    }
}
