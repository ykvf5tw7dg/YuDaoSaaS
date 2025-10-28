package cn.iocoder.yudao.module.note.dal.mysql.publishconfig;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.note.dal.dataobject.publishconfig.PublishConfigDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.note.controller.admin.publishconfig.vo.*;

/**
 * 发布配置 Mapper
 *
 * @author 大红薯
 */
@Mapper
public interface PublishConfigMapper extends BaseMapperX<PublishConfigDO> {

    default PageResult<PublishConfigDO> selectPage(PublishConfigPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PublishConfigDO>()
                .likeIfPresent(PublishConfigDO::getName, reqVO.getName())
                .eqIfPresent(PublishConfigDO::getShopId, reqVO.getShopId())
                .eqIfPresent(PublishConfigDO::getScene, reqVO.getScene())
                .eqIfPresent(PublishConfigDO::getPublishMode, reqVO.getPublishMode())
                .eqIfPresent(PublishConfigDO::getPrompt, reqVO.getPrompt())
                .betweenIfPresent(PublishConfigDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PublishConfigDO::getId));
    }

}