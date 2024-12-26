package cn.iocoder.yudao.module.haoka.service.address;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import jakarta.annotation.Resource;

import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;

import cn.iocoder.yudao.module.haoka.controller.admin.address.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.address.AddressProvinceDO;
import cn.iocoder.yudao.module.haoka.dal.mysql.address.AddressProvinceMapper;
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
 * {@link AddressProvinceServiceImpl} 的单元测试类
 *
 * @author 芋道源码
 */
@Import(AddressProvinceServiceImpl.class)
public class AddressProvinceServiceImplTest extends BaseDbUnitTest {

    @Resource
    private AddressProvinceServiceImpl addressProvinceService;

    @Resource
    private AddressProvinceMapper addressProvinceMapper;

    @Test
    public void testCreateAddressProvince_success() {
        // 准备参数
        AddressProvinceSaveReqVO createReqVO = randomPojo(AddressProvinceSaveReqVO.class).setId(null);

        // 调用
        String addressProvinceId = addressProvinceService.createAddressProvince(createReqVO);
        // 断言
        assertNotNull(addressProvinceId);
        // 校验记录的属性是否正确
        AddressProvinceDO addressProvince = addressProvinceMapper.selectById(addressProvinceId);
        assertPojoEquals(createReqVO, addressProvince, "id");
    }

    @Test
    public void testUpdateAddressProvince_success() {
        // mock 数据
        AddressProvinceDO dbAddressProvince = randomPojo(AddressProvinceDO.class);
        addressProvinceMapper.insert(dbAddressProvince);// @Sql: 先插入出一条存在的数据
        // 准备参数
        AddressProvinceSaveReqVO updateReqVO = randomPojo(AddressProvinceSaveReqVO.class, o -> {
            o.setId(dbAddressProvince.getId()); // 设置更新的 ID
        });

        // 调用
        addressProvinceService.updateAddressProvince(updateReqVO);
        // 校验是否更新正确
        AddressProvinceDO addressProvince = addressProvinceMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, addressProvince);
    }

    @Test
    public void testUpdateAddressProvince_notExists() {
        // 准备参数
        AddressProvinceSaveReqVO updateReqVO = randomPojo(AddressProvinceSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> addressProvinceService.updateAddressProvince(updateReqVO), ADDRESS_PROVINCE_NOT_EXISTS);
    }

    @Test
    public void testDeleteAddressProvince_success() {
        // mock 数据
        AddressProvinceDO dbAddressProvince = randomPojo(AddressProvinceDO.class);
        addressProvinceMapper.insert(dbAddressProvince);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbAddressProvince.getId();

        // 调用
        addressProvinceService.deleteAddressProvince(id);
       // 校验数据不存在了
       assertNull(addressProvinceMapper.selectById(id));
    }

    @Test
    public void testDeleteAddressProvince_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> addressProvinceService.deleteAddressProvince(id), ADDRESS_PROVINCE_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetAddressProvincePage() {
       // mock 数据
       AddressProvinceDO dbAddressProvince = randomPojo(AddressProvinceDO.class, o -> { // 等会查询到
           o.setName(null);
       });
       addressProvinceMapper.insert(dbAddressProvince);
       // 测试 name 不匹配
       addressProvinceMapper.insert(cloneIgnoreId(dbAddressProvince, o -> o.setName(null)));
       // 准备参数
       AddressProvincePageReqVO reqVO = new AddressProvincePageReqVO();
       reqVO.setName(null);

       // 调用
       PageResult<AddressProvinceDO> pageResult = addressProvinceService.getAddressProvincePage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbAddressProvince, pageResult.getList().get(0));
    }

}