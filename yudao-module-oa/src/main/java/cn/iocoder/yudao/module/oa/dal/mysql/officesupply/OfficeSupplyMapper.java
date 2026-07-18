package cn.iocoder.yudao.module.oa.dal.mysql.officesupply;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.oa.dal.dataobject.officesupply.OfficeSupplyDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.oa.controller.admin.officesupply.vo.*;

/**
 * 办公用品 Mapper
 *
 * @author gnomeshgh
 */
@Mapper
public interface OfficeSupplyMapper extends BaseMapperX<OfficeSupplyDO> {

    default PageResult<OfficeSupplyDO> selectPage(OfficeSupplyPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OfficeSupplyDO>()
                .likeIfPresent(OfficeSupplyDO::getName, reqVO.getName())
                .eqIfPresent(OfficeSupplyDO::getCategory, reqVO.getCategory())
                .eqIfPresent(OfficeSupplyDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(OfficeSupplyDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(OfficeSupplyDO::getId));
    }

}
