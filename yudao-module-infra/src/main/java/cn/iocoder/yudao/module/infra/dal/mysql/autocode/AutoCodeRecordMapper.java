package cn.iocoder.yudao.module.infra.dal.mysql.autocode;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.record.AutoCodeRecordPageReqVO;
import cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.record.AutoCodeRecordSaveReqVO;
import cn.iocoder.yudao.module.infra.dal.dataobject.autocode.AutoCodeRecordDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Author gnomeshgh
 * @Date 2025/9/16
 */
@Mapper
public interface AutoCodeRecordMapper extends BaseMapperX<AutoCodeRecordDO>
{

    /**
     * 分页查询AutoCodeRecordDO数据
     *
     * @param reqVO 分页查询请求参数
     * @return AutoCodeRecordDO的分页结果
     */
    default PageResult<AutoCodeRecordDO> selectPage(AutoCodeRecordPageReqVO reqVO)
    {
        return selectPage(reqVO, new LambdaQueryWrapperX<AutoCodeRecordDO>()
                .betweenIfPresent(AutoCodeRecordDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(AutoCodeRecordDO::getRecordId));
    }

    /**
     * 查询符合条件的AutoCodeRecordDO对象列表
     *
     * @param reqVO 编码记录保存请求对象
     * @return 符合条件的AutoCodeRecordDO对象列表
     */
    default List<AutoCodeRecordDO> selectAutoCodeRecordList(AutoCodeRecordSaveReqVO reqVO)
    {
        return selectList(new LambdaQueryWrapperX<AutoCodeRecordDO>()
                                  .eq(AutoCodeRecordDO::getRuleId, reqVO.getRuleId())
                                  .orderByDesc(AutoCodeRecordDO::getGenDate));
    }


}
