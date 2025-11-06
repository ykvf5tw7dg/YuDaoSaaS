package cn.iocoder.yudao.module.business.dal.mysql.refundrecord;

import org.apache.ibatis.annotations.Mapper;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.business.controller.admin.refundrecord.vo.RefundRecordPageReqVO;
import cn.iocoder.yudao.module.business.dal.dataobject.refundrecord.RefundRecordDO;

@Mapper
public interface RefundRecordMapper extends BaseMapperX<RefundRecordDO> {

    default PageResult<RefundRecordDO> selectPage(RefundRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RefundRecordDO>()
                .eqIfPresent(RefundRecordDO::getRefundTime, reqVO.getRefundTime())
                .orderByDesc(RefundRecordDO::getId));
    }
    
}
