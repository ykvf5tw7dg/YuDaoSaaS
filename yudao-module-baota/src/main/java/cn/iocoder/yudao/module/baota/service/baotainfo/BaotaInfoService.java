package cn.iocoder.yudao.module.baota.service.baotainfo;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.baota.controller.admin.baotainfo.vo.*;
import cn.iocoder.yudao.module.baota.dal.dataobject.baotainfo.BaotaInfoDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 客户宝塔信息 Service 接口
 *
 * @author 芋道源码
 */
public interface BaotaInfoService {

    /**
     * 创建客户宝塔信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createInfo(@Valid BaotaInfoSaveReqVO createReqVO);

    /**
     * 更新客户宝塔信息
     *
     * @param updateReqVO 更新信息
     */
    void updateInfo(@Valid BaotaInfoSaveReqVO updateReqVO);

    /**
     * 删除客户宝塔信息
     *
     * @param id 编号
     */
    void deleteInfo(Long id);

    /**
    * 批量删除客户宝塔信息
    *
    * @param ids 编号
    */
    void deleteInfoListByIds(List<Long> ids);

    /**
     * 获得客户宝塔信息
     *
     * @param id 编号
     * @return 客户宝塔信息
     */
    BaotaInfoDO getInfo(Long id);

    /**
     * 获得客户宝塔信息分页
     *
     * @param pageReqVO 分页查询
     * @return 客户宝塔信息分页
     */
    PageResult<BaotaInfoDO> getInfoPage(BaotaInfoPageReqVO pageReqVO);

}
