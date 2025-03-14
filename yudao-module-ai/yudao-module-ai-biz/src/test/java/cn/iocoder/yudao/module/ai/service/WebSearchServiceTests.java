package cn.iocoder.yudao.module.ai.service;

import cn.iocoder.yudao.module.ai.service.websearch.WebSearchServiceImpl;
import cn.iocoder.yudao.module.ai.service.websearch.vo.AiWebSearchRespVO;
import com.alibaba.fastjson.JSON;
import com.google.common.collect.Lists;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

/**
 * 网络搜索服务测试类
 * 用于测试网页爬取和谷歌搜索功能
 */
public class WebSearchServiceTests {

    /**
     * 测试网页爬取功能
     * 爬取指定URL的网页内容并打印结果
     */
    @Test
    public void webCrawlerTest() {
        // 创建网络搜索服务实例
        WebSearchServiceImpl webSearchService = new WebSearchServiceImpl();
        // 调用网页爬取方法，获取长沙天气页面内容
        Map<String, String> webCrawlerRes = webSearchService.webCrawler(
                Lists.newArrayList("https://tianqi.eastday.com/changsha/40/"));
        // 遍历并打印爬取结果
        for (Map.Entry<String, String> entry : webCrawlerRes.entrySet()) {
            System.err.println(entry.getValue());
        }
    }

    /**
     * 测试谷歌搜索功能
     * 搜索指定关键词，获取搜索结果并爬取对应网页内容
     */
    @Test
    public void googleSearchTest() {
        // 创建网络搜索服务实例
        WebSearchServiceImpl webSearchService = new WebSearchServiceImpl();
        // 调用谷歌搜索方法，搜索"长沙今天天气"，限制返回6条结果
        List<AiWebSearchRespVO> webSearchRespList = webSearchService.googleSearch("长沙今天天气", 6);

        // 从搜索结果中提取URL，并爬取对应网页内容
        Map<String, String> webCrawlerRespMap
                = webSearchService.webCrawler(webSearchRespList.stream().map(AiWebSearchRespVO::getUrl).toList());

        // 打印搜索结果
        for (AiWebSearchRespVO webSearchRespVO : webSearchRespList) {
            System.err.println(JSON.toJSONString(webSearchRespVO));
        }

        // 打印爬取的网页内容
        for (Map.Entry<String, String> entry : webCrawlerRespMap.entrySet()) {
            System.err.println("url:" + entry.getKey());
            System.err.println("value" + entry.getValue());
        }
    }
}
