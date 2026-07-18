package cn.iocoder.yudao.module.oa.dal.mysql.officesupply;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.oa.dal.dataobject.officesupply.OfficeStockRecordDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.oa.controller.admin.officesupply.vo.*;

/**
 * 出入库记录 Mapper
 *
 * @author gnomeshgh
 */
@Mapper
public interface OfficeStockRecordMapper extends BaseMapperX<OfficeStockRecordDO> {

    default PageResult<OfficeStockRecordDO> selectPage(OfficeStockRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OfficeStockRecordDO>()
                .eqIfPresent(OfficeStockRecordDO::getSupplyId, reqVO.getSupplyId())
                .eqIfPresent(OfficeStockRecordDO::getRecordType, reqVO.getRecordType())
                .betweenIfPresent(OfficeStockRecordDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(OfficeStockRecordDO::getId));
    }

}
