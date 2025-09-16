package cn.iocoder.yudao.module.infra.framework.strategy.core;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.record.AutoCodeRecordSaveReqVO;
import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodePartDO;
import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodeRecordDO;
import cn.iocoder.yudao.module.infra.enums.autocode.CycleMethodEnum;
import cn.iocoder.yudao.module.infra.service.autocode.record.AutoCodeRecordService;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @Author gnomeshgh
 * @Date 2025/9/16
 */
@Component
@Order(3)
public class PartTypeSerialNoHandler implements PartTypeTemplate
{

    @Resource
    private AutoCodeRecordService autoCodeRecordService;

    /**
     * 处理自动编码规则的部分编号
     *
     * @param autoCodePartDO 自动编码规则部分DO对象
     * @return 编码字符串
     */
    @Override
    public String partHandle(AutoCodePartDO autoCodePartDO)
    {
        if (autoCodePartDO != null && autoCodePartDO.getCycleFlag() == 0) {
            return cycleY(autoCodePartDO);
        } else {
            assert autoCodePartDO != null;
            return cycleN(autoCodePartDO);
        }
    }

    /**
     * 根据传入的AutoCodePartDO对象，生成循环编号字符串
     *
     * @param autoCodePartDO 编码规则部分DO对象
     * @return 循环编号字符串
     */
    private String cycleY(AutoCodePartDO autoCodePartDO)
    {
        String method = autoCodePartDO.getCycleMethod();
        String param = "";
        if (CycleMethodEnum.CYCLE_METHOD_OTHER.getCode().equals(method)) {
            param = autoCodePartDO.getInputCharacter();
        } else {
            switch (CycleMethodEnum.getByCode(method)) {
                case CYCLE_METHOD_YEAR:
                    param = cn.hutool.core.date.DateUtil.format(LocalDateTime.now(), "yyyy");
                    break;
                case CYCLE_METHOD_MONTH:
                    param = cn.hutool.core.date.DateUtil.format(LocalDateTime.now(), "yyyyMM");
                    break;
                case CYCLE_METHOD_DAY:
                    param = cn.hutool.core.date.DateUtil.format(LocalDateTime.now(), "yyyyMMdd");
                    break;
                case CYCLE_METHOD_HOUR:
                    param = cn.hutool.core.date.DateUtil.format(LocalDateTime.now(), "yyyyMMddHH");
                    break;
                case CYCLE_METHOD_MINUTE:
                    param = cn.hutool.core.date.DateUtil.format(LocalDateTime.now(), "yyyyMMddHHmm");
                    break;
                default:
                    break;
            }
        }
        List<AutoCodeRecordDO> autoCodeRecord = getAutoCodeRecord(autoCodePartDO.getRuleId(), param, method);
        if (CollectionUtil.isNotEmpty(autoCodeRecord)) {
            // 如果在编码记录表中有记录，则在最后一个流水号加上步长，返回新的流水号
            AutoCodeUtil.threadLocal.set(false);
            Integer lastSerialNo = autoCodeRecord.get(0).getLastSerialNo();
            return String.format("%0" + autoCodePartDO.getPartLength() + "d", lastSerialNo + autoCodePartDO.getSerialStep());
        } else {
            // 如果在编码记录表中没有记录，则直接返回初始流水号
            AutoCodeUtil.threadLocal.set(true);
            return String.format("%0" + autoCodePartDO.getPartLength() + "d", autoCodePartDO.getSerialStartNo());
        }
    }

    /**
     * 根据传入的AutoCodePartDO对象，生成循环编号字符串
     *
     * @param autoCodePartDO 编码规则部分DO对象
     * @return 循环编号字符串
     */
    private String cycleN(AutoCodePartDO autoCodePartDO)
    {
        List<AutoCodeRecordDO> autoCodeRecord = getAutoCodeRecord(autoCodePartDO.getRuleId(), "", "");
        if (CollectionUtil.isNotEmpty(autoCodeRecord)) {
            // 存在记录则在当前记录加上步长
            Integer lastSerialNo = autoCodeRecord.get(0).getLastSerialNo();
            return String.format("%0" + autoCodePartDO.getPartLength() + "d", lastSerialNo + autoCodePartDO.getSerialStep());
        } else {
            // 不存在记录则从头开始
            AutoCodeUtil.threadLocal.set(true);
            return String.format("%0" + autoCodePartDO.getPartLength() + "d", autoCodePartDO.getSerialStartNo());
        }
    }

    /**
     * 根据规则ID、参数和循环方式获取自动编码记录列表
     *
     * @param ruleId      规则ID
     * @param param       参数
     * @param cycleMethod 循环方式
     * @return 自动编码记录列表
     */
    private List<AutoCodeRecordDO> getAutoCodeRecord(Long ruleId, String param, String cycleMethod)
    {
        AutoCodeRecordSaveReqVO queryParams = new AutoCodeRecordSaveReqVO();
        queryParams.setRuleId(ruleId);
        if (CycleMethodEnum.CYCLE_METHOD_OTHER.getCode().equals(cycleMethod)) {
            // 如果循环方式是手工输入指定的字符
            queryParams.setLastInputChar(param);
        } else {
            // 如果循环方式是按格式化的日期
            // 这里的param将按照 gen_date like #{param}+'%' 的方式进行模糊查询，数据库中记录的永远都是yyyMMddHHmmss格式的
            queryParams.setGenDate(param);
        }
        return autoCodeRecordService.list(queryParams);
    }
}
