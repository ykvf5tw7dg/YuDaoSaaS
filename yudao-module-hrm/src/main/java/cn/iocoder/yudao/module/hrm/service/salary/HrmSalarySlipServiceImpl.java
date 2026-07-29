package cn.iocoder.yudao.module.hrm.service.salary;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.slip.HrmSalarySlipPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.slip.HrmSalarySlipRemarkReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryMonthEmployeeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalarySlipDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalarySlipTemplateDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.salary.HrmSalarySlipMapper;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import cn.iocoder.yudao.module.system.api.notify.NotifyMessageSendApi;
import cn.iocoder.yudao.module.system.api.notify.dto.NotifySendSingleToUserReqDTO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.SALARY_SLIP_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.MessageTemplateConstants.SALARY_SLIP_SENT;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalarySlipReadStatusEnum.READ;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalarySlipReadStatusEnum.UNREAD;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalarySlipTemplateOptionTypeEnum.CATEGORY;
import static cn.iocoder.yudao.module.hrm.enums.salary.HrmSalarySlipTemplateOptionTypeEnum.ITEM;

/**
 * HRM 工资条 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmSalarySlipServiceImpl implements HrmSalarySlipService {

    @Resource
    private HrmSalarySlipMapper salarySlipMapper;
    @Resource
    private HrmEmployeeService employeeService;
    @Resource
    private NotifyMessageSendApi notifyMessageSendApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createSalarySlipList(Long sendRecordId,
                                     List<HrmSalaryMonthEmployeeRecordDO> employeeRecords,
                                     HrmSalarySlipTemplateDO template) {
        // 1. 获得员工和模板快照
        // TODO @AI：convertSet；
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(
                employeeRecords.stream().map(HrmSalaryMonthEmployeeRecordDO::getEmployeeId)
                        .collect(Collectors.toSet()));
        List<HrmSalarySlipTemplateDO.Option> templateOptions = CollUtil.emptyIfNull(template.getOptions());

        // 2. 创建员工工资条并发送通知
        // TODO @AI：批量插入；然后逐个在发送。。。
        for (HrmSalaryMonthEmployeeRecordDO employeeRecord : employeeRecords) {
            HrmSalarySlipDO salarySlip = HrmSalarySlipDO.builder()
                    .sendRecordId(sendRecordId).monthEmployeeRecordId(employeeRecord.getId())
                    .employeeId(employeeRecord.getEmployeeId()).year(employeeRecord.getYear())
                    .month(employeeRecord.getMonth()).readStatus(UNREAD.getStatus())
                    .realPaySalary(employeeRecord.getRealPaySalary()).remark("")
                    .options(buildSalarySlipOptions(employeeRecord, template, templateOptions)).build();
            salarySlipMapper.insert(salarySlip);
            sendSalarySlipMessage(employeeMap.get(employeeRecord.getEmployeeId()), employeeRecord);
        }
    }

    @Override
    public void deleteSalarySlipListBySendRecordId(Long sendRecordId) {
        salarySlipMapper.deleteBySendRecordId(sendRecordId);
    }

    @Override
    public Map<Long, Long> getSalarySlipReadCountMap(Collection<Long> sendRecordIds) {
        if (CollUtil.isEmpty(sendRecordIds)) {
            return Collections.emptyMap();
        }
        return salarySlipMapper.selectCountMapBySendRecordIdsAndReadStatus(sendRecordIds, READ.getStatus());
    }

    @Override
    public PageResult<HrmSalarySlipDO> getSalarySlipPage(HrmSalarySlipPageReqVO reqVO) {
        return salarySlipMapper.selectPage(reqVO);
    }

    @Override
    public HrmSalarySlipDO getSalarySlip(Long id) {
        return salarySlipMapper.selectById(id);
    }

    @Override
    public List<HrmSalarySlipDO> getSalarySlipListByEmployeeId(
            Long employeeId, YearMonth startMonth, YearMonth endMonth,
            Integer orderType, Integer order, int limit) {
        return salarySlipMapper.selectListByEmployeeId(employeeId, startMonth, endMonth, orderType, order, limit);
    }

    @Override
    public HrmSalarySlipDO getSalarySlipByIdAndEmployeeId(Long id, Long employeeId) {
        return validateSalarySlipByEmployeeId(id, employeeId);
    }

    @Override
    public Set<Long> getSentMonthEmployeeRecordIdSet(Collection<Long> monthEmployeeRecordIds) {
        if (CollUtil.isEmpty(monthEmployeeRecordIds)) {
            return Collections.emptySet();
        }
        // TODO @AI：查询后，在进行 converSet；
        return salarySlipMapper.selectListByMonthEmployeeRecordIds(monthEmployeeRecordIds).stream()
                .map(HrmSalarySlipDO::getMonthEmployeeRecordId).collect(Collectors.toSet());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void markSalarySlipListRead(Long employeeId, List<Long> ids) {
        // 1. 校验工资条均属于指定员工
        List<Long> distinctIds = new ArrayList<>(new LinkedHashSet<>(ids));
        List<HrmSalarySlipDO> salarySlips = salarySlipMapper.selectByIds(distinctIds);
        // TODO @AI：CollUtil anyMatch
        if (salarySlips.size() != distinctIds.size()
                || salarySlips.stream().anyMatch(slip -> !Objects.equals(slip.getEmployeeId(), employeeId))) {
            throw exception(SALARY_SLIP_NOT_EXISTS);
        }

        // 2. 更新阅读状态
        salarySlipMapper.updateByIds(distinctIds,
                new HrmSalarySlipDO().setReadStatus(READ.getStatus()));
    }

    @Override
    public void updateSalarySlipRemark(HrmSalarySlipRemarkReqVO reqVO) {
        // 1. 校验工资条存在
        validateSalarySlipExists(reqVO.getId());

        // 2. 更新工资条备注
        salarySlipMapper.updateById(new HrmSalarySlipDO().setId(reqVO.getId()).setRemark(reqVO.getRemark()));
    }

    private void validateSalarySlipExists(Long id) {
        if (salarySlipMapper.selectById(id) == null) {
            throw exception(SALARY_SLIP_NOT_EXISTS);
        }
    }

    private HrmSalarySlipDO validateSalarySlipByEmployeeId(Long id, Long employeeId) {
        HrmSalarySlipDO salarySlip = salarySlipMapper.selectById(id);
        // TODO @AI：notequals
        if (salarySlip == null || !Objects.equals(salarySlip.getEmployeeId(), employeeId)) {
            throw exception(SALARY_SLIP_NOT_EXISTS);
        }
        return salarySlip;
    }

    private List<HrmSalarySlipDO.Option> buildSalarySlipOptions(
            HrmSalaryMonthEmployeeRecordDO employeeRecord, HrmSalarySlipTemplateDO template,
            List<HrmSalarySlipTemplateDO.Option> templateOptions) {
        // TODO @AI：补充下方法内的注释
        // TODO @AI：不用套  CollUtil.emptyIfNull；
        // TODO @AI：convertMap
        Map<Integer, HrmSalaryMonthEmployeeRecordDO.OptionValue> valueMap = CollUtil.emptyIfNull(
                        employeeRecord.getOptionValues()).stream()
                .collect(Collectors.toMap(HrmSalaryMonthEmployeeRecordDO.OptionValue::getCode, Function.identity(),
                        (first, second) -> first));
        List<HrmSalarySlipTemplateDO.Option> options = templateOptions;
        if (CollUtil.isEmpty(options)) {
            options = valueMap.values().stream().map(value -> HrmSalarySlipTemplateDO.Option.builder()
                            .name(value.getName()).type(ITEM.getType()).code(value.getCode())
                            .hidden(false).sort(value.getCode()).children(Collections.emptyList()).build())
                    .collect(Collectors.toList());
        }
        boolean hideEmpty = template != null && Boolean.TRUE.equals(template.getHideEmpty());
        List<HrmSalarySlipDO.Option> salarySlipOptions = new ArrayList<>();
        // TODO @AI：options.stream()
        //                .sorted(Comparator.comparing(item -> item.getSort() == null
        //                        ? Integer.MAX_VALUE : item.getSort())).collect(Collectors.toList())
        // 提前处理掉？不要这么弄哈，看起来很乱
        for (HrmSalarySlipTemplateDO.Option option : options.stream()
                .sorted(Comparator.comparing(item -> item.getSort() == null
                        ? Integer.MAX_VALUE : item.getSort())).collect(Collectors.toList())) {
            if (Boolean.TRUE.equals(option.getHidden())) {
                continue;
            }
            // TODO @AI：notequals；
            if (!Objects.equals(option.getType(), CATEGORY.getType())) {
                addSalarySlipOptionIfVisible(salarySlipOptions, option, valueMap, hideEmpty);
                continue;
            }
            List<HrmSalarySlipDO.Option> children = new ArrayList<>();
            // TODO @AI：同上
            for (HrmSalarySlipTemplateDO.Option child : CollUtil.emptyIfNull(option.getChildren()).stream()
                    .sorted(Comparator.comparing(item -> item.getSort() == null
                            ? Integer.MAX_VALUE : item.getSort())).collect(Collectors.toList())) {
                addSalarySlipOptionIfVisible(children, child, valueMap, hideEmpty);
            }
            if (CollUtil.isNotEmpty(children)) {
                salarySlipOptions.add(buildSalarySlipOption(option, BigDecimal.ZERO, children));
            }
        }
        return salarySlipOptions;
    }

    private void addSalarySlipOptionIfVisible(List<HrmSalarySlipDO.Option> options,
                                              HrmSalarySlipTemplateDO.Option templateOption,
                                              Map<Integer, HrmSalaryMonthEmployeeRecordDO.OptionValue> valueMap,
                                              boolean hideEmpty) {
        if (Boolean.TRUE.equals(templateOption.getHidden())) {
            return;
        }
        HrmSalaryMonthEmployeeRecordDO.OptionValue value = valueMap.get(templateOption.getCode());
        if (hideEmpty && (value == null || nvl(value.getValue()).signum() == 0)) {
            return;
        }
        options.add(buildSalarySlipOption(templateOption,
                value == null ? BigDecimal.ZERO : nvl(value.getValue()), Collections.emptyList()));
    }

    private HrmSalarySlipDO.Option buildSalarySlipOption(HrmSalarySlipTemplateDO.Option option,
                                                         BigDecimal value,
                                                         List<HrmSalarySlipDO.Option> children) {
        return HrmSalarySlipDO.Option.builder()
                .name(option.getName()).type(option.getType()).code(option.getCode()).value(value)
                .remark(option.getRemark()).sort(option.getSort()).children(children).build();
    }

    private void sendSalarySlipMessage(HrmEmployeeDO employee,
                                       HrmSalaryMonthEmployeeRecordDO employeeRecord) {
        if (employee == null || employee.getUserId() == null) {
            return;
        }
        Map<String, Object> templateParams = new HashMap<>(4);
        templateParams.put("employeeName", employee.getName());
        templateParams.put("year", employeeRecord.getYear());
        templateParams.put("month", employeeRecord.getMonth());
        templateParams.put("realPaySalary", nvl(employeeRecord.getRealPaySalary()).toPlainString());
        notifyMessageSendApi.sendSingleMessageToAdmin(new NotifySendSingleToUserReqDTO()
                .setUserId(employee.getUserId()).setTemplateCode(SALARY_SLIP_SENT)
                .setTemplateParams(templateParams));
    }

    // TODO @AI：不用这种防御性编程，一般不会为空；每个业务自己保证！
    private static BigDecimal nvl(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }

}
