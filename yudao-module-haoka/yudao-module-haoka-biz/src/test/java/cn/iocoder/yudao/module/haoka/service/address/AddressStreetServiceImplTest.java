package cn.iocoder.yudao.module.haoka.service.address;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import jakarta.annotation.Resource;

import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;

import cn.iocoder.yudao.module.haoka.controller.admin.address.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.address.AddressStreetDO;
import cn.iocoder.yudao.module.haoka.dal.mysql.address.AddressStreetMapper;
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
 * {@link AddressStreetServiceImpl} 的单元测试类
 *
 * @author 芋道源码
 */
@Import(AddressStreetServiceImpl.class)
public class AddressStreetServiceImplTest extends BaseDbUnitTest {

    @Resource
    private AddressStreetServiceImpl addressStreetService;

    @Resource
    private AddressStreetMapper addressStreetMapper;

    @Test
    public void testCreateAddressStreet_success() {
        // 准备参数
        AddressStreetSaveReqVO createReqVO = randomPojo(AddressStreetSaveReqVO.class).setId(null);

        // 调用
        String addressStreetId = addressStreetService.createAddressStreet(createReqVO);
        // 断言
        assertNotNull(addressStreetId);
        // 校验记录的属性是否正确
        AddressStreetDO addressStreet = addressStreetMapper.selectById(addressStreetId);
        assertPojoEquals(createReqVO, addressStreet, "id");
    }

    @Test
    public void testUpdateAddressStreet_success() {
        // mock 数据
        AddressStreetDO dbAddressStreet = randomPojo(AddressStreetDO.class);
        addressStreetMapper.insert(dbAddressStreet);// @Sql: 先插入出一条存在的数据
        // 准备参数
        AddressStreetSaveReqVO updateReqVO = randomPojo(AddressStreetSaveReqVO.class, o -> {
            o.setId(dbAddressStreet.getId()); // 设置更新的 ID
        });

        // 调用
        addressStreetService.updateAddressStreet(updateReqVO);
        // 校验是否更新正确
        AddressStreetDO addressStreet = addressStreetMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, addressStreet);
    }

    @Test
    public void testUpdateAddressStreet_notExists() {
        // 准备参数
        AddressStreetSaveReqVO updateReqVO = randomPojo(AddressStreetSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> addressStreetService.updateAddressStreet(updateReqVO), ADDRESS_STREET_NOT_EXISTS);
    }

    @Test
    public void testDeleteAddressStreet_success() {
        // mock 数据
        AddressStreetDO dbAddressStreet = randomPojo(AddressStreetDO.class);
        addressStreetMapper.insert(dbAddressStreet);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbAddressStreet.getId();

        // 调用
        addressStreetService.deleteAddressStreet(id);
       // 校验数据不存在了
       assertNull(addressStreetMapper.selectById(id));
    }

    @Test
    public void testDeleteAddressStreet_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> addressStreetService.deleteAddressStreet(id), ADDRESS_STREET_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetAddressStreetPage() {
       // mock 数据
       AddressStreetDO dbAddressStreet = randomPojo(AddressStreetDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setAreaCode(null);
           o.setProvinceCode(null);
           o.setCityCode(null);
       });
       addressStreetMapper.insert(dbAddressStreet);
       // 测试 name 不匹配
       addressStreetMapper.insert(cloneIgnoreId(dbAddressStreet, o -> o.setName(null)));
       // 测试 areaCode 不匹配
       addressStreetMapper.insert(cloneIgnoreId(dbAddressStreet, o -> o.setAreaCode(null)));
       // 测试 provinceCode 不匹配
       addressStreetMapper.insert(cloneIgnoreId(dbAddressStreet, o -> o.setProvinceCode(null)));
       // 测试 cityCode 不匹配
       addressStreetMapper.insert(cloneIgnoreId(dbAddressStreet, o -> o.setCityCode(null)));
       // 准备参数
       AddressStreetPageReqVO reqVO = new AddressStreetPageReqVO();
       reqVO.setName(null);
       reqVO.setAreaCode(null);
       reqVO.setProvinceCode(null);
       reqVO.setCityCode(null);

       // 调用
       PageResult<AddressStreetDO> pageResult = addressStreetService.getAddressStreetPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbAddressStreet, pageResult.getList().get(0));
    }

}