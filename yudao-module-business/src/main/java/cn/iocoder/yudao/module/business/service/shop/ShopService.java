package cn.iocoder.yudao.module.business.service.shop;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.business.controller.admin.shop.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.shop.ShopDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 店铺信息 Service 接口
 *
 * @author 德鲁艾萌
 */
public interface ShopService {

    /**
     * 创建店铺信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createShop(@Valid ShopSaveReqVO createReqVO);

    /**
     * 更新店铺信息
     *
     * @param updateReqVO 更新信息
     */
    void updateShop(@Valid ShopSaveReqVO updateReqVO);

    /**
     * 删除店铺信息
     *
     * @param id 编号
     */
    void deleteShop(Long id);

    /**
    * 批量删除店铺信息
    *
    * @param ids 编号
    */
    void deleteShopListByIds(List<Long> ids);

    /**
     * 获得店铺信息
     *
     * @param id 编号
     * @return 店铺信息
     */
    ShopDO getShop(Long id);

    /**
     * 获得店铺信息分页
     *
     * @param pageReqVO 分页查询
     * @return 店铺信息分页
     */
    PageResult<ShopDO> getShopPage(ShopPageReqVO pageReqVO);

    
    /**
     * 获得火山引擎临时API密钥
     *
     * @return 火山引擎临时API密钥
     */
    String volcengineApiKey();

}