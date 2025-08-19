package com.ruoyi.mes.common.domain;

/**
 * 客户测试信息
 *
 * @author ruoyi
 */
public class SelectData
{

    private int page;
    private int limit;
    private String dictType;

    /**
     * 展现列
     */
    private String fields;

    /**
     * 表
     */
    private String tableName;

    /**
     * 查询条件
     */
    private String where;

    /**
     * 排序
     */
    private String orderBy;

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getDictType() {
        return dictType;
    }

    public void setDictType(String dictType) {
        this.dictType = dictType;
    }

    public String getFields() {
        return fields;
    }

    public void setFields(String fields) {
        this.fields = fields;
    }

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public String getWhere() {
        return where;
    }

    public void setWhere(String where) {
        this.where = where;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public void setOrderBy(String orderBy) {
        this.orderBy = orderBy;
    }

}
