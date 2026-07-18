package cn.iocoder.yudao.module.report.service.goview.category;

import cn.iocoder.yudao.module.report.controller.admin.goview.category.vo.GoViewCategorySaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.category.GoViewCategoryDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 分类 Service 接口
 *
 * 提供分类的 CRUD 操作，按 module 字段区分分类场景（大屏分类、模板分类等）
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
public interface GoViewCategoryService {

    /**
     * 创建分类
     *
     * @param reqVO 分类信息（含模块、键值、名称等）
     * @return 新创建的分类编号
     */
    Long createCategory(@Valid GoViewCategorySaveReqVO reqVO);

    /**
     * 更新分类
     *
     * @param reqVO 分类更新信息（必须包含 id）
     */
    void updateCategory(@Valid GoViewCategorySaveReqVO reqVO);

    /**
     * 删除分类（逻辑删除）
     *
     * @param id 分类编号
     */
    void deleteCategory(Long id);

    /**
     * 获得单个分类详情
     *
     * @param id 分类编号
     * @return 分类 DO，不存在时抛 GO_VIEW_CATEGORY_NOT_EXISTS 异常
     */
    GoViewCategoryDO getCategory(Long id);

    /**
     * 获得所有分类列表
     *
     * @return 分类 DO 列表
     */
    List<GoViewCategoryDO> getCategoryList();
}
