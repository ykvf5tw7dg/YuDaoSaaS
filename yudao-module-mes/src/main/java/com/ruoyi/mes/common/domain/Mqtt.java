package com.ruoyi.mes.common.domain;

import cn.hutool.core.date.DateUtil;

import java.util.Date;
import java.util.List;
import java.util.Map;

public class Mqtt {
    private String version;
    private String onlinetag;
    private long time;
    private List<Map<String,Object>> payload;

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public List<Map<String, Object>> getPayload() {
        return payload;
    }

    public void setPayload(List<Map<String, Object>> payload) {
        this.payload = payload;
    }

    public String getOnlinetag() {
        return onlinetag;
    }

    public void setOnlinetag(String onlinetag) {
        this.onlinetag = onlinetag;
    }

    public static void main(String[] args) {
        System.out.println((new Date()).getTime());
        System.out.println(1649376096);
        System.out.println(DateUtil.date(1649376096000L));
        System.out.println(DateUtil.date(1649376200000L));
    }
}
