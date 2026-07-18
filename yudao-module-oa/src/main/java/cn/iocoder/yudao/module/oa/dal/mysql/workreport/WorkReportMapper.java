package cn.iocoder.yudao.module.oa.dal.mysql.workreport;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.oa.dal.dataobject.workreport.WorkReportDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.oa.controller.admin.workreport.vo.*;

/**
 * 工作汇报 Mapper
 *
 * @author gnomeshgh
 */
@Mapper
public interface WorkReportMapper extends BaseMapperX<WorkReportDO> {

    default PageResult<WorkReportDO> selectPage(WorkReportPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<WorkReportDO>()
                .likeIfPresent(WorkReportDO::getTitle, reqVO.getTitle())
                .eqIfPresent(WorkReportDO::getReportType, reqVO.getReportType())
                .eqIfPresent(WorkReportDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(WorkReportDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(WorkReportDO::getId));
    }

}
