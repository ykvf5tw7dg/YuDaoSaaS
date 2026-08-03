package cn.iocoder.yudao.module.fire.service.iotcard;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.fire.controller.admin.iotcard.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.iotcard.IotCardDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.fire.dal.mysql.iotcard.IotCardMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.fire.enums.ErrorCodeConstants.*;

/**
 * 物联网卡 Service 实现类
 *
 * @author eli
 */
@Service
@Validated
public class IotCardServiceImpl implements IotCardService {

    @Resource
    private IotCardMapper iotCardMapper;

    @Override
    public Long createIotCard(IotCardSaveReqVO createReqVO) {
        // 插入
        IotCardDO iotCard = BeanUtils.toBean(createReqVO, IotCardDO.class);
        iotCardMapper.insert(iotCard);

        // 返回
        return iotCard.getId();
    }

    @Override
    public void updateIotCard(IotCardSaveReqVO updateReqVO) {
        // 校验存在
        validateIotCardExists(updateReqVO.getId());
        // 更新
        IotCardDO updateObj = BeanUtils.toBean(updateReqVO, IotCardDO.class);
        iotCardMapper.updateById(updateObj);
    }

    @Override
    public void deleteIotCard(Long id) {
        // 校验存在
        validateIotCardExists(id);
        // 删除
        iotCardMapper.deleteById(id);
    }

    @Override
        public void deleteIotCardListByIds(List<Long> ids) {
        // 删除
        iotCardMapper.deleteByIds(ids);
        }


    private void validateIotCardExists(Long id) {
        if (iotCardMapper.selectById(id) == null) {
            throw exception(IOT_CARD_NOT_EXISTS);
        }
    }

    @Override
    public IotCardDO getIotCard(Long id) {
        return iotCardMapper.selectById(id);
    }

    @Override
    public PageResult<IotCardDO> getIotCardPage(IotCardPageReqVO pageReqVO) {
        return iotCardMapper.selectPage(pageReqVO);
    }

    @Override
    public List<IotCardDO> getIotCardListByIds(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return List.of();
        }
        return iotCardMapper.selectBatchIds(ids);
    }

}