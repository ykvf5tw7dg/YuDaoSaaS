package cn.iocoder.yudao.module.business.dal.mysql.imageexpand;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.business.dal.dataobject.imageexpand.ImageExpandDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.business.controller.admin.imageexpand.vo.*;

/**
 * 图片扩展 Mapper
 *
 * @author 大红薯
 */
@Mapper
public interface ImageExpandMapper extends BaseMapperX<ImageExpandDO> {

    default PageResult<ImageExpandDO> selectPage(ImageExpandPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ImageExpandDO>()
                .eqIfPresent(ImageExpandDO::getInputs, reqVO.getInputs())
                .eqIfPresent(ImageExpandDO::getPrompt, reqVO.getPrompt())
                .eqIfPresent(ImageExpandDO::getOutputs, reqVO.getOutputs())
                .betweenIfPresent(ImageExpandDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ImageExpandDO::getId));
    }

}