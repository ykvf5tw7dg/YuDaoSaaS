package cn.iocoder.yudao.module.note.service.publishconfig;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.note.controller.admin.publishconfig.vo.*;
import cn.iocoder.yudao.module.note.dal.dataobject.publishconfig.PublishConfigDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.note.dal.mysql.publishconfig.PublishConfigMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.note.enums.ErrorCodeConstants.*;

/**
 * 发布配置 Service 实现类
 *
 * @author 大红薯
 */
@Service
@Validated
public class PublishConfigServiceImpl implements PublishConfigService {

    @Resource
    private PublishConfigMapper publishConfigMapper;

    @Override
    public Long createPublishConfig(PublishConfigSaveReqVO createReqVO) {
        // 插入
        PublishConfigDO publishConfig = BeanUtils.toBean(createReqVO, PublishConfigDO.class);
        publishConfigMapper.insert(publishConfig);

        // 返回
        return publishConfig.getId();
    }

    @Override
    public void updatePublishConfig(PublishConfigSaveReqVO updateReqVO) {
        // 校验存在
        validatePublishConfigExists(updateReqVO.getId());
        // 更新
        PublishConfigDO updateObj = BeanUtils.toBean(updateReqVO, PublishConfigDO.class);
        publishConfigMapper.updateById(updateObj);
    }

    @Override
    public void deletePublishConfig(Long id) {
        // 校验存在
        validatePublishConfigExists(id);
        // 删除
        publishConfigMapper.deleteById(id);
    }

    @Override
        public void deletePublishConfigListByIds(List<Long> ids) {
        // 校验存在
        validatePublishConfigExists(ids);
        // 删除
        publishConfigMapper.deleteByIds(ids);
        }

    private void validatePublishConfigExists(List<Long> ids) {
        List<PublishConfigDO> list = publishConfigMapper.selectByIds(ids);
        if (CollUtil.isEmpty(list) || list.size() != ids.size()) {
            throw exception(PUBLISH_CONFIG_NOT_EXISTS);
        }
    }

    private void validatePublishConfigExists(Long id) {
        if (publishConfigMapper.selectById(id) == null) {
            throw exception(PUBLISH_CONFIG_NOT_EXISTS);
        }
    }

    @Override
    public PublishConfigDO getPublishConfig(Long id) {
        return publishConfigMapper.selectById(id);
    }

    @Override
    public PageResult<PublishConfigDO> getPublishConfigPage(PublishConfigPageReqVO pageReqVO) {
        return publishConfigMapper.selectPage(pageReqVO);
    }

}