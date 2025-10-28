package cn.iocoder.yudao.module.note.service.publishconfig;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.note.controller.admin.publishconfig.vo.*;
import cn.iocoder.yudao.module.note.dal.dataobject.publishconfig.PublishConfigDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 发布配置 Service 接口
 *
 * @author 大红薯
 */
public interface PublishConfigService {

    /**
     * 创建发布配置
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPublishConfig(@Valid PublishConfigSaveReqVO createReqVO);

    /**
     * 更新发布配置
     *
     * @param updateReqVO 更新信息
     */
    void updatePublishConfig(@Valid PublishConfigSaveReqVO updateReqVO);

    /**
     * 删除发布配置
     *
     * @param id 编号
     */
    void deletePublishConfig(Long id);

    /**
    * 批量删除发布配置
    *
    * @param ids 编号
    */
    void deletePublishConfigListByIds(List<Long> ids);

    /**
     * 获得发布配置
     *
     * @param id 编号
     * @return 发布配置
     */
    PublishConfigDO getPublishConfig(Long id);

    /**
     * 获得发布配置分页
     *
     * @param pageReqVO 分页查询
     * @return 发布配置分页
     */
    PageResult<PublishConfigDO> getPublishConfigPage(PublishConfigPageReqVO pageReqVO);

}