package cn.iocoder.yudao.module.hrm.service.recruit;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.HrmRecruitStatusCountRespVO;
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

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.assertPojoEquals;
import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.assertServiceException;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_POST_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_POST_TYPE_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link HrmRecruitPostServiceImpl} 的单元测试类
 *
 * @author 芋道源码
 */
@Import(HrmRecruitPostServiceImpl.class)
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
        assertEquals(HrmRecruitPostStatusEnum.ENABLED.getStatus(), recruitPost.getStatus());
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
    public void testDeleteRecruitPost_success() {
        HrmRecruitPostDO dbRecruitPost = createPost("Java 工程师",
                HrmRecruitPostStatusEnum.ENABLED.getStatus(), null);

        recruitPostService.deleteRecruitPost(dbRecruitPost.getId());

        assertNull(recruitPostMapper.selectById(dbRecruitPost.getId()));
    }

    @Test
    public void testDeleteRecruitPost_notExists() {
        assertServiceException(() -> recruitPostService.deleteRecruitPost(Long.MAX_VALUE),
                RECRUIT_POST_NOT_EXISTS);
    }

    @Test
    public void testGetRecruitPostPage() {
        HrmRecruitPostDO dbRecruitPost = createPost("Java 开发工程师",
                HrmRecruitPostStatusEnum.ENABLED.getStatus(), null);
        createPost("Go 开发工程师", HrmRecruitPostStatusEnum.ENABLED.getStatus(), null);
        createPost("Java 实习生", HrmRecruitPostStatusEnum.STOPPED.getStatus(), null);
        HrmRecruitPostPageReqVO pageReqVO = new HrmRecruitPostPageReqVO();
        pageReqVO.setPostName("Java");
        pageReqVO.setStatus(HrmRecruitPostStatusEnum.ENABLED.getStatus());

        PageResult<HrmRecruitPostDO> pageResult = recruitPostService.getRecruitPostPage(pageReqVO);

        assertEquals(1L, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbRecruitPost, pageResult.getList().get(0));
    }

    @Test
    public void testGetRecruitPostSimpleList() {
        HrmRecruitPostDO enabledPost = createPost("Java 开发工程师",
                HrmRecruitPostStatusEnum.ENABLED.getStatus(), null);
        createPost("Go 开发工程师", HrmRecruitPostStatusEnum.STOPPED.getStatus(), null);

        List<HrmRecruitPostDO> list = recruitPostService.getRecruitPostSimpleList();

        assertEquals(List.of(enabledPost.getId()), list.stream().map(HrmRecruitPostDO::getId).toList());
    }

    @Test
    public void testUpdateRecruitPostStatus_success() {
        HrmRecruitPostDO dbRecruitPost = createPost("Java 开发工程师",
                HrmRecruitPostStatusEnum.ENABLED.getStatus(), null);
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
        createPost("Java 开发工程师", HrmRecruitPostStatusEnum.ENABLED.getStatus(), null);
        createPost("Go 开发工程师", HrmRecruitPostStatusEnum.ENABLED.getStatus(), null);
        createPost("产品经理", HrmRecruitPostStatusEnum.STOPPED.getStatus(), null);

        Map<Integer, Long> countMap = recruitPostService.getRecruitPostStatusCount().stream()
                .collect(Collectors.toMap(HrmRecruitStatusCountRespVO::getStatus,
                        HrmRecruitStatusCountRespVO::getCount));

        assertEquals(2L, countMap.get(HrmRecruitPostStatusEnum.ENABLED.getStatus()));
        assertEquals(1L, countMap.get(HrmRecruitPostStatusEnum.STOPPED.getStatus()));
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

    private HrmRecruitPostSaveReqVO createPostReqVO(Long postTypeId) {
        HrmRecruitPostSaveReqVO reqVO = new HrmRecruitPostSaveReqVO();
        reqVO.setPostName("Java 开发工程师");
        reqVO.setDeptId(100L);
        reqVO.setJobNature(1);
        reqVO.setCity("上海");
        reqVO.setRecruitNum(2);
        reqVO.setPostTypeId(postTypeId);
        return reqVO;
    }

}
