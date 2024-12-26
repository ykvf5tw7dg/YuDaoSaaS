package cn.iocoder.yudao.module.haoka.service.address;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import jakarta.annotation.Resource;

import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;

import cn.iocoder.yudao.module.haoka.controller.admin.address.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.address.AddressVillageDO;
import cn.iocoder.yudao.module.haoka.dal.mysql.address.AddressVillageMapper;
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
 * {@link AddressVillageServiceImpl} 的单元测试类
 *
 * @author 芋道源码
 */
@Import(AddressVillageServiceImpl.class)
public class AddressVillageServiceImplTest extends BaseDbUnitTest {

    @Resource
    private AddressVillageServiceImpl addressVillageService;

    @Resource
    private AddressVillageMapper addressVillageMapper;

    @Test
    public void testCreateAddressVillage_success() {
        // 准备参数
        AddressVillageSaveReqVO createReqVO = randomPojo(AddressVillageSaveReqVO.class).setId(null);

        // 调用
        String addressVillageId = addressVillageService.createAddressVillage(createReqVO);
        // 断言
        assertNotNull(addressVillageId);
        // 校验记录的属性是否正确
        AddressVillageDO addressVillage = addressVillageMapper.selectById(addressVillageId);
        assertPojoEquals(createReqVO, addressVillage, "id");
    }

    @Test
    public void testUpdateAddressVillage_success() {
        // mock 数据
        AddressVillageDO dbAddressVillage = randomPojo(AddressVillageDO.class);
        addressVillageMapper.insert(dbAddressVillage);// @Sql: 先插入出一条存在的数据
        // 准备参数
        AddressVillageSaveReqVO updateReqVO = randomPojo(AddressVillageSaveReqVO.class, o -> {
            o.setId(dbAddressVillage.getId()); // 设置更新的 ID
        });

        // 调用
        addressVillageService.updateAddressVillage(updateReqVO);
        // 校验是否更新正确
        AddressVillageDO addressVillage = addressVillageMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, addressVillage);
    }

    @Test
    public void testUpdateAddressVillage_notExists() {
        // 准备参数
        AddressVillageSaveReqVO updateReqVO = randomPojo(AddressVillageSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> addressVillageService.updateAddressVillage(updateReqVO), ADDRESS_VILLAGE_NOT_EXISTS);
    }

    @Test
    public void testDeleteAddressVillage_success() {
        // mock 数据
        AddressVillageDO dbAddressVillage = randomPojo(AddressVillageDO.class);
        addressVillageMapper.insert(dbAddressVillage);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbAddressVillage.getId();

        // 调用
        addressVillageService.deleteAddressVillage(id);
       // 校验数据不存在了
       assertNull(addressVillageMapper.selectById(id));
    }

    @Test
    public void testDeleteAddressVillage_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> addressVillageService.deleteAddressVillage(id), ADDRESS_VILLAGE_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetAddressVillagePage() {
       // mock 数据
       AddressVillageDO dbAddressVillage = randomPojo(AddressVillageDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setStreetCode(null);
           o.setProvinceCode(null);
           o.setCityCode(null);
           o.setAreaCode(null);
       });
       addressVillageMapper.insert(dbAddressVillage);
       // 测试 name 不匹配
       addressVillageMapper.insert(cloneIgnoreId(dbAddressVillage, o -> o.setName(null)));
       // 测试 streetCode 不匹配
       addressVillageMapper.insert(cloneIgnoreId(dbAddressVillage, o -> o.setStreetCode(null)));
       // 测试 provinceCode 不匹配
       addressVillageMapper.insert(cloneIgnoreId(dbAddressVillage, o -> o.setProvinceCode(null)));
       // 测试 cityCode 不匹配
       addressVillageMapper.insert(cloneIgnoreId(dbAddressVillage, o -> o.setCityCode(null)));
       // 测试 areaCode 不匹配
       addressVillageMapper.insert(cloneIgnoreId(dbAddressVillage, o -> o.setAreaCode(null)));
       // 准备参数
       AddressVillagePageReqVO reqVO = new AddressVillagePageReqVO();
       reqVO.setName(null);
       reqVO.setStreetCode(null);
       reqVO.setProvinceCode(null);
       reqVO.setCityCode(null);
       reqVO.setAreaCode(null);

       // 调用
       PageResult<AddressVillageDO> pageResult = addressVillageService.getAddressVillagePage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbAddressVillage, pageResult.getList().get(0));
    }

}