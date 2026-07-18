package cn.iocoder.yudao.module.report.service.goview.map;

import cn.iocoder.yudao.module.report.controller.admin.goview.map.vo.GoViewMapSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.map.GoViewMapConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.map.GoViewMapDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.map.GoViewMapMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_MAP_NOT_EXISTS;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 地图配置 Service 实现类
 *
 * 对标 avue-data blade_visual_map，提供地图配置的全生命周期管理，支持树形懒加载
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
@Slf4j
public class GoViewMapServiceImpl implements GoViewMapService {

    @Resource
    private GoViewMapMapper goViewMapMapper;

    @Override
    public Long createMap(GoViewMapSaveReqVO reqVO) {
        GoViewMapDO map = GoViewMapConvert.INSTANCE.convert(reqVO);
        goViewMapMapper.insert(map);
        return map.getId();
    }

    @Override
    public void updateMap(GoViewMapSaveReqVO reqVO) {
        validateMapExists(reqVO.getId());
        GoViewMapDO updateObj = GoViewMapConvert.INSTANCE.convert(reqVO);
        goViewMapMapper.updateById(updateObj);
    }

    @Override
    public void deleteMap(Long id) {
        validateMapExists(id);
        goViewMapMapper.deleteById(id);
    }

    @Override
    public GoViewMapDO getMap(Long id) {
        return goViewMapMapper.selectById(id);
    }

    @Override
    public List<GoViewMapDO> getMapList() {
        return goViewMapMapper.selectList();
    }

    private void validateMapExists(Long id) {
        if (goViewMapMapper.selectById(id) == null) {
            throw exception(GO_VIEW_MAP_NOT_EXISTS);
        }
    }
}
