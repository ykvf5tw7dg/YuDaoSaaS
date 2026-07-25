package cn.iocoder.yudao.module.hrm.service.insurance;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.scheme.HrmInsuranceSchemeProjectSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.scheme.HrmInsuranceSchemeSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.insurance.HrmInsuranceSchemeProjectDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.insurance.HrmInsuranceSchemeDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.insurance.HrmInsuranceSchemeProjectMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.insurance.HrmInsuranceSchemeMapper;
import cn.iocoder.yudao.module.hrm.enums.insurance.HrmInsuranceProjectTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.insurance.HrmInsuranceSchemeTypeEnum;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeSocialSecurityService;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMultiMap;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.INSURANCE_PROJECT_TYPE_ILLEGAL;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.INSURANCE_SCHEME_NAME_DUPLICATE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.INSURANCE_SCHEME_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.INSURANCE_SCHEME_PROJECT_EMPTY;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.INSURANCE_SCHEME_PROJECT_TYPE_DUPLICATE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.INSURANCE_SCHEME_TYPE_ILLEGAL;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.INSURANCE_SCHEME_USED;

/**
 * HRM 社保方案 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmInsuranceSchemeServiceImpl implements HrmInsuranceSchemeService {

    @Resource
    private HrmInsuranceSchemeMapper insuranceSchemeMapper;
    @Resource
    private HrmInsuranceSchemeProjectMapper insuranceSchemeProjectMapper;
    @Resource
    @Lazy // 延迟加载，避免循环依赖
    private HrmEmployeeSocialSecurityService employeeSocialSecurityService;
    @Resource
    @Lazy // 延迟加载，避免循环依赖
    private HrmInsuranceMonthEmployeeRecordService insuranceMonthEmployeeRecordService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createScheme(HrmInsuranceSchemeSaveReqVO reqVO) {
        // 1. 校验方案名称和项目
        validateNameUnique(null, reqVO.getName());
        validateSchemeProjects(reqVO);

        // 2. 创建社保方案及项目
        HrmInsuranceSchemeDO scheme = BeanUtils.toBean(reqVO, HrmInsuranceSchemeDO.class);
        insuranceSchemeMapper.insert(scheme);
        // TODO @AI：是不是 2.1 2.2 噢？然后 saveSchemeProjects 不用抽成方法哈。
        saveSchemeProjects(scheme.getId(), reqVO.getType(), reqVO.getProjectList());
        return scheme.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateScheme(HrmInsuranceSchemeSaveReqVO reqVO) {
        // 1. 校验社保方案
        validateSchemeExists(reqVO.getId());
        validateNameUnique(reqVO.getId(), reqVO.getName());
        validateSchemeProjects(reqVO);

        // 2. 更新社保方案及项目
        insuranceSchemeMapper.updateById(BeanUtils.toBean(reqVO, HrmInsuranceSchemeDO.class));
        insuranceSchemeProjectMapper.deleteBySchemeId(reqVO.getId());
        // TODO @AI：这个是不是可以 diffList 新增、修改、删除噢；暂时通过 id 就可以了呀。
        saveSchemeProjects(reqVO.getId(), reqVO.getType(), reqVO.getProjectList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteScheme(Long id) {
        // 1. 校验社保方案及使用情况
        validateSchemeExists(id);
        long usedByEmployee = employeeSocialSecurityService.getSocialSecurityCountBySchemeId(id);
        long usedByMonth = insuranceMonthEmployeeRecordService.getMonthEmployeeRecordCountBySchemeId(id);
        if (usedByEmployee > 0 || usedByMonth > 0) {
            throw exception(INSURANCE_SCHEME_USED);
        }

        // 2. 删除社保方案及项目
        insuranceSchemeProjectMapper.deleteBySchemeId(id);
        insuranceSchemeMapper.deleteById(id);
    }

    @Override
    public HrmInsuranceSchemeDO getScheme(Long id) {
        return insuranceSchemeMapper.selectById(id);
    }

    @Override
    public HrmInsuranceSchemeDO validateSchemeExists(Long id) {
        HrmInsuranceSchemeDO scheme = insuranceSchemeMapper.selectById(id);
        if (scheme == null) {
            throw exception(INSURANCE_SCHEME_NOT_EXISTS);
        }
        return scheme;
    }

    @Override
    public List<HrmInsuranceSchemeDO> getSchemeList() {
        return insuranceSchemeMapper.selectListByIdDesc();
    }

    @Override
    public List<HrmInsuranceSchemeDO> getSchemeListByIds(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return insuranceSchemeMapper.selectByIds(ids);
    }

    @Override
    public List<HrmInsuranceSchemeDO> getSchemeListByAreaId(Integer areaId) {
        return insuranceSchemeMapper.selectListByAreaId(areaId);
    }

    @Override
    public List<HrmInsuranceSchemeProjectDO> getSchemeProjectList(Long schemeId) {
        return insuranceSchemeProjectMapper.selectListBySchemeId(schemeId);
    }

    @Override
    public Map<Long, List<HrmInsuranceSchemeProjectDO>> getSchemeProjectListMap(Collection<Long> schemeIds) {
        if (CollUtil.isEmpty(schemeIds)) {
            return Collections.emptyMap();
        }
        return convertMultiMap(insuranceSchemeProjectMapper.selectListBySchemeIds(schemeIds),
                HrmInsuranceSchemeProjectDO::getSchemeId);
    }

    // TODO @AI：notequals；
    private void validateNameUnique(Long id, String name) {
        HrmInsuranceSchemeDO scheme = insuranceSchemeMapper.selectByName(name);
        if (scheme != null && !Objects.equals(scheme.getId(), id)) {
            throw exception(INSURANCE_SCHEME_NAME_DUPLICATE);
        }
    }

    // TODO @AI：看看哪些可以 validator 掉的；service 自黑校验逻辑；
    private void validateSchemeProjects(HrmInsuranceSchemeSaveReqVO reqVO) {
        if (HrmInsuranceSchemeTypeEnum.valueOf(reqVO.getType()) == null) {
            throw exception(INSURANCE_SCHEME_TYPE_ILLEGAL);
        }
        if (CollUtil.isEmpty(reqVO.getProjectList())) {
            throw exception(INSURANCE_SCHEME_PROJECT_EMPTY);
        }
        boolean hasSocialSecurityProject = false;
        Set<Integer> standardProjectTypes = new HashSet<>();
        for (HrmInsuranceSchemeProjectSaveReqVO project : reqVO.getProjectList()) {
            HrmInsuranceProjectTypeEnum projectType = HrmInsuranceProjectTypeEnum.valueOf(
                    project == null ? null : project.getType());
            if (projectType == null) {
                throw exception(INSURANCE_PROJECT_TYPE_ILLEGAL);
            }
            if (projectType.isSocialSecurity()) {
                hasSocialSecurityProject = true;
            }
            if (!projectType.isCustom() && !standardProjectTypes.add(projectType.getType())) {
                throw exception(INSURANCE_SCHEME_PROJECT_TYPE_DUPLICATE);
            }
        }
        if (!hasSocialSecurityProject) {
            throw exception(INSURANCE_SCHEME_PROJECT_EMPTY);
        }
    }

    private void saveSchemeProjects(Long schemeId, Integer type,
                                    List<HrmInsuranceSchemeProjectSaveReqVO> projectList) {
        insuranceSchemeProjectMapper.insertBatch(convertList(projectList,
                project -> buildSchemeProjectDO(schemeId, type, project)));
    }

    private HrmInsuranceSchemeProjectDO buildSchemeProjectDO(Long schemeId, Integer type,
                                                              HrmInsuranceSchemeProjectSaveReqVO reqVO) {
        HrmInsuranceSchemeProjectDO project = BeanUtils.toBean(reqVO, HrmInsuranceSchemeProjectDO.class);
        project.setId(null).setSchemeId(schemeId);
        calculateProjectAmount(type, project);
        return project;
    }

    private void calculateProjectAmount(Integer type, HrmInsuranceSchemeProjectDO project) {
        project.setBaseAmount(scale(project.getBaseAmount()))
                .setCorporateRate(scale(project.getCorporateRate()))
                .setPersonalRate(scale(project.getPersonalRate()));
        if (Objects.equals(type, HrmInsuranceSchemeTypeEnum.PROPORTION.getType())) {
            project.setCorporateAmount(scale(project.getBaseAmount().multiply(project.getCorporateRate())
                    .divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP)));
            project.setPersonalAmount(scale(project.getBaseAmount().multiply(project.getPersonalRate())
                    .divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP)));
            return;
        }
        project.setCorporateAmount(scale(project.getCorporateAmount()));
        project.setPersonalAmount(scale(project.getPersonalAmount()));
    }

    private BigDecimal scale(BigDecimal value) {
        return (value == null ? BigDecimal.ZERO : value).setScale(2, RoundingMode.HALF_UP);
    }

}
