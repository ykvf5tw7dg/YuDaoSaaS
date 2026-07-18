package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.deploy.DeployPackageReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewDeployPackageDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewDeployPackageMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * GoView 部署包 Service 实现类
 */
@Service
@Validated
public class GoViewDeployPackageServiceImpl implements GoViewDeployPackageService {

    @Resource
    private GoViewDeployPackageMapper goViewDeployPackageMapper;

    @Override
    public GoViewDeployPackageDO deployPackage(DeployPackageReqVO reqVO) {
        GoViewDeployPackageDO deployPackage = GoViewDeployPackageDO.builder()
                .projectId(reqVO.getId())
                .mode(reqVO.getMode())
                .versionMode(reqVO.getVersionMode())
                .status(0)
                .build();
        goViewDeployPackageMapper.insert(deployPackage);
        return deployPackage;
    }

    @Override
    public List<GoViewDeployPackageDO> getPackageList(Long projectId) {
        return goViewDeployPackageMapper.selectList(
                GoViewDeployPackageDO::getProjectId, projectId);
    }
}
