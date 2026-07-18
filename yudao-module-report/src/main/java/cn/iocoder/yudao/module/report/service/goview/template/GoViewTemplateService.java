package cn.iocoder.yudao.module.report.service.goview.template;

import cn.iocoder.yudao.module.report.controller.admin.goview.template.vo.GoViewTemplateSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.template.GoViewTemplateDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 模板 Service 接口
 *
 * 提供大屏模板的 CRUD 操作，支持模板市场公开/私有管理
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
public interface GoViewTemplateService {

    /**
     * 创建模板
     *
     * @param reqVO 模板信息（含名称、类型、缩略图等）
     * @return 新创建的模板编号
     */
    Long createTemplate(@Valid GoViewTemplateSaveReqVO reqVO);

    /**
     * 更新模板
     *
     * @param reqVO 模板更新信息（必须包含 id）
     */
    void updateTemplate(@Valid GoViewTemplateSaveReqVO reqVO);

    /**
     * 删除模板（逻辑删除）
     *
     * @param id 模板编号
     */
    void deleteTemplate(Long id);

    /**
     * 获得单个模板详情
     *
     * @param id 模板编号
     * @return 模板 DO，不存在时抛 GO_VIEW_TEMPLATE_NOT_EXISTS 异常
     */
    GoViewTemplateDO getTemplate(Long id);

    /**
     * 获得所有模板列表
     *
     * @return 模板 DO 列表
     */
    List<GoViewTemplateDO> getTemplateList();
}
