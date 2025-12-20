package com.jyc.module.recruit.dal.mysql;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import com.jyc.module.recruit.controller.admin.dto.request.ResumePageRequest;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ResumeMapper extends BaseMapperX<ResumeDO> {
    default PageResult<ResumeDO> selectPage(ResumePageRequest request){
        MPJLambdaWrapperX<ResumeDO> query = new MPJLambdaWrapperX<ResumeDO>()
                .likeIfPresent(ResumeDO::getName, request.getName())
                .eqIfPresent(ResumeDO::getGender, request.getGender())
                .likeIfPresent(ResumeDO::getAppliedPosition, request.getAppliedPosition())
                .likeIfPresent(ResumeDO::getGraduateSchool, request.getGraduateSchool())
                .eqIfPresent(ResumeDO::getEducationLevel, request.getEducationLevel())
                .likeIfPresent(ResumeDO::getMajor, request.getMajor());
        return selectPage(request, query);
    }
}
