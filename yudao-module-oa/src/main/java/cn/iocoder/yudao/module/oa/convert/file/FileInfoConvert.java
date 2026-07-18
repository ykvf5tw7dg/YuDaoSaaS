package cn.iocoder.yudao.module.oa.convert.file;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.oa.controller.admin.file.vo.file.FileInfoRespVO;
import cn.iocoder.yudao.module.oa.controller.admin.file.vo.file.FileInfoSaveReqVO;
import cn.iocoder.yudao.module.oa.dal.dataobject.file.FileInfoDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface FileInfoConvert {

    FileInfoConvert INSTANCE = Mappers.getMapper(FileInfoConvert.class);

    FileInfoDO convert(FileInfoSaveReqVO bean);

    FileInfoRespVO convert(FileInfoDO bean);

    List<FileInfoRespVO> convertList(List<FileInfoDO> list);

    PageResult<FileInfoRespVO> convertPage(PageResult<FileInfoDO> page);

}
