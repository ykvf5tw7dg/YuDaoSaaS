package com.jyc.module.recruit.service.impl;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jyc.module.recruit.controller.admin.vo.ConsultationVO;
import com.jyc.module.recruit.dal.dataobject.ConsultationDO;
import com.jyc.module.recruit.dal.mysql.ConsultationMapper;
import com.jyc.module.recruit.service.ConsultationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;

/**
 * 体验官咨询 Service 实现
 */
@Slf4j
@Service
public class ConsultationServiceImpl implements ConsultationService {

    @Resource
    private ConsultationMapper consultationMapper;

    @Override
    public PageResult<ConsultationVO> getConsultationPage(Integer pageNo, Integer pageSize, String status) {
        Page<ConsultationVO> page = new Page<>(pageNo, pageSize);
        Page<ConsultationVO> result = consultationMapper.selectPageWithJoin(page, status);
        return new PageResult<>(result.getRecords(), result.getTotal());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void markContacted(Long id, LocalDateTime contactTime, String contactNote) {
        ConsultationDO consultation = consultationMapper.selectById(id);
        if (consultation == null) {
            log.warn("咨询记录不存在: id={}", id);
            return;
        }

        LambdaUpdateWrapper<ConsultationDO> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(ConsultationDO::getId, id)
                .set(ConsultationDO::getStatus, "contacted")
                .set(ConsultationDO::getContactTime, contactTime)
                .set(ConsultationDO::getContactNote, contactNote);

        consultationMapper.update(null, wrapper);
        log.info("标记已联系成功: id={}, contactTime={}", id, contactTime);
    }
}
