package cn.iocoder.yudao.module.system.dal.mysql.org;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.system.controller.admin.org.vo.org.OrgListReqVO;
import cn.iocoder.yudao.module.system.controller.admin.org.vo.org.OrgPageReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.org.OrgDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface OrgMapper extends BaseMapperX<OrgDO> {

    default List<OrgDO> selectList(OrgListReqVO reqVO) {
        return selectList(new LambdaQueryWrapperX<OrgDO>()
                .likeIfPresent(OrgDO::getOrgCode, reqVO.getOrgCode())
                .likeIfPresent(OrgDO::getOrgName, reqVO.getOrgName())
                .eqIfPresent(OrgDO::getParentId, reqVO.getParentId())
                .eqIfPresent(OrgDO::getOrgLevel, reqVO.getOrgLevel())
                .eqIfPresent(OrgDO::getOrgStatus, reqVO.getOrgStatus())
                .orderByAsc(OrgDO::getOrgLevel)
                .orderByAsc(OrgDO::getOrgId));
    }

    default PageResult<OrgDO> selectPage(OrgPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OrgDO>()
                .likeIfPresent(OrgDO::getOrgCode, reqVO.getOrgCode())
                .likeIfPresent(OrgDO::getOrgName, reqVO.getOrgName())
                .eqIfPresent(OrgDO::getParentId, reqVO.getParentId())
                .eqIfPresent(OrgDO::getOrgLevel, reqVO.getOrgLevel())
                .eqIfPresent(OrgDO::getOrgStatus, reqVO.getOrgStatus())
                .orderByAsc(OrgDO::getOrgLevel)
                .orderByAsc(OrgDO::getOrgId));
    }

    default OrgDO selectByParentIdAndOrgName(Long parentId, String orgName) {
        return selectOne(OrgDO::getParentId, parentId, OrgDO::getOrgName, orgName);
    }

    default OrgDO selectByOrgCode(String orgCode) {
        return selectOne(OrgDO::getOrgCode, orgCode);
    }

    default Long selectCountByParentId(Long parentId) {
        return selectCount(OrgDO::getParentId, parentId);
    }

    default List<OrgDO> selectListByParentId(Collection<Long> parentIds) {
        return selectList(OrgDO::getParentId, parentIds);
    }

    default List<OrgDO> selectListByOrgCodePrefix(String orgCodePrefix) {
        return selectList(new LambdaQueryWrapperX<OrgDO>()
                .likeRight(OrgDO::getOrgCode, orgCodePrefix)
                .eq(OrgDO::getOrgStatus, 1)
                .orderByAsc(OrgDO::getOrgLevel)
                .orderByAsc(OrgDO::getOrgId));
    }
}
