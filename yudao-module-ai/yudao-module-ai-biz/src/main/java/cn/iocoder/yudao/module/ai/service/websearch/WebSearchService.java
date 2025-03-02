package cn.iocoder.yudao.module.ai.service.websearch;

import cn.iocoder.yudao.module.ai.service.websearch.vo.WebSearchRespVO;

import java.util.List;

/**
 * Web 搜索 Service 接口
 */
public interface WebSearchService {

    /**
     * bing 搜索
     *
     * @param query 搜索关键词
     * @param count 返回结果数量
     * @return 搜索结果列表
     */
    List<WebSearchRespVO> bingSearch(String query, Integer count);
    
    /**
     * Google 搜索
     *
     * @param query 搜索关键词
     * @param count 返回结果数量
     * @return 搜索结果列表
     */
    List<WebSearchRespVO> googleSearch(String query, Integer count);
}
