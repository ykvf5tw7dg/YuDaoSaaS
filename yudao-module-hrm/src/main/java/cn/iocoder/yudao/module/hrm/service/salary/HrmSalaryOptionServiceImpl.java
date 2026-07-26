package cn.iocoder.yudao.module.hrm.service.salary;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.option.HrmSalaryOptionNodeRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.option.HrmSalaryOptionSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryOptionDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryOptionTemplateDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.salary.HrmSalaryOptionMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.salary.HrmSalaryOptionTemplateMapper;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryOptionDO.ROOT_PARENT_CODE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_OPTION_CATEGORY_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_OPTION_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_OPTION_STANDARD_CANNOT_MODIFY;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.*;

/**
 * HRM 工资表薪资项 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmSalaryOptionServiceImpl implements HrmSalaryOptionService {

    @Resource
    private HrmSalaryOptionMapper salaryOptionMapper;
    @Resource
    private HrmSalaryOptionTemplateMapper salaryOptionTemplateMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_SALARY_OPTION_TYPE, subType = HRM_SALARY_OPTION_CREATE_SUB_TYPE,
            bizNo = "{{#salaryOption.id}}", success = HRM_SALARY_OPTION_CREATE_SUCCESS)
    public Long createSalaryOption(HrmSalaryOptionSaveReqVO createReqVO) {
        // 1. 校验薪资项分类
        HrmSalaryOptionDO category = validateSalaryOptionCategory(createReqVO.getParentCode());

        // 2. 创建薪资项
        HrmSalaryOptionDO option = new HrmSalaryOptionDO()
                .setCode(generateCustomSalaryOptionCode(category.getCode())).setParentCode(category.getCode())
                .setName(createReqVO.getName()).setRemark(createReqVO.getRemark())
                .setSystemFlag(false).setType(category.getType()).setTaxEnabled(category.getTaxEnabled())
                .setVisible(true).setCalculateEnabled(category.getCalculateEnabled()).setEnabled(true);
        salaryOptionMapper.insert(option);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("salaryOption", option);
        return option.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_SALARY_OPTION_TYPE, subType = HRM_SALARY_OPTION_UPDATE_ENABLED_SUB_TYPE,
            bizNo = "{{#salaryOption.id}}", success = HRM_SALARY_OPTION_UPDATE_ENABLED_SUCCESS)
    public void updateSalaryOptionEnabled(Long id, Boolean enabled) {
        // 1. 校验薪资项
        HrmSalaryOptionDO option = validateSalaryOptionExists(id);
        if (Boolean.TRUE.equals(option.getSystemFlag())) {
            throw exception(SALARY_OPTION_STANDARD_CANNOT_MODIFY);
        }

        // 2. 更新启用状态
        salaryOptionMapper.updateById(new HrmSalaryOptionDO().setId(id).setEnabled(enabled));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("salaryOption", option);
        LogRecordContext.putVariable("enabled", enabled);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_SALARY_OPTION_TYPE, subType = HRM_SALARY_OPTION_UPDATE_VISIBLE_SUB_TYPE,
            bizNo = "{{#salaryOption.id}}", success = HRM_SALARY_OPTION_UPDATE_VISIBLE_SUCCESS)
    public void updateSalaryOptionVisible(Long id, Boolean visible) {
        // 1. 校验薪资项
        HrmSalaryOptionDO option = validateSalaryOptionExists(id);
        if (Boolean.FALSE.equals(option.getSystemFlag())) {
            throw exception(SALARY_OPTION_STANDARD_CANNOT_MODIFY);
        }

        // 2. 更新显示状态
        salaryOptionMapper.updateById(new HrmSalaryOptionDO().setId(id).setVisible(visible));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("salaryOption", option);
        LogRecordContext.putVariable("visible", visible);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_SALARY_OPTION_TYPE, subType = HRM_SALARY_OPTION_DELETE_SUB_TYPE,
            bizNo = "{{#salaryOption.id}}", success = HRM_SALARY_OPTION_DELETE_SUCCESS)
    public void deleteSalaryOption(Long id) {
        // 1. 校验薪资项允许删除
        HrmSalaryOptionDO option = validateSalaryOptionExists(id);
        validateCustomSalaryOption(option);

        // 2. 删除薪资项
        salaryOptionMapper.deleteById(id);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("salaryOption", option);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public synchronized void syncSalaryOption() {
        // 1. 查询标准薪资项目录
        List<HrmSalaryOptionTemplateDO> templates = salaryOptionTemplateMapper.selectListOrderByCode();
        if (CollUtil.isEmpty(templates)) {
            return;
        }

        // 2. 计算待新增和待更新的标准薪资项
        Map<Integer, HrmSalaryOptionDO> optionMap = convertMap(
                salaryOptionMapper.selectListByEnabledAndVisible(null, null), HrmSalaryOptionDO::getCode);
        List<HrmSalaryOptionDO> createOptions = new ArrayList<>();
        List<HrmSalaryOptionDO> updateOptions = new ArrayList<>();
        for (HrmSalaryOptionTemplateDO template : templates) {
            HrmSalaryOptionDO option = optionMap.get(template.getCode());
            if (option == null) {
                createOptions.add(buildSalaryOption(template).setEnabled(true).setVisible(template.getVisible()));
                continue;
            }
            updateOptions.add(buildSalaryOption(template).setId(option.getId()));
        }

        // 3. 批量同步标准薪资项，保留租户自行维护的 enabled 和 visible
        if (CollUtil.isNotEmpty(createOptions)) {
            salaryOptionMapper.insertBatch(createOptions);
        }
        if (CollUtil.isNotEmpty(updateOptions)) {
            salaryOptionMapper.updateBatch(updateOptions);
        }
    }

    @Override
    public List<HrmSalaryOptionDO> getEnabledSalaryOptionList() {
        List<HrmSalaryOptionDO> options = salaryOptionMapper.selectListByEnabledAndVisible(true, null);
        // 过滤所属分类已停用的薪资项
        Set<Integer> enabledCategoryCodes = convertSet(options, HrmSalaryOptionDO::getCode,
                option -> ObjectUtil.equal(option.getParentCode(), ROOT_PARENT_CODE));
        options.removeIf(option -> ObjectUtil.notEqual(option.getParentCode(), ROOT_PARENT_CODE)
                && !enabledCategoryCodes.contains(option.getParentCode()));
        return options;
    }

    @Override
    public List<HrmSalaryOptionNodeRespVO> getSalaryOptionTree() {
        // 1. 转换薪资项，并按父编码分组
        List<HrmSalaryOptionNodeRespVO> options = BeanUtils.toBean(
                salaryOptionMapper.selectListByEnabledAndVisible(true, true), HrmSalaryOptionNodeRespVO.class);
        Map<Integer, List<HrmSalaryOptionNodeRespVO>> childrenMap = options.stream()
                .collect(Collectors.groupingBy(option -> option.getParentCode() == null
                        ? ROOT_PARENT_CODE : option.getParentCode()));
        List<HrmSalaryOptionNodeRespVO> roots = childrenMap.getOrDefault(ROOT_PARENT_CODE, Collections.emptyList());
        // 2. 拼接“分类 + 薪资项”两层目录
        for (HrmSalaryOptionNodeRespVO root : roots) {
            List<HrmSalaryOptionNodeRespVO> children = childrenMap.getOrDefault(root.getCode(),
                    Collections.emptyList());
            root.setChildren(children);
            children.forEach(child -> child.setChildren(Collections.emptyList()));
        }
        return roots;
    }

    @Override
    public List<HrmSalaryOptionDO> getSalaryOptionList() {
        return salaryOptionMapper.selectListByEnabledAndVisible(null, null);
    }

    private HrmSalaryOptionDO buildSalaryOption(HrmSalaryOptionTemplateDO template) {
        return new HrmSalaryOptionDO().setCode(template.getCode()).setParentCode(template.getParentCode())
                .setName(template.getName()).setRemark(template.getRemark())
                .setSystemFlag(template.getSystemFlag()).setTemplateId(template.getId()).setType(template.getType())
                .setTaxEnabled(Boolean.TRUE.equals(template.getTaxEnabled()))
                .setCalculateEnabled(template.getCalculateEnabled());
    }

    /**
     * 生成企业自定义薪资项编码
     *
     * <p>分类行通过悲观锁串行生成编码；编码从“分类编码 * 1000 + 101”开始递增，并包含已逻辑删除记录，避免重复使用历史业务编码。</p>
     *
     * @param parentCode 父薪资项编码
     * @return 自定义薪资项编码
     */
    private Integer generateCustomSalaryOptionCode(Integer parentCode) {
        Integer maxCode = salaryOptionMapper.selectMaxCodeByParentCode(parentCode);
        int firstCode = parentCode * 1000 + 101;
        return maxCode == null ? firstCode : Math.max(firstCode, maxCode + 1);
    }

    private HrmSalaryOptionDO validateSalaryOptionExists(Long id) {
        HrmSalaryOptionDO option = salaryOptionMapper.selectById(id);
        if (option == null) {
            throw exception(SALARY_OPTION_NOT_EXISTS);
        }
        return option;
    }

    private HrmSalaryOptionDO validateSalaryOptionCategory(Integer code) {
        HrmSalaryOptionDO category = salaryOptionMapper.selectByCodeForUpdate(code);
        // 1. 校验薪资项分类存在
        if (category == null) {
            throw exception(SALARY_OPTION_CATEGORY_INVALID);
        }
        // 2. 校验选择的是企业可选根分类
        if (ObjectUtil.notEqual(category.getParentCode(), ROOT_PARENT_CODE)) {
            throw exception(SALARY_OPTION_CATEGORY_INVALID);
        }
        if (category.getTemplateId() == null || Boolean.TRUE.equals(category.getSystemFlag())) {
            throw exception(SALARY_OPTION_CATEGORY_INVALID);
        }
        // 3. 校验薪资项分类已启用
        if (ObjectUtil.notEqual(category.getEnabled(), true)) {
            throw exception(SALARY_OPTION_CATEGORY_INVALID);
        }
        return category;
    }

    private void validateCustomSalaryOption(HrmSalaryOptionDO option) {
        // 1. 系统默认项不允许删除
        if (Boolean.TRUE.equals(option.getSystemFlag())) {
            throw exception(SALARY_OPTION_STANDARD_CANNOT_MODIFY);
        }
        // 2. 标准薪资项通过 enabled 管理，不允许物理删除
        if (option.getTemplateId() != null) {
            throw exception(SALARY_OPTION_STANDARD_CANNOT_MODIFY);
        }
    }

}
