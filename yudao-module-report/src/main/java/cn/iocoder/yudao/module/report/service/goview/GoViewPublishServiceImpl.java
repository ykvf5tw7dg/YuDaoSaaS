package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewPublishDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewPublishMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_PUBLISH_NOT_EXISTS;

/**
 * GoView 发布 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class GoViewPublishServiceImpl implements GoViewPublishService {

    @Resource
    private GoViewPublishMapper goViewPublishMapper;

    @Override
    public GoViewPublishDO getPublishByCode(String code) {
        GoViewPublishDO publish = goViewPublishMapper.selectOne(
                new LambdaQueryWrapper<GoViewPublishDO>()
                        .eq(GoViewPublishDO::getCode, code));
        if (publish == null) {
            throw exception(GO_VIEW_PUBLISH_NOT_EXISTS);
        }
        return publish;
    }

    @Override
    public boolean verifyPassword(String code, String password) {
        GoViewPublishDO publish = getPublishByCode(code);
        return publish.getPasswordHash() != null && publish.getPasswordHash().equals(password);
    }
}
