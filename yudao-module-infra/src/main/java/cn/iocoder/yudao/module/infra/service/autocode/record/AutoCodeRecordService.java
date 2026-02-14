package cn.iocoder.yudao.module.infra.service.autocode.record;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.record.AutoCodeRecordPageReqVO;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.record.AutoCodeRecordSaveReqVO;
import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodeRecordDO;

import javax.validation.Valid;
import java.util.List;

/**
 * @Author gnomeshgh
 * @Date 2025/9/16
 */
public interface AutoCodeRecordService
{

    /**
     * 创建编码生成记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAutoCodeRecord(@Valid AutoCodeRecordSaveReqVO createReqVO);

    /**
     * 更新编码生成记录
     *
     * @param updateReqVO 更新信息
     */
    void updateAutoCodeRecord(@Valid AutoCodeRecordSaveReqVO updateReqVO);

    /**
     * 删除编码生成记录
     *
     * @param recordId 编号
     */
    void deleteAutoCodeRecord(Long recordId);

    /**
     * 获得编码生成记录
     *
     * @param recordId 编号
     * @return 编码生成记录
     */
    AutoCodeRecordDO getAutoCodeRecord(Long recordId);

    /**
     * 获得编码生成记录分页
     *
     * @param pageReqVO 分页查询
     * @return 编码生成记录分页
     */
    PageResult<AutoCodeRecordDO> getAutoCodeRecordPage(AutoCodeRecordPageReqVO pageReqVO);

    /**
     * 查询并返回AutoCodeRecordDO对象的列表
     *
     * @param autoCodeRecordSaveReqVO 编码记录保存请求对象
     * @return AutoCodeRecordDO对象的列表
     */
    List<AutoCodeRecordDO> list(AutoCodeRecordSaveReqVO autoCodeRecordSaveReqVO);
}
