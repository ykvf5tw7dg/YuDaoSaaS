package cn.iocoder.yudao.module.infra.framework.strategy.core;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Assert;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.record.AutoCodeRecordSaveReqVO;
import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodePartDO;
import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodeRecordDO;
import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodeRuleDO;
import cn.iocoder.yudao.module.infra.enums.autocode.PartTypeEnum;
import cn.iocoder.yudao.module.infra.service.autocode.part.AutoCodePartService;
import cn.iocoder.yudao.module.infra.service.autocode.record.AutoCodeRecordService;
import cn.iocoder.yudao.module.infra.service.autocode.rule.AutoCodeRuleService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @Author gnomeshgh
 * @Date 2025/9/16
 */
@Service
public class AutoCodeUtil
{

    public static ThreadLocal<Boolean> threadLocal = new ThreadLocal<>();

    @Resource
    private AutoCodeRuleService autoCodeRuleService;

    @Resource
    private AutoCodePartService autoCodePartService;

    @Resource
    private AutoCodeRecordService autoCodeRecordService;

    @Resource
    private PartTypeHandler partTypeHandler;

    private String lastSerialNo;

    /**
     * 生成业务编码
     *
     * @param ruleCode       编码规则唯一标识
     * @param inputCharacter 编码生成输入参数
     * @return 生成的业务编码
     */
    synchronized public String genSerialCode(String ruleCode, String inputCharacter)
    {

        // 查找编码规则
        AutoCodeRuleDO rule = autoCodeRuleService.getOne(ruleCode);
        Assert.notNull(rule, "未获取到指定类型:[{}]的业务编码生成规则", ruleCode);

        // 查找规则组成
        AutoCodePartDO partParam = new AutoCodePartDO();
        partParam.setRuleId(rule.getRuleId());
        List<AutoCodePartDO> parts = autoCodePartService.listPart(partParam);
        List<AutoCodePartDO> collect = parts.stream().filter(part -> PartTypeEnum.PART_TYPE_SERIALNO.getCode().equals(part.getPartType())).collect(
                Collectors.toList());

        Assert.isTrue(collect.size() < 2, "编码规则[{}]流水号方式的组成只能存在一个", ruleCode);

        StringBuilder sb = new StringBuilder();
        parts.forEach(codePart -> {
            codePart.setInputCharacter(inputCharacter);
            // 根据当前组成部分，获取当前组成部分的结果
            String partStr = partTypeHandler.choiceExecute(codePart);

            // 如果是流水号部分，则进行记录
            if (StringUtils.equals(codePart.getPartType(), PartTypeEnum.PART_TYPE_SERIALNO.getCode())) {
                lastSerialNo = partStr;
            }
            // 将获取到的组成部分装进整体编码中
            sb.append(partStr);
        });

        Assert.notBlank(sb.toString(), "规则：[{}]生成的编码为空！", ruleCode);

        String autoCode = paddingStr(rule, sb);

        // 将生成结果保存到数据库
        saveAutoCodeResult(rule, autoCode, inputCharacter);
        return autoCode;
    }


    /**
     * 对给定字符串进行填充
     *
     * @param rule AutoCodeRuleDO对象，包含填充规则
     * @param sb   需要填充的字符串
     * @return 填充后的字符串
     */
    private String paddingStr(AutoCodeRuleDO rule, StringBuilder sb)
    {
        Integer isPadded = rule.getIsPadded();
        if (isPadded != null && isPadded == 1) {
            int maxLength = rule.getMaxLength();
            String paddingChar = rule.getPaddedChar();

            StringBuilder resultStr = new StringBuilder();

            long length = maxLength - sb.length();
            Assert.isTrue(maxLength >= sb.length(), "生成的编码[{}]已经超出规则中配置的最大长度：[{}]", sb.toString(), maxLength);
            if ("L".equals(rule.getPaddedMethod())) {
                for (; length > 0; length--) {
                    resultStr.append(paddingChar);
                }
                resultStr.append(sb);
            } else {
                resultStr.append(sb);
                for (; length > 0; length--) {
                    resultStr.append(paddingChar);
                }
            }
            return resultStr.toString();
        }
        return sb.toString();
    }


    /**
     * 保存自动编码结果
     *
     * @param rule           自动编码规则对象
     * @param autoCode       生成的自动编码
     * @param inputCharacter 输入字符
     */
    private void saveAutoCodeResult(AutoCodeRuleDO rule, String autoCode, String inputCharacter)
    {
        // 获取当前线程的 flag，flag = true 则说明数据库中没有当前规则的生成记录
        Boolean flag = threadLocal.get();

        // 创建保存记录的请求对象
        AutoCodeRecordSaveReqVO record = new AutoCodeRecordSaveReqVO();
        record.setRuleId(rule.getRuleId());
        record.setGenDate(DateUtil.format(LocalDateTime.now(), "yyyyMMddHHmmss"));
        record.setLastResult(autoCode);
        record.setLastSerialNo(Integer.parseInt(lastSerialNo));
        record.setLastInputChar(inputCharacter);

        if (flag != null && flag) {
            // 如果数据库中没有当前规则记录，则创建新记录
            // 首次生成，索引为 1
            record.setGenIndex(1);
            autoCodeRecordService.createAutoCodeRecord(record);
        } else {
            // 否则更新现有记录
            // 构建查询条件，只根据 ruleId 查询
            AutoCodeRecordSaveReqVO query = new AutoCodeRecordSaveReqVO();
            query.setRuleId(rule.getRuleId());
            List<AutoCodeRecordDO> results = autoCodeRecordService.list(query);

            // 如果查询到的结果为空，抛出异常
            Assert.notEmpty(results, "未查询到规则 [{}] 对应的生成记录", rule.getRuleCode());

            // 获取第一条记录
            AutoCodeRecordDO existingRecord = results.get(0);

            // 将 existingRecord 的 recordId 设置到更新对象中
            record.setRecordId(existingRecord.getRecordId());
            // 更新生成次数
            record.setGenIndex(existingRecord.getGenIndex() + 1);

            autoCodeRecordService.updateAutoCodeRecord(record);
        }
    }

}
