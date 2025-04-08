package cn.iocoder.yudao.module.map.controller.app.lbs;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.ratelimiter.core.annotation.RateLimiter;
import cn.iocoder.yudao.framework.ratelimiter.core.keyresolver.impl.ClientIpRateLimiterKeyResolver;
import cn.iocoder.yudao.module.map.controller.app.lbs.vo.AppMapLbsReqVO;
import cn.iocoder.yudao.module.map.controller.admin.keywordsearch.vo.KeywordSearchRespVO;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.KeywordSearchDO;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisDO;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisIndoorDO;
import cn.iocoder.yudao.module.map.service.keywordsearch.KeywordSearchService;
import cn.iocoder.yudao.module.map.service.pois.PoisService;
import com.hankcs.hanlp.HanLP;
import com.hankcs.hanlp.seg.common.Term;
import com.hankcs.hanlp.tokenizer.NLPTokenizer;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.TimeUnit;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "地图 App - 地图服务")
@RestController
@RequestMapping("/map/lbs")
@Validated
public class AppLbsController {

    @Resource
    private KeywordSearchService kwService;

    @Resource
    private PoisService poisService;

    @GetMapping("/get-poi-types")
    @Operation(summary = "获取高德POI类型")
    public CommonResult<String> getGdPoiTypes() {
        return success("");
    }

    @GetMapping("/get-search-list")
    @Operation(summary = "获取查询数据列表")
    public CommonResult<String> getSearchList() {
        return success("");
    }

    /**
     * 请求高德POI2.0接口获得地图数据,限制每个IP每分钟10次请求
     *
     * @param pageReqVO 分页查询
     * @return 搜索记录分页
     */
    @GetMapping("/get-map-data")
    @RateLimiter(count = 10,keyResolver= ClientIpRateLimiterKeyResolver.class, timeUnit = TimeUnit.MINUTES)
    @Operation(summary = "请求高德POI2.0接口获得地图数据")
    public CommonResult<String> getMapData(@Valid AppMapLbsReqVO pageReqVO) {
        return poisService.getPoiData(pageReqVO);
    }

    @GetMapping("/test-hanlp")
    @Operation(summary = "测试hanlp分词")
    public void test() {
        List<Term> termList = NLPTokenizer.segment("中国科学院计算技术研究所的宗成庆教授正在教授自然语言处理课程");
        for (Term term : termList) {
            System.out.println(term.word + " " + term.nature);
        }
    }

}
