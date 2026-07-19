package cn.iocoder.yudao.module.system.service.user;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import cn.iocoder.yudao.module.fire.dal.dataobject.company.CompanyDO;
import cn.iocoder.yudao.module.fire.dal.dataobject.company.CompanyPlaceDO;
import cn.iocoder.yudao.module.fire.dal.mysql.company.CompanyPlaceMapper;
import cn.iocoder.yudao.module.system.dal.dataobject.user.FireCompanyplaceUserDO;
import cn.iocoder.yudao.module.system.dal.dataobject.tenant.TenantDO;
import cn.iocoder.yudao.module.fire.dal.mysql.company.CompanyMapper;
import cn.iocoder.yudao.module.system.dal.mysql.user.FireCompanyplaceUserMapper;
import cn.iocoder.yudao.module.system.dal.mysql.tenant.TenantMapper;
import cn.hutool.core.collection.CollUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import jakarta.validation.ConstraintViolationException;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 用户场所权限 Service 实现类
 */
@Service
@Validated
@Slf4j
public class CompanyplaceUserServiceImpl implements CompanyplaceUserService {

    @Resource
    private FireCompanyplaceUserMapper fireCompanyplaceUserMapper;
    @Resource
    private CompanyMapper companyMapper;
    @Resource
    private CompanyPlaceMapper companyPlaceMapper;
    @Resource
    private TenantMapper tenantMapper;

    @Override
    public void saveUserCompanyplacePermissions(Long userId, List<Long> companyPlaceIds) {
        // 1. 删除该用户已有的权限记录（逻辑删除）
        fireCompanyplaceUserMapper.deleteByUserId(userId);

        // 2. 如果传了空列表（表示"全部企业"权限），则不插入具体记录
        if (CollUtil.isEmpty(companyPlaceIds)) {
            return;
        }

        // 3. 批量插入新的权限记录
        String tenantCode = getCurrentTenantCode();
        List<FireCompanyplaceUserDO> records = companyPlaceIds.stream()
                .map(companyId -> {
                    // 查询企业信息获取租户编码
                    CompanyDO company = companyMapper.selectById(companyId);
                    String companyTenantCode = company != null ? company.getTenantCode() : null;
                    return FireCompanyplaceUserDO.builder()
                            .userId(userId)
                            .companyId(companyId)
                            .tenantCode(companyTenantCode)
                            .tenantId(tenantCode)
                            .deleted(false)
                            .build();
                })
                .collect(Collectors.toList());

        fireCompanyplaceUserMapper.insertBatch(records);
    }

    @Override
    public List<Long> getUserCompanyplaceIds(Long userId) {
        List<FireCompanyplaceUserDO> records = fireCompanyplaceUserMapper.selectListByUserId(userId);
        return records.stream()
                .map(FireCompanyplaceUserDO::getCompanyId)
                .distinct()
                .collect(Collectors.toList());
    }

    @Override
    @TenantIgnore
    public List<Map<String, Object>> buildCompanyPlaceTree() {
        // 1. 按当前租户的 tenantCode 前缀 LIKE 过滤企业（超管不过滤）
        String tenantCodePrefix = getCurrentTenantCode();
        List<CompanyDO> companies;
        if (StrUtil.isNotBlank(tenantCodePrefix)) {
            companies = companyMapper.selectList(new LambdaQueryWrapperX<CompanyDO>()
                    .like(CompanyDO::getTenantCode, tenantCodePrefix));
        } else {
            companies = companyMapper.selectList();
        }

        // 2. 只查这些企业下的场所
        List<Long> companyIds = companies.stream().map(CompanyDO::getId).collect(Collectors.toList());
        List<CompanyPlaceDO> places = companyIds.isEmpty()
                ? Collections.emptyList()
                : companyPlaceMapper.selectList(new LambdaQueryWrapperX<CompanyPlaceDO>()
                        .in(CompanyPlaceDO::getCompanyId, companyIds));

        // 3. 按企业 ID 分组场所
        Map<Long, List<CompanyPlaceDO>> placesByCompany = places.stream()
                .collect(Collectors.groupingBy(CompanyPlaceDO::getCompanyId));

        // 4. 构建企业节点（带子场所）
        List<Map<String, Object>> companyNodes = companies.stream()
                .map(company -> {
                    Map<String, Object> node = new LinkedHashMap<>();
                    node.put("id", company.getId());
                    node.put("name", company.getName());
                    node.put("tenantCode", company.getTenantCode());
                    // 子节点：该企业下的场所
                    List<CompanyPlaceDO> companyPlaces = placesByCompany.getOrDefault(company.getId(), Collections.emptyList());
                    List<Map<String, Object>> placeNodes = companyPlaces.stream()
                            .map(place -> {
                                Map<String, Object> placeNode = new LinkedHashMap<>();
                                placeNode.put("id", place.getId());
                                placeNode.put("name", place.getName());
                                placeNode.put("tenantCode", place.getTenantCode());
                                return placeNode;
                            })
                            .collect(Collectors.toList());
                    node.put("children", placeNodes);
                    return node;
                })
                .collect(Collectors.toList());

        // 5. 构建根节点：全部企业
        Map<String, Object> root = new LinkedHashMap<>();
        root.put("id", 0);
        root.put("name", "全部企业");
        root.put("children", companyNodes);

        return Collections.singletonList(root);
    }

    /**
     * 获取当前租户的租户代码
     */
    private String getCurrentTenantCode() {
        Long tenantId = TenantContextHolder.getTenantId();
        if (tenantId == null) {
            return null;
        }
        TenantDO tenant = tenantMapper.selectById(tenantId);
        return tenant != null ? tenant.getTenantCode() : null;
    }

}
