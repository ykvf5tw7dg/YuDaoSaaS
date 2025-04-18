package cn.iocoder.yudao.module.map.service.poitypes;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.map.controller.admin.poitypes.vo.*;
import cn.iocoder.yudao.module.map.dal.dataobject.poitypes.PoiTypesDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * POI类型 Service 接口
 *
 * @author 安
 */
public interface PoiTypesService {

    /**
     * 创建POI类型
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPoiTypes(@Valid PoiTypesSaveReqVO createReqVO);

    /**
     * 更新POI类型
     *
     * @param updateReqVO 更新信息
     */
    void updatePoiTypes(@Valid PoiTypesSaveReqVO updateReqVO);

    /**
     * 删除POI类型
     *
     * @param id 编号
     */
    void deletePoiTypes(Long id);

    /**
     * 获得POI类型
     *
     * @param id 编号
     * @return POI类型
     */
    PoiTypesDO getPoiTypes(Long id);

    /**
     * 获得POI类型分页
     *
     * @param pageReqVO 分页查询
     * @return POI类型分页
     */
    PageResult<PoiTypesDO> getPoiTypesPage(PoiTypesPageReqVO pageReqVO);

}