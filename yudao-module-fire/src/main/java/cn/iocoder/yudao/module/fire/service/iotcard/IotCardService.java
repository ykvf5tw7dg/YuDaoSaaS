package cn.iocoder.yudao.module.fire.service.iotcard;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.fire.controller.admin.iotcard.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.iotcard.IotCardDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 物联网卡 Service 接口
 *
 * @author eli
 */
public interface IotCardService {

    /**
     * 创建物联网卡
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createIotCard(@Valid IotCardSaveReqVO createReqVO);

    /**
     * 更新物联网卡
     *
     * @param updateReqVO 更新信息
     */
    void updateIotCard(@Valid IotCardSaveReqVO updateReqVO);

    /**
     * 删除物联网卡
     *
     * @param id 编号
     */
    void deleteIotCard(Long id);

    /**
    * 批量删除物联网卡
    *
    * @param ids 编号
    */
    void deleteIotCardListByIds(List<Long> ids);

    /**
     * 获得物联网卡
     *
     * @param id 编号
     * @return 物联网卡
     */
    IotCardDO getIotCard(Long id);

    /**
     * 获得物联网卡分页
     *
     * @param pageReqVO 分页查询
     * @return 物联网卡分页
     */
    PageResult<IotCardDO> getIotCardPage(IotCardPageReqVO pageReqVO);

    /**
     * 获得物联网卡列表（按 id 批量查询，用于按勾选导出）
     *
     * @param ids 编号列表
     * @return 物联网卡列表
     */
    List<IotCardDO> getIotCardListByIds(List<Long> ids);

}