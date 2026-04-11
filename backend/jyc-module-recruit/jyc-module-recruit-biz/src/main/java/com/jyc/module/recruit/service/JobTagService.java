package com.jyc.module.recruit.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.vo.jobtag.JobTagCreateReqVO;
import com.jyc.module.recruit.controller.admin.vo.jobtag.JobTagPageReqVO;
import com.jyc.module.recruit.controller.admin.vo.jobtag.JobTagUpdateReqVO;
import com.jyc.module.recruit.dal.dataobject.JobTagDO;

import javax.validation.Valid;
import java.util.Collection;
import java.util.List;

/**
 * 职位标签 Service 接口
 */
public interface JobTagService {

    /**
     * 创建职位标签
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTag(@Valid JobTagCreateReqVO createReqVO);

    /**
     * 更新职位标签
     *
     * @param updateReqVO 更新信息
     */
    void updateTag(@Valid JobTagUpdateReqVO updateReqVO);

    /**
     * 删除职位标签
     *
     * @param id 编号
     */
    void deleteTag(Long id);

    /**
     * 获得职位标签
     *
     * @param id 编号
     * @return 职位标签
     */
    JobTagDO getTag(Long id);

    /**
     * 获得职位标签列表
     *
     * @param ids 编号
     * @return 职位标签列表
     */
    List<JobTagDO> getTagList(Collection<Long> ids);

    /**
     * 获得职位标签分页
     *
     * @param pageReqVO 分页查询
     * @return 职位标签分页
     */
    PageResult<JobTagDO> getTagPage(JobTagPageReqVO pageReqVO);

    /**
     * 获取标签列表
     *
     * @return 标签列表
     */
    List<JobTagDO> getTagList();
}