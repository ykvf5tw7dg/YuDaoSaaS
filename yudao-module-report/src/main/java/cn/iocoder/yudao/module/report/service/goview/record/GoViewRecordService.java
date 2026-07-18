package cn.iocoder.yudao.module.report.service.goview.record;

import cn.iocoder.yudao.module.report.controller.admin.goview.record.vo.GoViewRecordSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.record.GoViewRecordDO;
import jakarta.validation.Valid;
import java.util.List;
import cn.iocoder.yudao.module.report.controller.admin.goview.data.vo.GoViewDataRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.record.vo.GoViewRecordExecuteReqVO;

/**
 * GoView 数据集 Service 接口
 *
 * 提供数据集的 CRUD 操作，数据集是大屏图表的数据源核心配置
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
public interface GoViewRecordService {

    /**
     * 创建数据集
     *
     * @param reqVO 数据集配置信息（含名称、数据地址、数据类型等）
     * @return 新创建的数据集编号
     */
    Long createRecord(@Valid GoViewRecordSaveReqVO reqVO);

    /**
     * 更新数据集
     *
     * @param reqVO 数据集更新信息（必须包含 id）
     */
    void updateRecord(@Valid GoViewRecordSaveReqVO reqVO);

    /**
     * 删除数据集（逻辑删除）
     *
     * @param id 数据集编号
     */
    void deleteRecord(Long id);

    /**
     * 获得单个数据集详情
     *
     * @param id 数据集编号
     * @return 数据集 DO，不存在时抛 GO_VIEW_RECORD_NOT_EXISTS 异常
     */
    GoViewRecordDO getRecord(Long id);

    /**
     * 获得所有数据集列表
     *
     * @return 数据集 DO 列表
     */
    List<GoViewRecordDO> getRecordList(Long workspaceId);

    GoViewDataRespVO executeRecord(GoViewRecordExecuteReqVO reqVO);
}
