package cn.iocoder.yudao.module.map.service.keywordsearch;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.map.controller.admin.keywordsearch.vo.*;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.KeywordSearchDO;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisBusinessDO;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisIndoorDO;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisNaviDO;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisPhotosDO;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.map.dal.mysql.keywordsearch.KeywordSearchMapper;
import cn.iocoder.yudao.module.map.dal.mysql.keywordsearch.PoisBusinessMapper;
import cn.iocoder.yudao.module.map.dal.mysql.keywordsearch.PoisIndoorMapper;
import cn.iocoder.yudao.module.map.dal.mysql.keywordsearch.PoisNaviMapper;
import cn.iocoder.yudao.module.map.dal.mysql.keywordsearch.PoisPhotosMapper;
import cn.iocoder.yudao.module.map.dal.mysql.keywordsearch.PoisMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.map.enums.ErrorCodeConstants.*;

/**
 * 高德关键字搜索记录 Service 实现类
 *
 * @author AN
 */
@Service
@Validated
public class KeywordSearchServiceImpl implements KeywordSearchService {

    @Resource
    private KeywordSearchMapper keywordSearchMapper;
    @Resource
    private PoisBusinessMapper poisBusinessMapper;
    @Resource
    private PoisIndoorMapper poisIndoorMapper;
    @Resource
    private PoisNaviMapper poisNaviMapper;
    @Resource
    private PoisPhotosMapper poisPhotosMapper;
    @Resource
    private PoisMapper poisMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createKeywordSearch(KeywordSearchSaveReqVO createReqVO) {
        // 插入
        KeywordSearchDO keywordSearch = BeanUtils.toBean(createReqVO, KeywordSearchDO.class);
        keywordSearchMapper.insert(keywordSearch);

        // 插入子表
        createPoisBusiness(keywordSearch.getId(), createReqVO.getPoisBusiness());
        createPoisIndoor(keywordSearch.getId(), createReqVO.getPoisIndoor());
        createPoisNavi(keywordSearch.getId(), createReqVO.getPoisNavi());
        createPoisPhotos(keywordSearch.getId(), createReqVO.getPoisPhotos());
        createPois(keywordSearch.getId(), createReqVO.getPois());
        // 返回
        return keywordSearch.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateKeywordSearch(KeywordSearchSaveReqVO updateReqVO) {
        // 校验存在
        validateKeywordSearchExists(updateReqVO.getId());
        // 更新
        KeywordSearchDO updateObj = BeanUtils.toBean(updateReqVO, KeywordSearchDO.class);
        keywordSearchMapper.updateById(updateObj);

        // 更新子表
        updatePoisBusiness(updateReqVO.getId(), updateReqVO.getPoisBusiness());
        updatePoisIndoor(updateReqVO.getId(), updateReqVO.getPoisIndoor());
        updatePoisNavi(updateReqVO.getId(), updateReqVO.getPoisNavi());
        updatePoisPhotos(updateReqVO.getId(), updateReqVO.getPoisPhotos());
        updatePois(updateReqVO.getId(), updateReqVO.getPois());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteKeywordSearch(Long id) {
        // 校验存在
        validateKeywordSearchExists(id);
        // 删除
        keywordSearchMapper.deleteById(id);

        // 删除子表
        deletePoisBusinessByKeySearchId(id);
        deletePoisIndoorByKeySearchId(id);
        deletePoisNaviByKeySearchId(id);
        deletePoisPhotosByKeySearchId(id);
        deletePoisByKeySearchId(id);
    }

    private void validateKeywordSearchExists(Long id) {
        if (keywordSearchMapper.selectById(id) == null) {
            throw exception(KEYWORD_SEARCH_NOT_EXISTS);
        }
    }

    @Override
    public KeywordSearchDO getKeywordSearch(Long id) {
        return keywordSearchMapper.selectById(id);
    }

    @Override
    public PageResult<KeywordSearchDO> getKeywordSearchPage(KeywordSearchPageReqVO pageReqVO) {
        return keywordSearchMapper.selectPage(pageReqVO);
    }

    // ==================== 子表（商业信息） ====================

    @Override
    public PoisBusinessDO getPoisBusinessByKeySearchId(Long keySearchId) {
        return poisBusinessMapper.selectByKeySearchId(keySearchId);
    }

    private void createPoisBusiness(Long keySearchId, PoisBusinessDO poisBusiness) {
        if (poisBusiness == null) {
            return;
        }
        poisBusiness.setKeySearchId(keySearchId);
        poisBusinessMapper.insert(poisBusiness);
    }

    private void updatePoisBusiness(Long keySearchId, PoisBusinessDO poisBusiness) {
        if (poisBusiness == null) {
			return;
        }
        poisBusiness.setKeySearchId(keySearchId);
        poisBusiness.setUpdater(null).setUpdateTime(null); // 解决更新情况下：updateTime 不更新
        poisBusinessMapper.insertOrUpdate(poisBusiness);
    }

    private void deletePoisBusinessByKeySearchId(Long keySearchId) {
        poisBusinessMapper.deleteByKeySearchId(keySearchId);
    }

    // ==================== 子表（室内信息） ====================

    @Override
    public PoisIndoorDO getPoisIndoorByKeySearchId(Long keySearchId) {
        return poisIndoorMapper.selectByKeySearchId(keySearchId);
    }

    private void createPoisIndoor(Long keySearchId, PoisIndoorDO poisIndoor) {
        if (poisIndoor == null) {
            return;
        }
        poisIndoor.setKeySearchId(keySearchId);
        poisIndoorMapper.insert(poisIndoor);
    }

    private void updatePoisIndoor(Long keySearchId, PoisIndoorDO poisIndoor) {
        if (poisIndoor == null) {
			return;
        }
        poisIndoor.setKeySearchId(keySearchId);
        poisIndoor.setUpdater(null).setUpdateTime(null); // 解决更新情况下：updateTime 不更新
        poisIndoorMapper.insertOrUpdate(poisIndoor);
    }

    private void deletePoisIndoorByKeySearchId(Long keySearchId) {
        poisIndoorMapper.deleteByKeySearchId(keySearchId);
    }

    // ==================== 子表（导航信息） ====================

    @Override
    public PoisNaviDO getPoisNaviByKeySearchId(Long keySearchId) {
        return poisNaviMapper.selectByKeySearchId(keySearchId);
    }

    private void createPoisNavi(Long keySearchId, PoisNaviDO poisNavi) {
        if (poisNavi == null) {
            return;
        }
        poisNavi.setKeySearchId(keySearchId);
        poisNaviMapper.insert(poisNavi);
    }

    private void updatePoisNavi(Long keySearchId, PoisNaviDO poisNavi) {
        if (poisNavi == null) {
			return;
        }
        poisNavi.setKeySearchId(keySearchId);
        poisNavi.setUpdater(null).setUpdateTime(null); // 解决更新情况下：updateTime 不更新
        poisNaviMapper.insertOrUpdate(poisNavi);
    }

    private void deletePoisNaviByKeySearchId(Long keySearchId) {
        poisNaviMapper.deleteByKeySearchId(keySearchId);
    }

    // ==================== 子表（图片信息） ====================

    @Override
    public PoisPhotosDO getPoisPhotosByKeySearchId(Long keySearchId) {
        return poisPhotosMapper.selectByKeySearchId(keySearchId);
    }

    private void createPoisPhotos(Long keySearchId, PoisPhotosDO poisPhotos) {
        if (poisPhotos == null) {
            return;
        }
        poisPhotos.setKeySearchId(keySearchId);
        poisPhotosMapper.insert(poisPhotos);
    }

    private void updatePoisPhotos(Long keySearchId, PoisPhotosDO poisPhotos) {
        if (poisPhotos == null) {
			return;
        }
        poisPhotos.setKeySearchId(keySearchId);
        poisPhotos.setUpdater(null).setUpdateTime(null); // 解决更新情况下：updateTime 不更新
        poisPhotosMapper.insertOrUpdate(poisPhotos);
    }

    private void deletePoisPhotosByKeySearchId(Long keySearchId) {
        poisPhotosMapper.deleteByKeySearchId(keySearchId);
    }

    // ==================== 子表（基础信息） ====================

    @Override
    public PoisDO getPoisByKeySearchId(Long keySearchId) {
        return poisMapper.selectByKeySearchId(keySearchId);
    }

    private void createPois(Long keySearchId, PoisDO pois) {
        if (pois == null) {
            return;
        }
        pois.setKeySearchId(keySearchId);
        poisMapper.insert(pois);
    }

    private void updatePois(Long keySearchId, PoisDO pois) {
        if (pois == null) {
			return;
        }
        pois.setKeySearchId(keySearchId);
        pois.setUpdater(null).setUpdateTime(null); // 解决更新情况下：updateTime 不更新
        poisMapper.insertOrUpdate(pois);
    }

    private void deletePoisByKeySearchId(Long keySearchId) {
        poisMapper.deleteByKeySearchId(keySearchId);
    }

}