package cn.iocoder.yudao.module.infra.service.demo;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.SortingField;
import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;
import cn.iocoder.yudao.module.infra.controller.admin.demo.demo01.vo.Demo01ContactPageReqVOSortable;
import cn.iocoder.yudao.module.infra.controller.admin.demo.demo01.vo.Demo01ContactRespVO;
import cn.iocoder.yudao.module.infra.dal.dataobject.demo.demo01.Demo01ContactDO;
import cn.iocoder.yudao.module.infra.dal.mysql.demo.demo01.Demo01ContactMapper;
import cn.iocoder.yudao.module.infra.service.demo.demo01.Demo01ContactServiceImpl;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static cn.iocoder.yudao.framework.test.core.util.RandomUtils.randomPojo;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * @version 1.0
 * @description Demo01ContactServiceImplTest
 * @date 2025/9/4 10:57:16
 */
@Import(Demo01ContactServiceImpl.class)
public class Demo01ContactServiceImplTest extends BaseDbUnitTest {

    @Resource
    private Demo01ContactServiceImpl demo01ContactService;

    @Resource
    private Demo01ContactMapper demo01ContactMapper;

    @Test
    public void testGetDemo01ContactPageSortable_orderByNameAsc() {
        // mock 数据：名字无序
        Demo01ContactDO contact1 = randomPojo(Demo01ContactDO.class, o -> o.setName("Tom").setSex(1));
        Demo01ContactDO contact2 = randomPojo(Demo01ContactDO.class, o -> o.setName("Alice").setSex(1));
        Demo01ContactDO contact3 = randomPojo(Demo01ContactDO.class, o -> o.setName("Bob").setSex(1));
        demo01ContactMapper.insert(contact1);
        demo01ContactMapper.insert(contact2);
        demo01ContactMapper.insert(contact3);

        // 构造请求
        Demo01ContactPageReqVOSortable reqVO = new Demo01ContactPageReqVOSortable();
        reqVO.setPageNo(1);
        reqVO.setPageSize(10);
        reqVO.setSortingFields(Collections.singletonList(
                new SortingField().setField("name").setOrder("asc")
        ));

        // 调用
        PageResult<Demo01ContactRespVO> pageResult = demo01ContactService.getDemo01ContactPageSortable(reqVO);

        // 断言顺序
        List<String> names = CollectionUtils.convertList(pageResult.getList(), Demo01ContactRespVO::getName);
        assertEquals(Arrays.asList("Alice", "Bob", "Tom"), names);
    }

    @Test
    public void testGetDemo01ContactPageSortable_orderByCreateTimeDesc() {
        // mock 数据：createTime 不同
        Demo01ContactDO contact1 = randomPojo(Demo01ContactDO.class, o -> {
            o.setName("C1");
            o.setSex(1);
            o.setCreateTime(LocalDateTime.of(2023, 1, 1, 10, 0));
        });
        Demo01ContactDO contact2 = randomPojo(Demo01ContactDO.class, o -> {
            o.setName("C2");
            o.setSex(1);
            o.setCreateTime(LocalDateTime.of(2023, 1, 2, 10, 0));
        });
        Demo01ContactDO contact3 = randomPojo(Demo01ContactDO.class, o -> {
            o.setName("C3");
            o.setSex(1);
            o.setCreateTime(LocalDateTime.of(2023, 1, 3, 10, 0));
        });
        demo01ContactMapper.insert(contact1);
        demo01ContactMapper.insert(contact2);
        demo01ContactMapper.insert(contact3);

        // 构造请求
        Demo01ContactPageReqVOSortable reqVO = new Demo01ContactPageReqVOSortable();
        reqVO.setPageNo(1);
        reqVO.setPageSize(10);
        reqVO.setSortingFields(Collections.singletonList(
                new SortingField().setField("create_time").setOrder("desc")
        ));

        // 调用
        PageResult<Demo01ContactRespVO> pageResult = demo01ContactService.getDemo01ContactPageSortable(reqVO);

        // 断言顺序
        List<String> names = CollectionUtils.convertList(pageResult.getList(), Demo01ContactRespVO::getName);
        assertEquals(Arrays.asList("C3", "C2", "C1"), names);
    }
}
