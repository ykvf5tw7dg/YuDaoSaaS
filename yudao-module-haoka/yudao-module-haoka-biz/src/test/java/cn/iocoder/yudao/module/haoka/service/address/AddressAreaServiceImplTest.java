package cn.iocoder.yudao.module.haoka.service.address;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import jakarta.annotation.Resource;

import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;

import cn.iocoder.yudao.module.haoka.controller.admin.address.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.address.AddressAreaDO;
import cn.iocoder.yudao.module.haoka.dal.mysql.address.AddressAreaMapper;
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
 * {@link AddressAreaServiceImpl} 的单元测试类
 *
 * @author 芋道源码
 */
@Import(AddressAreaServiceImpl.class)
public class AddressAreaServiceImplTest extends BaseDbUnitTest {

    @Resource
    private AddressAreaServiceImpl addressAreaService;

    @Resource
    private AddressAreaMapper addressAreaMapper;

    @Test
    public void testCreateAddressArea_success() {
        // 准备参数
        AddressAreaSaveReqVO createReqVO = randomPojo(AddressAreaSaveReqVO.class).setId(null);

        // 调用
        String addressAreaId = addressAreaService.createAddressArea(createReqVO);
        // 断言
        assertNotNull(addressAreaId);
        // 校验记录的属性是否正确
        AddressAreaDO addressArea = addressAreaMapper.selectById(addressAreaId);
        assertPojoEquals(createReqVO, addressArea, "id");
    }

    @Test
    public void testUpdateAddressArea_success() {
        // mock 数据
        AddressAreaDO dbAddressArea = randomPojo(AddressAreaDO.class);
        addressAreaMapper.insert(dbAddressArea);// @Sql: 先插入出一条存在的数据
        // 准备参数
        AddressAreaSaveReqVO updateReqVO = randomPojo(AddressAreaSaveReqVO.class, o -> {
            o.setId(dbAddressArea.getId()); // 设置更新的 ID
        });

        // 调用
        addressAreaService.updateAddressArea(updateReqVO);
        // 校验是否更新正确
        AddressAreaDO addressArea = addressAreaMapper.selectById(updateReqVO.getId()); // 获取最新的
        assertPojoEquals(updateReqVO, addressArea);
    }

    @Test
    public void testUpdateAddressArea_notExists() {
        // 准备参数
        AddressAreaSaveReqVO updateReqVO = randomPojo(AddressAreaSaveReqVO.class);

        // 调用, 并断言异常
        assertServiceException(() -> addressAreaService.updateAddressArea(updateReqVO), ADDRESS_AREA_NOT_EXISTS);
    }

    @Test
    public void testDeleteAddressArea_success() {
        // mock 数据
        AddressAreaDO dbAddressArea = randomPojo(AddressAreaDO.class);
        addressAreaMapper.insert(dbAddressArea);// @Sql: 先插入出一条存在的数据
        // 准备参数
        String id = dbAddressArea.getId();

        // 调用
        addressAreaService.deleteAddressArea(id);
       // 校验数据不存在了
       assertNull(addressAreaMapper.selectById(id));
    }

    @Test
    public void testDeleteAddressArea_notExists() {
        // 准备参数
        String id = randomStringId();

        // 调用, 并断言异常
        assertServiceException(() -> addressAreaService.deleteAddressArea(id), ADDRESS_AREA_NOT_EXISTS);
    }

    @Test
    @Disabled  // TODO 请修改 null 为需要的值，然后删除 @Disabled 注解
    public void testGetAddressAreaPage() {
       // mock 数据
       AddressAreaDO dbAddressArea = randomPojo(AddressAreaDO.class, o -> { // 等会查询到
           o.setName(null);
           o.setCityCode(null);
           o.setProvinceCode(null);
       });
       addressAreaMapper.insert(dbAddressArea);
       // 测试 name 不匹配
       addressAreaMapper.insert(cloneIgnoreId(dbAddressArea, o -> o.setName(null)));
       // 测试 cityCode 不匹配
       addressAreaMapper.insert(cloneIgnoreId(dbAddressArea, o -> o.setCityCode(null)));
       // 测试 provinceCode 不匹配
       addressAreaMapper.insert(cloneIgnoreId(dbAddressArea, o -> o.setProvinceCode(null)));
       // 准备参数
       AddressAreaPageReqVO reqVO = new AddressAreaPageReqVO();
       reqVO.setName(null);
       reqVO.setCityCode(null);
       reqVO.setProvinceCode(null);

       // 调用
       PageResult<AddressAreaDO> pageResult = addressAreaService.getAddressAreaPage(reqVO);
       // 断言
       assertEquals(1, pageResult.getTotal());
       assertEquals(1, pageResult.getList().size());
       assertPojoEquals(dbAddressArea, pageResult.getList().get(0));
    }

}