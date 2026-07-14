package cn.iocoder.yudao.module.hrm.service.recruit;

import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitPostTypeDO;

import java.util.List;

/**
 * 招聘职位类型 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmRecruitPostTypeService {

    /**
     * 获得招聘职位类型列表
     *
     * @param status 状态
     * @return 招聘职位类型列表
     */
    List<HrmRecruitPostTypeDO> getRecruitPostTypeList(Integer status);

}
