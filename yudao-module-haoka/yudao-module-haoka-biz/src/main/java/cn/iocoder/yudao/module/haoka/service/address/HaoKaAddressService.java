package cn.iocoder.yudao.module.haoka.service.address;

import java.util.*;

import jakarta.validation.*;
import cn.iocoder.yudao.module.haoka.controller.admin.address.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.address.AddressAreaDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 区县 Service 接口
 *
 * @author 芋道源码
 */
public interface HaoKaAddressService {

    List<AddressVo> getSubAddressList(String code, AddressVo.Level level);

    List<AddressVo> getAllAddress();

    AddressVo getAddress(String code);
}
