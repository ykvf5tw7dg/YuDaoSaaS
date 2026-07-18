package cn.iocoder.yudao.module.report.api.goview;

import cn.iocoder.yudao.module.report.api.goview.dto.GoViewProjectRespDTO;
import cn.iocoder.yudao.module.report.convert.goview.project.GoViewProjectConvert;
import cn.iocoder.yudao.module.report.service.goview.project.GoViewProjectService;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;

/**
 * GoView 项目 API 实现类
 *
 * @author 芋道源码
 */
@Service
public class GoViewProjectApiImpl implements GoViewProjectApi {

    @Resource
    private GoViewProjectService goViewProjectService;

    @Override
    public GoViewProjectRespDTO getProject(Long id) {
        return GoViewProjectConvert.INSTANCE.convert02(goViewProjectService.getProject(id));
    }

}
