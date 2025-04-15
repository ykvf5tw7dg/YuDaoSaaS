package cn.iocoder.yudao.module.map.service.pois;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.security.core.LoginUser;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.infra.api.config.ConfigApi;
import cn.iocoder.yudao.module.map.api.poirecord.MapPoiRecordApi;
import cn.iocoder.yudao.module.map.controller.app.lbs.vo.AppMapLbsReqVO;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.KeywordSearchDO;
import cn.iocoder.yudao.module.map.dal.dataobject.poitypes.PoiTypesDO;
import cn.iocoder.yudao.module.map.dal.mysql.keywordsearch.KeywordSearchMapper;
import cn.iocoder.yudao.module.map.dal.mysql.poitypes.PoiTypesMapper;
import cn.iocoder.yudao.module.map.mq.message.poirecord.PoiRecordMessage;
import cn.iocoder.yudao.module.map.mq.producer.poirecord.PoiRecordProducer;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hankcs.hanlp.HanLP;
import com.hankcs.hanlp.seg.common.Term;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.transaction.annotation.SpringTransactionAnnotationParser;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;

import cn.iocoder.yudao.module.map.controller.admin.pois.vo.*;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisDO;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisIndoorDO;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisBusinessDO;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisNaviDO;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisPhotosDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.map.dal.mysql.pois.PoisMapper;
import cn.iocoder.yudao.module.map.dal.mysql.pois.PoisIndoorMapper;
import cn.iocoder.yudao.module.map.dal.mysql.pois.PoisBusinessMapper;
import cn.iocoder.yudao.module.map.dal.mysql.pois.PoisNaviMapper;
import cn.iocoder.yudao.module.map.dal.mysql.pois.PoisPhotosMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.map.enums.ErrorCodeConstants.*;
import static cn.iocoder.yudao.module.map.enums.LogRecordConstants.*;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;


/**
 * 高德POI基础信息 Service 实现类
 *
 * @author 安
 */
@Service
@Validated
public class PoisServiceImpl implements PoisService, MapPoiRecordApi {

