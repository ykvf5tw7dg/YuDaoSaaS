package cn.iocoder.yudao.module.oa.dal.mysql.document;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.oa.dal.dataobject.document.DocumentDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.oa.controller.admin.document.vo.*;

/**
 * 公文 Mapper
 *
 * @author gnomeshgh
 */
@Mapper
public interface DocumentMapper extends BaseMapperX<DocumentDO> {

    default PageResult<DocumentDO> selectPage(DocumentPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DocumentDO>()
                .likeIfPresent(DocumentDO::getTitle, reqVO.getTitle())
                .likeIfPresent(DocumentDO::getDocNumber, reqVO.getDocNumber())
                .eqIfPresent(DocumentDO::getDocType, reqVO.getDocType())
                .eqIfPresent(DocumentDO::getSecurityLevel, reqVO.getSecurityLevel())
                .eqIfPresent(DocumentDO::getUrgency, reqVO.getUrgency())
                .eqIfPresent(DocumentDO::getStatus, reqVO.getStatus())
                .likeIfPresent(DocumentDO::getTags, reqVO.getTags())
                .betweenIfPresent(DocumentDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(DocumentDO::getId));
    }

}
