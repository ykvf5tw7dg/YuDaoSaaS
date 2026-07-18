package cn.iocoder.yudao.module.report.service.goview.template;

import cn.iocoder.yudao.module.report.controller.admin.goview.template.vo.GoViewTemplateDataSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.template.GoViewTemplateDataDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 模板数据 Service 接口
 *
 * 提供模板关联的完整大屏配置数据（detail + component JSON）的 CRUD 操作
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
public interface GoViewTemplateDataService {

    /**
     * 创建模板数据
     *
     * @param reqVO 模板数据信息
     * @return 新创建的模板数据编号
     */
    Long createTemplateData(@Valid GoViewTemplateDataSaveReqVO reqVO);

    /**
     * 更新模板数据
     *
     * @param reqVO 模板数据更新信息（必须包含 id）
     */
    void updateTemplateData(@Valid GoViewTemplateDataSaveReqVO reqVO);

    /**
     * 删除模板数据（逻辑删除）
     *
     * @param id 模板数据编号
     */
    void deleteTemplateData(Long id);

    /**
     * 获得单个模板数据详情
     *
     * @param id 模板数据编号
     * @return 模板数据 DO，不存在时抛 GO_VIEW_TEMPLATE_DATA_NOT_EXISTS 异常
     */
    GoViewTemplateDataDO getTemplateData(Long id);

    /**
     * 获得指定模板的所有数据列表
     *
     * @param templateId 模板 ID
     * @return 该模板的数据 DO 列表
     */
    List<GoViewTemplateDataDO> getTemplateDataListByTemplateId(Long templateId);
}
