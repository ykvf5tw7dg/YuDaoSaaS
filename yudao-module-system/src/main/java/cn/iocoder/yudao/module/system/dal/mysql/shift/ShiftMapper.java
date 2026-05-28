package cn.iocoder.yudao.module.system.dal.mysql.shift;

import com.baomidou.mybatisplus.extension.toolkit.Db;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.ShiftDO;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ShiftMapper extends BaseMapperX<ShiftDO> {
	default Boolean saveShift(ShiftDO shiftDO) {
		return Db.saveBatch(shiftDO);
	} 
}
