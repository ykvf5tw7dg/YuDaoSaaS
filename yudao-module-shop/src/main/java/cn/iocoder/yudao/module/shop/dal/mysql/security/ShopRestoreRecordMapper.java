package cn.iocoder.yudao.module.shop.dal.mysql.security;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopRestorePageReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.security.ShopRestoreRecordDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * Shop 数据恢复记录 Mapper。
 */
@Mapper
public interface ShopRestoreRecordMapper extends BaseMapperX<ShopRestoreRecordDO> {

    /**
     * 分页查询恢复记录。
     *
     * @param reqVO 恢复分页查询条件
     * @return 恢复分页
     */
    default PageResult<ShopRestoreRecordDO> selectPage(ShopRestorePageReqVO reqVO) {
        return selectVisiblePage(reqVO, null);
    }

    default PageResult<ShopRestoreRecordDO> selectVisiblePage(ShopRestorePageReqVO reqVO, Long tenantId) {
        LambdaQueryWrapperX<ShopRestoreRecordDO> queryWrapper = new LambdaQueryWrapperX<ShopRestoreRecordDO>()
                .eqIfPresent(ShopRestoreRecordDO::getBackupRecordId, reqVO.getBackupRecordId())
                .eqIfPresent(ShopRestoreRecordDO::getStatus, reqVO.getStatus());
        if (tenantId != null) {
            queryWrapper.eq(ShopRestoreRecordDO::getTenantId, tenantId);
        }
        queryWrapper.orderByDesc(ShopRestoreRecordDO::getId);
        return selectPage(reqVO, queryWrapper);
    }

}
