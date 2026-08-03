package cn.iocoder.yudao.module.fire.service.company;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import cn.iocoder.yudao.framework.tenant.core.util.TenantUtils;
import cn.iocoder.yudao.module.fire.controller.admin.company.vo.CompanyPageReqVO;
import cn.iocoder.yudao.module.fire.controller.admin.company.vo.CompanySaveReqVO;
import cn.iocoder.yudao.module.fire.dal.dataobject.company.CompanyDO;
import cn.iocoder.yudao.module.fire.dal.dataobject.company.CompanyPlaceDO;
import cn.iocoder.yudao.module.fire.dal.mysql.company.CompanyMapper;
import cn.iocoder.yudao.module.fire.dal.mysql.company.CompanyPlaceMapper;
import cn.iocoder.yudao.module.system.controller.admin.permission.vo.role.RoleSaveReqVO;
import cn.iocoder.yudao.module.system.controller.admin.user.vo.user.UserSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.tenant.TenantDO;
import cn.iocoder.yudao.module.system.dal.dataobject.tenant.TenantPackageDO;
import cn.iocoder.yudao.module.system.dal.dataobject.user.AdminUserDO;
import cn.iocoder.yudao.module.system.dal.mysql.tenant.TenantMapper;
import cn.iocoder.yudao.module.fire.enums.CompanyErrorCodeConstants;
import cn.iocoder.yudao.module.system.enums.permission.RoleCodeEnum;
import cn.iocoder.yudao.module.system.enums.permission.RoleTypeEnum;
import cn.iocoder.yudao.module.system.service.permission.PermissionService;
import cn.iocoder.yudao.module.system.service.permission.RoleService;
import cn.iocoder.yudao.module.system.service.tenant.TenantPackageService;
import cn.iocoder.yudao.module.system.service.tenant.TenantService;
import cn.iocoder.yudao.module.system.service.user.AdminUserService;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import jodd.util.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static java.util.Collections.singleton;

/**
 * 企业 Service 实现类
 */
@Service
@Validated
@Slf4j
public class CompanyServiceImpl implements CompanyService {

    @Resource
    private CompanyMapper companyMapper;
    @Resource
    private CompanyPlaceMapper companyPlaceMapper;
    @Resource
    private TenantMapper tenantMapper;
    @Resource
    private TenantService tenantService;
    @Resource
    private TenantPackageService tenantPackageService;
    @Resource
    @Lazy
    private AdminUserService userService;
    @Resource
    private RoleService roleService;
    @Resource
    private PermissionService permissionService;

    @Override
    @DSTransactional
    public Long createCompany(CompanySaveReqVO createReqVO) {
        // 1. 校验当前租户为运营商类型（tenant_type = '1'）
        Long operatorTenantId = createReqVO.getOperatorTenantId() != null
                ? createReqVO.getOperatorTenantId()
                : TenantContextHolder.getTenantId();
        TenantDO operatorTenant = tenantMapper.selectById(operatorTenantId);
        Assert.notNull(operatorTenant, "当前租户不存在");
        if (!"1".equals(operatorTenant.getTenantType())) {
            throw exception(CompanyErrorCodeConstants.COMPANY_NOT_OPERATOR_TENANT);
        }
        String operatorTenantCode = operatorTenant.getTenantCode();
        if (StrUtil.isBlank(operatorTenantCode)) {
            throw exception(CompanyErrorCodeConstants.COMPANY_TENANT_CODE_EMPTY);
        }

        // 2. 获取第一个启用的租户套餐（作为新企业的默认套餐）
        TenantPackageDO firstPackage = tenantPackageService.getTenantPackageListByStatus(CommonStatusEnum.ENABLE.getStatus())
                .stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("没有可用的租户套餐"));

        // 3. 生成租户编码：当前租户代码 + 当前最大序号+1（4位补零，如 OP0001）
        String tenantCode = generateTenantCode(operatorTenantCode);

        // 4. 创建新租户（企业租户，tenant_type = '2'）
        String newTenantName = createReqVO.getName() + "（企业）";
        TenantDO newTenant = TenantDO.builder()
                .name(newTenantName)
                .tenantType("2")
                .tenantCode(tenantCode)
                .contactName(createReqVO.getName())
                .contactMobile(createReqVO.getPhone())
                .status(CommonStatusEnum.ENABLE.getStatus())
                .packageId(firstPackage.getId())
                .expireTime(java.time.LocalDateTime.of(2099, 12, 31, 23, 59, 59))
                .accountCount(9999)
                .build();
        tenantMapper.insert(newTenant);

        // 5. 在新租户上下文下，创建管理员角色和用户
        TenantUtils.execute(newTenant.getId(), () -> {
            // 5.1 创建租户管理员角色，并分配套餐菜单权限
            RoleSaveReqVO roleReqVO = new RoleSaveReqVO();
            roleReqVO.setName(RoleCodeEnum.TENANT_ADMIN.getName())
                    .setCode(RoleCodeEnum.TENANT_ADMIN.getCode())
                    .setSort(0)
                    .setRemark("系统自动生成 - 企业管理员");
            Long roleId = roleService.createRole(roleReqVO, RoleTypeEnum.SYSTEM.getType());
            permissionService.assignRoleMenu(roleId, firstPackage.getMenuIds());

            // 5.2 创建管理员用户，并分配角色
            UserSaveReqVO userReqVO = new UserSaveReqVO();
            userReqVO.setUsername(createReqVO.getUserName());
            userReqVO.setPassword(createReqVO.getPassword());
            userReqVO.setNickname(createReqVO.getNickName()==null?createReqVO.getName():createReqVO.getNickName());
            userReqVO.setMobile(createReqVO.getPhone());
            Long userId = userService.createUser(userReqVO);
            permissionService.assignUserRole(userId, singleton(roleId));

            // 5.3 将管理员用户更新为租户的联系人
            tenantMapper.updateById(new TenantDO().setId(newTenant.getId()).setContactUserId(userId));
        });

