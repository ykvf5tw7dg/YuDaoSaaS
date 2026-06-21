package cn.iocoder.yudao.module.shop.service.security;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopRestoreCreateReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopRestoreCreateRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopRestorePageReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.security.ShopRestoreRecordDO;

/**
 * Shop 数据恢复 Service 接口。
 */
public interface ShopRestoreService {

    /**
     * 创建数据恢复任务。
     *
     * @param createReqVO 恢复参数
     * @return 恢复结果
     */
    ShopRestoreCreateRespVO createRestore(ShopRestoreCreateReqVO createReqVO);

    /**
     * 验证备份文件密码，不创建备份或恢复记录。
     *
     * @param createReqVO 恢复参数
     */
    void validateRestorePassword(ShopRestoreCreateReqVO createReqVO);

    /**
     * 获取恢复分页。
     *
     * @param pageReqVO 分页查询参数
     * @return 恢复分页
     */
    PageResult<ShopRestoreRecordDO> getRestorePage(ShopRestorePageReqVO pageReqVO);

}
