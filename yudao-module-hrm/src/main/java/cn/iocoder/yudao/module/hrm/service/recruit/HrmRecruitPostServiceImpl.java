package cn.iocoder.yudao.module.hrm.service.recruit;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.HrmRecruitStatusCountRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.post.HrmRecruitPostPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.post.HrmRecruitPostSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.post.HrmRecruitPostStatusReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitPostDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.recruit.HrmRecruitPostMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.recruit.HrmRecruitPostTypeMapper;
import cn.iocoder.yudao.module.hrm.enums.recruit.HrmRecruitPostStatusEnum;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_POST_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_POST_TYPE_NOT_EXISTS;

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
    private HrmRecruitPostTypeMapper recruitPostTypeMapper;

    @Override
    public Long createRecruitPost(HrmRecruitPostSaveReqVO createReqVO) {
        // 校验招聘职位类型是否存在
        validateRecruitPostTypeExists(createReqVO.getPostTypeId());

        // 插入招聘职位。新职位统一为启用状态，后续通过状态接口停用
        HrmRecruitPostDO recruitPost = BeanUtils.toBean(createReqVO, HrmRecruitPostDO.class)
                .setStatus(HrmRecruitPostStatusEnum.ENABLED.getStatus());
        recruitPostMapper.insert(recruitPost);
        return recruitPost.getId();
    }

    @Override
    public void updateRecruitPost(HrmRecruitPostSaveReqVO updateReqVO) {
        // 校验招聘职位、招聘职位类型是否存在
        validateRecruitPostExists(updateReqVO.getId());
        validateRecruitPostTypeExists(updateReqVO.getPostTypeId());

        // 更新招聘职位
        recruitPostMapper.updateById(BeanUtils.toBean(updateReqVO, HrmRecruitPostDO.class));
    }

    @Override
    public void deleteRecruitPost(Long id) {
        // 校验招聘职位是否存在
        validateRecruitPostExists(id);

        // 删除招聘职位
        recruitPostMapper.deleteById(id);
    }

    @Override
    public HrmRecruitPostDO getRecruitPost(Long id) {
        return recruitPostMapper.selectById(id);
    }

    @Override
    public PageResult<HrmRecruitPostDO> getRecruitPostPage(HrmRecruitPostPageReqVO pageReqVO) {
        return recruitPostMapper.selectPage(pageReqVO);
    }

    @Override
    public List<HrmRecruitPostDO> getRecruitPostSimpleList() {
        return recruitPostMapper.selectListByStatus(HrmRecruitPostStatusEnum.ENABLED.getStatus());
    }

    @Override
    public void updateRecruitPostStatus(HrmRecruitPostStatusReqVO reqVO) {
        // 校验招聘职位是否存在
        validateRecruitPostExists(reqVO.getId());

        // 更新招聘职位状态
        recruitPostMapper.updateById(BeanUtils.toBean(reqVO, HrmRecruitPostDO.class));
    }

    // TODO @AI：是不是可以直接在 SQL 里做统计，而不是在 Java 里做统计？如果数据量大，Java 里做统计可能会有性能问题。
    @Override
    public List<HrmRecruitStatusCountRespVO> getRecruitPostStatusCount() {
        Map<Integer, Long> countMap = recruitPostMapper.selectList().stream()
                .filter(recruitPost -> recruitPost.getStatus() != null)
                .collect(Collectors.groupingBy(HrmRecruitPostDO::getStatus, Collectors.counting()));
        return Arrays.stream(HrmRecruitPostStatusEnum.values())
                .map(status -> new HrmRecruitStatusCountRespVO(status.getStatus(), countMap.getOrDefault(status.getStatus(), 0L)))
                .toList();
    }

    private void validateRecruitPostExists(Long id) {
        if (id == null || recruitPostMapper.selectById(id) == null) {
            throw exception(RECRUIT_POST_NOT_EXISTS);
        }
    }

    private void validateRecruitPostTypeExists(Long id) {
        if (id != null && recruitPostTypeMapper.selectById(id) == null) {
            throw exception(RECRUIT_POST_TYPE_NOT_EXISTS);
        }
    }

}
