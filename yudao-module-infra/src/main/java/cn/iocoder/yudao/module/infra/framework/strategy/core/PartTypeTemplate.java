package cn.iocoder.yudao.module.infra.framework.strategy.core;

import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodePartDO;

/**
 * @Author gnomeshgh
 * @Date 2025/9/16
 */
public interface PartTypeTemplate
{

    /**
     * 处理编码规则组成部分
     *
     * @param autoCodePartDO 编码规则组成部分对象
     * @return 组成部分处理后的结果字符串
     */
    String partHandle(AutoCodePartDO autoCodePartDO);
}
