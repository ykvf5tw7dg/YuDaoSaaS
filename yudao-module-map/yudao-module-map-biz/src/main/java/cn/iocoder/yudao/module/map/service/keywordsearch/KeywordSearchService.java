package cn.iocoder.yudao.module.map.service.keywordsearch;

import jakarta.validation.*;
import cn.iocoder.yudao.module.map.controller.admin.keywordsearch.vo.*;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.KeywordSearchDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 搜索记录 Service 接口
 *
 * @author AN
 */
public interface KeywordSearchService {

    /**
     * 创建搜索记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createKeywordSearch(@Valid KeywordSearchSaveReqVO createReqVO);

    /**
     * 更新搜索记录
     *
     * @param updateReqVO 更新信息
     */
    void updateKeywordSearch(@Valid KeywordSearchSaveReqVO updateReqVO);

    /**
     * 删除搜索记录
     *
     * @param id 编号
     */
    void deleteKeywordSearch(Long id);

    /**
     * 获得搜索记录
     *
     * @param id 编号
     * @return 搜索记录
     */
    KeywordSearchDO getKeywordSearch(Long id);

    /**
     * 获得搜索记录分页
     *
     * @param pageReqVO 分页查询
     * @return 搜索记录分页
     */
    PageResult<KeywordSearchDO> getKeywordSearchPage(KeywordSearchPageReqVO pageReqVO);

}