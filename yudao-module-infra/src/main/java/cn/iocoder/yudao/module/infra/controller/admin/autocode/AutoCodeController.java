package cn.iocoder.yudao.module.infra.controller.admin.autocode;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.infra.framework.strategy.core.AutoCodeUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @Author gnomeshgh
 * @Date 2025/9/15
 */
@Tag(name = "INFRA后台 - 自动生成编码")
@RestController
@RequestMapping("/infra/auto-code")
@Validated
public class AutoCodeController
{

    @Resource
    private AutoCodeUtil autoCodeUtil;

    /**
     * 获取自动生成的编号
     *
     * @param ruleCode       规则代码
     * @param inputCharacter 输入字符，可选参数
     * @return 生成的编号字符串
     */
    @GetMapping(value = {"/get/{ruleCode}/{inputCharacter}", "/get/{ruleCode}"})
    @Operation(summary = "获取自动生成的编号")
    public CommonResult<String> getAutoCode(@PathVariable String ruleCode, @PathVariable(required = false) String inputCharacter)
    {
        String s = autoCodeUtil.genSerialCode(ruleCode, inputCharacter);
        System.out.println(s);
        return CommonResult.success(s);
    }
}

