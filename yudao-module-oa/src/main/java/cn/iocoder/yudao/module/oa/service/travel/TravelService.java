package cn.iocoder.yudao.module.oa.service.travel;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.oa.controller.admin.travel.vo.*;
import cn.iocoder.yudao.module.oa.dal.dataobject.travel.TravelDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 出差管理 Service 接口
 *
 * @author gnomeshgh
 */
public interface TravelService {

    /**
     * 创建出差记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTravel(@Valid TravelSaveReqVO createReqVO);

    /**
     * 更新出差记录
     *
     * @param updateReqVO 更新信息
     */
    void updateTravel(@Valid TravelSaveReqVO updateReqVO);

    /**
     * 删除出差记录
     *
     * @param id 编号
     */
    void deleteTravel(Long id);

    /**
     * 批量删除出差记录
     *
     * @param ids 编号
     */
    void deleteTravelListByIds(List<Long> ids);

    /**
     * 获得出差记录
     *
     * @param id 编号
     * @return 出差记录
     */
    TravelDO getTravel(Long id);

    /**
     * 获得出差记录分页
     *
     * @param pageReqVO 分页查询
     * @return 出差记录分页
     */
    PageResult<TravelDO> getTravelPage(TravelPageReqVO pageReqVO);

    /**
     * 出发（状态改为出差中）
     *
     * @param id 编号
     */
    void startTravel(Long id);

    /**
     * 完成出差（状态改为已完成）
     *
     * @param id 编号
     */
    void completeTravel(Long id);

    /**
     * 取消出差（状态改为已取消）
     *
     * @param id 编号
     */
    void cancelTravel(Long id);

}
