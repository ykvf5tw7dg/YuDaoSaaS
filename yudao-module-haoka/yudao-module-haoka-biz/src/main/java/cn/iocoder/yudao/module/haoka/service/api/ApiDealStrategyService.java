package cn.iocoder.yudao.module.haoka.service.api;

import cn.iocoder.yudao.module.haoka.api.ApiFrom;

public interface ApiDealStrategyService extends ApiDealStrategy{
    ApiDealStrategy getApiDealStrategy(ApiFrom apiFrom);

}
