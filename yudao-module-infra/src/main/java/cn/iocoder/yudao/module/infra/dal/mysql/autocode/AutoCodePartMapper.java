package cn.iocoder.yudao.module.infra.dal.mysql.autocode;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.part.AutoCodePartPageReqVO;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.part.AutoCodePartSaveReqVO;
import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodePartDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Author gnomeshgh
 * @Date 2025/9/16
 */
@Mapper
public interface AutoCodePartMapper extends BaseMapperX<AutoCodePartDO>
{

    /**
     * 分页查询自动编码组成信息
     *
     * @param reqVO 分页查询请求参数对象
     * @return 分页查询结果
     */
    default PageResult<AutoCodePartDO> selectPage(AutoCodePartPageReqVO reqVO)
    {
        return selectPage(reqVO, new LambdaQueryWrapperX<AutoCodePartDO>()
                .eqIfPresent(AutoCodePartDO::getRuleId, reqVO.getRuleId())
                .likeIfPresent(AutoCodePartDO::getPartCode, reqVO.getPartCode())
                .likeIfPresent(AutoCodePartDO::getPartName, reqVO.getPartName())
                .betweenIfPresent(AutoCodePartDO::getCreateTime, reqVO.getCreateTime())
                .orderByAsc(AutoCodePartDO::getPartId));
    }

    /**
     * 根据规则ID查询自动编码组成列表
     *
     * @param autoCodePartDO 包含规则ID的自动编码组成查询条件对象
     * @return 自动编码组成列表
     */
    default List<AutoCodePartDO> selectAutoCodePartList(AutoCodePartDO autoCodePartDO)
    {
        return selectList(new LambdaQueryWrapperX<AutoCodePartDO>().eq(AutoCodePartDO::getRuleId, autoCodePartDO.getRuleId()));
    }

    /**
     * 根据编码查询自动编码组成信息
     *
     * @param partCode 编码
     * @return 符合条件的自动编码组成信息
     */
    default AutoCodePartDO selectByCode(String partCode)
    {
        return selectOne(new LambdaQueryWrapperX<AutoCodePartDO>().eq(AutoCodePartDO::getPartCode, partCode));
    }

    /**
     * 根据自动编码组成名称查询自动编码组成信息
     *
     * @param partName 自动编码组成名称
     * @return 符合条件的自动编码组成信息
     */
    default AutoCodePartDO selectByName(String partName)
    {
        return selectOne(new LambdaQueryWrapperX<AutoCodePartDO>().eq(AutoCodePartDO::getPartName, partName));
    }

    /**
     * 验证自动编码部件是否唯一
     *
     * @param reqVO 自动编码部件保存请求对象，包含规则ID、部件编码、部件名称和部件索引等信息
     * @return 如果查询到重复的自动编码部件，则返回该部件信息
     */
    default AutoCodePartDO validatePartUnique(AutoCodePartSaveReqVO reqVO)
    {
        return selectOne(new LambdaQueryWrapperX<AutoCodePartDO>()
                                 .eq(AutoCodePartDO::getRuleId, reqVO.getRuleId())
                                 .and(wrapper -> wrapper
                                         .eq(AutoCodePartDO::getPartCode, reqVO.getPartCode())
                                         .or()
                                         .eq(AutoCodePartDO::getPartName, reqVO.getPartName())
                                         .or()
                                         .eq(AutoCodePartDO::getPartIndex, reqVO.getPartIndex())));
    }
}
