package cn.iocoder.yudao.module.fire.service.hitchlog;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import cn.iocoder.yudao.module.fire.controller.admin.hitchlog.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.hitchlog.HitchlogDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.fire.dal.mysql.hitchlog.HitchlogMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.fire.enums.ErrorCodeConstants.*;

/**
 * 主机点位故障日志 Service 实现类
 *
 * @author eli
 */
@Deprecated
@Service
@Validated
public class HitchlogServiceImpl implements HitchlogService {

    @Resource
    private HitchlogMapper hitchlogMapper;

    @Override
    public Long createHitchlog(HitchlogSaveReqVO createReqVO) {
        // 插入
        HitchlogDO hitchlog = BeanUtils.toBean(createReqVO, HitchlogDO.class);
        hitchlogMapper.insert(hitchlog);
        // 返回
        return hitchlog.getId();
    }

    @Override
    public void updateHitchlog(HitchlogSaveReqVO updateReqVO) {
        // 校验存在
        validateHitchlogExists(updateReqVO.getId());
        // 更新
        HitchlogDO updateObj = BeanUtils.toBean(updateReqVO, HitchlogDO.class);
        hitchlogMapper.updateById(updateObj);
    }

    @Override
    public void deleteHitchlog(Long id) {
        // 校验存在
        validateHitchlogExists(id);
        // 删除
        hitchlogMapper.deleteById(id);
    }

    @Override
    public void deleteHitchlogListByIds(List<Long> ids) {
        // 删除
        hitchlogMapper.deleteByIds(ids);
    }

    private void validateHitchlogExists(Long id) {
        if (hitchlogMapper.selectById(id) == null) {
            throw exception(HITCHLOG_NOT_EXISTS);
        }
    }

    @Override
    public HitchlogDO getHitchlog(Long id) {
        return hitchlogMapper.selectById(id);
    }

    @Override
    public PageResult<HitchlogDO> getHitchlogPage(HitchlogPageReqVO pageReqVO) {
        return hitchlogMapper.selectPage(pageReqVO);
    }

}
