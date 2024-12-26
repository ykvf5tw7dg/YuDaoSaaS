package cn.iocoder.yudao.module.haoka.api;

import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.haoka.api.liantong.LianTongApiUtil;
import cn.iocoder.yudao.module.haoka.api.liantong.client.ZopClient;
import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopResponse;
import cn.iocoder.yudao.module.haoka.api.liantong.model.request.KingNumSelectRequest;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingNumSelectResponse;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorapi.SuperiorApiDevConfigDO;
import cn.iocoder.yudao.module.haoka.service.superiorapi.SuperiorApiDevConfigService;
import cn.iocoder.yudao.module.haoka.service.superiorapi.SuperiorApiService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class HaokaAllSuperiorApiService {
    @Resource
    private SuperiorApiService superiorApiService;

    @Resource
    private SuperiorApiDevConfigService superiorApiDevConfigService;

    private Map<String, String> getDevConfig(ApiFrom apiFrom) {
        List<SuperiorApiDevConfigDO> list = superiorApiDevConfigService.list(
                new LambdaQueryWrapperX<SuperiorApiDevConfigDO>()
                        .eqIfPresent(SuperiorApiDevConfigDO::getHaokaSuperiorApiId, apiFrom.getId())

        );
        return list.stream().collect(Collectors.toMap(SuperiorApiDevConfigDO::getCode, SuperiorApiDevConfigDO::getValue));
    }

    private ZopClient lianTongZopClient(ApiFrom apiFrom) {
        Map<String, String> devConfig = this.getDevConfig(apiFrom);

        String appCode = devConfig.get(LianTongApiUtil.KEY_appCode);
        String hmac = devConfig.get(LianTongApiUtil.KEY_hmac);
        String aes = devConfig.get(LianTongApiUtil.KEY_aes);

        return LianTongApiUtil.getClient(appCode, hmac, aes);
    }

    public KingNumSelectResponse lianTongSelectNumber(KingNumSelectRequest kingNumSelectRequest) {
        ZopClient zopClient = this.lianTongZopClient(ApiFrom.LianTong);
        return zopClient.execute(kingNumSelectRequest);
    }
}
