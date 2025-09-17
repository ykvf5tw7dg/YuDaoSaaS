package cn.iocoder.yudao.module.infra.framework.strategy.core;

import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodePartDO;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

/**
 * @Author gnomeshgh
 * @Date 2025/9/16
 */
@Component
@Order(0)
public class PartTypeInputCharHandler implements PartTypeTemplate
{

    /**
     * 处理编码规则组成部分
     *
     * @param autoCodePartDO 编码规则组成部分对象
     * @return 组成部分结果字符串
     */
    @Override
    public String partHandle(AutoCodePartDO autoCodePartDO)
    {
        String inputCharacter = autoCodePartDO.getInputCharacter();
        Assert.notNull(inputCharacter, "编码规则传入字符不能为空！");
        Assert.isTrue(inputCharacter.length() == autoCodePartDO.getPartLength(), "传入字符的长度错误，请联系管理员！");
        return inputCharacter;
    }
}
