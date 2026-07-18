package cn.iocoder.yudao.module.oa.convert.seal;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.oa.controller.admin.seal.vo.seal.SealApplyBillRespVO;
import cn.iocoder.yudao.module.oa.controller.admin.seal.vo.seal.SealApplyBillSaveReqVO;
import cn.iocoder.yudao.module.oa.dal.dataobject.seal.SealApplyBillDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SealApplyBillConvert {

    SealApplyBillConvert INSTANCE = Mappers.getMapper(SealApplyBillConvert.class);

    SealApplyBillDO convert(SealApplyBillSaveReqVO bean);

    SealApplyBillRespVO convert(SealApplyBillDO bean);

    List<SealApplyBillRespVO> convertList(List<SealApplyBillDO> list);

    PageResult<SealApplyBillRespVO> convertPage(PageResult<SealApplyBillDO> page);

}
