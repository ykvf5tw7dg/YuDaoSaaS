package cn.iocoder.yudao.common.server.attachment.dal.mysql;

import cn.iocoder.yudao.common.server.attachment.dal.dataobject.AttachmentDO;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 通用附件信息 Mapper
 *
 * @author 宇擎源码
 */
@Mapper
public interface AttachmentMapper extends BaseMapperX<AttachmentDO> {

    default List<AttachmentDO> selectListByBusiness(String businessType, Long businessId) {
        return selectList(new LambdaQueryWrapper<AttachmentDO>()
                .eq(AttachmentDO::getBusinessType, businessType)
                .eq(AttachmentDO::getBusinessId, businessId)
                .orderByAsc(AttachmentDO::getSortOrder)
                .orderByAsc(AttachmentDO::getCreateTime));
    }

    default void deleteByBusiness(String businessType, Long businessId) {
        delete(new LambdaQueryWrapper<AttachmentDO>()
                .eq(AttachmentDO::getBusinessType, businessType)
                .eq(AttachmentDO::getBusinessId, businessId));
    }

    default void deleteByBusinessIds(String businessType, List<Long> businessIds) {
        delete(new LambdaQueryWrapper<AttachmentDO>()
                .eq(AttachmentDO::getBusinessType, businessType)
                .in(AttachmentDO::getBusinessId, businessIds));
    }

}
