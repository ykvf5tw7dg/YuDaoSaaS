package cn.iocoder.yudao.module.report.convert.goview.deploy;

import cn.iocoder.yudao.module.report.controller.admin.goview.deploy.vo.GoViewDeployPackageRespVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.deploy.GoViewDeployPackageDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface GoViewDeployPackageConvert {

    GoViewDeployPackageConvert INSTANCE = Mappers.getMapper(GoViewDeployPackageConvert.class);

    GoViewDeployPackageRespVO convert(GoViewDeployPackageDO bean);

    List<GoViewDeployPackageRespVO> convertList(List<GoViewDeployPackageDO> list);
}
