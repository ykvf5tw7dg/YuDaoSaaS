package cn.iocoder.yudao.module.oa.convert.seal;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.oa.controller.admin.seal.vo.seal.SealRespVO;
import cn.iocoder.yudao.module.oa.controller.admin.seal.vo.seal.SealSaveReqVO;
import cn.iocoder.yudao.module.oa.dal.dataobject.seal.SealDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SealConvert {

    SealConvert INSTANCE = Mappers.getMapper(SealConvert.class);

    SealDO convert(SealSaveReqVO bean);

    SealRespVO convert(SealDO bean);

    List<SealRespVO> convertList(List<SealDO> list);

    PageResult<SealRespVO> convertPage(PageResult<SealDO> page);

}
