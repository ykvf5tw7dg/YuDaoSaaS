package com.ruoyi.mes.nenghao.domain;


public class NengHao {
    private int id;
    private int mes_id;
    private String mes_code;
    private String update_time;
    private String field_id;
    private String field_name;
    private String field_value;

    public NengHao() {
    }

    public String toString() {
        return "nenghao{id=" + this.id + ", mes_id=" + this.mes_id + ", mes_code='" + this.mes_code + '\'' + ", update_time='" + this.update_time + '\'' + ", field_id='" + this.field_id + '\'' + ", field_name='" + this.field_name + '\'' + ", field_value='" + this.field_value + '\'' + '}';
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMes_id() {
        return this.mes_id;
    }

    public void setMes_id(int mes_id) {
        this.mes_id = mes_id;
    }

    public String getMes_code() {
        return this.mes_code;
    }

    public void setMes_code(String mes_code) {
        this.mes_code = mes_code;
    }

    public String getUpdate_time() {
        return this.update_time;
    }

    public void setUpdate_time(String update_time) {
        this.update_time = update_time;
    }

    public String getField_id() {
        return this.field_id;
    }

    public void setField_id(String field_id) {
        this.field_id = field_id;
    }

    public String getField_name() {
        return this.field_name;
    }

    public void setField_name(String field_name) {
        this.field_name = field_name;
    }

    public String getField_value() {
        return this.field_value;
    }

    public void setField_value(String field_value) {
        this.field_value = field_value;
    }

    public NengHao(int id, int mes_id, String mes_code, String update_time, String field_id, String field_name, String field_value) {
        this.id = id;
        this.mes_id = mes_id;
        this.mes_code = mes_code;
        this.update_time = update_time;
        this.field_id = field_id;
        this.field_name = field_name;
        this.field_value = field_value;
    }
}
