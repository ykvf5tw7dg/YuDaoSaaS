package com.jyc.module.recruit.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.vo.ConsultationVO;

import java.time.LocalDateTime;

/**
 * 体验官咨询 Service 接口
 */
public interface ConsultationService {

    /**
     * 分页查询咨询记录
     *
     * @param pageNo   页码
     * @param pageSize 每页条数
     * @return 分页结果
     */
    PageResult<ConsultationVO> getConsultationPage(Integer pageNo, Integer pageSize, String status);

    /**
     * 标记已联系
     *
     * @param id          咨询ID
     * @param contactTime 联系时间
     * @param contactNote 联系备注
     */
    void markContacted(Long id, LocalDateTime contactTime, String contactNote);
}
