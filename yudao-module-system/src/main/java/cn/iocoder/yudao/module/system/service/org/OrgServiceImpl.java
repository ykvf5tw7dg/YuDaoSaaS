package cn.iocoder.yudao.module.system.service.org;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.http.HttpUtils;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.system.controller.admin.org.vo.org.OrgSyncLogDetailRespVO;
import cn.iocoder.yudao.module.system.controller.admin.org.vo.org.OrgSyncLogRespVO;
import cn.iocoder.yudao.module.system.controller.admin.org.vo.org.OrgSyncRespVO;
import cn.iocoder.yudao.module.system.controller.admin.org.vo.org.OrgListReqVO;
import cn.iocoder.yudao.module.system.controller.admin.org.vo.org.OrgPageReqVO;
import cn.iocoder.yudao.module.system.controller.admin.org.vo.org.OrgSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.org.OrgDO;
import cn.iocoder.yudao.module.system.dal.dataobject.org.OrgSyncLogDetailDO;
import cn.iocoder.yudao.module.system.dal.dataobject.org.OrgSyncLogDO;
import cn.iocoder.yudao.module.system.dal.mysql.org.OrgMapper;
import cn.iocoder.yudao.module.system.dal.mysql.org.OrgSyncLogDetailMapper;
import cn.iocoder.yudao.module.system.dal.mysql.org.OrgSyncLogMapper;
import cn.iocoder.yudao.module.system.service.org.bo.HrDeptItem;
import cn.iocoder.yudao.module.system.service.org.bo.HrDeptResponse;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import com.google.common.annotations.VisibleForTesting;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.*;

@Service
@Validated
@Slf4j
public class OrgServiceImpl implements OrgService {

    private static final String HR_SYNC_URL = "http://10.236.3.22:8898/hrjk/selectDept";
    @Resource
    private OrgMapper orgMapper;

    @Resource
    private OrgSyncLogMapper orgSyncLogMapper;

    @Resource
    private OrgSyncLogDetailMapper orgSyncLogDetailMapper;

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
    public PageResult<OrgDO> getOrgPage(OrgPageReqVO reqVO) {
        return orgMapper.selectPage(reqVO);
    }

    @Override
    public List<OrgDO> getDirectOrgList(Long parentId) {
        OrgListReqVO reqVO = new OrgListReqVO();
        reqVO.setParentId(parentId == null ? OrgDO.PARENT_ID_ROOT : parentId);
        return orgMapper.selectList(reqVO);
    }

