package cn.iocoder.yudao.module.haoka.api.hunan;

import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Map;
import java.util.TreeMap;

public class HunanDXApi {
    public static String genSignFromMap(JSONObject data, String seckey) throws Exception {

        ObjectMapper mapper = new ObjectMapper();
        Map<String, Object> mapBody = mapper.readValue(data.toString(), Map.class);
        Map<String, String> params = (Map<String,String>) mapBody.get("data");

        Map<String, String> map = new TreeMap<String, String>();
        for (Map.Entry<String, String> entry : params.entrySet()) {
            if(entry.getValue()==null||entry.getValue().equals("")){
                continue;
            }
            if (!entry.getKey().equals("sign")) {
                map.put(entry.getKey(), entry.getValue());
            }
        }

        StringBuffer sb = new StringBuffer();
        int index = 0;
        for(String _key:map.keySet()){
            if(index!=0){
                sb.append("&");
            }
            sb.append(_key);
            sb.append("=");
            sb.append(map.get(_key));
            index++;
        }

        sb.append("&key=" + seckey);
        String md5 = MD5Utils.md5Digest(sb.toString()).toLowerCase();
        return md5;
    }
}
