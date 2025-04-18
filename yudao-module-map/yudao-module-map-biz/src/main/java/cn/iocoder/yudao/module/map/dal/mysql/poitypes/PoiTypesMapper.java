package cn.iocoder.yudao.module.map.dal.mysql.poitypes;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.map.dal.dataobject.poitypes.PoiTypesDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.map.controller.admin.poitypes.vo.*;

/**
 * POI类型 Mapper
 *
 * @author 安
 */
@Mapper
public interface PoiTypesMapper extends BaseMapperX<PoiTypesDO> {

    default PageResult<PoiTypesDO> selectPage(PoiTypesPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PoiTypesDO>()
                .eqIfPresent(PoiTypesDO::getDescription, reqVO.getDescription())
                .eqIfPresent(PoiTypesDO::getNewType, reqVO.getNewType())
                .likeIfPresent(PoiTypesDO::getBigCategoryCn, reqVO.getBigCategoryCn())
                .likeIfPresent(PoiTypesDO::getMidCategoryCn, reqVO.getMidCategoryCn())
                .likeIfPresent(PoiTypesDO::getSubCategoryCn, reqVO.getSubCategoryCn())
                .likeIfPresent(PoiTypesDO::getBigCategoryEn, reqVO.getBigCategoryEn())
                .likeIfPresent(PoiTypesDO::getMidCategoryEn, reqVO.getMidCategoryEn())
                .likeIfPresent(PoiTypesDO::getSubCategoryEn, reqVO.getSubCategoryEn())
                .betweenIfPresent(PoiTypesDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(PoiTypesDO::getId));
    }

    // 根据分词查询的list结果，对每一个词进行CategoryCn字段的查询，返回NewType查询集合
    default List<PoiTypesDO> selectByWords(List<String> words) {
        LambdaQueryWrapperX<PoiTypesDO> pt = new LambdaQueryWrapperX<PoiTypesDO>();
        // 循环添加查询条件 用or语句
        boolean firstOr = true;
        for (String word : words) {
            if (firstOr) {
                pt.like(PoiTypesDO::getBigCategoryCn, word)
                        .or()
                        .like(PoiTypesDO::getMidCategoryCn, word)
                        .or()
                        .like(PoiTypesDO::getSubCategoryCn, word);
                firstOr = false;
            } else {
                pt.or().like(PoiTypesDO::getBigCategoryCn, word)
                        .or()
                        .like(PoiTypesDO::getMidCategoryCn, word)
                        .or()
                        .like(PoiTypesDO::getSubCategoryCn, word);
            }
        }
        return selectList(pt);
    }
}