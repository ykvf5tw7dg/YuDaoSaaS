package cn.iocoder.yudao.module.report.service.goview.data;

import cn.iocoder.yudao.module.report.controller.admin.goview.data.vo.GoViewDataRespVO;

/**
 * GoView 数据 Service 接口
 *
 * @author 芋道源码
 */
public interface GoViewDataService {

    /**
     * 使用 SQL 查询数据
     *
     * @param sql SQL 语句
     * @return 数据
     */
    GoViewDataRespVO getDataBySQL(String sql);

    GoViewDataRespVO getDataBySQL(Long datasourceId, String sql, Integer maxRows);

    GoViewDataRespVO previewTable(Long datasourceId, String tableName, Integer maxRows);

}
