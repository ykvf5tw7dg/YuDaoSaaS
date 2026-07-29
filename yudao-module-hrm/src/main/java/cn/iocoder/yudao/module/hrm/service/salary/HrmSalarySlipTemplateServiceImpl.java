package cn.iocoder.yudao.module.hrm.service.salary;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.slip.HrmSalarySlipTemplateOptionVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.slip.HrmSalarySlipTemplateSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryOptionDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalarySlipTemplateDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.salary.HrmSalarySlipTemplateMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_DATA_ILLEGAL;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_SLIP_TEMPLATE_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.BASIC_SALARY;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.EXPECTED_PAY;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.PERSONAL_TAX;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.POST_SALARY;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalaryOptionCodeEnum.REAL_PAY;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalarySlipTemplateOptionTypeEnum.CATEGORY;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalarySlipTemplateOptionTypeEnum.ITEM;

/**
 * HRM 工资条模板 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmSalarySlipTemplateServiceImpl implements HrmSalarySlipTemplateService {

    // TODO @AI：是不是哪个 enum 加下；然后这个变量要注释下；
    private static final Integer DEFAULT_BASIC_CATEGORY_CODE = -1;
    private static final Integer DEFAULT_DETAIL_CATEGORY_CODE = -2;

    @Resource
    private HrmSalarySlipTemplateMapper salarySlipTemplateMapper;
    @Resource
    private HrmSalaryOptionService salaryOptionService;

    // TODO @AI：有必要拆成 create 和 update 么？
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long saveSalarySlipTemplate(HrmSalarySlipTemplateSaveReqVO reqVO) {
        // 1. 初始化默认工资条模板
        // TODO @AI：这个是不是参考别的模板，有个地方手动创建下。（这样逻辑干净点）
        initializeDefaultSalarySlipTemplate();

        // 2. 创建或更新自定义工资条模板
        HrmSalarySlipTemplateDO template = BeanUtils.toBean(reqVO, HrmSalarySlipTemplateDO.class);
        template.setHideEmpty(Boolean.TRUE.equals(template.getHideEmpty()));
        template.setDefaultStatus(false);
        template.setOptions(buildSalarySlipTemplateOptions(reqVO.getOptionList()));
        if (template.getId() == null) {
            salarySlipTemplateMapper.insert(template);
        } else {
            HrmSalarySlipTemplateDO oldTemplate = validateSalarySlipTemplateExists(template.getId());
            if (Boolean.TRUE.equals(oldTemplate.getDefaultStatus())) {
                throw exception(SALARY_DATA_ILLEGAL);
            }
            salarySlipTemplateMapper.updateById(template);
        }
        return template.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteSalarySlipTemplate(Long id) {
        // 1. 初始化并校验工资条模板存在且不是默认模板
        // TODO @AI：这个是不是参考别的模板，有个地方手动创建下。（这样逻辑干净点）
        initializeDefaultSalarySlipTemplate();
        HrmSalarySlipTemplateDO template = validateSalarySlipTemplateExists(id);
        if (Boolean.TRUE.equals(template.getDefaultStatus())) {
            throw exception(SALARY_DATA_ILLEGAL);
        }

        // 2. 删除工资条模板
        salarySlipTemplateMapper.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public HrmSalarySlipTemplateDO getSalarySlipTemplate(Long id) {
        initializeDefaultSalarySlipTemplate();
        // TODO @AI：先查询；然后在处理；
        return buildDynamicSalarySlipTemplate(salarySlipTemplateMapper.selectById(id));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<HrmSalarySlipTemplateDO> getSalarySlipTemplateList() {
        // TODO @AI：这个是不是参考别的模板，有个地方手动创建下。（这样逻辑干净点）
        initializeDefaultSalarySlipTemplate();
        return salarySlipTemplateMapper.selectListByDefaultStatusDesc().stream()
                .map(this::buildDynamicSalarySlipTemplate).collect(Collectors.toList());
    }

    @Override
    public HrmSalarySlipTemplateDO buildSalarySlipTemplateSnapshot(
            Boolean hideEmpty, List<HrmSalarySlipTemplateOptionVO> optionList) {
        return new HrmSalarySlipTemplateDO()
                .setHideEmpty(Boolean.TRUE.equals(hideEmpty))
                .setOptions(buildSalarySlipTemplateOptions(optionList));
    }

    private synchronized void initializeDefaultSalarySlipTemplate() {
        if (salarySlipTemplateMapper.selectByDefaultStatus(true) != null) {
            return;
        }
        List<Integer> defaultCodes = Arrays.asList(BASIC_SALARY.getCode(), POST_SALARY.getCode(),
                EXPECTED_PAY.getCode(), PERSONAL_TAX.getCode(), REAL_PAY.getCode());
        Map<Integer, HrmSalaryOptionDO> optionMap = salaryOptionService.getSalaryOptionList(false).stream()
                .filter(option -> defaultCodes.contains(option.getCode()))
                .collect(Collectors.toMap(HrmSalaryOptionDO::getCode, Function.identity()));
        List<HrmSalarySlipTemplateDO.Option> templateOptions = defaultCodes.stream()
                .map(optionMap::get).filter(Objects::nonNull)
                .map(option -> HrmSalarySlipTemplateDO.Option.builder()
                        .name(option.getName()).type(ITEM.getType()).code(option.getCode())
                        .remark(option.getRemark()).hidden(false).sort(option.getCode())
                        .children(Collections.emptyList()).build())
                .collect(Collectors.toList());
        salarySlipTemplateMapper.insert(new HrmSalarySlipTemplateDO().setName("默认工资条模板")
                .setHideEmpty(false).setDefaultStatus(true).setOptions(templateOptions));
    }

    /**
     * 动态补全工资条模板薪资项
     *
     * <p>系统默认模板始终展示当前有效的基本项和明细项；自定义模板保留用户布局，并把模板创建后新增的薪资项放入“未分类科目”。</p>
     *
     * @param template 工资条模板
     * @return 补全后的工资条模板
     */
    private HrmSalarySlipTemplateDO buildDynamicSalarySlipTemplate(HrmSalarySlipTemplateDO template) {
        if (template == null) {
            return null;
        }
        List<HrmSalaryOptionDO> salaryOptions = salaryOptionService.getSalaryOptionList(false);
        if (Boolean.TRUE.equals(template.getDefaultStatus())) {
            template.setOptions(buildDefaultSalarySlipTemplateOptions(salaryOptions));
            return template;
        }

        // TODO @AI：beanutils 去copy？
        List<HrmSalarySlipTemplateDO.Option> templateOptions =
                copySalarySlipTemplateOptions(template.getOptions());
        // TODO @AI：convertSet？
        Set<Integer> selectedCodes = templateOptions.stream()
                .flatMap(option -> CollUtil.emptyIfNull(option.getChildren()).stream())
                .map(HrmSalarySlipTemplateDO.Option::getCode).collect(Collectors.toSet());
        // TODO @AI：convertSet？
        selectedCodes.addAll(templateOptions.stream()
                .filter(option -> Objects.equals(option.getType(), ITEM.getType()))
                .map(HrmSalarySlipTemplateDO.Option::getCode).collect(Collectors.toSet()));
        // TODO @AI：先查询；然后在过滤？或者使用 CollectionUtils filter？
        List<HrmSalaryOptionDO> missingOptions = getSalarySlipDetailOptions(salaryOptions).stream()
                .filter(option -> !selectedCodes.contains(option.getCode())).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(missingOptions)) {
            // TODO @AI：convertSet？
            Set<Integer> usedCodes = templateOptions.stream().map(HrmSalarySlipTemplateDO.Option::getCode)
                    .collect(Collectors.toSet());
            // TODO @AI：不要死循环。最好有个 for 最大次数；
            int categoryCode = DEFAULT_BASIC_CATEGORY_CODE;
            while (usedCodes.contains(categoryCode)) {
                categoryCode--;
            }
            // TODO @AI：看看 CollectionUtils 里，有没合适的；
            int categorySort = templateOptions.stream().map(HrmSalarySlipTemplateDO.Option::getSort)
                    .filter(Objects::nonNull).max(Integer::compareTo).orElse(0) + 1;
            templateOptions.add(HrmSalarySlipTemplateDO.Option.builder()
                    .name("未分类科目").type(CATEGORY.getType()).code(categoryCode)
                    .hidden(false).sort(categorySort)
                    .children(buildSalarySlipTemplateItems(missingOptions)).build());
        }
        template.setOptions(templateOptions);
        return template;
    }

    /**
     * 构建系统默认工资条模板项
     *
     * @param salaryOptions 有效薪资项
     * @return 默认工资条模板项
     */
    private List<HrmSalarySlipTemplateDO.Option> buildDefaultSalarySlipTemplateOptions(
            List<HrmSalaryOptionDO> salaryOptions) {
        // TODO @AI：代码端的注释，看起来更干净。
        // TODO @AI：EXPECTED_PAY、PERSONAL_TAX、REAL_PAY 枚举起来，会不会好点哈？
        Set<Integer> basicCodes = new HashSet<>(Arrays.asList(EXPECTED_PAY.getCode(), PERSONAL_TAX.getCode(), REAL_PAY.getCode()));
        // TODO @AI：convertList 更好？
        List<HrmSalaryOptionDO> basicOptions = CollUtil.emptyIfNull(salaryOptions).stream()
                .filter(option -> basicCodes.contains(option.getCode()))
                .sorted(Comparator.comparing(HrmSalaryOptionDO::getCode)).collect(Collectors.toList());
        List<HrmSalarySlipTemplateDO.Option> options = new ArrayList<>();
        options.add(HrmSalarySlipTemplateDO.Option.builder()
                .name("基本项").type(CATEGORY.getType()).code(DEFAULT_BASIC_CATEGORY_CODE)
                .hidden(false).sort(1).children(buildSalarySlipTemplateItems(basicOptions)).build());
        options.add(HrmSalarySlipTemplateDO.Option.builder()
                .name("明细项").type(CATEGORY.getType()).code(DEFAULT_DETAIL_CATEGORY_CODE)
                .hidden(false).sort(2)
                .children(buildSalarySlipTemplateItems(getSalarySlipDetailOptions(salaryOptions))).build());
        return options;
    }

    /**
     * 获得工资条明细薪资项
     *
     * @param salaryOptions 有效薪资项
     * @return 明细薪资项
     */
    private List<HrmSalaryOptionDO> getSalarySlipDetailOptions(List<HrmSalaryOptionDO> salaryOptions) {
        // TODO @AI：10、90 是不是要枚举起来？
        // TODO @AI：CollectionUtils filter
        return CollUtil.emptyIfNull(salaryOptions).stream()
                .filter(option -> option.getParentCode() != null
                        && option.getParentCode() >= 10 && option.getParentCode() <= 90)
                .sorted(Comparator.comparing(HrmSalaryOptionDO::getCode)).collect(Collectors.toList());
    }

    /**
     * 转换工资条模板明细项
     *
     * @param salaryOptions 薪资项
     * @return 工资条模板明细项
     */
    private List<HrmSalarySlipTemplateDO.Option> buildSalarySlipTemplateItems(
            List<HrmSalaryOptionDO> salaryOptions) {
        List<HrmSalarySlipTemplateDO.Option> options = new ArrayList<>();
        for (int i = 0; i < salaryOptions.size(); i++) {
            HrmSalaryOptionDO salaryOption = salaryOptions.get(i);
            options.add(HrmSalarySlipTemplateDO.Option.builder()
                    .name(salaryOption.getName()).type(ITEM.getType()).code(salaryOption.getCode())
                    .remark(salaryOption.getRemark()).hidden(false).sort(i + 1)
                    .children(Collections.emptyList()).build());
        }
        return options;
    }

    /**
     * 复制工资条模板项，避免动态补全修改持久化对象
     *
     * @param options 工资条模板项
     * @return 复制后的工资条模板项
     */
    private List<HrmSalarySlipTemplateDO.Option> copySalarySlipTemplateOptions(
            List<HrmSalarySlipTemplateDO.Option> options) {
        return CollUtil.emptyIfNull(options).stream()
                .map(option -> HrmSalarySlipTemplateDO.Option.builder()
                        .name(option.getName()).type(option.getType()).code(option.getCode())
                        .remark(option.getRemark()).hidden(option.getHidden()).sort(option.getSort())
                        .children(copySalarySlipTemplateOptions(option.getChildren())).build())
                .collect(Collectors.toList());
    }

    private HrmSalarySlipTemplateDO validateSalarySlipTemplateExists(Long id) {
        HrmSalarySlipTemplateDO template = salarySlipTemplateMapper.selectById(id);
        if (template == null) {
            throw exception(SALARY_SLIP_TEMPLATE_NOT_EXISTS);
        }
        return template;
    }

    // TODO @AI：代码段内的注释；
    private List<HrmSalarySlipTemplateDO.Option> buildSalarySlipTemplateOptions(
            List<HrmSalarySlipTemplateOptionVO> optionList) {
        // TODO @AI：CollectionUtils
        List<HrmSalarySlipTemplateOptionVO> sortedOptions = CollUtil.emptyIfNull(optionList).stream()
                .sorted(Comparator.comparing(option -> option.getSort() == null
                        ? Integer.MAX_VALUE : option.getSort()))
                .collect(Collectors.toList());

        // 1. 校验节点并构建分类
        List<HrmSalarySlipTemplateDO.Option> options = new ArrayList<>();
        Map<Integer, HrmSalarySlipTemplateDO.Option> categoryMap = new HashMap<>();
        Set<Integer> optionCodes = new HashSet<>();
        for (HrmSalarySlipTemplateOptionVO option : sortedOptions) {
            // TODO @AI：notequlas？
            if ((!Objects.equals(option.getType(), CATEGORY.getType())
                    && !Objects.equals(option.getType(), ITEM.getType()))
                    || option.getCode() == null || !optionCodes.add(option.getCode())) {
                throw exception(SALARY_DATA_ILLEGAL);
            }
            if (!Objects.equals(option.getType(), CATEGORY.getType())) {
                continue;
            }
            // TODO @AI：0 是不是全要枚举起来。
            if (option.getParentCode() != null && !Objects.equals(option.getParentCode(), 0)) {
                throw exception(SALARY_DATA_ILLEGAL);
            }
            HrmSalarySlipTemplateDO.Option category = buildSalarySlipTemplateOption(option);
            categoryMap.put(category.getCode(), category);
            options.add(category);
        }

        // 2. 将薪资项放入根节点或对应分类
        for (HrmSalarySlipTemplateOptionVO option : sortedOptions) {
            if (Objects.equals(option.getType(), CATEGORY.getType())) {
                continue;
            }
            HrmSalarySlipTemplateDO.Option item = buildSalarySlipTemplateOption(option);
            HrmSalarySlipTemplateDO.Option category = categoryMap.get(option.getParentCode());
            if (option.getParentCode() == null || Objects.equals(option.getParentCode(), 0)) {
                options.add(item);
            } else if (category == null) {
                throw exception(SALARY_DATA_ILLEGAL);
            } else {
                category.getChildren().add(item);
            }
        }
        if (!optionCodes.contains(REAL_PAY.getCode())) {
            options.add(HrmSalarySlipTemplateDO.Option.builder()
                    .name(REAL_PAY.getName()).type(ITEM.getType()).code(REAL_PAY.getCode())
                    .hidden(false).sort(REAL_PAY.getCode()).children(Collections.emptyList()).build());
        }
        options.sort(Comparator.comparing(option -> option.getSort() == null
                ? Integer.MAX_VALUE : option.getSort()));
        return options;
    }

    private HrmSalarySlipTemplateDO.Option buildSalarySlipTemplateOption(
            HrmSalarySlipTemplateOptionVO option) {
        return HrmSalarySlipTemplateDO.Option.builder()
                .name(option.getName()).type(option.getType()).code(option.getCode()).remark(option.getRemark())
                // TODO @AI：notequals？
                .hidden(!Objects.equals(option.getCode(), REAL_PAY.getCode()) && Boolean.TRUE.equals(option.getHidden()))
                .sort(option.getSort() == null ? option.getCode() : option.getSort())
                .children(new ArrayList<>()).build();
    }

}
