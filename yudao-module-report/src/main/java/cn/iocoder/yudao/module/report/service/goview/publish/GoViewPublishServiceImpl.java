package cn.iocoder.yudao.module.report.service.goview.publish;

import cn.iocoder.yudao.module.report.dal.dataobject.goview.publish.GoViewPublishDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.project.GoViewProjectDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.project.GoViewProjectMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.publish.GoViewPublishMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import org.springframework.security.crypto.password.PasswordEncoder;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_PUBLISH_NOT_EXISTS;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_PUBLISH_PASSWORD_ERROR;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 发布 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
@Slf4j
public class GoViewPublishServiceImpl implements GoViewPublishService {

    @Resource
    private GoViewPublishMapper goViewPublishMapper;
    @Resource
    private GoViewProjectMapper goViewProjectMapper;
    @Resource
    private PasswordEncoder passwordEncoder;

    @Override
    public GoViewPublishDO getPublishByCode(String code) {
        GoViewPublishDO publish = goViewPublishMapper.selectOne(
                new LambdaQueryWrapper<GoViewPublishDO>()
                        .eq(GoViewPublishDO::getCode, code)
                        .eq(GoViewPublishDO::getStatus, 1));
        if (publish == null) {
            throw exception(GO_VIEW_PUBLISH_NOT_EXISTS);
        }
        return publish;
    }

    @Override
    public boolean verifyPassword(String code, String password) {
        GoViewPublishDO publish = getPublishByCode(code);
        if (publish.getPasswordHash() == null) return true;
        if (password == null) return false;
        try {
            return passwordEncoder.matches(password, publish.getPasswordHash());
        } catch (IllegalArgumentException ignore) {
            // 兼容升级前的历史明文数据；下次重新发布后会使用 BCrypt。
            return publish.getPasswordHash().equals(password);
        }
    }

    @Override
    public GoViewProjectDO getPublishedProject(String code, String password) {
        GoViewPublishDO publish = getPublishByCode(code);
        if (publish.getPasswordHash() != null && !verifyPassword(code, password)) {
            throw exception(GO_VIEW_PUBLISH_PASSWORD_ERROR);
        }
        GoViewProjectDO project = goViewProjectMapper.selectById(publish.getProjectId());
        if (project == null || !Integer.valueOf(0).equals(project.getStatus())) {
            throw exception(GO_VIEW_PUBLISH_NOT_EXISTS);
        }
        return project;
    }
}
