package cn.iocoder.yudao.module.oa.convert.car;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.oa.controller.admin.car.vo.car.CarReturnBillRespVO;
import cn.iocoder.yudao.module.oa.controller.admin.car.vo.car.CarReturnBillSaveReqVO;
import cn.iocoder.yudao.module.oa.dal.dataobject.car.CarReturnBillDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface CarReturnBillConvert {

    CarReturnBillConvert INSTANCE = Mappers.getMapper(CarReturnBillConvert.class);

    CarReturnBillDO convert(CarReturnBillSaveReqVO bean);

    CarReturnBillRespVO convert(CarReturnBillDO bean);

    List<CarReturnBillRespVO> convertList(List<CarReturnBillDO> list);

    PageResult<CarReturnBillRespVO> convertPage(PageResult<CarReturnBillDO> page);

}
