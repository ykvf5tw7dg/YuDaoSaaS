package cn.iocoder.yudao.module.ai.service;

import cn.iocoder.yudao.module.ai.service.websearch.WebSearchServiceImpl;
import com.google.common.collect.Lists;
import org.junit.jupiter.api.Test;

import java.util.Map;

public class WebSearchServiceTests {

    @Test
    public void webCrawlerTest() {
        WebSearchServiceImpl webSearchService = new WebSearchServiceImpl();
        Map<String, String> webCrawlerRes = webSearchService.webCrawler(
                Lists.newArrayList("https://tianqi.eastday.com/changsha/40/"));

        for (Map.Entry<String, String> entry : webCrawlerRes.entrySet()) {
            System.err.println(entry.getValue());
        }
    }
}
