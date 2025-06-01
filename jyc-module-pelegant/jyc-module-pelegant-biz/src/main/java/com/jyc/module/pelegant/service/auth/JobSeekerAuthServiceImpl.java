package com.jyc.module.pelegant.service.auth;

import cn.iocoder.yudao.framework.common.enums.UserTypeEnum;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.module.system.api.oauth2.OAuth2TokenApi;
import cn.iocoder.yudao.module.system.api.oauth2.dto.OAuth2AccessTokenCreateReqDTO;
import cn.iocoder.yudao.module.system.api.oauth2.dto.OAuth2AccessTokenRespDTO;
import java.time.LocalDateTime;
import java.time.Duration;
import com.jyc.module.pelegant.controller.app.auth.vo.*;
import com.jyc.module.pelegant.dal.dataobject.JobSeekerDO;
import com.jyc.module.pelegant.dal.mysql.JobSeekerMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import cn.iocoder.yudao.framework.security.config.SecurityProperties;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import static cn.iocoder.yudao.module.system.enums.oauth2.OAuth2ClientConstants.CLIENT_ID_DEFAULT;

@Service
public class JobSeekerAuthServiceImpl implements JobSeekerAuthService {

    @Resource
    private JobSeekerMapper jobSeekerMapper;
    @Resource
    private PasswordEncoder passwordEncoder;
    @Resource
    private OAuth2TokenApi oauth2TokenApi;
    @Resource
    private SecurityProperties securityProperties;

    @Override
    public AppAuthLoginRespVO login(AppAuthLoginReqVO reqVO) {
        JobSeekerDO jobSeeker = jobSeekerMapper.selectByEmail(reqVO.getEmail());
        if (jobSeeker == null) {
            throw new RuntimeException("邮箱未注册");
        }

        if (!passwordEncoder.matches(reqVO.getPassword(), jobSeeker.getPassword())) {
            throw new RuntimeException("密码不正确");
        }

        // 创建Token令牌
        OAuth2AccessTokenRespDTO accessTokenRespDTO = oauth2TokenApi.createAccessToken(
                new OAuth2AccessTokenCreateReqDTO()
                        .setUserId(jobSeeker.getId())
                        .setUserType(UserTypeEnum.MEMBER.getValue())
                        .setClientId(CLIENT_ID_DEFAULT));
        
        AppAuthLoginRespVO respVO = new AppAuthLoginRespVO();
        respVO.setUserId(jobSeeker.getId());
        respVO.setAccessToken(accessTokenRespDTO.getAccessToken());
        respVO.setRefreshToken(accessTokenRespDTO.getRefreshToken());
        respVO.setExpiresIn(Duration.between(LocalDateTime.now(), accessTokenRespDTO.getExpiresTime()).getSeconds());
        return respVO;
    }

    @Override
    public AppAuthLoginRespVO register(AppAuthRegisterReqVO reqVO) {
        if (jobSeekerMapper.selectByEmail(reqVO.getEmail()) != null) {
            throw new RuntimeException("邮箱已被注册");
        }

        JobSeekerDO jobSeeker = new JobSeekerDO();
        jobSeeker.setEmail(reqVO.getEmail());
        jobSeeker.setName(reqVO.getName());
        jobSeeker.setMobile(reqVO.getMobile());
        
        String password = reqVO.getMobile().substring(reqVO.getMobile().length() - 6);
        jobSeeker.setPassword(passwordEncoder.encode(password));
        
        jobSeekerMapper.insert(jobSeeker);
        return login(new AppAuthLoginReqVO().setEmail(reqVO.getEmail()).setPassword(password));
    }

    @Override
    public void logout(String token) {
        oauth2TokenApi.removeAccessToken(token);
    }

    @Override
    public void logout(HttpServletRequest request) {
        String token = SecurityFrameworkUtils.obtainAuthorization(request, securityProperties.getTokenHeader(), 
            securityProperties.getTokenParameter());
        if (token != null) {
            oauth2TokenApi.removeAccessToken(token);
        }
    }

    @Override
    public void updatePassword(Long userId, AppAuthUpdatePasswordReqVO reqVO) {
        JobSeekerDO jobSeeker = jobSeekerMapper.selectById(userId);
        if (!passwordEncoder.matches(reqVO.getOldPassword(), jobSeeker.getPassword())) {
            throw new RuntimeException("旧密码不正确");
        }

        JobSeekerDO updateObj = new JobSeekerDO();
        updateObj.setId(userId);
        updateObj.setPassword(passwordEncoder.encode(reqVO.getNewPassword()));
        jobSeekerMapper.updateById(updateObj);
    }

    @Override
    public void resetPassword(AppAuthResetPasswordReqVO reqVO) {
        JobSeekerDO jobSeeker = jobSeekerMapper.selectByEmail(reqVO.getEmail());
        if (jobSeeker == null) {
            throw new RuntimeException("邮箱未注册");
        }

        JobSeekerDO updateObj = new JobSeekerDO();
        updateObj.setId(jobSeeker.getId());
        updateObj.setPassword(passwordEncoder.encode(reqVO.getPassword()));
        jobSeekerMapper.updateById(updateObj);
    }

    @Override
    public AppAuthLoginRespVO refreshToken(String refreshToken) {
        OAuth2AccessTokenRespDTO accessTokenRespDTO = oauth2TokenApi.refreshAccessToken(
                refreshToken, CLIENT_ID_DEFAULT);
        
        AppAuthLoginRespVO respVO = new AppAuthLoginRespVO();
        respVO.setUserId(accessTokenRespDTO.getUserId());
        respVO.setAccessToken(accessTokenRespDTO.getAccessToken());
        respVO.setRefreshToken(accessTokenRespDTO.getRefreshToken());
        respVO.setExpiresIn(Duration.between(LocalDateTime.now(), accessTokenRespDTO.getExpiresTime()).getSeconds());
        return respVO;
    }
}
