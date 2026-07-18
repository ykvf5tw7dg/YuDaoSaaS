package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.deploy.DeployPackageReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewDeployPackageDO;

import java.util.List;

/**
 * GoView 部署包 Service 接口
 */
public interface GoViewDeployPackageService {

    /**
     * 打包部署
     */
    GoViewDeployPackageDO deployPackage(DeployPackageReqVO reqVO);

    /**
     * 获取项目的部署包列表
     */
    List<GoViewDeployPackageDO> getPackageList(Long projectId);
}
