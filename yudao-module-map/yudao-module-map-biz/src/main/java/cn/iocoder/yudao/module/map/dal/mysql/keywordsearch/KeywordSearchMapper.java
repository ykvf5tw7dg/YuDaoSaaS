package cn.iocoder.yudao.module.map.dal.mysql.keywordsearch;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.KeywordSearchDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.map.controller.admin.keywordsearch.vo.*;

/**
 * 高德关键字搜索记录 Mapper
 *
 * @author AN
 */
@Mapper
public interface KeywordSearchMapper extends BaseMapperX<KeywordSearchDO> {

    default PageResult<KeywordSearchDO> selectPage(KeywordSearchPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<KeywordSearchDO>()
                .eqIfPresent(KeywordSearchDO::getDescription, reqVO.getDescription())
                .eqIfPresent(KeywordSearchDO::getStatus, reqVO.getStatus())
                .eqIfPresent(KeywordSearchDO::getInfo, reqVO.getInfo())
                .eqIfPresent(KeywordSearchDO::getInfocode, reqVO.getInfocode())
                .eqIfPresent(KeywordSearchDO::getCount, reqVO.getCount())
                .likeIfPresent(KeywordSearchDO::getKeywords, reqVO.getKeywords())
                .eqIfPresent(KeywordSearchDO::getTypes, reqVO.getTypes())
                .eqIfPresent(KeywordSearchDO::getRegion, reqVO.getRegion())
                .eqIfPresent(KeywordSearchDO::getCityLimit, reqVO.getCityLimit())
                .eqIfPresent(KeywordSearchDO::getPageSize, reqVO.getPageSize())
                .eqIfPresent(KeywordSearchDO::getPageNum, reqVO.getPageNum())
                .betweenIfPresent(KeywordSearchDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(KeywordSearchDO::getId));
    }

}