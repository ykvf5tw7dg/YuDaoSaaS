package cn.iocoder.yudao.module.shop.service.security;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupCreateReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupDeleteRecordPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupFilePageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupFileRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupModuleRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.security.vo.ShopBackupPageReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.security.ShopBackupDeleteRecordDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.security.ShopBackupRecordDO;

import java.nio.file.Path;
import java.util.List;

/**
 * Shop 数据备份 Service 接口。
 */
public interface ShopBackupService {

    /**
     * 创建手动备份。
     *
     * @param createReqVO 备份参数
     * @return 备份记录编号
     */
    Long createBackup(ShopBackupCreateReqVO createReqVO);

    /**
     * 创建定时自动备份。
     *
     * @param remark 备注
     * @return 备份记录编号
     */
    Long createAutoBackup(String remark);

    /**
     * 创建恢复前自动备份。
     *
     * @param remark 备注
     * @return 备份记录编号
     */
    Long createBeforeRestoreBackup(String remark);

    /**
     * 创建或复用恢复前自动备份。
     *
     * @param remark 备注
     * @return 恢复前备份结果
     */
    BeforeRestoreBackupResult createBeforeRestoreBackupWithResult(String remark);

    /**
     * 鍒涘缓鎴栧鐢ㄦ仮澶嶅墠鑷姩澶囦唤銆?
     *
     * @param remark 澶囨敞
     * @param backupScope 澶囦唤鑼冨洿
     * @param moduleKeys 澶囦唤妯″潡
     * @return 鎭㈠鍓嶅浠界粨鏋?
     */
    BeforeRestoreBackupResult createBeforeRestoreBackupWithResult(String remark, String backupScope, List<String> moduleKeys);

    /**
     * 删除恢复失败时临时创建的恢复前备份。
     *
     * @param id 备份记录编号
     */
    void deleteBeforeRestoreBackup(Long id);

    /**
     * 删除备份记录和备份文件。
     *
     * @param id 备份记录编号
     */
    void deleteBackup(Long id);

    /**
     * 批量删除备份记录和备份文件。
     *
     * @param ids 备份记录编号列表
     */
    void deleteBackupList(List<Long> ids);

    /**
     * 删除备份文件列表中的真实文件，不删除备份记录。
     *
     * @param filePath 备份文件路径
     */
    void deleteBackupFile(String filePath);

    /**
     * 获取备份分页。
     *
     * @param pageReqVO 分页查询参数
     * @return 备份分页
     */
    PageResult<ShopBackupRecordDO> getBackupPage(ShopBackupPageReqVO pageReqVO);

    /**
     * 获取备份清理记录分页。
     *
     * @param pageReqVO 分页查询参数
     * @return 清理记录分页
     */
    PageResult<ShopBackupDeleteRecordDO> getBackupDeleteRecordPage(ShopBackupDeleteRecordPageReqVO pageReqVO);

    /**
     * 获取备份目录下的文件分页。
     *
     * @param pageReqVO 文件分页查询参数
     * @return 备份文件分页
     */
    PageResult<ShopBackupFileRespVO> getBackupFilePage(ShopBackupFilePageReqVO pageReqVO);

    /**
     * 鑾峰彇澶囦唤鎭㈠妯″潡娓呭崟銆?
     *
     * @return 妯″潡娓呭崟
     */
    List<ShopBackupModuleRespVO> getBackupModules();

    /**
     * 根据用户提交的文件路径解析备份根目录内真实存在的备份文件。
     *
     * @param filePath 备份文件路径
     * @return 备份文件路径
     */
    Path resolveExistingBackupFile(String filePath);

    /**
     * 根据备份文件路径查询备份记录。
     *
     * @param filePath 备份文件路径
     * @return 备份记录
     */
    ShopBackupRecordDO getBackupByFilePath(String filePath);

    /**
     * 获取当前 Shop 数据库版本。
     *
     * @return 当前数据库版本
     */
    String getCurrentSchemaVersion();

    /**
     * 获取备份根目录。
     *
     * @return 备份根目录
     */
    Path getBackupRootDir();

    /**
     * 清理超过保留月份的备份文件。
     *
     * @param retentionMonths 保留月份；为空时读取 Shop 配置
     * @return 实际删除文件数量
     */
    int cleanupExpiredBackupFiles(Integer retentionMonths);

    /**
     * 获取备份记录。
     *
     * @param id 备份记录编号
     * @return 备份记录
     */
    ShopBackupRecordDO getBackup(Long id);

    /**
     * 恢复前备份结果。
     *
     * @param id 备份记录编号
     * @param reused 是否复用已有同内容备份文件
     * @param fileName 备份文件名称
     */
    record BeforeRestoreBackupResult(Long id, Boolean reused, String fileName) {
    }

}
