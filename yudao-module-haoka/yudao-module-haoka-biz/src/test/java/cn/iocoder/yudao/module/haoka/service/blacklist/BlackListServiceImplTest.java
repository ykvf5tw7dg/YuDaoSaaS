package cn.iocoder.yudao.module.haoka.service.blacklist;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import jakarta.annotation.Resource;

import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;

import cn.iocoder.yudao.module.haoka.controller.admin.blacklist.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.blacklist.BlackListDO;
import cn.iocoder.yudao.module.haoka.dal.mysql.blacklist.BlackListMapper;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

import jakarta.annotation.Resource;
import org.springframework.context.annotation.Import;
import java.util.*;
import java.time.LocalDateTime;

import static cn.hutool.core.util.RandomUtil.*;
import static cn.iocoder.yudao.module.haoka.enums.ErrorCodeConstants.*;
import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.*;
import static cn.iocoder.yudao.framework.test.core.util.RandomUtils.*;
import static cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils.*;
import static cn.iocoder.yudao.framework.common.util.object.ObjectUtils.*;
import static cn.iocoder.yudao.framework.common.util.date.DateUtils.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * {@link BlackListServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(BlackListServiceImpl.class)
public class BlackListServiceImplTest extends BaseDbUnitTest {

    @Resource
    private BlackListServiceImpl blackListService;

    @Resource
    private BlackListMapper blackListMapper;

    @Test
    public void testCreateBlackList_success() {
        // 准备参数
        BlackListSaveReqVO createReqVO = randomPojo(BlackListSaveReqVO.class).setId(null);

        // 调用
        Long blackListId = blackListService.createBlackList(createReqVO);
        // 断言
        assertNotNull(blackListId);
        // 校验记录的属性是否正确
        BlackListDO blackList = blackListMapper.selectById(blackListId);
        assertPojoEquals(createReqVO, blackList, "id");
    }

    @Test
    public void testUpdateBlackList_success() {
        // mock 数据
        BlackListDO dbBlackList = randomPojo(BlackListDO.class);
        blackListMapper.insert(dbBlackList);// @Sql: 先插入出一条存在的数据
        // 准备参数
        BlackListSaveReqVO updateReqVO = randomPojo(BlackListSaveReqVO.class, o -> {
            o.setId(dbBlackList.getId()); // 设置更新的 ID
        });

        // 调用
        blackListService.updateBlackList(updateReqVO);
        // 校验是否更新正确
        BlackListDO blackList = blackListMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, blackList);
    }

    @Test
    public void testUpdateBlackList_notExists() {
        // 准备参数
        BlackListSaveReqVO updateReqVO = randomPojo(BlackListSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> blackListService.updateBlackList(updateReqVO), BLACK_LIST_NOT_EXISTS);
    }

    @Test
    public void testDeleteBlackList_success() {
        // mock 数据
        BlackListDO dbBlackList = randomPojo(BlackListDO.class);
        blackListMapper.insert(dbBlackList);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbBlackList.getId();

        // 调用
        blackListService.deleteBlackList(id);
       // 校验数据不存在了
       assertNull(blackListMapper.selectById(id));
    }

    @Test
    public void testDeleteBlackList_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> blackListService.deleteBlackList(id), BLACK_LIST_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetBlackListPage() {
       // mock 数据
       BlackListDO dbBlackList = randomPojo(BlackListDO.class, o -> { // 等会查询到
           o.setOperation(null);
           o.setAddressPhone(null);
           o.setPersonIdCard(null);
           o.setDeptId(null);
           o.setCreateTime(null);
       });
       blackListMapper.insert(dbBlackList);
       // 测试 operation 不匹配
       blackListMapper.insert(cloneIgnoreId(dbBlackList, o -> o.setOperation(null)));
       // 测试 addressPhone 不匹配
       blackListMapper.insert(cloneIgnoreId(dbBlackList, o -> o.setAddressPhone(null)));
       // 测试 personIdCard 不匹配
       blackListMapper.insert(cloneIgnoreId(dbBlackList, o -> o.setPersonIdCard(null)));
       // 测试 deptId 不匹配
       blackListMapper.insert(cloneIgnoreId(dbBlackList, o -> o.setDeptId(null)));
       // 测试 createTime 不匹配
       blackListMapper.insert(cloneIgnoreId(dbBlackList, o -> o.setCreateTime(null)));
       // 准备参数
       BlackListPageReqVO reqVO = new BlackListPageReqVO();
       reqVO.setOperation(null);
       reqVO.setAddressPhone(null);
       reqVO.setPersonIdCard(null);
       reqVO.setDeptId(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<BlackListDO> pageResult = blackListService.getBlackListPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbBlackList, pageResult.getList().get(0));
    }

}