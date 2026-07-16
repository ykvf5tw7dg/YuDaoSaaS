package cn.iocoder.yudao.module.hrm.service.recruit;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.post.HrmRecruitPostPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.post.HrmRecruitPostSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.post.HrmRecruitPostStatusReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitPostDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.recruit.HrmRecruitPostMapper;
import cn.iocoder.yudao.module.hrm.enums.recruit.HrmRecruitPostStatusEnum;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_POST_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.*;

/**
 * 招聘职位 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmRecruitPostServiceImpl implements HrmRecruitPostService {

    @Resource
    private HrmRecruitPostMapper recruitPostMapper;

    @Resource
    private HrmRecruitPostTypeService recruitPostTypeService;

    @Override
    @LogRecord(type = HRM_RECRUIT_POST_TYPE, subType = HRM_RECRUIT_POST_CREATE_SUB_TYPE,
            bizNo = "{{#recruitPostId}}", success = HRM_RECRUIT_POST_CREATE_SUCCESS)
    public Long createRecruitPost(HrmRecruitPostSaveReqVO createReqVO) {
        // 校验招聘职位类型是否存在
        recruitPostTypeService.validateRecruitPostTypeExists(createReqVO.getPostTypeId());

        // 插入招聘职位。新职位统一为招聘中状态，后续通过状态接口停止招聘
        HrmRecruitPostDO recruitPost = BeanUtils.toBean(createReqVO, HrmRecruitPostDO.class)
                .setStatus(HrmRecruitPostStatusEnum.RECRUITING.getStatus());
        recruitPostMapper.insert(recruitPost);

        // 记录操作日志上下文
        LogRecordContext.putVariable("recruitPostId", recruitPost.getId());
        return recruitPost.getId();
    }

    @Override
    @LogRecord(type = HRM_RECRUIT_POST_TYPE, subType = HRM_RECRUIT_POST_UPDATE_SUB_TYPE,
            bizNo = "{{#updateReqVO.id}}", success = HRM_RECRUIT_POST_UPDATE_SUCCESS)
    public void updateRecruitPost(HrmRecruitPostSaveReqVO updateReqVO) {
        // 校验招聘职位、招聘职位类型是否存在
        HrmRecruitPostDO recruitPost = validateRecruitPostExists(updateReqVO.getId());
        recruitPostTypeService.validateRecruitPostTypeExists(updateReqVO.getPostTypeId());

        // 更新招聘职位
        recruitPostMapper.updateById(BeanUtils.toBean(updateReqVO, HrmRecruitPostDO.class));

        // 记录操作日志上下文
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT,
                BeanUtils.toBean(recruitPost, HrmRecruitPostSaveReqVO.class));
    }

    @Override
    public HrmRecruitPostDO getRecruitPost(Long id) {
        return recruitPostMapper.selectById(id);
    }

    @Override
    public HrmRecruitPostDO validateRecruitPostExists(Long id) {
        HrmRecruitPostDO recruitPost = id != null ? recruitPostMapper.selectById(id) : null;
        if (recruitPost == null) {
            throw exception(RECRUIT_POST_NOT_EXISTS);
        }
        return recruitPost;
    }

    @Override
    public List<HrmRecruitPostDO> getRecruitPostList() {
        return recruitPostMapper.selectList();
    }

    @Override
    public List<HrmRecruitPostDO> getRecruitPostList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return recruitPostMapper.selectByIds(ids);
    }

    @Override
    public PageResult<HrmRecruitPostDO> getRecruitPostPage(HrmRecruitPostPageReqVO pageReqVO) {
        return recruitPostMapper.selectPage(pageReqVO);
    }

    @Override
    public List<HrmRecruitPostDO> getRecruitPostSimpleList() {
        return recruitPostMapper.selectListByStatus(HrmRecruitPostStatusEnum.RECRUITING.getStatus());
    }

    @Override
    @LogRecord(type = HRM_RECRUIT_POST_TYPE, subType = HRM_RECRUIT_POST_UPDATE_STATUS_SUB_TYPE,
            bizNo = "{{#reqVO.id}}", success = HRM_RECRUIT_POST_UPDATE_STATUS_SUCCESS)
    public void updateRecruitPostStatus(HrmRecruitPostStatusReqVO reqVO) {
        // 校验招聘职位是否存在
        HrmRecruitPostDO recruitPost = validateRecruitPostExists(reqVO.getId());

        // 更新招聘职位状态
        HrmRecruitPostDO updateObj = BeanUtils.toBean(reqVO, HrmRecruitPostDO.class);
        if (HrmRecruitPostStatusEnum.STOPPED.getStatus().equals(reqVO.getStatus())) {
            updateObj.setStopReason(reqVO.getStopReason());
        } else {
            updateObj.setStopReason("");
        }
        recruitPostMapper.updateById(updateObj);

        // 记录操作日志上下文
        LogRecordContext.putVariable("recruitPost", recruitPost);
    }

    @Override
    public Map<Integer, Long> getRecruitPostStatusCount(HrmRecruitPostPageReqVO pageReqVO) {
        return recruitPostMapper.selectCountMapByStatus(pageReqVO);
    }

}
