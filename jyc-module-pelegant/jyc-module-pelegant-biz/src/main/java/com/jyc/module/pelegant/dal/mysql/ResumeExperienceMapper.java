package com.jyc.module.pelegant.dal.dataobject;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jyc.module.pelegant.dal.dataobject.ResumeExperienceDO;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface ResumeExperienceMapper extends BaseMapperX<ResumeExperienceDO> {

    default List<ResumeExperienceDO> selectByResumeId(Long resumeId){
        return selectList(ResumeExperienceDO::getResumeId, resumeId);
    };
}
