package cn.iocoder.yudao.module.report.service.goview.publish;

import cn.iocoder.yudao.module.report.dal.dataobject.goview.publish.GoViewPublishDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.project.GoViewProjectDO;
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

    /**
     * 校验发布状态及密码后获得公开预览项目。
     */
    GoViewProjectDO getPublishedProject(String code, String password);
}
