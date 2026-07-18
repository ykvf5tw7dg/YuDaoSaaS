package cn.iocoder.yudao.module.report.convert.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.deploy.GoViewDeployPackageRespVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewDeployPackageDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewDeployPackageConvert {

    GoViewDeployPackageConvert INSTANCE = Mappers.getMapper(GoViewDeployPackageConvert.class);

    GoViewDeployPackageRespVO convert(GoViewDeployPackageDO bean);

    List<GoViewDeployPackageRespVO> convertList(List<GoViewDeployPackageDO> list);
}
