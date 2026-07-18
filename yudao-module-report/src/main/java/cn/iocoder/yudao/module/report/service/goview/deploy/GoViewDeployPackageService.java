package cn.iocoder.yudao.module.report.service.goview.deploy;

import cn.iocoder.yudao.module.report.controller.admin.goview.deploy.vo.GoViewDeployPackageReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.deploy.GoViewDeployPackageDO;
import java.util.List;
import java.io.OutputStream;

/**
 * GoView 部署包 Service 接口
 */
public interface GoViewDeployPackageService {

    /**
     * 打包部署
     */
    GoViewDeployPackageDO deployPackage(GoViewDeployPackageReqVO reqVO);

    /**
     * 获取项目的部署包列表
     */
    List<GoViewDeployPackageDO> getPackageList(Long projectId);
    void writePackage(Long id, OutputStream outputStream);
}
