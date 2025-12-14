package cn.iocoder.yudao.module.sale.dal.mysql.customer;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.sale.dal.dataobject.customer.CxyCustomerDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.sale.controller.admin.customer.vo.*;

/**
 * 订单 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface CxyCustomerMapper extends BaseMapperX<CxyCustomerDO> {

    default PageResult<CxyCustomerDO> selectPage(CxyCustomerPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<CxyCustomerDO>()
                .likeIfPresent(CxyCustomerDO::getName, reqVO.getName())
                .betweenIfPresent(CxyCustomerDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(CxyCustomerDO::getId));
    }

    default CxyCustomerDO selectByCustomerId(Long id) {
        return selectOne(CxyCustomerDO::getId, id);
    }
}
