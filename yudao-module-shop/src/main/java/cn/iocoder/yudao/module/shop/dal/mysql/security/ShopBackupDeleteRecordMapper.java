package cn.iocoder.yudao.module.shop.dal.mysql.security;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupDeleteRecordPageReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.security.ShopBackupDeleteRecordDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * Shop 备份删除记录 Mapper。
 */
@Mapper
public interface ShopBackupDeleteRecordMapper extends BaseMapperX<ShopBackupDeleteRecordDO> {

    default PageResult<ShopBackupDeleteRecordDO> selectPage(ShopBackupDeleteRecordPageReqVO reqVO) {
        return selectVisiblePage(reqVO, null);
    }

    default PageResult<ShopBackupDeleteRecordDO> selectVisiblePage(ShopBackupDeleteRecordPageReqVO reqVO, Long tenantId) {
        LambdaQueryWrapperX<ShopBackupDeleteRecordDO> queryWrapper = new LambdaQueryWrapperX<ShopBackupDeleteRecordDO>()
                .eqIfPresent(ShopBackupDeleteRecordDO::getSource, reqVO.getSource());
        appendVisibleScope(queryWrapper, tenantId);
        queryWrapper.orderByDesc(ShopBackupDeleteRecordDO::getId);
        return selectPage(reqVO, queryWrapper);
    }

    private static void appendVisibleScope(LambdaQueryWrapperX<ShopBackupDeleteRecordDO> queryWrapper, Long tenantId) {
        if (tenantId == null) {
            return;
        }
        queryWrapper.eq(ShopBackupDeleteRecordDO::getTenantId, tenantId);
    }

}
