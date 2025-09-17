package cn.iocoder.yudao.module.infra.framework.strategy.core;

import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodePartDO;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * @Author gnomeshgh
 * @Date 2025/9/16
 */
@Component
@Order(1)
public class PartTypeNowDateHandler implements PartTypeTemplate
{


    /**
     * 处理AutoCodePartDO对象并返回格式化后的日期字符串
     *
     * @param autoCodePartDO 包含日期格式信息的AutoCodePartDO对象
     * @return 格式化后的日期字符串
     */
    @Override
    public String partHandle(AutoCodePartDO autoCodePartDO)
    {
        String dateFormat = autoCodePartDO.getDateFormat();
        return DateTimeFormatter
                .ofPattern(dateFormat).format(LocalDateTime.now());
    }
}
