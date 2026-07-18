package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.datasource.GoViewDatasourceSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.GoViewDatasourceConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewDatasourceDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewDatasourceMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_DATASOURCE_NOT_EXISTS;

/**
 * GoView 数据源 Service 实现类
 *
 * 对标 avue-data blade_visual_db，提供数据源的全生命周期管理与连通性测试
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
public class GoViewDatasourceServiceImpl implements GoViewDatasourceService {

    @Resource
    private GoViewDatasourceMapper goViewDatasourceMapper;

    @Override
    public Long createDatasource(GoViewDatasourceSaveReqVO reqVO) {
        GoViewDatasourceDO datasource = GoViewDatasourceConvert.INSTANCE.convert(reqVO);
        goViewDatasourceMapper.insert(datasource);
        return datasource.getId();
    }

    @Override
    public void updateDatasource(GoViewDatasourceSaveReqVO reqVO) {
        validateDatasourceExists(reqVO.getId());
        GoViewDatasourceDO updateObj = GoViewDatasourceConvert.INSTANCE.convert(reqVO);
        goViewDatasourceMapper.updateById(updateObj);
    }

    @Override
    public void deleteDatasource(Long id) {
        validateDatasourceExists(id);
        goViewDatasourceMapper.deleteById(id);
    }

    @Override
    public GoViewDatasourceDO getDatasource(Long id) {
        return goViewDatasourceMapper.selectById(id);
    }

    @Override
    public List<GoViewDatasourceDO> getDatasourceList() {
        return goViewDatasourceMapper.selectList();
    }

    @Override
    public boolean testConnection(GoViewDatasourceSaveReqVO reqVO) {
        try (Connection conn = DriverManager.getConnection(reqVO.getUrl(),
                reqVO.getUsername(), reqVO.getPassword())) {
            return conn.isValid(5);
        } catch (Exception e) {
            return false;
        }
    }

    private void validateDatasourceExists(Long id) {
        if (goViewDatasourceMapper.selectById(id) == null) {
            throw exception(GO_VIEW_DATASOURCE_NOT_EXISTS);
        }
    }
}
