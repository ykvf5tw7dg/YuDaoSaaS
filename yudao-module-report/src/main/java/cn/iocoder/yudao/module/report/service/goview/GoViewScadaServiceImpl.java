package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.scada.GoViewScadaSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.GoViewScadaConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewScadaDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewScadaMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_SCADA_NOT_EXISTS;

/**
 * GoView 组态设备 Service 实现类
 *
 * 对标 avue-data blade_visual_scada，提供组态设备的全生命周期管理
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
public class GoViewScadaServiceImpl implements GoViewScadaService {

    @Resource
    private GoViewScadaMapper goViewScadaMapper;

    @Override
    public Long createScada(GoViewScadaSaveReqVO reqVO) {
        GoViewScadaDO scada = GoViewScadaConvert.INSTANCE.convert(reqVO);
        goViewScadaMapper.insert(scada);
        return scada.getId();
    }

    @Override
    public void updateScada(GoViewScadaSaveReqVO reqVO) {
        validateScadaExists(reqVO.getId());
        GoViewScadaDO updateObj = GoViewScadaConvert.INSTANCE.convert(reqVO);
        goViewScadaMapper.updateById(updateObj);
    }

    @Override
    public void deleteScada(Long id) {
        validateScadaExists(id);
        goViewScadaMapper.deleteById(id);
    }

    @Override
    public GoViewScadaDO getScada(Long id) {
        return goViewScadaMapper.selectById(id);
    }

    @Override
    public List<GoViewScadaDO> getScadaList() {
        return goViewScadaMapper.selectList();
    }

    private void validateScadaExists(Long id) {
        if (goViewScadaMapper.selectById(id) == null) {
            throw exception(GO_VIEW_SCADA_NOT_EXISTS);
        }
    }
}
