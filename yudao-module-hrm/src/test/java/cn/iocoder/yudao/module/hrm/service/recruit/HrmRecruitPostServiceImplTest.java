package cn.iocoder.yudao.module.hrm.service.recruit;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.post.HrmRecruitPostPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.post.HrmRecruitPostSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.post.HrmRecruitPostStatusReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitPostDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitPostTypeDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.recruit.HrmRecruitPostMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.recruit.HrmRecruitPostTypeMapper;
import cn.iocoder.yudao.module.hrm.enums.recruit.HrmRecruitPostStatusEnum;
import jakarta.annotation.Resource;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.assertPojoEquals;
import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.assertServiceException;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_POST_TYPE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link HrmRecruitPostServiceImpl} 的单元测试类
 *
 * @author 芋道源码
 */
@Import({HrmRecruitPostServiceImpl.class, HrmRecruitPostTypeServiceImpl.class})
public class HrmRecruitPostServiceImplTest extends BaseDbUnitTest {

    @Resource
    private HrmRecruitPostServiceImpl recruitPostService;

    @Resource
    private HrmRecruitPostMapper recruitPostMapper;
    @Resource
    private HrmRecruitPostTypeMapper recruitPostTypeMapper;

    @Test
    public void testCreateRecruitPost_success() {
        // 准备参数
        HrmRecruitPostTypeDO postType = createPostType("Java 开发");
        HrmRecruitPostSaveReqVO createReqVO = createPostReqVO(postType.getId());

        // 调用
        Long postId = recruitPostService.createRecruitPost(createReqVO);

        // 断言
        assertNotNull(postId);
        HrmRecruitPostDO recruitPost = recruitPostMapper.selectById(postId);
        assertPojoEquals(createReqVO, recruitPost, "id", "status");
        assertEquals(HrmRecruitPostStatusEnum.RECRUITING.getStatus(), recruitPost.getStatus());
    }

    @Test
    public void testCreateRecruitPost_postTypeNotExists() {
        HrmRecruitPostSaveReqVO createReqVO = createPostReqVO(Long.MAX_VALUE);

        assertServiceException(() -> recruitPostService.createRecruitPost(createReqVO),
                RECRUIT_POST_TYPE_NOT_EXISTS);
    }

    @Test
    public void testUpdateRecruitPost_success() {
        // mock 数据
        HrmRecruitPostTypeDO postType = createPostType("Java 开发");
        HrmRecruitPostDO dbRecruitPost = createPost("Java 工程师",
                HrmRecruitPostStatusEnum.STOPPED.getStatus(), postType.getId());
        // 准备参数
        HrmRecruitPostSaveReqVO updateReqVO = createPostReqVO(postType.getId()).setId(dbRecruitPost.getId());
        updateReqVO.setPostName("Java 高级工程师");

        // 调用
        recruitPostService.updateRecruitPost(updateReqVO);

        // 断言
        HrmRecruitPostDO recruitPost = recruitPostMapper.selectById(dbRecruitPost.getId());
        assertPojoEquals(updateReqVO, recruitPost);
        assertEquals(HrmRecruitPostStatusEnum.STOPPED.getStatus(), recruitPost.getStatus());
    }

    @Test
    public void testGetRecruitPostPage() {
        HrmRecruitPostDO dbRecruitPost = createPost("Java 开发工程师",
                HrmRecruitPostStatusEnum.RECRUITING.getStatus(), 100L, 1, 310100, 200L);
        createPost("Java 部门差异", HrmRecruitPostStatusEnum.RECRUITING.getStatus(),
                101L, 1, 310100, 200L);
        createPost("Java 性质差异", HrmRecruitPostStatusEnum.RECRUITING.getStatus(),
                100L, 2, 310100, 200L);
        createPost("Java 城市差异", HrmRecruitPostStatusEnum.RECRUITING.getStatus(),
                100L, 1, 110100, 200L);
        createPost("Java 负责人差异", HrmRecruitPostStatusEnum.RECRUITING.getStatus(),
                100L, 1, 310100, 201L);
        createPost("Java 停止招聘", HrmRecruitPostStatusEnum.STOPPED.getStatus(),
                100L, 1, 310100, 200L);
        HrmRecruitPostPageReqVO pageReqVO = new HrmRecruitPostPageReqVO();
        pageReqVO.setPostName("Java");
        pageReqVO.setJobNature(1);
        pageReqVO.setAreaId(310100);
        pageReqVO.setDeptId(100L);
        pageReqVO.setOwnerEmployeeId(200L);
        pageReqVO.setStatus(HrmRecruitPostStatusEnum.RECRUITING.getStatus());

        PageResult<HrmRecruitPostDO> pageResult = recruitPostService.getRecruitPostPage(pageReqVO);

        assertEquals(1L, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbRecruitPost, pageResult.getList().get(0));
    }

    @Test
    public void testGetRecruitPostSimpleList() {
        HrmRecruitPostDO enabledPost = createPost("Java 开发工程师",
                HrmRecruitPostStatusEnum.RECRUITING.getStatus(), null);
        createPost("Go 开发工程师", HrmRecruitPostStatusEnum.STOPPED.getStatus(), null);

        List<HrmRecruitPostDO> list = recruitPostService.getRecruitPostSimpleList();

        assertEquals(List.of(enabledPost.getId()), list.stream().map(HrmRecruitPostDO::getId).toList());
    }

    @Test
    public void testGetRecruitPostList_empty() {
        assertTrue(recruitPostService.getRecruitPostList(List.of()).isEmpty());
    }

