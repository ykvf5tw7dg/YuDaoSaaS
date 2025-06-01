package com.jyc.module.pelegant.dal.mysql;

import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jyc.module.pelegant.dal.dataobject.EmployerDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.stream.Collectors;

@Mapper
public interface EmployerMapper extends BaseMapper<EmployerDO> {
    default List<Long> selectLikeName(String companyName){
        LambdaQueryWrapperX<EmployerDO> query = new LambdaQueryWrapperX<>();
        query.like(EmployerDO::getName, companyName);

        return selectList(query).stream().map(EmployerDO::getId).collect(Collectors.toList());
    }
}
