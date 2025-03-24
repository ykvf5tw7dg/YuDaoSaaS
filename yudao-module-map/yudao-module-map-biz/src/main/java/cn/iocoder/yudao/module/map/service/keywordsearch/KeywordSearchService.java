package cn.iocoder.yudao.module.map.service.keywordsearch;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.map.controller.admin.keywordsearch.vo.*;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.KeywordSearchDO;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisBusinessDO;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisIndoorDO;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisNaviDO;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisPhotosDO;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 高德关键字搜索记录 Service 接口
 *
 * @author AN
 */
public interface KeywordSearchService {

    /**
     * 创建高德关键字搜索记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createKeywordSearch(@Valid KeywordSearchSaveReqVO createReqVO);

    /**
     * 更新高德关键字搜索记录
     *
     * @param updateReqVO 更新信息
     */
    void updateKeywordSearch(@Valid KeywordSearchSaveReqVO updateReqVO);

    /**
     * 删除高德关键字搜索记录
     *
     * @param id 编号
     */
    void deleteKeywordSearch(Long id);

    /**
     * 获得高德关键字搜索记录
     *
     * @param id 编号
     * @return 高德关键字搜索记录
     */
    KeywordSearchDO getKeywordSearch(Long id);

    /**
     * 获得高德关键字搜索记录分页
     *
     * @param pageReqVO 分页查询
     * @return 高德关键字搜索记录分页
     */
    PageResult<KeywordSearchDO> getKeywordSearchPage(KeywordSearchPageReqVO pageReqVO);

    // ==================== 子表（商业信息） ====================

    /**
     * 获得商业信息
     *
     * @param keySearchId 搜索记录ID
     * @return 商业信息
     */
    PoisBusinessDO getPoisBusinessByKeySearchId(Long keySearchId);

    // ==================== 子表（室内信息） ====================

    /**
     * 获得室内信息
     *
     * @param keySearchId 搜索记录ID
     * @return 室内信息
     */
    PoisIndoorDO getPoisIndoorByKeySearchId(Long keySearchId);

    // ==================== 子表（导航信息） ====================

    /**
     * 获得导航信息
     *
     * @param keySearchId 搜索记录ID
     * @return 导航信息
     */
    PoisNaviDO getPoisNaviByKeySearchId(Long keySearchId);

    // ==================== 子表（图片信息） ====================

    /**
     * 获得图片信息
     *
     * @param keySearchId 搜索记录ID
     * @return 图片信息
     */
    PoisPhotosDO getPoisPhotosByKeySearchId(Long keySearchId);

    // ==================== 子表（基础信息） ====================

    /**
     * 获得基础信息
     *
     * @param keySearchId 搜索记录ID
     * @return 基础信息
     */
    PoisDO getPoisByKeySearchId(Long keySearchId);

}