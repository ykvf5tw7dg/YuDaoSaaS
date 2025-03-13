package cn.iocoder.yudao.module.haoka.enums;

public interface LogRecordConstants {

    String HAOKA_CREATE="创建";
    String HAOKA_UPDATE="修改";
    String HAOKA_DELETE="删除";

    String HAOKA_PRODUCT = "产品";
    String HAOKA_PRODUCT_CREATE_SUCCESS = "产品名称：【{{#haoKaProduct.name}}】，编码：【{{#haoKaProduct.sku}}】";
    String HAOKA_PRODUCT_UPDATE_SUCCESS = "更新了产品【{{#old.name}}】: {_DIFF{#updateReqVO}}";


    String HAOKA_SALE_PRODUCT = "在售商品";
    String HAOKA_SALE_PRODUCT_CREATE_SUCCESS = "名称：【{{#create.name}}】，编码：【{{#create.sku}}】";
    String HAOKA_SALE_PRODUCT_UPDATE_SUCCESS = "更新【{{#old.name}}】: {_DIFF{#updateReqVO}}";




    // ----------------------------
    String SYSTEM_USER_CREATE_SUCCESS = "创建了用户【{{#user.nickname}}】";
    String SYSTEM_USER_UPDATE_SUB_TYPE = "更新用户";
    String SYSTEM_USER_UPDATE_SUCCESS = "更新了用户【{{#user.nickname}}】: {_DIFF{#updateReqVO}}";
    String SYSTEM_USER_DELETE_SUB_TYPE = "删除用户";
    String SYSTEM_USER_DELETE_SUCCESS = "删除了用户【{{#user.nickname}}】";
    String SYSTEM_USER_UPDATE_PASSWORD_SUB_TYPE = "重置用户密码";
    String SYSTEM_USER_UPDATE_PASSWORD_SUCCESS = "将用户【{{#user.nickname}}】的密码从【{{#user.password}}】重置为【{{#newPassword}}】";

}
