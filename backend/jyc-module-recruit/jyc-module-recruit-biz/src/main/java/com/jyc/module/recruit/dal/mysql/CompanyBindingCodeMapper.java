package com.jyc.module.recruit.dal.mysql;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jyc.module.recruit.dal.dataobject.CompanyBindingCodeDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 企业绑定码 Mapper
 */
@Mapper
public interface CompanyBindingCodeMapper extends BaseMapper<CompanyBindingCodeDO> {

    /**
     * 根据企业ID查询绑定码
     * @param companyId 企业ID
     * @return 绑定码记录
     */
    CompanyBindingCodeDO selectByCompanyId(@Param("companyId") Integer companyId);

    /**
     * 根据绑定码查询
     * @param bindingCode 绑定码
     * @return 绑定码记录
     */
    CompanyBindingCodeDO selectByBindingCode(@Param("bindingCode") String bindingCode);
}