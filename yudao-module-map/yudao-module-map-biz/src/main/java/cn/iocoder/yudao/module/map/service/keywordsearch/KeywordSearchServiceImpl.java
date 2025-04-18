package cn.iocoder.yudao.module.map.service.keywordsearch;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;



import cn.iocoder.yudao.module.map.controller.admin.keywordsearch.vo.*;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.KeywordSearchDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.map.dal.mysql.keywordsearch.KeywordSearchMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.map.enums.ErrorCodeConstants.*;

/**
 * 搜索记录 Service 实现类
 *
 * @author AN
 */
@Service
@Validated
public class KeywordSearchServiceImpl implements KeywordSearchService {

    @Resource
    private KeywordSearchMapper keywordSearchMapper;

    @Override
    public Long createKeywordSearch(KeywordSearchSaveReqVO createReqVO) {
        // 插入
        KeywordSearchDO keywordSearch = BeanUtils.toBean(createReqVO, KeywordSearchDO.class);
        keywordSearchMapper.insert(keywordSearch);
        // 返回
        return keywordSearch.getId();
    }

    @Override
    public void updateKeywordSearch(KeywordSearchSaveReqVO updateReqVO) {
        // 校验存在
        validateKeywordSearchExists(updateReqVO.getId());
        // 更新
        KeywordSearchDO updateObj = BeanUtils.toBean(updateReqVO, KeywordSearchDO.class);
        keywordSearchMapper.updateById(updateObj);
    }

    @Override
    public void deleteKeywordSearch(Long id) {
        // 校验存在
        validateKeywordSearchExists(id);
        // 删除
        keywordSearchMapper.deleteById(id);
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
        if (pageReqVO.getPageSize() == null) {
            pageReqVO.setPageSize(25);
        }
        if (pageReqVO.getPageNum() == null) {
            pageReqVO.setPageNum(1);
        }
        return keywordSearchMapper.selectPage(pageReqVO);
    }

}