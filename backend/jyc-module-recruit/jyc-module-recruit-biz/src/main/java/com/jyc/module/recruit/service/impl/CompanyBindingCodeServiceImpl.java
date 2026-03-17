package com.jyc.module.recruit.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.jyc.module.recruit.controller.admin.dto.response.CompanyBindingCodeResponse;
import com.jyc.module.recruit.dal.dataobject.CompanyBindingCodeDO;
import com.jyc.module.recruit.dal.dataobject.CompanyInfoDO;
import com.jyc.module.recruit.dal.mysql.CompanyBindingCodeMapper;
import com.jyc.module.recruit.dal.mysql.CompanyInfoMapper;
import com.jyc.module.recruit.service.CompanyBindingCodeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.LocalDateTime;

/**
 * 企业绑定码 Service 实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CompanyBindingCodeServiceImpl implements CompanyBindingCodeService {

    private final CompanyBindingCodeMapper bindingCodeMapper;
    private final CompanyInfoMapper companyInfoMapper;

    /**
     * 绑定码最大重试次数
     */
    private static final int MAX_RETRIES = 10;

    /**
     * 绑定码长度
     */
    private static final int CODE_LENGTH = 6;

    @Override
    @Transactional
    public CompanyBindingCodeResponse generateBindingCode(Integer companyId) {
        // 验证企业是否存在
        CompanyInfoDO company = companyInfoMapper.selectById(companyId);
        if (company == null || company.getDeleted() == 1) {
            throw new RuntimeException("企业不存在");
        }

        // 检查是否已有绑定码
        CompanyBindingCodeDO existingCode = bindingCodeMapper.selectByCompanyId(companyId);
        if (existingCode != null) {
            // 已存在，返回现有的
            return convertToResponse(existingCode, company.getCompanyName());
        }

        // 生成新的唯一绑定码
        String bindingCode = generateUniqueBindingCode();

        // 创建绑定码记录
        CompanyBindingCodeDO codeDO = new CompanyBindingCodeDO();
        codeDO.setCompanyId(companyId);
        codeDO.setBindingCode(bindingCode);
        codeDO.setCodeVersion(1);
        codeDO.setStatus(1);
        codeDO.setCreateTime(LocalDateTime.now());

        bindingCodeMapper.insert(codeDO);
        log.info("为企业 {} 生成绑定码: {}", companyId, bindingCode);

        return convertToResponse(codeDO, company.getCompanyName());
    }

    @Override
    public CompanyBindingCodeResponse getBindingCode(Integer companyId) {
        // 验证企业是否存在
        CompanyInfoDO company = companyInfoMapper.selectById(companyId);
        if (company == null || company.getDeleted() == 1) {
            return null;
        }

        CompanyBindingCodeDO codeDO = bindingCodeMapper.selectByCompanyId(companyId);
        if (codeDO == null) {
            return null;
        }

        return convertToResponse(codeDO, company.getCompanyName());
    }

    @Override
    @Transactional
    public CompanyBindingCodeResponse refreshBindingCode(Integer companyId) {
        // 验证企业是否存在
        CompanyInfoDO company = companyInfoMapper.selectById(companyId);
        if (company == null || company.getDeleted() == 1) {
            throw new RuntimeException("企业不存在");
        }

        // 生成新的唯一绑定码
        String newBindingCode = generateUniqueBindingCode();

        // 查找现有记录
        CompanyBindingCodeDO existingCode = bindingCodeMapper.selectByCompanyId(companyId);

        if (existingCode != null) {
            // 更新现有记录
            LambdaUpdateWrapper<CompanyBindingCodeDO> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(CompanyBindingCodeDO::getId, existingCode.getId())
                    .set(CompanyBindingCodeDO::getBindingCode, newBindingCode)
                    .set(CompanyBindingCodeDO::getUpdateTime, LocalDateTime.now());
            
            int updated = bindingCodeMapper.update(null, updateWrapper);
            if (updated == 0) {
                throw new RuntimeException("绑定码刷新失败，请重试");
            }
            
            // 更新返回对象中的绑定码
            existingCode.setBindingCode(newBindingCode);
            
            log.info("刷新企业 {} 的绑定码: {}", companyId, newBindingCode);
            return convertToResponse(existingCode, company.getCompanyName());
        } else {
            // 创建新记录
            CompanyBindingCodeDO codeDO = new CompanyBindingCodeDO();
            codeDO.setCompanyId(companyId);
            codeDO.setBindingCode(newBindingCode);
            codeDO.setCodeVersion(1);
            codeDO.setStatus(1);
            codeDO.setCreateTime(LocalDateTime.now());

            bindingCodeMapper.insert(codeDO);
            log.info("为企业 {} 生成新绑定码: {}", companyId, newBindingCode);

            return convertToResponse(codeDO, company.getCompanyName());
        }
    }

    /**
     * 生成唯一的6位绑定码
     */
    private String generateUniqueBindingCode() {
        SecureRandom random = new SecureRandom();
        
        for (int i = 0; i < MAX_RETRIES; i++) {
            // 生成6位随机数字
            String code = String.format("%0" + CODE_LENGTH + "d", random.nextInt((int) Math.pow(10, CODE_LENGTH)));
            
            // 检查是否已存在
            CompanyBindingCodeDO existing = bindingCodeMapper.selectByBindingCode(code);
            if (existing == null) {
                return code;
            }
            
            log.debug("绑定码 {} 已存在，重试 {}/{}", code, i + 1, MAX_RETRIES);
        }
        
        throw new RuntimeException("无法生成唯一绑定码，请稍后重试");
    }

    /**
     * 转换为响应对象
     */
    private CompanyBindingCodeResponse convertToResponse(CompanyBindingCodeDO codeDO, String companyName) {
        CompanyBindingCodeResponse response = new CompanyBindingCodeResponse();
        response.setId(codeDO.getId());
        response.setCompanyId(codeDO.getCompanyId());
        response.setCompanyName(companyName);
        response.setBindingCode(codeDO.getBindingCode());
        response.setStatus(codeDO.getStatus());
        response.setExpireTime(codeDO.getExpireTime());
        response.setLastUsedTime(codeDO.getLastUsedTime());
        response.setCreateTime(codeDO.getCreateTime());
        response.setUpdateTime(codeDO.getUpdateTime());
        return response;
    }
}