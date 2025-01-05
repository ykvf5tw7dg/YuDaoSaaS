package cn.iocoder.yudao.module.haoka.api;

import cn.hutool.core.lang.Assert;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorapi.SuperiorApiDevConfigDO;
import cn.iocoder.yudao.module.haoka.service.superiorapi.SuperiorApiDevConfigService;
import cn.iocoder.yudao.module.haoka.service.superiorapi.SuperiorApiService;
import jakarta.annotation.Resource;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public abstract class ApiConfigService {
    @Resource
    protected SuperiorApiService superiorApiService;

    @Resource
    protected SuperiorApiDevConfigService superiorApiDevConfigService;

    public Map<String, String> getDevConfig(Long haokaSuperiorApiId) {
        Assert.notNull(haokaSuperiorApiId);
        List<SuperiorApiDevConfigDO> list = superiorApiDevConfigService.list(
                new LambdaQueryWrapperX<SuperiorApiDevConfigDO>()
                        .eqIfPresent(SuperiorApiDevConfigDO::getHaokaSuperiorApiId, haokaSuperiorApiId)

        );
        return list.stream().collect(Collectors.toMap(SuperiorApiDevConfigDO::getCode, SuperiorApiDevConfigDO::getValue));
    }

    public String getConfigValue(Long haokaSuperiorApiId, String key) {
        return getDevConfig(haokaSuperiorApiId).get(key);
    }


}
