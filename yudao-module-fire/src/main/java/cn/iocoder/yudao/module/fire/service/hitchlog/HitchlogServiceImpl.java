package cn.iocoder.yudao.module.fire.service.hitchlog;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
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

    @Override
    public List<HitchlogAggregateRespVO> getHitchlogAggregateList(Long deviceId, LocalDateTime startTime, LocalDateTime endTime) {
        return hitchlogMapper.selectAggregateList(deviceId, startTime, endTime);
    }

    @Override
    public void handleHitchlog(Long id) {
        // 校验存在
        validateHitchlogExists(id);
        // 人工处理：UPDATE hitch_status=1, hand_time=NOW()
        HitchlogDO updateObj = new HitchlogDO();
        updateObj.setId(id);
        updateObj.setHitchStatus(1);
        updateObj.setHandTime(LocalDateTime.now());
        hitchlogMapper.updateById(updateObj);
    }

    @Override
    public List<HitchlogDO> getHitchlogDetail(Long deviceId, Integer deviceAddr, Integer loopAddr,
                                               Integer pointAddr, Integer ctrlNo) {
        return hitchlogMapper.selectListByDeviceAndPoint(deviceId, deviceAddr, loopAddr, pointAddr, ctrlNo);
    }

}
