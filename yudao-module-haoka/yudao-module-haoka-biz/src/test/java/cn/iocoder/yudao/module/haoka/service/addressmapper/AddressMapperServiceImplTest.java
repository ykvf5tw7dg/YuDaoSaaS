package cn.iocoder.yudao.module.haoka.service.addressmapper;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import jakarta.annotation.Resource;

import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;

import cn.iocoder.yudao.module.haoka.controller.admin.addressmapper.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.addressmapper.AddressMapperDO;
import cn.iocoder.yudao.module.haoka.dal.mysql.addressmapper.AddressMapperMapper;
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
 * {@link AddressMapperServiceImpl} 的单元测试类
 *
 * @author 超级管理员
 */
@Import(AddressMapperServiceImpl.class)
public class AddressMapperServiceImplTest extends BaseDbUnitTest {

    @Resource
    private AddressMapperServiceImpl addressMapperService;

    @Resource
    private AddressMapperMapper addressMapperMapper;

    @Test
    public void testCreateAddressMapper_success() {
        // 准备参数
        AddressMapperSaveReqVO createReqVO = randomPojo(AddressMapperSaveReqVO.class).setId(null);

        // 调用
        Long addressMapperId = addressMapperService.createAddressMapper(createReqVO);
        // 断言
        assertNotNull(addressMapperId);
        // 校验记录的属性是否正确
        AddressMapperDO addressMapper = addressMapperMapper.selectById(addressMapperId);
        assertPojoEquals(createReqVO, addressMapper, "id");
    }

    @Test
    public void testUpdateAddressMapper_success() {
        // mock 数据
        AddressMapperDO dbAddressMapper = randomPojo(AddressMapperDO.class);
        addressMapperMapper.insert(dbAddressMapper);// @Sql: 先插入出一条存在的数据
        // 准备参数
        AddressMapperSaveReqVO updateReqVO = randomPojo(AddressMapperSaveReqVO.class, o -> {
            o.setId(dbAddressMapper.getId()); // 设置更新的 ID
        });

        // 调用
        addressMapperService.updateAddressMapper(updateReqVO);
        // 校验是否更新正确
        AddressMapperDO addressMapper = addressMapperMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, addressMapper);
    }

    @Test
    public void testUpdateAddressMapper_notExists() {
        // 准备参数
        AddressMapperSaveReqVO updateReqVO = randomPojo(AddressMapperSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> addressMapperService.updateAddressMapper(updateReqVO), ADDRESS_MAPPER_NOT_EXISTS);
    }

    @Test
    public void testDeleteAddressMapper_success() {
        // mock 数据
        AddressMapperDO dbAddressMapper = randomPojo(AddressMapperDO.class);
        addressMapperMapper.insert(dbAddressMapper);// @Sql: 先插入出一条存在的数据
        // 准备参数
        Long id = dbAddressMapper.getId();

        // 调用
        addressMapperService.deleteAddressMapper(id);
       // 校验数据不存在了
       assertNull(addressMapperMapper.selectById(id));
    }

    @Test
    public void testDeleteAddressMapper_notExists() {
        // 准备参数
        Long id = randomLongId();

        // 调用, 并断言异常
        assertServiceException(() -> addressMapperService.deleteAddressMapper(id), ADDRESS_MAPPER_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetAddressMapperPage() {
       // mock 数据
       AddressMapperDO dbAddressMapper = randomPojo(AddressMapperDO.class, o -> { // 等会查询到
           o.setApiId(null);
           o.setCommonAddressCode(null);
           o.setApiAddressCode(null);
           o.setCreateTime(null);
       });
       addressMapperMapper.insert(dbAddressMapper);
       // 测试 apiId 不匹配
       addressMapperMapper.insert(cloneIgnoreId(dbAddressMapper, o -> o.setApiId(null)));
       // 测试 commonAddressCode 不匹配
       addressMapperMapper.insert(cloneIgnoreId(dbAddressMapper, o -> o.setCommonAddressCode(null)));
       // 测试 apiAddressCode 不匹配
       addressMapperMapper.insert(cloneIgnoreId(dbAddressMapper, o -> o.setApiAddressCode(null)));
       // 测试 createTime 不匹配
       addressMapperMapper.insert(cloneIgnoreId(dbAddressMapper, o -> o.setCreateTime(null)));
       // 准备参数
       AddressMapperPageReqVO reqVO = new AddressMapperPageReqVO();
       reqVO.setApiId(null);
       reqVO.setCommonAddressCode(null);
       reqVO.setApiAddressCode(null);
       reqVO.setCreateTime(buildBetweenTime(2023, 2, 1, 2023, 2, 28));

       // 调用
       PageResult<AddressMapperDO> pageResult = addressMapperService.getAddressMapperPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbAddressMapper, pageResult.getList().get(0));
    }

}