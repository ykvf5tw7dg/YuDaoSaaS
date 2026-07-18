package cn.iocoder.yudao.module.report.service.goview.pushchannel;

import cn.iocoder.yudao.module.report.controller.admin.goview.pushchannel.vo.GoViewPushTemplateSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.pushchannel.GoViewPushTemplateDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 推送模板 Service 接口
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
public interface GoViewPushTemplateService {

    /**
     * 创建推送模板
     *
     * @param reqVO 推送模板信息
     * @return 新创建的推送模板编号
     */
    Long createPushTemplate(@Valid GoViewPushTemplateSaveReqVO reqVO);

    /**
     * 更新推送模板
     *
     * @param reqVO 推送模板更新信息（必须包含 id）
     */
    void updatePushTemplate(@Valid GoViewPushTemplateSaveReqVO reqVO);

    /**
     * 删除推送模板（逻辑删除）
     *
     * @param id 推送模板编号
     */
    void deletePushTemplate(Long id);

    /**
     * 获得单个推送模板详情
     *
     * @param id 推送模板编号
     * @return 推送模板 DO，不存在时抛 GO_VIEW_PUSH_TEMPLATE_NOT_EXISTS 异常
     */
    GoViewPushTemplateDO getPushTemplate(Long id);

    /**
     * 获得所有推送模板列表
     *
     * @return 推送模板 DO 列表
     */
    List<GoViewPushTemplateDO> getPushTemplateList();
}
