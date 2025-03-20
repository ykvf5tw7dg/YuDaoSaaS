package cn.iocoder.yudao.module.crm.api.customer;

import jakarta.validation.constraints.NotNull;

public interface CrmCustomerApi {

    /**
     * 执行创建CRM客户方法，巾用在member会员注册时
     * 注意，该方法仅仅提供给 MQ Consumer 使用
     *
     * @param mobile 手机号
     * @param loginIp 登录 IP
     * @param invitationCode 邀请码
     */
    void doCreate(@NotNull(message = "手机号不能为空") String mobile, String loginIp, String invitationCode);
}
