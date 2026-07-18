package cn.iocoder.yudao.module.oa.convert.travel;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.oa.controller.admin.travel.vo.travel.TravelRespVO;
import cn.iocoder.yudao.module.oa.controller.admin.travel.vo.travel.TravelSaveReqVO;
import cn.iocoder.yudao.module.oa.dal.dataobject.travel.TravelDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface TravelConvert {

    TravelConvert INSTANCE = Mappers.getMapper(TravelConvert.class);

    @Mapping(target = "expenseTotal", ignore = true)
    TravelDO convert(TravelSaveReqVO bean);

    TravelRespVO convert(TravelDO bean);

    List<TravelRespVO> convertList(List<TravelDO> list);

    PageResult<TravelRespVO> convertPage(PageResult<TravelDO> page);

}
