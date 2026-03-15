package com.jyc.module.recruit.dal.mysql;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jyc.module.recruit.dal.dataobject.CompanyInfoDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 公司信息 Mapper
 */
@Mapper
public interface CompanyInfoMapper extends BaseMapper<CompanyInfoDO> {

    /**
     * 分页查询公司信息
     */
    IPage<CompanyInfoDO> selectCompanyPage(Page<CompanyInfoDO> page);

    /**
     * 根据公司名称分页查询
     */
    IPage<CompanyInfoDO> selectCompanyByName(
            Page<CompanyInfoDO> page,
            @Param("companyName") String companyName);

    /**
     * 根据ID软删除公司信息
     * @param id 公司ID
     * @return 影响行数
     */
    int softDeleteById(@Param("id") Integer id);
}
