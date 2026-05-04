package com.jyc.module.recruit.convert;

import com.jyc.module.recruit.controller.admin.vo.poster.PosterTemplateCreateReqVO;
import com.jyc.module.recruit.controller.admin.vo.poster.PosterTemplateRespVO;
import com.jyc.module.recruit.controller.admin.vo.poster.PosterTemplateUpdateReqVO;
import com.jyc.module.recruit.dal.dataobject.PosterTemplateDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 海报模板 Convert
 */
@Mapper
public interface PosterTemplateConvert {

    PosterTemplateConvert INSTANCE = Mappers.getMapper(PosterTemplateConvert.class);

    PosterTemplateDO convert(PosterTemplateCreateReqVO bean);

    PosterTemplateDO convert(PosterTemplateUpdateReqVO bean);

    PosterTemplateRespVO convert(PosterTemplateDO bean);

    List<PosterTemplateRespVO> convertList(List<PosterTemplateDO> list);
}