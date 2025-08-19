package com.ruoyi.mes.common.domain;


import java.util.Date;

public class MesEmqx {
    private String onlinetag;
    private Date newtime;
    private String subDeviceId;
    private String dy;
    private String dl;
    private String cl;

    private String zs;

    public String getCl() {
        return cl;
    }

    public void setCl(String cl) {
        this.cl = cl;
    }

    public String getZs() {
        return zs;
    }

    public void setZs(String zs) {
        this.zs = zs;
    }

    public String getOnlinetag() {
        return onlinetag;
    }

    public void setOnlinetag(String onlinetag) {
        this.onlinetag = onlinetag;
    }

    public Date getNewtime() {
        return newtime;
    }

    public void setNewtime(Date newtime) {
        this.newtime = newtime;
    }

    public String getSubDeviceId() {
        return subDeviceId;
    }

    public void setSubDeviceId(String subDeviceId) {
        this.subDeviceId = subDeviceId;
    }

    public String getDy() {
        return dy;
    }

    public void setDy(String dy) {
        this.dy = dy;
    }

    public String getDl() {
        return dl;
    }

    public void setDl(String dl) {
        this.dl = dl;
    }
}
