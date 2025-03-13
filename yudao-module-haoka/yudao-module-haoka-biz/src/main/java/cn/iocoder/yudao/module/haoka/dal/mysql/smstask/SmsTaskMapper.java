package cn.iocoder.yudao.module.haoka.dal.mysql.smstask;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.haoka.dal.dataobject.smstask.SmsTaskDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.haoka.controller.admin.smstask.vo.*;

/**
 * 短信任务 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface SmsTaskMapper extends BaseMapperX<SmsTaskDO> {

    default PageResult<SmsTaskDO> selectPage(SmsTaskPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SmsTaskDO>()
                .likeIfPresent(SmsTaskDO::getName, reqVO.getName())
                .eqIfPresent(SmsTaskDO::getOrderStatus, reqVO.getOrderStatus())
                .eqIfPresent(SmsTaskDO::getOrderSourceList, reqVO.getOrderSourceList())
                .eqIfPresent(SmsTaskDO::getOrderOnSaleProductList, reqVO.getOrderOnSaleProductList())
                .eqIfPresent(SmsTaskDO::getCallStatus, reqVO.getCallStatus())
                .betweenIfPresent(SmsTaskDO::getSendTime, reqVO.getSendTime())
                .eqIfPresent(SmsTaskDO::getSmsChannelId, reqVO.getSmsChannelId())
                .eqIfPresent(SmsTaskDO::getSmsType, reqVO.getSmsType())
                .eqIfPresent(SmsTaskDO::getSmsTemplateCode, reqVO.getSmsTemplateCode())
                .eqIfPresent(SmsTaskDO::getTestPhone, reqVO.getTestPhone())
                .orderByDesc(SmsTaskDO::getId));
    }

}
