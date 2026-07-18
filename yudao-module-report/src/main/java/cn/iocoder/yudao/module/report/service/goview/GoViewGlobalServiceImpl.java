package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.global.GoViewGlobalSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.GoViewGlobalConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewGlobalDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewGlobalMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_GLOBAL_NOT_EXISTS;

@Service
@Validated
public class GoViewGlobalServiceImpl implements GoViewGlobalService {

    @Resource
    private GoViewGlobalMapper globalMapper;

    @Override
    public Long createGlobal(GoViewGlobalSaveReqVO reqVO) {
        GoViewGlobalDO global = GoViewGlobalConvert.INSTANCE.convert(reqVO);
        globalMapper.insert(global);
        return global.getId();
    }

    @Override
    public void updateGlobal(GoViewGlobalSaveReqVO reqVO) {
        validateGlobalExists(reqVO.getId());
        GoViewGlobalDO updateObj = GoViewGlobalConvert.INSTANCE.convert(reqVO);
        globalMapper.updateById(updateObj);
    }

    @Override
    public void deleteGlobal(Long id) {
        validateGlobalExists(id);
        globalMapper.deleteById(id);
    }

    @Override
    public GoViewGlobalDO getGlobal(Long id) {
        return globalMapper.selectById(id);
    }

    @Override
    public List<GoViewGlobalDO> getGlobalList() {
        return globalMapper.selectList();
    }

    private void validateGlobalExists(Long id) {
        if (globalMapper.selectById(id) == null) {
            throw exception(GO_VIEW_GLOBAL_NOT_EXISTS);
        }
    }
}
