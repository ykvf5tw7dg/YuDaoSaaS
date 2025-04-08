package cn.iocoder.yudao.module.map.service.pois;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.map.controller.app.lbs.vo.AppMapLbsReqVO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.map.controller.admin.pois.vo.*;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisDO;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisIndoorDO;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisBusinessDO;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisNaviDO;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisPhotosDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 高德POI基础信息 Service 接口
 *
 * @author 安
 */
public interface PoisService {

    /**
     * 创建高德POI基础信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPois(@Valid PoisSaveReqVO createReqVO);

    /**
     * 更新高德POI基础信息
     *
     * @param updateReqVO 更新信息
     */
    void updatePois(@Valid PoisSaveReqVO updateReqVO);

    /**
     * 删除高德POI基础信息
     *
     * @param id 编号
     */
    void deletePois(Long id);

    /**
     * 获得高德POI基础信息
     *
     * @param id 编号
     * @return 高德POI基础信息
     */
    PoisDO getPois(Long id);

    /**
     * 获得高德POI基础信息分页
     *
     * @param pageReqVO 分页查询
     * @return 高德POI基础信息分页
     */
    PageResult<PoisDO> getPoisPage(PoisPageReqVO pageReqVO);

    // ==================== 子表（高德POI室内信息） ====================

    /**
     * 获得高德POI室内信息
     *
     * @param poisId pois表ID
     * @return 高德POI室内信息
     */
    PoisIndoorDO getPoisIndoorByPoisId(Long poisId);

    // ==================== 子表（高德POI商业信息） ====================

    /**
     * 获得高德POI商业信息
     *
     * @param poisId pois表ID
     * @return 高德POI商业信息
     */
    PoisBusinessDO getPoisBusinessByPoisId(Long poisId);

    // ==================== 子表（高德POI导航信息） ====================

    /**
     * 获得高德POI导航信息
     *
     * @param poisId pois表ID
     * @return 高德POI导航信息
     */
    PoisNaviDO getPoisNaviByPoisId(Long poisId);

    // ==================== 子表（高德POI图片信息） ====================

    /**
     * 获得高德POI图片信息
     *
     * @param poisId pois表ID
     * @return 高德POI图片信息
     */
    PoisPhotosDO getPoisPhotosByPoisId(Long poisId);


    /**
     * 请求高德POI2.0接口获得地图数据
     *
     * @param pageReqVO 分页查询
     * @return 搜索记录分页
     */
    CommonResult<String> getPoiData(AppMapLbsReqVO pageReqVO);
}