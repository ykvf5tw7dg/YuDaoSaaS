package cn.iocoder.yudao.module.haoka.service.superiorapilog;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorapilog.SuperiorApiLogDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.haoka.dal.mysql.superiorapilog.SuperiorApiLogMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.haoka.enums.ErrorCodeConstants.*;

/**
 * 订单接口记录 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class SuperiorApiLogServiceImpl implements SuperiorApiLogService {

    @Resource
    private SuperiorApiLogMapper superiorApiLogMapper;

    @Override
    public Long createSuperiorApiLog(SuperiorApiLogSaveReqVO createReqVO) {
        // 插入
        SuperiorApiLogDO superiorApiLog = BeanUtils.toBean(createReqVO, SuperiorApiLogDO.class);
        superiorApiLog.setCreator("1");
        superiorApiLog.setUpdater("1");
        superiorApiLogMapper.insert(superiorApiLog);
        // 返回
        return superiorApiLog.getId();
    }

    @Override
    public void updateSuperiorApiLog(SuperiorApiLogSaveReqVO updateReqVO) {
        // 校验存在
        validateSuperiorApiLogExists(updateReqVO.getId());
        // 更新
        SuperiorApiLogDO updateObj = BeanUtils.toBean(updateReqVO, SuperiorApiLogDO.class);
        superiorApiLogMapper.updateById(updateObj);
    }

    @Override
    public void deleteSuperiorApiLog(Long id) {
        // 校验存在
        validateSuperiorApiLogExists(id);
        // 删除
        superiorApiLogMapper.deleteById(id);
    }

    private void validateSuperiorApiLogExists(Long id) {
        if (superiorApiLogMapper.selectById(id) == null) {
            throw exception(SUPERIOR_API_LOG_NOT_EXISTS);
        }
    }

    @Override
    public SuperiorApiLogDO getSuperiorApiLog(Long id) {
        return superiorApiLogMapper.selectById(id);
    }

    @Override
    public PageResult<SuperiorApiLogDO> getSuperiorApiLogPage(SuperiorApiLogPageReqVO pageReqVO) {
        return superiorApiLogMapper.selectPage(pageReqVO);
    }

}
