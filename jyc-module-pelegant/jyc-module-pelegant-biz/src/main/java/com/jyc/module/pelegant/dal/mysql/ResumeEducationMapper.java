package com.jyc.module.pelegant.dal.dataobject;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.QueryWrapperX;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jyc.module.pelegant.dal.dataobject.ResumeEducationDO;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface ResumeEducationMapper extends BaseMapperX<ResumeEducationDO> {

    default List<ResumeEducationDO> selectByResumeId(Long resumeId){
        QueryWrapperX<ResumeEducationDO> query = new QueryWrapperX<>();
        query.eq("RESUME_ID", resumeId);
        return selectList(query);
    };
}