        CompanyDO company = BeanUtils.toBean(createReqVO, CompanyDO.class);
        company.setTenantCode(tenantCode);
        company.setTenantId(String.valueOf(newTenant.getId()));
        // 6. 切换回运营商租户上下文，保存企业数据（tenantCode 同步写入 fire_company 表）
        TenantUtils.execute(operatorTenantId, () -> {
            companyMapper.insert(company);
        });

        return newTenant.getId();
    }

    /**
     * 生成租户编码：运营商租户代码 + 4位补零序号
     * 使用 MAX(序号)+1 避免删除后重复
     * 示例：运营商代码为 OP → OP0001, OP0002, ...
     */
    private String generateTenantCode(String operatorTenantCode) {
        String maxCode = companyMapper.selectMaxTenantCode(operatorTenantCode);
        int nextSeq = 1;
        if (maxCode != null && maxCode.length() > operatorTenantCode.length()) {
            try {
                String seqStr = maxCode.substring(operatorTenantCode.length());
                nextSeq = Integer.parseInt(seqStr) + 1;
            } catch (NumberFormatException ignored) {
                // 如果解析失败，从 1 开始
            }
        }
        return String.format("%s%04d", operatorTenantCode, nextSeq);
    }

    @Override
    public void updateCompany(CompanySaveReqVO updateReqVO) {
        CompanyDO company = companyMapper.selectById(updateReqVO.getId());
        if (company == null) {
            throw exception(CompanyErrorCodeConstants.COMPANY_NOT_EXISTS);
        }
        CompanyDO updateObj = BeanUtils.toBean(updateReqVO, CompanyDO.class);
        // 账号不可修改：账号真正存储在 system_user，company 表仅缓存，这里强制保持原账号避免脱节
        updateObj.setUserName(company.getUserName());
        if (updateReqVO.getStatus() != null) {
            updateObj.setStatus(updateReqVO.getStatus());
        }
        companyMapper.updateById(updateObj);
        // 密码非空则重置：账号密码真正在 system_user，需切换到企业租户上下文执行
        if (StrUtil.isNotBlank(updateReqVO.getPassword())
                && company.getUserId() != null
                && StrUtil.isNotBlank(company.getTenantId())) {
            TenantUtils.execute(Long.valueOf(company.getTenantId()), () ->
                    userService.updateUserPassword(company.getUserId(), updateReqVO.getPassword()));
        }
    }

    @Override
    public void deleteCompany(Long id) {
        CompanyDO company = companyMapper.selectById(id);
        if (company == null) {
            throw exception(CompanyErrorCodeConstants.COMPANY_NOT_EXISTS);
        }
        // 校验：企业下有场所则不能删除
        List<CompanyPlaceDO> places = companyPlaceMapper.selectList(CompanyPlaceDO::getCompanyId, id);
        if (!places.isEmpty()) {
            throw exception(CompanyErrorCodeConstants.COMPANY_HAS_PLACE);
        }
        companyMapper.deleteById(id);
    }

    @Override
    public List<CompanyDO> getCompanyListByIds(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return List.of();
        }
        return companyMapper.selectBatchIds(ids);
    }

    @Override
    public CompanyDO getCompany(Long id) {
        return companyMapper.selectById(id);
    }

    @Override
    public PageResult<CompanyDO> getCompanyPage(CompanyPageReqVO pageReqVO) {
        // 权限过滤：自动注入当前运营商的 tenantCode，按前缀 LIKE 只展示自己创建的企业
        Long currentTenantId = TenantContextHolder.getTenantId();
        if (currentTenantId != null) {
            TenantDO currentTenant = tenantMapper.selectById(currentTenantId);
            if (currentTenant != null && StrUtil.isNotBlank(currentTenant.getTenantCode())) {
                pageReqVO.setTenantCode(currentTenant.getTenantCode());
            }
        }
        return companyMapper.selectPage(pageReqVO);
    }

    @Override
    public boolean checkUsername(String username) {
        // 跨租户全局查重：忽略租户隔离，避免同一账号在不同租户下重复注册
        return TenantUtils.executeIgnore(() -> userService.getUserByUsername(username) == null);
    }

    @Override
    public List<CompanyDO> getCompanyListForCurrentTenant() {
        Long currentTenantId = TenantContextHolder.getTenantId();
        String tenantCodePrefix = null;
        if (currentTenantId != null) {
            TenantDO currentTenant = tenantMapper.selectById(currentTenantId);
            if (currentTenant != null && StrUtil.isNotBlank(currentTenant.getTenantCode())) {
                tenantCodePrefix = currentTenant.getTenantCode();
            }
        }
        // 按 tenantCode 前缀 LIKE 过滤；超管（tenantCode 为空）则不过滤
        if (StrUtil.isNotBlank(tenantCodePrefix)) {
            return companyMapper.selectList(new LambdaQueryWrapperX<CompanyDO>()
                    .like(CompanyDO::getTenantCode, tenantCodePrefix));
        }
        return companyMapper.selectList();
    }

    @Override
    public CompanyDO getCurrentTenantCompany() {
        Long currentTenantId = TenantContextHolder.getTenantId();
        if (currentTenantId == null) {
            return null;
        }
        TenantDO currentTenant = tenantMapper.selectById(currentTenantId);
        if (currentTenant == null || StrUtil.isBlank(currentTenant.getTenantCode())) {
            return null;
        }
        // 精确匹配当前租户的 tenantCode
        return companyMapper.selectOne(CompanyDO::getTenantCode, currentTenant.getTenantCode());
    }

}
