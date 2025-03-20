package cn.iocoder.yudao.module.erp.controller.admin.classannotation;

import java.util.List;

/**
 * 判断值是否在枚举中需要实现此类
 * 实现该接口之后将数据放到集合中，方便校验时获取。
 */
public interface EnumValid {

    /**
     * 保存用于验证的数据源
     * @return
     */
    List<String> validValues();
}
