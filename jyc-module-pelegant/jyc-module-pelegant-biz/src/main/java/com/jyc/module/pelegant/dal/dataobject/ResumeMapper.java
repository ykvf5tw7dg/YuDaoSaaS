package com.jyc.module.pelegant.dal.dataobject;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jyc.module.pelegant.controller.admin.dto.request.ResumePageRequest;
import com.jyc.module.pelegant.dal.dataobject.ResumeDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ResumeMapper extends BaseMapperX<ResumeDO> {
    default PageResult<ResumeDO> selectPage(ResumePageRequest request){
        MPJLambdaWrapperX<ResumeDO> query = new MPJLambdaWrapperX<>();
        return selectPage(request, query);
    }
}
