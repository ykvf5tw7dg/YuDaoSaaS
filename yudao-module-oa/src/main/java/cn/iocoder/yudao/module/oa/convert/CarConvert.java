package cn.iocoder.yudao.module.oa.convert;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.oa.controller.admin.car.vo.CarRespVO;
import cn.iocoder.yudao.module.oa.controller.admin.car.vo.CarSaveReqVO;
import cn.iocoder.yudao.module.oa.dal.dataobject.car.CarDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface CarConvert {

    CarConvert INSTANCE = Mappers.getMapper(CarConvert.class);

    CarDO convert(CarSaveReqVO bean);

    CarRespVO convert(CarDO bean);

    List<CarRespVO> convertList(List<CarDO> list);

    PageResult<CarRespVO> convertPage(PageResult<CarDO> page);

}
