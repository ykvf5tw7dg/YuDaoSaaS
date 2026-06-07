package com.jyc.module.recruit.dal.mysql;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jyc.module.recruit.controller.admin.vo.ConsultationVO;
import com.jyc.module.recruit.dal.dataobject.ConsultationDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 体验官咨询 Mapper
 */
@Mapper
public interface ConsultationMapper extends BaseMapper<ConsultationDO> {

    /**
     * 分页查询咨询记录（JOIN experience_application 和 experience_report）
     *
     * @param page   分页参数
     * @param status 状态筛选（可选）
     * @return 分页结果
     */
    Page<ConsultationVO> selectPageWithJoin(Page<ConsultationVO> page, @Param("status") String status);
}
