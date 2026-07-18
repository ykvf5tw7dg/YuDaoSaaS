package cn.iocoder.yudao.module.oa.convert.officesupply;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.oa.controller.admin.officesupply.vo.officesupply.OfficeStockRecordRespVO;
import cn.iocoder.yudao.module.oa.controller.admin.officesupply.vo.officesupply.OfficeStockRecordSaveReqVO;
import cn.iocoder.yudao.module.oa.controller.admin.officesupply.vo.officesupply.OfficeSupplyRespVO;
import cn.iocoder.yudao.module.oa.controller.admin.officesupply.vo.officesupply.OfficeSupplySaveReqVO;
import cn.iocoder.yudao.module.oa.dal.dataobject.officesupply.OfficeStockRecordDO;
import cn.iocoder.yudao.module.oa.dal.dataobject.officesupply.OfficeSupplyDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface OfficeSupplyConvert {

    OfficeSupplyConvert INSTANCE = Mappers.getMapper(OfficeSupplyConvert.class);

    OfficeSupplyDO convert(OfficeSupplySaveReqVO bean);

    OfficeSupplyRespVO convert(OfficeSupplyDO bean);

    List<OfficeSupplyRespVO> convertList(List<OfficeSupplyDO> list);

    PageResult<OfficeSupplyRespVO> convertPage(PageResult<OfficeSupplyDO> page);

    OfficeStockRecordDO convert(OfficeStockRecordSaveReqVO bean);

    OfficeStockRecordRespVO convert(OfficeStockRecordDO bean);

    List<OfficeStockRecordRespVO> convertList02(List<OfficeStockRecordDO> list);

    PageResult<OfficeStockRecordRespVO> convertPage02(PageResult<OfficeStockRecordDO> page);

}
