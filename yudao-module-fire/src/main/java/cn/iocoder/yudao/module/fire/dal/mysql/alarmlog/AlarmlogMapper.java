package cn.iocoder.yudao.module.fire.dal.mysql.alarmlog;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.fire.dal.dataobject.alarmlog.AlarmlogDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.fire.controller.admin.alarmlog.vo.*;

/**
 * 报警日志 Mapper
 *
 * @author albert
 */
@Mapper
public interface AlarmlogMapper extends BaseMapperX<AlarmlogDO> {

    default PageResult<AlarmlogDO> selectPage(AlarmlogPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AlarmlogDO>()
                .eqIfPresent(AlarmlogDO::getTenantCode, reqVO.getTenantCode())
                .eqIfPresent(AlarmlogDO::getCompanyId, reqVO.getCompanyId())
                .likeIfPresent(AlarmlogDO::getCompanyName, reqVO.getCompanyName())
                .eqIfPresent(AlarmlogDO::getAlarmTypeName, reqVO.getAlarmTypeName())
                .betweenIfPresent(AlarmlogDO::getAlarmTime, reqVO.getAlarmTime())
                .eqIfPresent(AlarmlogDO::getAlarmStatus, reqVO.getAlarmStatus())
                .eqIfPresent(AlarmlogDO::getConfirmStatus, reqVO.getConfirmStatus())
                .orderByDesc(AlarmlogDO::getId));
    }

}