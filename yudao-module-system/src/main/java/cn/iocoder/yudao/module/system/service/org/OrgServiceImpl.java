package cn.iocoder.yudao.module.system.service.org;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.system.controller.admin.org.vo.org.OrgListReqVO;
import cn.iocoder.yudao.module.system.controller.admin.org.vo.org.OrgSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.org.OrgDO;
import cn.iocoder.yudao.module.system.dal.mysql.org.OrgMapper;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import com.google.common.annotations.VisibleForTesting;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.*;

@Service
@Validated
@Slf4j
public class OrgServiceImpl implements OrgService {

    @Resource
    private OrgMapper orgMapper;

    @Override
    public Long createOrg(OrgSaveReqVO createReqVO) {
        if (createReqVO.getParentId() == null) {
            createReqVO.setParentId(OrgDO.PARENT_ID_ROOT);
        }
        OrgDO parentOrg = validateParentOrg(null, createReqVO.getParentId());
        validateOrgNameUnique(null, createReqVO.getParentId(), createReqVO.getOrgName());
        validateOrgCodeUnique(null, createReqVO.getOrgCode());

        OrgDO org = BeanUtils.toBean(createReqVO, OrgDO.class);
        org.setParentCode(buildParentCode(parentOrg));
        fillCreateFields(org);
        orgMapper.insert(org);
        return org.getOrgId();
    }

    @Override
    public void updateOrg(OrgSaveReqVO updateReqVO) {
        if (updateReqVO.getParentId() == null) {
            updateReqVO.setParentId(OrgDO.PARENT_ID_ROOT);
        }
        validateOrgExists(updateReqVO.getOrgId());
        OrgDO parentOrg = validateParentOrg(updateReqVO.getOrgId(), updateReqVO.getParentId());
        validateOrgNameUnique(updateReqVO.getOrgId(), updateReqVO.getParentId(), updateReqVO.getOrgName());
        validateOrgCodeUnique(updateReqVO.getOrgId(), updateReqVO.getOrgCode());

        OrgDO updateObj = BeanUtils.toBean(updateReqVO, OrgDO.class);
        updateObj.setParentCode(buildParentCode(parentOrg));
        fillUpdateFields(updateObj);
        orgMapper.updateById(updateObj);
    }

    @Override
    public void deleteOrg(Long id) {
        validateOrgExists(id);
        if (orgMapper.selectCountByParentId(id) > 0) {
            throw exception(ORG_EXISTS_CHILDREN);
        }
        orgMapper.deleteById(id);
    }

    @Override
    public void deleteOrgList(List<Long> ids) {
        for (Long id : ids) {
            if (orgMapper.selectCountByParentId(id) > 0) {
                throw exception(ORG_EXISTS_CHILDREN);
            }
        }
        orgMapper.deleteByIds(ids);
    }

    @VisibleForTesting
    void validateOrgExists(Long id) {
        if (id == null) {
            return;
        }
        if (orgMapper.selectById(id) == null) {
            throw exception(ORG_NOT_FOUND);
        }
    }

    @VisibleForTesting
    OrgDO validateParentOrg(Long id, Long parentId) {
        if (parentId == null || OrgDO.PARENT_ID_ROOT.equals(parentId)) {
            return null;
        }
        if (Objects.equals(id, parentId)) {
            throw exception(ORG_PARENT_ERROR);
        }
        OrgDO parentOrg = orgMapper.selectById(parentId);
        if (parentOrg == null) {
            throw exception(ORG_PARENT_NOT_EXISTS);
        }
        OrgDO directParentOrg = parentOrg;
        if (id == null) {
            return directParentOrg;
        }
        for (int i = 0; i < Short.MAX_VALUE; i++) {
            parentId = parentOrg.getParentId();
            if (Objects.equals(id, parentId)) {
                throw exception(ORG_PARENT_IS_CHILD);
            }
            if (parentId == null || OrgDO.PARENT_ID_ROOT.equals(parentId)) {
                break;
            }
            parentOrg = orgMapper.selectById(parentId);
            if (parentOrg == null) {
                break;
            }
        }
        return directParentOrg;
    }

    private String buildParentCode(OrgDO parentOrg) {
        return parentOrg == null || parentOrg.getOrgCode() == null ? "" : parentOrg.getOrgCode();
    }

    private void fillCreateFields(OrgDO org) {
        LocalDateTime now = LocalDateTime.now();
        if (org.getCreateTime() == null) {
            org.setCreateTime(now);
        }
        if (org.getUpdateTime() == null) {
            org.setUpdateTime(now);
        }
        if (org.getDeleted() == null) {
            org.setDeleted(Boolean.FALSE);
        }
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        if (userId != null && org.getCreator() == null) {
            org.setCreator(String.valueOf(userId));
        }
        if (userId != null && org.getUpdater() == null) {
            org.setUpdater(String.valueOf(userId));
        }
    }

    private void fillUpdateFields(OrgDO org) {
        org.setUpdateTime(LocalDateTime.now());
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        if (userId != null && org.getUpdater() == null) {
            org.setUpdater(String.valueOf(userId));
        }
    }

    @VisibleForTesting
    void validateOrgNameUnique(Long id, Long parentId, String orgName) {
        OrgDO org = orgMapper.selectByParentIdAndOrgName(parentId, orgName);
        if (org == null) {
            return;
        }
        if (id == null || ObjectUtil.notEqual(org.getOrgId(), id)) {
            throw exception(ORG_NAME_DUPLICATE);
        }
    }

    @VisibleForTesting
    void validateOrgCodeUnique(Long id, String orgCode) {
        if (orgCode == null || orgCode.isBlank()) {
            return;
        }
        OrgDO org = orgMapper.selectByOrgCode(orgCode);
        if (org == null) {
            return;
        }
        if (id == null || ObjectUtil.notEqual(org.getOrgId(), id)) {
            throw exception(ORG_CODE_DUPLICATE);
        }
    }

    @Override
    public OrgDO getOrg(Long id) {
        return orgMapper.selectById(id);
    }

    @Override
    public List<OrgDO> getOrgList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return orgMapper.selectByIds(ids);
    }

    @Override
    public List<OrgDO> getOrgList(OrgListReqVO reqVO) {
        return orgMapper.selectList(reqVO);
    }

    @Override
    public List<OrgDO> getChildOrgList(Collection<Long> ids) {
        List<OrgDO> children = new LinkedList<>();
        Collection<Long> parentIds = ids;
        for (int i = 0; i < Short.MAX_VALUE; i++) {
            List<OrgDO> orgs = orgMapper.selectListByParentId(parentIds);
            if (CollUtil.isEmpty(orgs)) {
                break;
            }
            children.addAll(orgs);
            parentIds = convertSet(orgs, OrgDO::getOrgId);
        }
        return children;
    }
}
