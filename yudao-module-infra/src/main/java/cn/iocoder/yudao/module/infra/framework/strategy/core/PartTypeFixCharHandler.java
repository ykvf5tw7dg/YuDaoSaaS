package cn.iocoder.yudao.module.infra.framework.strategy.core;

import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodePartDO;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * @Author gnomeshgh
 * @Date 2025/9/16
 */
@Component
@Order(2)
public class PartTypeFixCharHandler implements PartTypeTemplate
{

    /**
     * 对AutoCodePartDO对象进行处理并返回结果字符串
     *
     * @param autoCodePartDO AutoCodePartDO对象，包含需要处理的AutoCodePart的信息
     * @return 处理后的结果字符串
     */
    @Override
    public String partHandle(AutoCodePartDO autoCodePartDO)
    {
        return autoCodePartDO.getFixCharacter();
    }
}
