package cn.iocoder.yudao.module.system.dal.mysql.shift;

import com.baomidou.mybatisplus.extension.toolkit.Db;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.system.controller.shift.vo.ShiftPageReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.shift.ShiftDO;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ShiftMapper extends BaseMapperX<ShiftDO> {
	
    default Long selectCountBySchcode(String schcode)  {
        return selectCount(ShiftDO::getSchcode, schcode);
        
    }
 
    default ShiftDO selectById(Long id) {
        return selectOne(ShiftDO::getShiftId, id);
    }
    default PageResult<ShiftDO> selectPage(ShiftPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ShiftDO>()
                .likeIfPresent(ShiftDO::getSchcode, reqVO.getSchcode())
                .likeIfPresent(ShiftDO::getShiftName, reqVO.getShiftName())
                .eqIfPresent(ShiftDO::getShiftType, reqVO.getShiftType())
                .eqIfPresent(ShiftDO::getStatus, reqVO.getStatus()) 
                .orderByAsc(ShiftDO::getShifID));
    }


}
