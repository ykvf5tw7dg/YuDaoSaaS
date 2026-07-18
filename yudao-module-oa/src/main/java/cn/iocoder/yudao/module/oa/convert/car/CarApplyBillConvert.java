package cn.iocoder.yudao.module.oa.convert.car;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.oa.controller.admin.car.vo.car.CarApplyBillRespVO;
import cn.iocoder.yudao.module.oa.controller.admin.car.vo.car.CarApplyBillSaveReqVO;
import cn.iocoder.yudao.module.oa.dal.dataobject.car.CarApplyBillDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface CarApplyBillConvert {

    CarApplyBillConvert INSTANCE = Mappers.getMapper(CarApplyBillConvert.class);

    CarApplyBillDO convert(CarApplyBillSaveReqVO bean);

    CarApplyBillRespVO convert(CarApplyBillDO bean);

    List<CarApplyBillRespVO> convertList(List<CarApplyBillDO> list);

    PageResult<CarApplyBillRespVO> convertPage(PageResult<CarApplyBillDO> page);

}
