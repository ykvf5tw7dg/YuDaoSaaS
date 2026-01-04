package cn.iocoder.yudao.module.baota.service.baotainfo;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.baota.controller.admin.baotainfo.vo.*;
import cn.iocoder.yudao.module.baota.dal.dataobject.baotainfo.BaotaInfoDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.baota.dal.mysql.baotainfo.BaotaInfoMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.baota.enums.ErrorCodeConstants.*;

/**
 * 客户宝塔信息 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class BaotaInfoServiceImpl implements BaotaInfoService {

    @Resource
    private BaotaInfoMapper infoMapper;

    @Override
    public Long createInfo(BaotaInfoSaveReqVO createReqVO) {
        // 插入
        BaotaInfoDO info = BeanUtils.toBean(createReqVO, BaotaInfoDO.class);
        infoMapper.insert(info);

        // 返回
        return info.getId();
    }

    @Override
    public void updateInfo(BaotaInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateInfoExists(updateReqVO.getId());
        // 更新
        BaotaInfoDO updateObj = BeanUtils.toBean(updateReqVO, BaotaInfoDO.class);
        infoMapper.updateById(updateObj);
    }

    @Override
    public void deleteInfo(Long id) {
        // 校验存在
        validateInfoExists(id);
        // 删除
        infoMapper.deleteById(id);
    }

    @Override
        public void deleteInfoListByIds(List<Long> ids) {
        // 删除
        infoMapper.deleteByIds(ids);
        }


    private void validateInfoExists(Long id) {
        if (infoMapper.selectById(id) == null) {
            throw exception(INFO_NOT_EXISTS);
        }
    }

    @Override
    public BaotaInfoDO getInfo(Long id) {
        return infoMapper.selectById(id);
    }

    @Override
    public PageResult<BaotaInfoDO> getInfoPage(BaotaInfoPageReqVO pageReqVO) {
        return infoMapper.selectPage(pageReqVO);
    }

}
