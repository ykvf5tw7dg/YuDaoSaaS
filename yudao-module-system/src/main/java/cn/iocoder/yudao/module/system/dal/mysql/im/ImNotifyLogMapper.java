package cn.iocoder.yudao.module.system.dal.mysql.im;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.system.controller.admin.im.vo.log.ImNotifyLogPageReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.im.ImNotifyLogDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ImNotifyLogMapper extends BaseMapperX<ImNotifyLogDO> {

    default PageResult<ImNotifyLogDO> selectPage(ImNotifyLogPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ImNotifyLogDO>()
                .likeIfPresent(ImNotifyLogDO::getTemplateCode, reqVO.getTemplateCode())
                .eqIfPresent(ImNotifyLogDO::getPlatform, reqVO.getPlatform())
                .eqIfPresent(ImNotifyLogDO::getSendStatus, reqVO.getSendStatus())
                .eqIfPresent(ImNotifyLogDO::getWebhookId, reqVO.getWebhookId())
                .betweenIfPresent(ImNotifyLogDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ImNotifyLogDO::getId));
    }

}
