package com.jyc.module.pelegant.dal.dataobject;

import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.stream.Collectors;

@Mapper
public interface PelegantCompanyMapper extends BaseMapper<CompanyDO> {
    default List<Long> selectLikeName(String companyName){
        LambdaQueryWrapperX<CompanyDO> query = new LambdaQueryWrapperX<>();
        query.like(CompanyDO::getName, companyName);

        return selectList(query).stream().map(CompanyDO::getId).collect(Collectors.toList());
    }
}
