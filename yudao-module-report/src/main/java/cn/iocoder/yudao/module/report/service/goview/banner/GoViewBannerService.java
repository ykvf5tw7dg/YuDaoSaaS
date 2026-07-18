package cn.iocoder.yudao.module.report.service.goview.banner;

import cn.iocoder.yudao.module.report.controller.admin.goview.banner.vo.GoViewBannerSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.banner.GoViewBannerDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 轮播配置 Service 接口
 *
 * 提供轮播配置的 CRUD 操作，用于管理首页大屏轮播展示
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
public interface GoViewBannerService {

    /**
     * 创建轮播
     *
     * @param reqVO 轮播信息（含名称、展示模式、大屏集合等）
     * @return 新创建的轮播编号
     */
    Long createBanner(@Valid GoViewBannerSaveReqVO reqVO);

    /**
     * 更新轮播
     *
     * @param reqVO 轮播更新信息（必须包含 id）
     */
    void updateBanner(@Valid GoViewBannerSaveReqVO reqVO);

    /**
     * 删除轮播（逻辑删除）
     *
     * @param id 轮播编号
     */
    void deleteBanner(Long id);

    /**
     * 获得单个轮播详情
     *
     * @param id 轮播编号
     * @return 轮播 DO，不存在时抛 GO_VIEW_BANNER_NOT_EXISTS 异常
     */
    GoViewBannerDO getBanner(Long id);

    /**
     * 获得所有轮播列表
     *
     * @return 轮播 DO 列表
     */
    List<GoViewBannerDO> getBannerList();
}
