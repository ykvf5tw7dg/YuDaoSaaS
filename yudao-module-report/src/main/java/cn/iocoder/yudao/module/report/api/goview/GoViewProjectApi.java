package cn.iocoder.yudao.module.report.api.goview;

import cn.iocoder.yudao.module.report.api.goview.dto.GoViewProjectRespDTO;

/**
 * GoView 项目 API 接口
 *
 * @author 芋道源码
 */
public interface GoViewProjectApi {

    /**
     * 获得项目信息
     *
     * @param id 项目编号
     * @return 项目信息
     */
    GoViewProjectRespDTO getProject(Long id);

}
