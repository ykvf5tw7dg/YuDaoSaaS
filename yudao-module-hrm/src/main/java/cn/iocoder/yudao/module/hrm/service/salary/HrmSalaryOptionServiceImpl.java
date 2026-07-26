package cn.iocoder.yudao.module.hrm.service.salary;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.option.HrmSalaryOptionSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryOptionDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryOptionTemplateDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.salary.HrmSalaryOptionMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.salary.HrmSalaryOptionTemplateMapper;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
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
        // 1. 初始化标准薪资项，并校验薪资项分类
        // TODO @AI：initializeSalaryOptions 不调用；只有 list 那调用把；
        initializeSalaryOptions();
        HrmSalaryOptionDO category = validateSalaryOptionCategory(createReqVO.getParentCode());

        // 2. 创建薪资项
        // TODO @AI：生成 code 是不是抽 个方法，然后注释说明下。
        Integer maxCode = salaryOptionMapper.selectMaxCodeByParentCode(category.getCode());
        int code = maxCode == null ? category.getCode() * 1000 + 101
                : Math.max(category.getCode() * 1000 + 101, maxCode + 1);
        // TODO @AI：如果 code 就是 sort，是不是就不用 sort 字段了！
        HrmSalaryOptionDO option = new HrmSalaryOptionDO().setCode(code).setParentCode(category.getCode())
                .setName(createReqVO.getName()).setRemark(createReqVO.getRemark())
                .setSystemFlag(false).setType(category.getType()).setTaxEnabled(category.getTaxEnabled())
                .setVisible(true).setCalculateEnabled(category.getCalculateEnabled()).setEnabled(true).setSort(code);
        salaryOptionMapper.insert(option);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("salaryOption", option);
        return option.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_SALARY_OPTION_TYPE, subType = HRM_SALARY_OPTION_UPDATE_SUB_TYPE,
            bizNo = "{{#updateReqVO.id}}", success = HRM_SALARY_OPTION_UPDATE_SUCCESS)
    public void updateSalaryOption(HrmSalaryOptionSaveReqVO updateReqVO) {
        // 1. 初始化并校验薪资项
        initializeSalaryOptions();
        HrmSalaryOptionDO oldOption = validateSalaryOptionExists(updateReqVO.getId());
        validateCustomSalaryOption(oldOption);
        // TODO @AI：notequals；
        if (!Objects.equals(oldOption.getParentCode(), updateReqVO.getParentCode())) {
            throw exception(SALARY_OPTION_CATEGORY_INVALID);
        }

        // 3. 记录操作日志上下文
        // TODO @AI：这个可以放到最后么？
        // TODO @AI：是不是不用支持更新？只要支持新增 + 删除就好了？从对齐的角度
        LogRecordContext.putVariable("salaryOption", oldOption);
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT,
                BeanUtils.toBean(oldOption, HrmSalaryOptionSaveReqVO.class));

        // 2. 更新薪资项
        salaryOptionMapper.updateById(new HrmSalaryOptionDO().setId(updateReqVO.getId())
                .setName(updateReqVO.getName()).setRemark(updateReqVO.getRemark()));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_SALARY_OPTION_TYPE, subType = HRM_SALARY_OPTION_UPDATE_ENABLED_SUB_TYPE,
            bizNo = "{{#salaryOption.id}}", success = HRM_SALARY_OPTION_UPDATE_ENABLED_SUCCESS)
    public void updateSalaryOptionEnabled(Long id, Boolean enabled) {
        // 1. 初始化并校验薪资项
        // TODO @AI：initializeSalaryOptions 不调用；只有 list 那调用把；
        initializeSalaryOptions();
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
        // 1. 初始化并校验薪资项
        // TODO @AI：initializeSalaryOptions 不调用；只有 list 那调用把；
        initializeSalaryOptions();
        HrmSalaryOptionDO option = validateSalaryOptionExists(id);
        if (!Boolean.TRUE.equals(option.getSystemFlag())) {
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
        // 1. 初始化并校验薪资项允许删除
        // TODO @AI：initializeSalaryOptions 不调用；只有 list 那调用把；
        initializeSalaryOptions();
        HrmSalaryOptionDO option = validateSalaryOptionExists(id);
        validateCustomSalaryOption(option);

        // 2. 删除薪资项
        salaryOptionMapper.deleteById(id);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("salaryOption", option);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<HrmSalaryOptionDO> getSalaryOptionList() {
        initializeSalaryOptions();

        // TODO @AI：这个逻辑，前端拿到列表后，是不是自己就可以做啦？
        List<HrmSalaryOptionDO> options = salaryOptionMapper.selectListByEnabled();
        Set<Integer> enabledCategoryCodes = options.stream()
                .filter(option -> Objects.equals(option.getParentCode(), 0))
                .map(HrmSalaryOptionDO::getCode).collect(Collectors.toSet());
        options.removeIf(option -> !Objects.equals(option.getParentCode(), 0)
                && !enabledCategoryCodes.contains(option.getParentCode()));
        return options;
    }

    // TODO @AI：getSalaryOptionTree 和 getSalaryOptionCatalogTree 融合下？
    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<HrmSalaryOptionTreeNode> getSalaryOptionTree() {
        initializeSalaryOptions();
        return buildSalaryOptionTree(salaryOptionMapper.selectListByEnabledAndVisible());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<HrmSalaryOptionTreeNode> getSalaryOptionCatalogTree() {
        initializeSalaryOptions();
        return buildSalaryOptionTree(salaryOptionMapper.selectListBySort());
    }

    // TODO @AI：这个逻辑，还需要么？
    private List<HrmSalaryOptionTreeNode> buildSalaryOptionTree(List<HrmSalaryOptionDO> optionList) {
        Set<Integer> standardCodes = convertSet(salaryOptionTemplateMapper.selectListBySort(),
                HrmSalaryOptionTemplateDO::getCode);
        List<HrmSalaryOptionTreeNode> options = BeanUtils.toBean(optionList, HrmSalaryOptionTreeNode.class,
                option -> option.setStandard(standardCodes.contains(option.getCode())));
        Map<Integer, List<HrmSalaryOptionTreeNode>> childrenMap = options.stream()
                .collect(Collectors.groupingBy(option -> option.getParentCode() == null ? 0 : option.getParentCode()));
        List<HrmSalaryOptionTreeNode> roots = childrenMap.getOrDefault(0, Collections.emptyList());
        fillSalaryOptionChildren(roots, childrenMap);
        return roots;
    }

    // TODO @AI：是不是应该搞个操作，专门做初始化？不要做这种自动化的。
    private synchronized void initializeSalaryOptions() {
        List<HrmSalaryOptionTemplateDO> templates = salaryOptionTemplateMapper.selectListBySort();
        if (CollUtil.isEmpty(templates)) {
            return;
        }
        // TODO @AI：convertMap？
        Map<Integer, HrmSalaryOptionDO> optionMap = salaryOptionMapper.selectListBySort().stream()
                .collect(Collectors.toMap(HrmSalaryOptionDO::getCode, Function.identity(),
                        (first, second) -> first, HashMap::new));

        // TODO @AI：是不是计算出，新增的、更新的；然后在去操作？
        List<HrmSalaryOptionDO> insertOptions = new ArrayList<>();
        for (HrmSalaryOptionTemplateDO template : templates) {
            HrmSalaryOptionDO option = optionMap.get(template.getCode());
            if (option == null) {
                insertOptions.add(buildSalaryOption(template).setEnabled(true)
                        .setVisible(template.getVisible()));
            } else if (!isSameSalaryOption(template, option)) {
                salaryOptionMapper.updateById(buildSalaryOption(template).setId(option.getId()));
            }
        }
        if (CollUtil.isNotEmpty(insertOptions)) {
            insertOptions.forEach(salaryOptionMapper::insert);
        }
    }

    private HrmSalaryOptionDO buildSalaryOption(HrmSalaryOptionTemplateDO template) {
        return new HrmSalaryOptionDO().setCode(template.getCode()).setParentCode(template.getParentCode())
                .setName(template.getName()).setRemark(template.getRemark())
                .setSystemFlag(template.getSystemFlag()).setType(template.getType())
                .setTaxEnabled(Boolean.TRUE.equals(template.getTaxEnabled()))
                .setCalculateEnabled(template.getCalculateEnabled()).setSort(template.getSort());
    }

    // TODO @AI：不用计算这个；如果独立成标准操作后；默认更新下，问题不大的；
    private boolean isSameSalaryOption(HrmSalaryOptionTemplateDO template, HrmSalaryOptionDO option) {
        return Objects.equals(template.getParentCode(), option.getParentCode())
                && Objects.equals(template.getName(), option.getName())
                && Objects.equals(StrUtil.nullToEmpty(template.getRemark()),
                StrUtil.nullToEmpty(option.getRemark()))
                && Objects.equals(template.getSystemFlag(), option.getSystemFlag())
                && Objects.equals(template.getType(), option.getType())
                && Objects.equals(Boolean.TRUE.equals(template.getTaxEnabled()), option.getTaxEnabled())
                && Objects.equals(template.getCalculateEnabled(), option.getCalculateEnabled())
                && Objects.equals(template.getSort(), option.getSort());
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
        // TODO @AI：情况有点多，最好分开校验，然后写下注释；另外 0 为 parent code，最好写到 DO 里，有个枚举；
        // TODO @AI：不要取反
        if (category == null || !Objects.equals(category.getParentCode(), 0)
                || Boolean.TRUE.equals(category.getSystemFlag()) || !Boolean.TRUE.equals(category.getEnabled())) {
            throw exception(SALARY_OPTION_CATEGORY_INVALID);
        }
        return category;
    }

    private void validateCustomSalaryOption(HrmSalaryOptionDO option) {
        // TODO @AI：分开写；然后要有代码块注释；
        if (salaryOptionTemplateMapper.selectByCode(option.getCode()) != null
                || Boolean.TRUE.equals(option.getSystemFlag())) {
            throw exception(SALARY_OPTION_STANDARD_CANNOT_MODIFY);
        }
    }

    private void fillSalaryOptionChildren(List<HrmSalaryOptionTreeNode> options,
                                          Map<Integer, List<HrmSalaryOptionTreeNode>> childrenMap) {
        for (HrmSalaryOptionTreeNode option : options) {
            List<HrmSalaryOptionTreeNode> children = childrenMap.getOrDefault(option.getCode(),
                    Collections.emptyList());
            option.setChildren(children);
            fillSalaryOptionChildren(children, childrenMap);
        }
    }

}
