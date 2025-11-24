package cn.iocoder.yudao.module.system.dal.mysql.webhook;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.system.dal.dataobject.webhook.WebhookDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.system.controller.admin.webhook.vo.*;

/**
 * webhook Mapper
 *
 * @author 润扬精密
 */
@Mapper
public interface WebhookMapper extends BaseMapperX<WebhookDO> {

    default PageResult<WebhookDO> selectPage(WebhookPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<WebhookDO>()
                .likeIfPresent(WebhookDO::getBizName, reqVO.getBizName())
                .eqIfPresent(WebhookDO::getAccessToken, reqVO.getAccessToken())
                .eqIfPresent(WebhookDO::getSecret, reqVO.getSecret())
                .eqIfPresent(WebhookDO::getType, reqVO.getType())
                .eqIfPresent(WebhookDO::getStatus, reqVO.getStatus())
                .orderByDesc(WebhookDO::getId));
    }

}