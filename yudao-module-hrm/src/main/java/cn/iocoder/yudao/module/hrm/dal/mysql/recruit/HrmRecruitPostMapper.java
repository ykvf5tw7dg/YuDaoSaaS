package cn.iocoder.yudao.module.hrm.dal.mysql.recruit;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.post.HrmRecruitPostPageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitPostDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface HrmRecruitPostMapper extends BaseMapperX<HrmRecruitPostDO> {

    default PageResult<HrmRecruitPostDO> selectPage(HrmRecruitPostPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<HrmRecruitPostDO>()
                .likeIfPresent(HrmRecruitPostDO::getPostName, reqVO.getPostName())
                .eqIfPresent(HrmRecruitPostDO::getDeptId, reqVO.getDeptId())
                .eqIfPresent(HrmRecruitPostDO::getPostTypeId, reqVO.getPostTypeId())
                .eqIfPresent(HrmRecruitPostDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(HrmRecruitPostDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(HrmRecruitPostDO::getId));
    }

    default List<HrmRecruitPostDO> selectListByStatus(Integer status) {
        return selectList(new LambdaQueryWrapperX<HrmRecruitPostDO>()
                .eq(HrmRecruitPostDO::getStatus, status)
                .orderByDesc(HrmRecruitPostDO::getId));
    }

}
