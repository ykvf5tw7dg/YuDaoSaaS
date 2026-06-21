package cn.iocoder.yudao.module.shop.dal.mysql.security;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupPageReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.security.ShopBackupRecordDO;
import cn.iocoder.yudao.module.shop.enums.security.ShopBackupSourceEnum;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Shop 备份记录 Mapper。
 */
@Mapper
public interface ShopBackupRecordMapper extends BaseMapperX<ShopBackupRecordDO> {

    /**
     * 分页查询备份记录。
     *
     * @param reqVO 备份分页查询条件
     * @return 备份分页
     */
    default PageResult<ShopBackupRecordDO> selectPage(ShopBackupPageReqVO reqVO) {
        return selectVisiblePage(reqVO, null);
    }

    default PageResult<ShopBackupRecordDO> selectVisiblePage(ShopBackupPageReqVO reqVO, Long tenantId) {
        Integer yearValue = null;
        Integer monthValue = null;
        if (reqVO.getMonth() != null && reqVO.getMonth().matches("\\d{4}-\\d{2}")) {
            yearValue = Integer.valueOf(reqVO.getMonth().substring(0, 4));
            monthValue = Integer.valueOf(reqVO.getMonth().substring(5, 7));
        }
        LambdaQueryWrapperX<ShopBackupRecordDO> queryWrapper = new LambdaQueryWrapperX<ShopBackupRecordDO>()
                .likeIfPresent(ShopBackupRecordDO::getFileName, reqVO.getFileName())
                .eqIfPresent(ShopBackupRecordDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ShopBackupRecordDO::getYearValue, yearValue)
                .eqIfPresent(ShopBackupRecordDO::getMonthValue, monthValue);
        appendVisibleScope(queryWrapper, tenantId);
        queryWrapper.orderByDesc(ShopBackupRecordDO::getId);
        return selectPage(reqVO, queryWrapper);
    }

    /**
     * 查询指定时间后的手动备份记录。
     *
     * @param beginTime 备份开始时间
     * @return 手动备份记录列表
     */
    default List<ShopBackupRecordDO> selectRecentManualList(LocalDateTime beginTime) {
        return selectList(new LambdaQueryWrapperX<ShopBackupRecordDO>()
                .eq(ShopBackupRecordDO::getSource, ShopBackupSourceEnum.MANUAL.getSource())
                .ge(ShopBackupRecordDO::getBackupTime, beginTime)
                .orderByDesc(ShopBackupRecordDO::getBackupTime));
    }

    /**
     * 按备份文件路径查询记录。
     *
     * @param filePath 备份文件路径
     * @return 备份记录
     */
    default ShopBackupRecordDO selectByFilePath(String filePath) {
        return selectByFilePathVisible(filePath, null);
    }

    default ShopBackupRecordDO selectByFilePathVisible(String filePath, Long tenantId) {
        LambdaQueryWrapperX<ShopBackupRecordDO> queryWrapper = new LambdaQueryWrapperX<ShopBackupRecordDO>()
                .eq(ShopBackupRecordDO::getFilePath, filePath);
        appendVisibleScope(queryWrapper, tenantId);
        queryWrapper.last("LIMIT 1");
        return selectOne(queryWrapper);
    }

    default ShopBackupRecordDO selectByFileIdentity(String fileName, Integer source, Integer yearValue, Integer monthValue) {
        return selectByFileIdentityVisible(fileName, source, yearValue, monthValue, null);
    }

    default ShopBackupRecordDO selectByFileIdentityVisible(String fileName, Integer source, Integer yearValue, Integer monthValue, Long tenantId) {
        LambdaQueryWrapperX<ShopBackupRecordDO> queryWrapper = new LambdaQueryWrapperX<ShopBackupRecordDO>()
                .eq(ShopBackupRecordDO::getFileName, fileName)
                .eq(ShopBackupRecordDO::getSource, source)
                .eq(ShopBackupRecordDO::getYearValue, yearValue)
                .eq(ShopBackupRecordDO::getMonthValue, monthValue);
        appendVisibleScope(queryWrapper, tenantId);
        queryWrapper.orderByDesc(ShopBackupRecordDO::getId).last("LIMIT 1");
        return selectOne(queryWrapper);
    }

    private static void appendVisibleScope(LambdaQueryWrapperX<ShopBackupRecordDO> queryWrapper, Long tenantId) {
        if (tenantId == null) {
            return;
        }
        queryWrapper.eq(ShopBackupRecordDO::getTenantId, tenantId);
    }

    /**
     * 查询可复用的同内容备份。
     *
     * @param contentHash 内容指纹
     * @param schemaVersion 数据库版本
     * @return 候选备份记录
     */
    default List<ShopBackupRecordDO> selectReusableByContentHash(String contentHash, String schemaVersion) {
        return selectList(new LambdaQueryWrapperX<ShopBackupRecordDO>()
                .eq(ShopBackupRecordDO::getContentHash, contentHash)
                .eq(ShopBackupRecordDO::getSchemaVersion, schemaVersion)
                .eq(ShopBackupRecordDO::getStatus, cn.iocoder.yudao.module.shop.enums.security.ShopSecurityTaskStatusEnum.SUCCESS.getStatus())
                .orderByDesc(ShopBackupRecordDO::getBackupTime));
    }

}
