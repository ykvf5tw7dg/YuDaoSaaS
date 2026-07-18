package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewPublishDO;

/**
 * GoView 发布 Service 接口
 *
 * @author 芋道源码
 */
public interface GoViewPublishService {

    /**
     * 通过短码获得发布记录
     */
    GoViewPublishDO getPublishByCode(String code);

    /**
     * 校验预览密码
     *
     * @param code     短码
     * @param password 密码
     * @return 是否校验通过
     */
    boolean verifyPassword(String code, String password);
}
