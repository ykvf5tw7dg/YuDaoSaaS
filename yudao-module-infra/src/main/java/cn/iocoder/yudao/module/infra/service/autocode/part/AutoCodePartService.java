package cn.iocoder.yudao.module.infra.service.autocode.part;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.part.AutoCodePartPageReqVO;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.part.AutoCodePartSaveReqVO;
import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodePartDO;
import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodeRuleDO;
import org.springframework.lang.Nullable;

import javax.validation.Valid;
import java.util.List;

/**
 * @Author gnomeshgh
 * @Date 2025/9/16
 */
public interface AutoCodePartService
{

    /**
     * 创建编码生成规则组成
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAutoCodePart(@Valid AutoCodePartSaveReqVO createReqVO);

    /**
     * 更新编码生成规则组成
     *
     * @param updateReqVO 更新信息
     */
    void updateAutoCodePart(@Valid AutoCodePartSaveReqVO updateReqVO);

    /**
     * 删除编码生成规则组成
     *
     * @param partId 编号
     */
    void deleteAutoCodePart(Long partId);

    /**
     * 批量删除编码生成规则组成
     *
     * @param partIds 编号
     */
    void deleteAutoCodePartList(List<Long> partIds);

    /**
     * 获得编码生成规则组成
     *
     * @param partId 编号
     * @return 编码生成规则组成
     */
    AutoCodePartDO getAutoCodePart(Long partId);

    /**
     * 获得编码生成规则组成分页
     *
     * @param pageReqVO 分页查询
     * @return 编码生成规则组成分页
     */
    PageResult<AutoCodePartDO> getAutoCodePartPage(AutoCodePartPageReqVO pageReqVO);

    /**
     * 根据给定的AutoCodePartDO对象，查询并返回AutoCodePartDO的列表
     *
     * @param autoCodePartDO 用来查询AutoCodePartDO对象的条件
     * @return 返回AutoCodePartDO的列表
     */
    List<AutoCodePartDO> listPart(AutoCodePartDO autoCodePartDO);
}
