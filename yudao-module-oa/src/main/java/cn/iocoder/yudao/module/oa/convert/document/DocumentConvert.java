package cn.iocoder.yudao.module.oa.convert.document;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.oa.controller.admin.document.vo.document.DocumentRespVO;
import cn.iocoder.yudao.module.oa.controller.admin.document.vo.document.DocumentSaveReqVO;
import cn.iocoder.yudao.module.oa.dal.dataobject.document.DocumentDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface DocumentConvert {

    DocumentConvert INSTANCE = Mappers.getMapper(DocumentConvert.class);

    DocumentDO convert(DocumentSaveReqVO bean);

    DocumentRespVO convert(DocumentDO bean);

    List<DocumentRespVO> convertList(List<DocumentDO> list);

    PageResult<DocumentRespVO> convertPage(PageResult<DocumentDO> page);

}
