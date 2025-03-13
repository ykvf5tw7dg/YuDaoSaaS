package cn.iocoder.yudao.module.haoka.dal.mysql.address;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.haoka.dal.dataobject.address.AddressVillageDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.haoka.controller.admin.address.vo.*;

/**
 * 乡村 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface AddressVillageMapper extends BaseMapperX<AddressVillageDO> {

}
