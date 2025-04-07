package cn.iocoder.yudao.module.erp.dal.mysql.bd.bdorderprequote;

import java.util.*;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdorderprequote.OrderFileDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * Erp单据文件 Mapper
 *
 * @author Panda Shen
 */
@Mapper
public interface OrderFileMapper extends BaseMapperX<OrderFileDO> {

    default List<OrderFileDO> selectListByOrderId(String orderId) {
        return selectList(OrderFileDO::getOrderId, orderId);
    }

    default int deleteByOrderId(String orderId) {
        return delete(OrderFileDO::getOrderId, orderId);
    }

}