package cn.iocoder.yudao.module.haoka.api.liantong.util;

import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopResponse;
import com.alibaba.fastjson.JSONObject;

/**
 * 返回工具类
 *
 * @author yandq
 * @since 2022-03-30
 */
public class BaseRspUtils {

    public static <T> T fail(String uuid, String rspCode, String rspDesc, Class<T> clazz) {
        BaseRspBean baseRsp = new BaseRspBean();
        baseRsp.setRspCode(rspCode);
        baseRsp.setRspDesc(rspDesc);
        baseRsp.setUuid(uuid);
        return JSONObject.parseObject(JSONObject.toJSONString(baseRsp), clazz);
    }

    public static class BaseRspBean extends ZopResponse {
    }
}
