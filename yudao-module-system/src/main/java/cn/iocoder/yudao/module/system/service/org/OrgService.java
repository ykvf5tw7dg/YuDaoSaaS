package cn.iocoder.yudao.module.system.service.org;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.system.controller.admin.org.vo.org.OrgListReqVO;
import cn.iocoder.yudao.module.system.controller.admin.org.vo.org.OrgPageReqVO;
import cn.iocoder.yudao.module.system.controller.admin.org.vo.org.OrgSaveReqVO;
import cn.iocoder.yudao.module.system.controller.admin.org.vo.org.OrgSyncLogRespVO;
import cn.iocoder.yudao.module.system.controller.admin.org.vo.org.OrgSyncRespVO;
import cn.iocoder.yudao.module.system.dal.dataobject.org.OrgDO;

import java.util.Collection;
import java.util.List;

public interface OrgService {

    Long createOrg(OrgSaveReqVO createReqVO);

    void updateOrg(OrgSaveReqVO updateReqVO);

    void deleteOrg(Long id);

    void deleteOrgList(List<Long> ids);

    OrgDO getOrg(Long id);

    List<OrgDO> getOrgList(Collection<Long> ids);

    List<OrgDO> getOrgList(OrgListReqVO reqVO);

    PageResult<OrgDO> getOrgPage(OrgPageReqVO reqVO);

    List<OrgDO> getDirectOrgList(Long parentId);

    List<OrgDO> getCompanyDeptList(String companyCode);

    default List<OrgDO> getChildOrgList(Long id) {
        return getChildOrgList(List.of(id));
    }

    List<OrgDO> getChildOrgList(Collection<Long> ids);

    OrgSyncRespVO syncHrIncrement();

    OrgSyncRespVO syncHrFull();

    List<OrgSyncLogRespVO> getOrgSyncLogs();
}