    @Test
    public void testUpdateRecruitPostStatus_success() {
        HrmRecruitPostDO dbRecruitPost = createPost("Java 开发工程师",
                HrmRecruitPostStatusEnum.RECRUITING.getStatus(), null);
        HrmRecruitPostStatusReqVO reqVO = new HrmRecruitPostStatusReqVO();
        reqVO.setId(dbRecruitPost.getId());
        reqVO.setStatus(HrmRecruitPostStatusEnum.STOPPED.getStatus());
        reqVO.setStopReason("招聘暂停");

        recruitPostService.updateRecruitPostStatus(reqVO);

        HrmRecruitPostDO recruitPost = recruitPostMapper.selectById(dbRecruitPost.getId());
        assertEquals(HrmRecruitPostStatusEnum.STOPPED.getStatus(), recruitPost.getStatus());
        assertEquals("招聘暂停", recruitPost.getStopReason());
    }

    @Test
    public void testGetRecruitPostStatusCount() {
        createPost("Java 开发工程师", HrmRecruitPostStatusEnum.RECRUITING.getStatus(), null);
        createPost("Go 开发工程师", HrmRecruitPostStatusEnum.RECRUITING.getStatus(), null);
        createPost("产品经理", HrmRecruitPostStatusEnum.STOPPED.getStatus(), null);
        HrmRecruitPostPageReqVO pageReqVO = new HrmRecruitPostPageReqVO();
        pageReqVO.setPostName("开发工程师");

        Map<Integer, Long> countMap = recruitPostService.getRecruitPostStatusCount(pageReqVO);

        assertEquals(2L, countMap.get(HrmRecruitPostStatusEnum.RECRUITING.getStatus()));
        assertFalse(countMap.containsKey(HrmRecruitPostStatusEnum.STOPPED.getStatus()));
    }

    @Test
    public void testCreateRecruitPost_recruitNumInvalid() {
        Validator validator = Validation.buildDefaultValidatorFactory().getValidator();
        HrmRecruitPostSaveReqVO reqVO = createPostReqVO(1L);
        reqVO.setRecruitNum(null);
        assertEquals(1, validator.validate(reqVO).size());

        reqVO.setRecruitNum(-1);
        assertEquals(1, validator.validate(reqVO).size());

        reqVO.setRecruitNum(0);
        assertTrue(validator.validate(reqVO).isEmpty());
    }

    @Test
    public void testRecruitPostSaveReqVO_rangeInvalid() {
        Validator validator = Validation.buildDefaultValidatorFactory().getValidator();
        HrmRecruitPostSaveReqVO reqVO = createPostReqVO(1L);

        reqVO.setMinSalary(new BigDecimal("20000"));
        reqVO.setMaxSalary(new BigDecimal("10000"));
        assertEquals("薪资范围不正确", validator.validate(reqVO).iterator().next().getMessage());

        reqVO.setMinSalary(new BigDecimal("10000"));
        reqVO.setMaxSalary(new BigDecimal("20000"));
        reqVO.setMinAge(40);
        reqVO.setMaxAge(20);
        assertEquals("年龄范围不正确", validator.validate(reqVO).iterator().next().getMessage());

        reqVO.setMinAge(-1);
        reqVO.setMaxAge(-1);
        reqVO.setMinSalary(BigDecimal.valueOf(-1));
        reqVO.setMaxSalary(BigDecimal.valueOf(-1));
        reqVO.setSalaryUnit(-1);
        assertTrue(validator.validate(reqVO).isEmpty());
    }

    @Test
    public void testRecruitPostStatusReqVO_stopReasonInvalid() {
        Validator validator = Validation.buildDefaultValidatorFactory().getValidator();
        HrmRecruitPostStatusReqVO reqVO = new HrmRecruitPostStatusReqVO();
        reqVO.setId(1L);
        reqVO.setStatus(HrmRecruitPostStatusEnum.STOPPED.getStatus());
        reqVO.setStopReason("   ");

        assertEquals("停止招聘时，停止原因不能为空",
                validator.validate(reqVO).iterator().next().getMessage());

        reqVO.setStopReason("a".repeat(256));
        assertEquals("停止原因不能超过 255 个字符",
                validator.validate(reqVO).iterator().next().getMessage());
    }

    private HrmRecruitPostTypeDO createPostType(String name) {
        HrmRecruitPostTypeDO postType = new HrmRecruitPostTypeDO()
                .setName(name)
                .setParentId(0L)
                .setSort(1)
                .setStatus(0);
        recruitPostTypeMapper.insert(postType);
        return postType;
    }

    private HrmRecruitPostDO createPost(String postName, Integer status, Long postTypeId) {
        HrmRecruitPostDO post = new HrmRecruitPostDO()
                .setPostName(postName)
                .setRecruitNum(2)
                .setPostTypeId(postTypeId)
                .setStatus(status);
        recruitPostMapper.insert(post);
        return recruitPostMapper.selectById(post.getId());
    }

    private HrmRecruitPostDO createPost(String postName, Integer status, Long deptId, Integer jobNature,
                                        Integer areaId, Long ownerEmployeeId) {
        HrmRecruitPostDO post = new HrmRecruitPostDO()
                .setPostName(postName)
                .setDeptId(deptId)
                .setJobNature(jobNature)
                .setAreaId(areaId)
                .setRecruitNum(2)
                .setOwnerEmployeeId(ownerEmployeeId)
                .setStatus(status);
        recruitPostMapper.insert(post);
        return recruitPostMapper.selectById(post.getId());
    }

    private HrmRecruitPostSaveReqVO createPostReqVO(Long postTypeId) {
        HrmRecruitPostSaveReqVO reqVO = new HrmRecruitPostSaveReqVO();
        reqVO.setPostName("Java 开发工程师");
        reqVO.setDeptId(100L);
        reqVO.setJobNature(1);
        reqVO.setAreaId(310100);
        reqVO.setRecruitNum(2);
        reqVO.setPostTypeId(postTypeId);
        return reqVO;
    }

}
