package cn.iocoder.yudao.module.haoka.dal.mysql.superiorapilog;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorapilog.SuperiorApiLogDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.*;

/**
 * 订单接口记录 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface SuperiorApiLogMapper extends BaseMapperX<SuperiorApiLogDO> {

    default PageResult<SuperiorApiLogDO> selectPage(SuperiorApiLogPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SuperiorApiLogDO>()
                .eqIfPresent(SuperiorApiLogDO::getHaokaSuperiorApiId, reqVO.getHaokaSuperiorApiId())
                .eqIfPresent(SuperiorApiLogDO::getHaokaOrderId, reqVO.getHaokaOrderId())
                .eqIfPresent(SuperiorApiLogDO::getHaokaProductId, reqVO.getHaokaProductId())
                .betweenIfPresent(SuperiorApiLogDO::getTime, reqVO.getTime())
                .eqIfPresent(SuperiorApiLogDO::getApiType, reqVO.getApiType())
                .eqIfPresent(SuperiorApiLogDO::getUrl, reqVO.getUrl())
                .eqIfPresent(SuperiorApiLogDO::getParam, reqVO.getParam())
                .eqIfPresent(SuperiorApiLogDO::getResponse, reqVO.getResponse())
                .eqIfPresent(SuperiorApiLogDO::getSuccess, reqVO.getSuccess())
                .eqIfPresent(SuperiorApiLogDO::getInnerNote, reqVO.getInnerNote())
                .eqIfPresent(SuperiorApiLogDO::getErrorInfo, reqVO.getErrorInfo())
                .eqIfPresent(SuperiorApiLogDO::getDeptId, reqVO.getDeptId())
                .betweenIfPresent(SuperiorApiLogDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SuperiorApiLogDO::getId));
    }

}
