package com.jyc.module.pelegant.dal.mysql;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import com.jyc.module.pelegant.controller.admin.dto.request.ResumePageRequest;
import com.jyc.module.pelegant.dal.dataobject.ResumeDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ResumeMapper extends BaseMapperX<ResumeDO> {
    default PageResult<ResumeDO> selectPage(ResumePageRequest request){
        MPJLambdaWrapperX<ResumeDO> query = new MPJLambdaWrapperX<>();
        return selectPage(request, query);
    }

    default ResumeDO selectByJobSeekerId(Long jobSeekerId) {
        return selectOne(new MPJLambdaWrapperX<ResumeDO>()
            .eq(ResumeDO::getJobSeekerId, jobSeekerId));
    }
}
