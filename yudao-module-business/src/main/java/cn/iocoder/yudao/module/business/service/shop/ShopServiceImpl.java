package cn.iocoder.yudao.module.business.service.shop;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import com.volcengine.ApiClient;
import com.volcengine.ApiException;
import com.volcengine.ark.ArkApi;
import com.volcengine.ark.model.GetApiKeyRequest;
import com.volcengine.ark.model.GetApiKeyResponse;
import com.volcengine.sign.Credentials;

import java.util.*;
import cn.iocoder.yudao.module.business.controller.admin.shop.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.shop.ShopDO;
import cn.iocoder.yudao.framework.common.exception.ServiceException;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.business.dal.mysql.shop.ShopMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.business.enums.ErrorCodeConstants.*;

/**
 * 店铺信息 Service 实现类
 *
 * @author 德鲁艾萌
 */
@Service
@Validated
public class ShopServiceImpl implements ShopService {

    @Resource
    private ShopMapper shopMapper;

    @Override
    public Long createShop(ShopSaveReqVO createReqVO) {
        // 插入
        ShopDO shop = BeanUtils.toBean(createReqVO, ShopDO.class);
        shopMapper.insert(shop);

        // 返回
        return shop.getId();
    }

    @Override
    public void updateShop(ShopSaveReqVO updateReqVO) {
        // 校验存在
        validateShopExists(updateReqVO.getId());
        // 更新
        ShopDO updateObj = BeanUtils.toBean(updateReqVO, ShopDO.class);
        shopMapper.updateById(updateObj);
    }

    @Override
    public void deleteShop(Long id) {
        // 校验存在
        validateShopExists(id);
        // 删除
        shopMapper.deleteById(id);
    }

    @Override
        public void deleteShopListByIds(List<Long> ids) {
        // 校验存在
        validateShopExists(ids);
        // 删除
        shopMapper.deleteByIds(ids);
        }

    private void validateShopExists(List<Long> ids) {
        List<ShopDO> list = shopMapper.selectByIds(ids);
        if (CollUtil.isEmpty(list) || list.size() != ids.size()) {
            throw exception(SHOP_NOT_EXISTS);
        }
    }

    private void validateShopExists(Long id) {
        if (shopMapper.selectById(id) == null) {
            throw exception(SHOP_NOT_EXISTS);
        }
    }

    @Override
    public ShopDO getShop(Long id) {
        return shopMapper.selectById(id);
    }

    @Override
    public PageResult<ShopDO> getShopPage(ShopPageReqVO pageReqVO) {
        return shopMapper.selectPage(pageReqVO);
    }


    @Override
    public String volcengineApiKey() {
        String ak = "AKLTM2YzYjE1Zjk3Y2I4NDVlYmEwODA4MGRkOGY1YTJkOGE";
        String sk = "TWpnNE9XUTNNMkl3WmprNE5EWTVZVGswWWpnelpqQTRZMlV4T0dKbVpHRQ==";
        String region = "cn-beijing";

        ApiClient apiClient = new ApiClient()
                .setCredentials(Credentials.getCredentials(ak, sk))
                .setRegion(region);

        ArkApi api = new ArkApi(apiClient);
        
        GetApiKeyRequest getApiKeyRequest = new GetApiKeyRequest();
        getApiKeyRequest.setDurationSeconds(5);
        getApiKeyRequest.setResourceIds(Arrays.asList("ep-20251016204654-6wb7w"));
        getApiKeyRequest.setResourceType("endpoint");

        try {
            GetApiKeyResponse response = api.getApiKey(getApiKeyRequest);
            return response.getApiKey();
        } catch (ApiException e) {
            throw new ServiceException(VOLCENGINE_API_KEY_ERROR.getCode(), e.getMessage());
        }
    }

}