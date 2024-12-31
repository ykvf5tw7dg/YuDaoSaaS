package cn.iocoder.yudao.module.haoka.api;

import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorapi.SuperiorApiDevConfigDO;
import cn.iocoder.yudao.module.haoka.service.superiorapi.SuperiorApiDevConfigService;
import cn.iocoder.yudao.module.haoka.service.superiorapi.SuperiorApiService;
import cn.iocoder.yudao.module.haoka.service.superiorapilog.SuperiorApiLogService;
import jakarta.annotation.Resource;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public abstract class ApiConfigService {
    @Resource
    protected SuperiorApiService superiorApiService;

    @Resource
    protected SuperiorApiDevConfigService superiorApiDevConfigService;

    abstract public ApiFrom getApiFrom();

    public Map<String, String> getDevConfig() {
        ApiFrom apiFrom = getApiFrom();
        List<SuperiorApiDevConfigDO> list = superiorApiDevConfigService.list(
                new LambdaQueryWrapperX<SuperiorApiDevConfigDO>()
                        .eqIfPresent(SuperiorApiDevConfigDO::getHaokaSuperiorApiId, apiFrom.getId())

        );
        return list.stream().collect(Collectors.toMap(SuperiorApiDevConfigDO::getCode, SuperiorApiDevConfigDO::getValue));
    }

    public String getConfigValue(String key) {
        return getDevConfig().get(key);
    }


}
