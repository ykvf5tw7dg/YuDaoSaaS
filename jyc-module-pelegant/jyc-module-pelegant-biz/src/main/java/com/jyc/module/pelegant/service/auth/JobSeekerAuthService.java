package com.jyc.module.pelegant.service.auth;

import com.jyc.module.pelegant.controller.app.auth.vo.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

/**
 * 求职者认证 Service 接口
 */
public interface JobSeekerAuthService {

    /**
     * 邮箱 + 密码登录
     *
     * @param reqVO 登录信息
     * @return 登录结果
     */
    AppAuthLoginRespVO login(@Valid AppAuthLoginReqVO reqVO);

    /**
     * 注册求职者账号
     *
     * @param reqVO 注册信息
     * @return 注册结果
     */
    AppAuthLoginRespVO register(@Valid AppAuthRegisterReqVO reqVO);

    /**
     * 基于 token 退出登录
     *
     * @param token token
     */
    void logout(String token);
    void logout(HttpServletRequest request);

    /**
     * 修改密码
     *
     * @param userId 用户编号
     * @param reqVO 密码信息
     */
    void updatePassword(Long userId, AppAuthUpdatePasswordReqVO reqVO);

    /**
     * 重置密码
     *
     * @param reqVO 重置信息
     */
    void resetPassword(@Valid AppAuthResetPasswordReqVO reqVO);

    /**
     * 刷新访问令牌
     *
     * @param refreshToken 刷新令牌
     * @return 登录结果
     */
    AppAuthLoginRespVO refreshToken(String refreshToken);
}
