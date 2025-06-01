package com.jyc.module.pelegant.dal.mysql;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.jyc.module.pelegant.dal.dataobject.JobSeekerDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface JobSeekerMapper extends BaseMapperX<JobSeekerDO> {
    /**
     * 根据邮箱查询求职者
     * @param email 邮箱
     * @return 求职者信息
     */
    @TenantIgnore
    default JobSeekerDO selectByEmail(String email){
        LambdaQueryWrapper<JobSeekerDO> query = new LambdaQueryWrapper<>();
        query.eq(JobSeekerDO::getEmail, email);
        return selectOne(query);
    }

    /**
     * 根据手机号查询求职者
     * @param mobile 手机号
     * @return 求职者信息
     */
    @TenantIgnore
    default JobSeekerDO selectByMobile(String mobile){
        LambdaQueryWrapper<JobSeekerDO> query = new LambdaQueryWrapper<>();
        query.eq(JobSeekerDO::getMobile, mobile);
        return selectOne(query);
    }
}