    @Resource
    private PoisMapper poisMapper;
    @Resource
    private PoisIndoorMapper poisIndoorMapper;
    @Resource
    private PoisBusinessMapper poisBusinessMapper;
    @Resource
    private PoisNaviMapper poisNaviMapper;
    @Resource
    private PoisPhotosMapper poisPhotosMapper;
    @Resource
    private PoiTypesMapper poiTypesMapper;
    @Resource
    private ConfigApi configApi;
    @Resource
    private PoiRecordProducer poiRecordProducer;
    @Resource
    private ObjectMapper objectMapper;
    @Resource
    private KeywordSearchMapper keywordSearchMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createPois(PoisSaveReqVO createReqVO) {
        // 插入
        PoisDO pois = BeanUtils.toBean(createReqVO, PoisDO.class);
        poisMapper.insert(pois);

        // 插入子表
        createPoisIndoor(pois.getId(), createReqVO.getPoisIndoor());
        createPoisBusiness(pois.getId(), createReqVO.getPoisBusiness());
        createPoisNavi(pois.getId(), createReqVO.getPoisNavi());
        createPoisPhotos(pois.getId(), createReqVO.getPoisPhotos());
        // 返回
        return pois.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updatePois(PoisSaveReqVO updateReqVO) {
        // 校验存在
        validatePoisExists(updateReqVO.getId());
        // 更新
        PoisDO updateObj = BeanUtils.toBean(updateReqVO, PoisDO.class);
        poisMapper.updateById(updateObj);

        // 更新子表
        updatePoisIndoor(updateReqVO.getId(), updateReqVO.getPoisIndoor());
        updatePoisBusiness(updateReqVO.getId(), updateReqVO.getPoisBusiness());
        updatePoisNavi(updateReqVO.getId(), updateReqVO.getPoisNavi());
        updatePoisPhotos(updateReqVO.getId(), updateReqVO.getPoisPhotos());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deletePois(Long id) {
        // 校验存在
        validatePoisExists(id);
        // 删除
        poisMapper.deleteById(id);

        // 删除子表
        deletePoisIndoorByPoisId(id);
        deletePoisBusinessByPoisId(id);
        deletePoisNaviByPoisId(id);
        deletePoisPhotosByPoisId(id);
    }

    private void validatePoisExists(Long id) {
        if (poisMapper.selectById(id) == null) {
            throw exception(POIS_NOT_EXISTS);
        }
    }

    @Override
    public PoisDO getPois(Long id) {
        return poisMapper.selectById(id);
    }

    @Override
    public PageResult<PoisDO> getPoisPage(PoisPageReqVO pageReqVO) {
        return poisMapper.selectPage(pageReqVO);
    }

    // ==================== 子表（高德POI室内信息） ====================

    @Override
    public PoisIndoorDO getPoisIndoorByPoisId(Long poisId) {
        return poisIndoorMapper.selectByPoisId(poisId);
    }

    private void createPoisIndoor(Long poisId, PoisIndoorDO poisIndoor) {
        if (poisIndoor == null) {
            return;
        }
        poisIndoor.setPoisId(poisId);
        poisIndoorMapper.insert(poisIndoor);
    }

    private void updatePoisIndoor(Long poisId, PoisIndoorDO poisIndoor) {
        if (poisIndoor == null) {
            return;
        }
        poisIndoor.setPoisId(poisId);
        poisIndoor.setUpdater(null).setUpdateTime(null); // 解决更新情况下：updateTime 不更新
        poisIndoorMapper.insertOrUpdate(poisIndoor);
    }

    private void deletePoisIndoorByPoisId(Long poisId) {
        poisIndoorMapper.deleteByPoisId(poisId);
    }

    // ==================== 子表（高德POI商业信息） ====================

    @Override
    public PoisBusinessDO getPoisBusinessByPoisId(Long poisId) {
        return poisBusinessMapper.selectByPoisId(poisId);
    }

    private void createPoisBusiness(Long poisId, PoisBusinessDO poisBusiness) {
        if (poisBusiness == null) {
            return;
        }
        poisBusiness.setPoisId(poisId);
        poisBusinessMapper.insert(poisBusiness);
    }

    private void updatePoisBusiness(Long poisId, PoisBusinessDO poisBusiness) {
        if (poisBusiness == null) {
            return;
        }
        poisBusiness.setPoisId(poisId);
        poisBusiness.setUpdater(null).setUpdateTime(null); // 解决更新情况下：updateTime 不更新
        poisBusinessMapper.insertOrUpdate(poisBusiness);
    }

    private void deletePoisBusinessByPoisId(Long poisId) {
        poisBusinessMapper.deleteByPoisId(poisId);
    }

    // ==================== 子表（高德POI导航信息） ====================

    @Override
    public PoisNaviDO getPoisNaviByPoisId(Long poisId) {
        return poisNaviMapper.selectByPoisId(poisId);
    }

    private void createPoisNavi(Long poisId, PoisNaviDO poisNavi) {
        if (poisNavi == null) {
            return;
        }
        poisNavi.setPoisId(poisId);
        poisNaviMapper.insert(poisNavi);
    }

    private void updatePoisNavi(Long poisId, PoisNaviDO poisNavi) {
        if (poisNavi == null) {
            return;
        }
        poisNavi.setPoisId(poisId);
        poisNavi.setUpdater(null).setUpdateTime(null); // 解决更新情况下：updateTime 不更新
        poisNaviMapper.insertOrUpdate(poisNavi);
    }

    private void deletePoisNaviByPoisId(Long poisId) {
        poisNaviMapper.deleteByPoisId(poisId);
    }

    // ==================== 子表（高德POI图片信息） ====================

    @Override
    public PoisPhotosDO getPoisPhotosByPoisId(Long poisId) {
        return poisPhotosMapper.selectByPoisId(poisId);
    }

    private void createPoisPhotos(Long poisId, PoisPhotosDO poisPhotos) {
        if (poisPhotos == null) {
            return;
        }
        poisPhotos.setPoisId(poisId);
        poisPhotosMapper.insert(poisPhotos);
    }

    private void updatePoisPhotos(Long poisId, PoisPhotosDO poisPhotos) {
        if (poisPhotos == null) {
            return;
        }
        poisPhotos.setPoisId(poisId);
        poisPhotos.setUpdater(null).setUpdateTime(null); // 解决更新情况下：updateTime 不更新
        poisPhotosMapper.insertOrUpdate(poisPhotos);
    }

    private void deletePoisPhotosByPoisId(Long poisId) {
        poisPhotosMapper.deleteByPoisId(poisId);
    }


    /**
     * 请求高德POI2.0接口获得地图数据
     *
     * @param pageReqVO 分页查询
     * @return 搜索记录分页
     */
    @Override
    @LogRecord(type = POI_DATA, subType = POI_DATA_REQUEST, success = POI_DATA_REQUEST_SUCCESS, bizNo = "{{#loginUser.getId}}")
    public CommonResult<String> getPoiData(AppMapLbsReqVO pageReqVO) {
        // 高德地图新POI搜索接口地址
        String apiUrl = "https://restapi.amap.com/v5/place/text";
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        if (loginUser != null) {
            LogRecordContext.putVariable("loginUser", loginUser);
        } else {
            throw exception(POI_REQUEST_NO_MEMBER);
        }
        // 高德地图 API Key
        String apiKey = configApi.getConfigValueByKey("gaode.lbs.key");
        if (apiKey == null) {
            throw exception(POIS_KEYS_EXISTS);
        }
        // 构建请求参数
        // keyword 或者 types 二选一必填
        Map<String, String> params = new HashMap<>();
        params.put("key", apiKey);

        String new_type_str = "";
        if (pageReqVO.getIsFocus() == 0) {
            // 非精准查找需要对输入的关键词进行分词处理，然后在数据库中查询是否归属于poi类型
            // 使用Hutool的分词工具进行分词处理
            List<Term> termList = HanLP.segment(pageReqVO.getKeywords());
            List<String> keywords = new ArrayList<>();
            for (Term term : termList) {
                keywords.add(term.word);
            }
            if (!keywords.isEmpty()) {
                List<PoiTypesDO> newtype = poiTypesMapper.selectByWords(keywords);
                if (!newtype.isEmpty()) {
                    // 使用字符'|'拼接newtype字段
                    new_type_str = newtype.stream()
                            .map(PoiTypesDO::getNewType)
                            .collect(Collectors.joining("|"));
                }
            }
            // 类型都不为空，使用类型进行模糊查询
            if (!new_type_str.isEmpty()) {
                params.put("types", new_type_str);
            } else {
                params.put("keywords", pageReqVO.getKeywords());
            }
        } else {
            // 精准模式，指定关键词查找
            if (pageReqVO.getKeywords() != null) {
                params.put("keywords", pageReqVO.getKeywords());
            }
        }
        // 城市限制
        if (pageReqVO.getRegion() != null) {
            // 仅召回 region 对应区域内数据
            params.put("region", pageReqVO.getRegion());
            // 指定城市数据召回限制
            params.put("city_limit", "true");
        }
        params.put("show_fields", "children,business,navi,indoor,photos");
        params.put("page_size", pageReqVO.getPageSize().toString());
        params.put("page_num", pageReqVO.getPageNo().toString());
        // 将参数拼接成查询字符串
        String queryString = params.entrySet().stream()
                .map(entry -> {
                    // 对参数的键和值进行 URL 编码
                    String encodedKey = java.net.URLEncoder.encode(entry.getKey(), java.nio.charset.StandardCharsets.UTF_8);
                    String encodedValue = java.net.URLEncoder.encode(entry.getValue(), java.nio.charset.StandardCharsets.UTF_8);
                    return encodedKey + "=" + encodedValue;
                })
                .collect(Collectors.joining("&"));
        //打印日志
//        System.out.println("请求参数：" + queryString);

        // 构建完整的请求 URL
        String fullUrl = apiUrl + "?" + queryString;

        // 创建 HttpClient 实例
        HttpClient client = HttpClient.newHttpClient();

        // 创建 HttpRequest 实例
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(fullUrl))
                .GET()
                .build();
        CommonResult<String> data = new CommonResult<>();
        try {
            // 发送请求并获取响应
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // 处理响应
            if (response.statusCode() == 200) {
                String responseBody = response.body();
                // TODO 添加消息队列，保存到json到对应数据库
                PoiRecordMessage message = new PoiRecordMessage();
                message.setTypes(new_type_str);
                message.setPoiData(responseBody);
                message.setKeywords(pageReqVO.getKeywords());
                message.setRegion(pageReqVO.getRegion());
                message.setCityLimit(true);
                message.setPoiData(responseBody);
                message.setPageNum(pageReqVO.getPageNo());
                message.setPageSize(25);
                poiRecordProducer.sendPoiRecordMessage(message);
//                System.out.println("响应体：" + responseBody);
                return data.setCode(POI_REQUEST_SUCCESS.getCode()).setData(responseBody);
            } else {
                // 处理请求失败的情况
                throw exception(POI_REQUEST_ERROR, response.statusCode());
            }
        } catch (IOException | InterruptedException e) {
            // 处理异常
            throw exception(POI_REQUEST_ERROR);
        }
    }


    /**
     * 处理高德POI2.0接口获得的地图数据
     *
     * @param message 消息
     */
//    @LogRecord(type = POI_DATA, subType = POI_DATA_SAVE, bizNo = "{{#loginUser.getId}}",
//            success = POI_DATA_SAVE_SUCCESS)
    @Override
    public void doCreate(PoiRecordMessage message) {
        LoginUser loginUser = SecurityFrameworkUtils.getLoginUser();
        if (loginUser != null) {
            LogRecordContext.putVariable("loginUser", loginUser);
        } else {
            throw exception(POI_SAVE_NO_MEMBER);
        }

        try {
            String poiData = message.getPoiData();
            // 简单去除多余的反斜杠
            poiData = poiData.replace("\\", "");
            System.out.println("接收数据：" + poiData);

            KeywordSearchDO keywordSearchDO = objectMapper.readValue(poiData, KeywordSearchDO.class);
            keywordSearchDO.setKeywords(message.getKeywords());
            keywordSearchDO.setRegion(message.getRegion());
            keywordSearchDO.setCityLimit(message.getCityLimit());
            keywordSearchDO.setTypes(message.getTypes());
            keywordSearchDO.setRegion(message.getRegion());
            keywordSearchDO.setPageSize(message.getPageSize());
            keywordSearchDO.setPageNum(message.getPageNum());
            keywordSearchMapper.insert(keywordSearchDO);
            // 在插入keywordSearch表后，继续将关联的POI数据进行转换并插入

            PoisTransVo maps = objectMapper.readValue(poiData, PoisTransVo.class);
            System.out.println("map:");
            System.out.println(maps);
            for (PoiTransSaveVO map : maps.getPois()) {
                System.out.println("PoiTransSaveVO:");
                System.out.println(map);
                PoisSaveReqVO poisSaveReqVO = BeanUtils.toBean(map, PoisSaveReqVO.class);
                System.out.println("poisSaveReqVO:");
                System.out.println(poisSaveReqVO);
                poisSaveReqVO.setPoisBusiness(map.getBusiness());
                poisSaveReqVO.setPoisIndoor(map.getIndoor());
                poisSaveReqVO.setPoisNavi(map.getNavi());
                poisSaveReqVO.setKeySearchId(keywordSearchDO.getId());
                PoisDO pois = BeanUtils.toBean(poisSaveReqVO, PoisDO.class);
                poisMapper.insert(pois);

                // 插入子表
                createPoisIndoor(pois.getId(), poisSaveReqVO.getPoisIndoor());
                createPoisBusiness(pois.getId(), poisSaveReqVO.getPoisBusiness());
                createPoisNavi(pois.getId(), poisSaveReqVO.getPoisNavi());
                if (map.getPhotos() != null) {
                    for (PoisPhotosDO photos : map.getPhotos()) {
                        createPoisPhotos(pois.getId(), photos);
                    }
                }

            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
            throw exception(POI_Trans_ERROR);
        }

    }
}