    @Override
    public List<OrgDO> getCompanyDeptList(String companyCode) {
        if (StrUtil.isBlank(companyCode)) {
            return Collections.emptyList();
        }
        return orgMapper.selectListByOrgCodePrefix(companyCode);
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

    @Override
    @Transactional(rollbackFor = Exception.class)
    public OrgSyncRespVO syncHrIncrement() {
        return doSyncHr(false);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public OrgSyncRespVO syncHrFull() {
        return doSyncHr(true);
    }

    @Override
    public List<OrgSyncLogRespVO> getOrgSyncLogs() {
        List<OrgSyncLogDO> logs = orgSyncLogMapper.selectRecentList();
        List<OrgSyncLogRespVO> respList = BeanUtils.toBean(logs, OrgSyncLogRespVO.class);
        Map<Long, List<OrgSyncLogDetailRespVO>> detailMap = BeanUtils.toBean(
                orgSyncLogDetailMapper.selectListByLogIds(convertSet(logs, OrgSyncLogDO::getId)),
                OrgSyncLogDetailRespVO.class
        ).stream().collect(Collectors.groupingBy(OrgSyncLogDetailRespVO::getLogId));
        respList.forEach(item -> item.setDetails(detailMap.getOrDefault(item.getId(), Collections.emptyList())));
        return respList;
    }

    private OrgSyncRespVO doSyncHr(boolean fullSync) {
        List<HrDeptItem> hrItems = fetchAllHrDeptItems();
        Map<String, HrDeptItem> hrItemMap = hrItems.stream()
                .filter(item -> StrUtil.isNotBlank(item.getCodeitemid()))
                .collect(Collectors.toMap(HrDeptItem::getCodeitemid, item -> item, (left, right) -> left));
        List<HrDeptItem> sortedHrItems = new LinkedList<>(hrItemMap.values());
        sortedHrItems.sort(Comparator
                .comparing((HrDeptItem item) -> safeGrade(item.getGrade()))
                .thenComparing(HrDeptItem::getCodeitemid));

        List<OrgDO> localOrgs = orgMapper.selectList();
        Map<String, OrgDO> localOrgMap = localOrgs.stream()
                .filter(org -> StrUtil.isNotBlank(org.getOrgCode()))
                .collect(Collectors.toMap(OrgDO::getOrgCode, org -> org, (left, right) -> left));

        SyncCounter counter = new SyncCounter();
        Set<String> syncedCodes = new HashSet<>();
        for (HrDeptItem item : sortedHrItems) {
            syncedCodes.add(item.getCodeitemid());
            syncSingleHrDept(item, localOrgMap, counter);
        }
        if (fullSync) {
            disableMissingOrgs(localOrgMap, syncedCodes, counter);
        }
        String codeCheck = buildCodeCheck(hrItems, localOrgMap.values(), counter);
        OrgSyncLogDO logDO = new OrgSyncLogDO();
        logDO.setMode(fullSync ? "full" : "increment");
        logDO.setCodeCheck(codeCheck);
        logDO.setCreated(counter.created);
        logDO.setUpdated(counter.updated);
        logDO.setDisabled(counter.disabled);
        orgSyncLogMapper.insert(logDO);
        if (CollUtil.isNotEmpty(counter.details)) {
            counter.details.forEach(detail -> detail.setLogId(logDO.getId()));
            orgSyncLogDetailMapper.insertBatch(counter.details);
        }

        OrgSyncRespVO respVO = new OrgSyncRespVO();
        respVO.setMode(logDO.getMode());
        respVO.setCodeCheck(codeCheck);
        respVO.setCreated(counter.created);
        respVO.setUpdated(counter.updated);
        respVO.setDisabled(counter.disabled);
        respVO.setMessage(fullSync ? "已完成 HR 全量同步" : "已完成 HR 增量同步");
        return respVO;
    }

    private void syncSingleHrDept(HrDeptItem item, Map<String, OrgDO> localOrgMap, SyncCounter counter) {
        OrgDO existing = localOrgMap.get(item.getCodeitemid());
        Long parentId = resolveParentId(item.getParentId(), localOrgMap);
        String parentCode = StrUtil.blankToDefault(item.getParentId(), "");
        Integer orgLevel = mapOrgLevel(item);
        String orgName = defaultName(item);
        if (existing == null) {
            existing = orgMapper.selectByParentIdAndOrgName(parentId, orgName);
            if (existing != null && StrUtil.isNotBlank(item.getCodeitemid())
                    && !StrUtil.equals(existing.getOrgCode(), item.getCodeitemid())) {
                existing.setOrgCode(item.getCodeitemid());
                localOrgMap.put(item.getCodeitemid(), existing);
            }
        }
        if (existing == null) {
            OrgDO org = new OrgDO();
            org.setOrgCode(item.getCodeitemid());
            org.setOrgName(orgName);
            org.setParentId(parentId);
            org.setParentCode(parentCode);
            org.setOrgLevel(orgLevel);
            org.setOrgStatus(CommonStatusEnum.ENABLE.getStatus());
            fillCreateFields(org);
            try {
                orgMapper.insert(org);
                localOrgMap.put(org.getOrgCode(), org);
                counter.created++;
                counter.details.add(buildDetail("created", org, "新增组织节点"));
                return;
            } catch (DuplicateKeyException ex) {
                existing = orgMapper.selectByParentIdAndOrgName(parentId, orgName);
                if (existing == null) {
                    throw ex;
                }
                if (StrUtil.isNotBlank(item.getCodeitemid())) {
                    localOrgMap.put(item.getCodeitemid(), existing);
                }
            }
        }
        boolean changed = false;
        List<String> changeParts = new LinkedList<>();
        if (!StrUtil.equals(existing.getOrgName(), orgName)) {
            changeParts.add("名称: " + defaultString(existing.getOrgName()) + " -> " + defaultString(orgName));
            existing.setOrgName(orgName);
            changed = true;
        }
        if (!StrUtil.equals(existing.getOrgCode(), item.getCodeitemid())) {
            changeParts.add("编码: " + defaultString(existing.getOrgCode()) + " -> " + defaultString(item.getCodeitemid()));
            existing.setOrgCode(item.getCodeitemid());
            changed = true;
        }
        if (!Objects.equals(existing.getParentId(), parentId)) {
            changeParts.add("上级ID: " + defaultNumber(existing.getParentId()) + " -> " + defaultNumber(parentId));
            existing.setParentId(parentId);
            changed = true;
        }
        if (!StrUtil.equals(existing.getParentCode(), parentCode)) {
            changeParts.add("上级编码: " + defaultString(existing.getParentCode()) + " -> " + defaultString(parentCode));
            existing.setParentCode(parentCode);
            changed = true;
        }
        if (!Objects.equals(existing.getOrgLevel(), orgLevel)) {
            changeParts.add("层级: " + defaultNumber(existing.getOrgLevel()) + " -> " + defaultNumber(orgLevel));
            existing.setOrgLevel(orgLevel);
            changed = true;
        }
        if (!Objects.equals(existing.getOrgStatus(), CommonStatusEnum.ENABLE.getStatus())) {
            changeParts.add("状态: " + statusLabel(existing.getOrgStatus()) + " -> " + statusLabel(CommonStatusEnum.ENABLE.getStatus()));
            existing.setOrgStatus(CommonStatusEnum.ENABLE.getStatus());
            changed = true;
        }
        if (changed) {
            fillUpdateFields(existing);
            orgMapper.updateById(existing);
            counter.updated++;
            counter.details.add(buildDetail("updated", existing, String.join("；", changeParts)));
        }
    }

    private void disableMissingOrgs(Map<String, OrgDO> localOrgMap, Set<String> syncedCodes, SyncCounter counter) {
        for (OrgDO org : localOrgMap.values()) {
            if (syncedCodes.contains(org.getOrgCode())) {
                continue;
            }
            if (Objects.equals(org.getOrgStatus(), CommonStatusEnum.DISABLE.getStatus())) {
                continue;
            }
            org.setOrgStatus(CommonStatusEnum.DISABLE.getStatus());
            fillUpdateFields(org);
            orgMapper.updateById(org);
            counter.disabled++;
            counter.details.add(buildDetail("disabled", org, "HR 未返回该组织编码，已自动置为禁用"));
        }
    }

    private List<HrDeptItem> fetchAllHrDeptItems() {
        List<HrDeptItem> items = fetchHrDeptItems("", "");
        if (CollUtil.isEmpty(items)) {
            return Collections.emptyList();
        }
        Map<String, HrDeptItem> result = new HashMap<>();
        for (HrDeptItem item : items) {
            if (StrUtil.isBlank(item.getCodeitemid())) {
                continue;
            }
            result.putIfAbsent(item.getCodeitemid(), item);
        }
        return new LinkedList<>(result.values());
    }

    private List<HrDeptItem> fetchHrDeptItems(String parentId, String codeitemid) {
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8");
        String requestBody = "parentID=" + HttpUtils.encodeUtf8(StrUtil.blankToDefault(parentId, ""))
                + "&codeitemid=" + HttpUtils.encodeUtf8(StrUtil.blankToDefault(codeitemid, ""));
        String responseBody = HttpUtils.post(HR_SYNC_URL, headers, requestBody);
        HrDeptResponse response = JsonUtils.parseObject(responseBody, HrDeptResponse.class);
        if (response == null || !Objects.equals(response.getCode(), 200)) {
            log.warn("HR 组织同步接口返回异常 parentID={} codeitemid={} body={}", parentId, codeitemid, responseBody);
            return Collections.emptyList();
        }
        return response.getData() == null ? Collections.emptyList() : response.getData();
    }

    private Long resolveParentId(String parentCode, Map<String, OrgDO> localOrgMap) {
        if (StrUtil.isBlank(parentCode)) {
            return OrgDO.PARENT_ID_ROOT;
        }
        OrgDO parent = localOrgMap.get(parentCode);
        return parent == null ? OrgDO.PARENT_ID_ROOT : parent.getOrgId();
    }

    private Integer mapOrgLevel(HrDeptItem item) {
        Integer grade = item.getGrade();
        if (grade == null) {
            return 1;
        }
        return Math.max(1, Math.min(4, grade));
    }

    private Integer safeGrade(Integer grade) {
        return grade == null ? Integer.MAX_VALUE : grade;
    }

    private String defaultName(HrDeptItem item) {
        return StrUtil.blankToDefault(item.getCodeitemdesc(), item.getCodeitemid());
    }

    private String buildCodeCheck(List<HrDeptItem> hrItems, Collection<OrgDO> localOrgs, SyncCounter counter) {
        long blankCodeCount = hrItems.stream().filter(item -> StrUtil.isBlank(item.getCodeitemid())).count();
        Set<String> duplicateHrCodes = findDuplicateCodes(hrItems.stream()
                .map(HrDeptItem::getCodeitemid)
                .filter(StrUtil::isNotBlank)
                .collect(Collectors.toList()));
        Set<String> duplicateLocalCodes = findDuplicateCodes(localOrgs.stream()
                .map(OrgDO::getOrgCode)
                .filter(StrUtil::isNotBlank)
                .collect(Collectors.toList()));
        List<String> issues = new LinkedList<>();
        if (blankCodeCount > 0) {
            issues.add("HR 空编码 " + blankCodeCount + " 条已跳过");
        }
        if (CollUtil.isNotEmpty(duplicateHrCodes)) {
            issues.add("HR 重复编码: " + String.join("、", duplicateHrCodes));
        }
        if (CollUtil.isNotEmpty(duplicateLocalCodes)) {
            issues.add("本地重复编码: " + String.join("、", duplicateLocalCodes));
        }
        if (counter.created == 0 && counter.updated == 0 && counter.disabled == 0) {
            issues.add("本次同步无结构变更");
        }
        return CollUtil.isEmpty(issues) ? "组织编码校验通过" : String.join("；", issues);
    }

    private Set<String> findDuplicateCodes(List<String> codes) {
        Set<String> seen = new HashSet<>();
        Set<String> duplicates = new HashSet<>();
        for (String code : codes) {
            if (!seen.add(code)) {
                duplicates.add(code);
            }
        }
        return duplicates;
    }

    private OrgSyncLogDetailDO buildDetail(String actionType, OrgDO org, String changeSummary) {
        OrgSyncLogDetailDO detail = new OrgSyncLogDetailDO();
        detail.setActionType(actionType);
        detail.setOrgCode(org.getOrgCode());
        detail.setOrgName(org.getOrgName());
        detail.setParentCode(StrUtil.blankToDefault(org.getParentCode(), ""));
        detail.setOrgLevel(org.getOrgLevel());
        detail.setOrgStatus(org.getOrgStatus());
        detail.setChangeSummary(changeSummary);
        return detail;
    }

    private String defaultString(String value) {
        return StrUtil.blankToDefault(value, "--");
    }

    private String defaultNumber(Object value) {
        return value == null ? "--" : String.valueOf(value);
    }

    private String statusLabel(Integer status) {
        return Objects.equals(status, CommonStatusEnum.ENABLE.getStatus()) ? "启用" : "禁用";
    }

    private static final class SyncCounter {
        private int created;
        private int updated;
        private int disabled;
        private final List<OrgSyncLogDetailDO> details = new LinkedList<>();
    }
}
