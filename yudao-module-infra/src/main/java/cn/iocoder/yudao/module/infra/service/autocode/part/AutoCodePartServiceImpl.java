package cn.iocoder.yudao.module.infra.service.autocode.part;

import cn.iocoder.yudao.framework.common.constant.UserConstants;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.common.util.string.StringUtils;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.part.AutoCodePartPageReqVO;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.part.AutoCodePartSaveReqVO;
import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodePartDO;
import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodeRuleDO;
import cn.iocoder.yudao.module.infra.dal.mysql.autocode.AutoCodePartMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.infra.enums.ErrorCodeConstants.AUTO_CODE_PART_NOT_EXISTS;
import static cn.iocoder.yudao.module.infra.enums.ErrorCodeConstants.AUTO_CODE_PART_NOT_UNIQUE;

/**
 * @Author gnomeshgh
 * @Date 2025/9/16
 */
@Service
@Validated
public class AutoCodePartServiceImpl implements AutoCodePartService
{

    /**
     * 排序 ruleId > partIndex
     */
    private static final Comparator<AutoCodePartDO> COMPARATOR_ID_AND_INDEX = Comparator
            .comparing(AutoCodePartDO::getRuleId)
            .thenComparingInt(AutoCodePartDO::getPartIndex);

    @Resource
    private AutoCodePartMapper autoCodePartMapper;

    /**
     * 创建编码生成规则组成
     *
     * @param createReqVO 创建编码生成规则组成所需的请求参数对象
     * @return 创建成功的编码生成规则组成的ID
     */
    @Override
    public Long createAutoCodePart(AutoCodePartSaveReqVO createReqVO)
    {
        // 校验唯一性，直接检查是否存在重复的编码或名称
        if (UserConstants.NOT_UNIQUE.equals(validatePartUnique(createReqVO))) {
            throw exception(AUTO_CODE_PART_NOT_UNIQUE);
        }
        // 插入新记录
        AutoCodePartDO autoCodePart = BeanUtils.toBean(createReqVO, AutoCodePartDO.class);
        autoCodePartMapper.insert(autoCodePart);
        return autoCodePart.getPartId();
    }

    /**
     * 更新编码生成规则组成信息
     *
     * @param updateReqVO 更新请求参数对象
     */
    @Override
    public void updateAutoCodePart(AutoCodePartSaveReqVO updateReqVO)
    {
        // 校验唯一性，直接检查是否存在重复的编码或名称
        if (UserConstants.NOT_UNIQUE.equals(validatePartUnique(updateReqVO))) {
            throw exception(AUTO_CODE_PART_NOT_UNIQUE);
        }
        // 执行更新
        AutoCodePartDO updateObj = BeanUtils.toBean(updateReqVO, AutoCodePartDO.class);
        autoCodePartMapper.updateById(updateObj);
    }

    /**
     * 根据编码生成规则组成ID删除编码生成规则组成
     *
     * @param partId 编码生成规则组成ID
     */
    @Override
    public void deleteAutoCodePart(Long partId)
    {
        // 校验存在
        validateAutoCodePartExists(partId);
        // 删除
        autoCodePartMapper.deleteById(partId);
    }

    @Override
    public void deleteAutoCodePartList(List<Long> partIds)
    {
        autoCodePartMapper.deleteByIds(partIds);
    }

    /**
     * 根据编码生成规则组成ID获取编码生成规则组成对象
     *
     * @param partId 编码生成规则组成ID
     * @return 编码生成规则组成对象
     */
    @Override
    public AutoCodePartDO getAutoCodePart(Long partId)
    {
        return autoCodePartMapper.selectById(partId);
    }

    /**
     * 分页查询编码生成规则组成列表
     *
     * @param pageReqVO 分页查询请求参数对象
     * @return 分页查询结果
     */
    @Override
    public PageResult<AutoCodePartDO> getAutoCodePartPage(AutoCodePartPageReqVO pageReqVO)
    {
        return autoCodePartMapper.selectPage(pageReqVO);
    }

    /**
     * 查询自动编码部分列表
     *
     * @param autoCodePartDO 自动编码部分查询条件
     * @return 自动编码部分列表
     */
    @Override
    public List<AutoCodePartDO> listPart(AutoCodePartDO autoCodePartDO)
    {
        return autoCodePartMapper.selectAutoCodePartList(autoCodePartDO);
    }


    // =============================== 校验方法 ===============================


    /**
     * 校验编码和名称是否唯一
     *
     * @param reqVO 编码生成规则保存请求对象
     */
    private String validatePartUnique(AutoCodePartSaveReqVO reqVO)
    {
        // 校验编码是否唯一
        AutoCodePartDO part = autoCodePartMapper.validatePartUnique(reqVO);
        Long partId = StringUtils.isNull(reqVO.getPartId()) ? -1L : reqVO.getPartId();
        if (StringUtils.isNotNull(part) && partId.longValue() != part.getPartId().longValue()) {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /**
     * 验证编码生成规则组成是否存在
     *
     * @param partId 编码生成规则组成ID
     */
    private void validateAutoCodePartExists(Long partId)
    {
        if (autoCodePartMapper.selectById(partId) == null) {
            throw exception(AUTO_CODE_PART_NOT_EXISTS);
        }
    }

}
