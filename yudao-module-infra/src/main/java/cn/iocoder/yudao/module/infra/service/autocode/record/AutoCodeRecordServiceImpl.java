package cn.iocoder.yudao.module.infra.service.autocode.record;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.record.AutoCodeRecordPageReqVO;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.record.AutoCodeRecordSaveReqVO;
import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodeRecordDO;
import cn.iocoder.yudao.module.infra.dal.mysql.autocode.AutoCodeRecordMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.infra.enums.ErrorCodeConstants.AUTO_CODE_RECORD_NOT_EXISTS;

/**
 * @Author gnomeshgh
 * @Date 2025/9/16
 */
@Service
@Validated
public class AutoCodeRecordServiceImpl implements AutoCodeRecordService
{

    @Resource
    private AutoCodeRecordMapper autoCodeRecordMapper;

    /**
     * 创建AutoCodeRecord记录并返回记录ID
     *
     * @param createReqVO 创建AutoCodeRecord所需的参数对象
     * @return 创建的AutoCodeRecord记录的ID
     */
    @Override
    public Long createAutoCodeRecord(AutoCodeRecordSaveReqVO createReqVO)
    {
        // 插入
        AutoCodeRecordDO autoCodeRecord = BeanUtils.toBean(createReqVO, AutoCodeRecordDO.class);
        autoCodeRecordMapper.insert(autoCodeRecord);
        // 返回
        return autoCodeRecord.getRecordId();
    }

    /**
     * 更新AutoCodeRecord记录
     *
     * @param updateReqVO 更新AutoCodeRecord所需的参数对象
     */
    @Override
    public void updateAutoCodeRecord(AutoCodeRecordSaveReqVO updateReqVO)
    {
        // 校验存在
        validateAutoCodeRecordExists(updateReqVO.getRecordId());
        // 更新
        AutoCodeRecordDO updateObj = BeanUtils.toBean(updateReqVO, AutoCodeRecordDO.class);
        autoCodeRecordMapper.updateById(updateObj);
    }

    /**
     * 删除指定的AutoCodeRecord记录
     *
     * @param recordId 要删除的AutoCodeRecord记录ID
     */
    @Override
    public void deleteAutoCodeRecord(Long recordId)
    {
        // 校验存在
        validateAutoCodeRecordExists(recordId);
        // 删除
        autoCodeRecordMapper.deleteById(recordId);
    }

    /**
     * 验证AutoCodeRecord是否存在
     *
     * @param recordId AutoCodeRecord的记录ID
     */
    private void validateAutoCodeRecordExists(Long recordId)
    {
        if (autoCodeRecordMapper.selectById(recordId) == null) {
            throw exception(AUTO_CODE_RECORD_NOT_EXISTS);
        }
    }

    /**
     * 根据记录ID查询AutoCodeRecordDO数据
     *
     * @param recordId 记录ID
     * @return 对应的AutoCodeRecordDO对象
     */
    @Override
    public AutoCodeRecordDO getAutoCodeRecord(Long recordId)
    {
        return autoCodeRecordMapper.selectById(recordId);
    }

    /**
     * 分页查询AutoCodeRecordDO数据
     *
     * @param pageReqVO 分页查询请求参数
     * @return 包含分页信息的AutoCodeRecordDO列表
     */
    @Override
    public PageResult<AutoCodeRecordDO> getAutoCodeRecordPage(AutoCodeRecordPageReqVO pageReqVO)
    {
        return autoCodeRecordMapper.selectPage(pageReqVO);
    }

    @Override
    public List<AutoCodeRecordDO> list(AutoCodeRecordSaveReqVO autoCodeRecordSaveReqVO)
    {
        return autoCodeRecordMapper.selectAutoCodeRecordList(autoCodeRecordSaveReqVO);
    }

}
