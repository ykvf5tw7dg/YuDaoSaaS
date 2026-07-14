package cn.iocoder.yudao.module.hrm.service.recruit;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitPostTypeDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.recruit.HrmRecruitPostTypeMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * {@link HrmRecruitPostTypeServiceImpl} 的单元测试类
 *
 * @author 芋道源码
 */
@Import(HrmRecruitPostTypeServiceImpl.class)
public class HrmRecruitPostTypeServiceImplTest extends BaseDbUnitTest {

    @Resource
    private HrmRecruitPostTypeServiceImpl recruitPostTypeService;

    @Resource
    private HrmRecruitPostTypeMapper recruitPostTypeMapper;

    @Test
    public void testGetRecruitPostTypeList() {
        HrmRecruitPostTypeDO secondPostType = createPostType("Java 开发", 20,
                CommonStatusEnum.ENABLE.getStatus());
        HrmRecruitPostTypeDO firstPostType = createPostType("产品", 10,
                CommonStatusEnum.ENABLE.getStatus());
        createPostType("停用类型", 1, CommonStatusEnum.DISABLE.getStatus());

        List<HrmRecruitPostTypeDO> list = recruitPostTypeService.getRecruitPostTypeList(
                CommonStatusEnum.ENABLE.getStatus());

        assertEquals(List.of(firstPostType.getId(), secondPostType.getId()),
                list.stream().map(HrmRecruitPostTypeDO::getId).toList());
    }

    private HrmRecruitPostTypeDO createPostType(String name, Integer sort, Integer status) {
        HrmRecruitPostTypeDO postType = new HrmRecruitPostTypeDO()
                .setName(name)
                .setParentId(0L)
                .setSort(sort)
                .setStatus(status);
        recruitPostTypeMapper.insert(postType);
        return postType;
    }

}
