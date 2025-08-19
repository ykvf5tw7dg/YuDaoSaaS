package com.ruoyi.mes.common.service;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSONObject;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/**
 * 异步处理DCM文件实现类
 *
 * @author An
 * @date 2022/11/3 18:01
 */
@Service
public class AsyncSendData {

    @Value("${mes.collector.ip}")
    private String ip;
    public void DCMDetailWith(String updateTime, List<JSONObject> jsonObjectList) {
        //以下是转发功能
        if(StringUtils.isNotEmpty(ip)) {
            String tmpHost="";
            try {
                String paramMap = jsonObjectList.toString();
                //用 getLocalHost() 方法创建的InetAddress的对象
                InetAddress address = InetAddress.getLocalHost();
                String host = address.getHostAddress();//获取IP地址
                String[] arrIP = ip.split(",");
                for(String p:arrIP){
                    if(p.indexOf(host)<0) {
                        //System.out.println("开始等待");
                        String result = HttpRequest.post("http://" + p + "/mes/api/reception").body(paramMap).executeAsync().body();
                        //Threads.sleep(6000);
                        //System.out.println("结束等待");
                        tmpHost=p;
                        System.out.println("时间："+updateTime+",转发地址："+p+",相应内容："+result);
                    }
                }
            } catch (UnknownHostException e) {
                System.out.println("转发地址："+tmpHost+"连接不成功");
            }
        }
    }
}
