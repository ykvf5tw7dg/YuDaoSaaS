package cn.iocoder.yudao.module.report.service.goview.nav;

import cn.iocoder.yudao.module.report.controller.admin.goview.nav.vo.GoViewNavSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.nav.GoViewNavDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 导航菜单 Service 接口
 *
 * 提供导航菜单的 CRUD 操作，支持树形层级结构
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
public interface GoViewNavService {

    /**
     * 创建导航
     *
     * @param reqVO 导航信息（含父级 ID、名称、跳转地址等）
     * @return 新创建的导航编号
     */
    Long createNav(@Valid GoViewNavSaveReqVO reqVO);

    /**
     * 更新导航
     *
     * @param reqVO 导航更新信息（必须包含 id）
     */
    void updateNav(@Valid GoViewNavSaveReqVO reqVO);

    /**
     * 删除导航（逻辑删除）
     *
     * @param id 导航编号
     */
    void deleteNav(Long id);

    /**
     * 获得单个导航详情
     *
     * @param id 导航编号
     * @return 导航 DO，不存在时抛 GO_VIEW_NAV_NOT_EXISTS 异常
     */
    GoViewNavDO getNav(Long id);

    /**
     * 获得所有导航列表（树形结构）
     *
     * @return 导航 DO 列表
     */
    List<GoViewNavDO> getNavList();
}
