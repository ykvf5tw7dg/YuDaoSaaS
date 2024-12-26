package cn.iocoder.yudao.module.haoka.service.address;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import jakarta.annotation.Resource;

import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;

import cn.iocoder.yudao.module.haoka.controller.admin.address.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.address.AddressCityDO;
import cn.iocoder.yudao.module.haoka.dal.mysql.address.AddressCityMapper;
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
 * {@link AddressCityServiceImpl} 的单元测试类
 *
 * @author 芋道源码
 */
@Import(AddressCityServiceImpl.class)
public class AddressCityServiceImplTest extends BaseDbUnitTest {

    @Resource
    private AddressCityServiceImpl addressCityService;

    @Resource
    private AddressCityMapper addressCityMapper;

    @Test
    public void testCreateAddressCity_success() {
        // 准备参数
        AddressCitySaveReqVO createReqVO = randomPojo(AddressCitySaveReqVO.class).setId(null);

        // 调用
        String addressCityId = addressCityService.createAddressCity(createReqVO);
        // 断言
        assertNotNull(addressCityId);
        // 校验记录的属性是否正确
        AddressCityDO addressCity = addressCityMapper.selectById(addressCityId);
        assertPojoEquals(createReqVO, addressCity, "id");
    }

    @Test
    public void testUpdateAddressCity_success() {
        // mock 数据
        AddressCityDO dbAddressCity = randomPojo(AddressCityDO.class);
        addressCityMapper.insert(dbAddressCity);// @Sql: 先插入出一条存在的数据
        // 准备参数
        AddressCitySaveReqVO updateReqVO = randomPojo(AddressCitySaveReqVO.class, o -> {
            o.setId(dbAddressCity.getId()); // 设置更新的 ID
        });

        // 调用
        addressCityService.updateAddressCity(updateReqVO);
        // 校验是否更新正确
        AddressCityDO addressCity = addressCityMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, addressCity);
    }

    @Test
    public void testUpdateAddressCity_notExists() {
        // 准备参数
        AddressCitySaveReqVO updateReqVO = randomPojo(AddressCitySaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> addressCityService.updateAddressCity(updateReqVO), ADDRESS_CITY_NOT_EXISTS);
    }

    @Test
    public void testDeleteAddressCity_success() {
        // mock 数据
        AddressCityDO dbAddressCity = randomPojo(AddressCityDO.class);
        addressCityMapper.insert(dbAddressCity);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbAddressCity.getId();

        // 调用
        addressCityService.deleteAddressCity(id);
       // 校验数据不存在了
       assertNull(addressCityMapper.selectById(id));
    }

    @Test
    public void testDeleteAddressCity_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> addressCityService.deleteAddressCity(id), ADDRESS_CITY_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetAddressCityPage() {
       // mock 数据
       AddressCityDO dbAddressCity = randomPojo(AddressCityDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setProvinceCode(null);
       });
       addressCityMapper.insert(dbAddressCity);
       // 测试 name 不匹配
       addressCityMapper.insert(cloneIgnoreId(dbAddressCity, o -> o.setName(null)));
       // 测试 provinceCode 不匹配
       addressCityMapper.insert(cloneIgnoreId(dbAddressCity, o -> o.setProvinceCode(null)));
       // 准备参数
       AddressCityPageReqVO reqVO = new AddressCityPageReqVO();
       reqVO.setName(null);
       reqVO.setProvinceCode(null);

       // 调用
       PageResult<AddressCityDO> pageResult = addressCityService.getAddressCityPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbAddressCity, pageResult.getList().get(0));
    }

}