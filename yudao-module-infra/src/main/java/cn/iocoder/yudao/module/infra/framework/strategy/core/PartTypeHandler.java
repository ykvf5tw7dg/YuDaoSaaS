package cn.iocoder.yudao.module.infra.framework.strategy.core;

import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodePartDO;
import cn.iocoder.yudao.module.infra.enums.autocode.PartTypeEnum;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author gnomeshgh
 * @Date 2025/9/16
 */
@Component
public class PartTypeHandler
{

    @Resource
    List<PartTypeTemplate> partTypeTemplates;

    /**
     * 根据传入的AutoCodePartDO对象，选择并执行相应的处理逻辑
     *
     * @param autoCodePartDO AutoCodePartDO对象，包含需要处理的AutoCodePart的信息
     * @return 执行处理逻辑后返回的结果字符串
     */
    public String choiceExecute(AutoCodePartDO autoCodePartDO)
    {
        String partType = autoCodePartDO.getPartType();
        return partTypeTemplates.get(PartTypeEnum
                                             .getByCode(partType).getBeanIndex()).partHandle(autoCodePartDO);
    }
}
