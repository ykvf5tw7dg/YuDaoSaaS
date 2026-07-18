package cn.iocoder.yudao.module.report.service.goview.global;

import cn.iocoder.yudao.module.report.controller.admin.goview.global.vo.GoViewGlobalSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.global.GoViewGlobalConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.global.GoViewGlobalDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.global.GoViewGlobalMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_GLOBAL_NOT_EXISTS;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 全局变量 Service 实现类
 *
 * 对标 avue-data blade_visual_global，提供全局变量的全生命周期管理
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
@Slf4j
public class GoViewGlobalServiceImpl implements GoViewGlobalService {

    @Resource
    private GoViewGlobalMapper goViewGlobalMapper;

    @Override
    public Long createGlobal(GoViewGlobalSaveReqVO reqVO) {
        GoViewGlobalDO global = GoViewGlobalConvert.INSTANCE.convert(reqVO);
        goViewGlobalMapper.insert(global);
        return global.getId();
    }

    @Override
    public void updateGlobal(GoViewGlobalSaveReqVO reqVO) {
        validateGlobalExists(reqVO.getId());
        GoViewGlobalDO updateObj = GoViewGlobalConvert.INSTANCE.convert(reqVO);
        goViewGlobalMapper.updateById(updateObj);
    }

    @Override
    public void deleteGlobal(Long id) {
        validateGlobalExists(id);
        goViewGlobalMapper.deleteById(id);
    }

    @Override
    public GoViewGlobalDO getGlobal(Long id) {
        return goViewGlobalMapper.selectById(id);
    }

    @Override
    public List<GoViewGlobalDO> getGlobalList(Long workspaceId) {
        return goViewGlobalMapper.selectList(new LambdaQueryWrapper<GoViewGlobalDO>()
                .eq(workspaceId != null, GoViewGlobalDO::getWorkspaceId, workspaceId)
                .orderByDesc(GoViewGlobalDO::getUpdateTime));
    }

    private void validateGlobalExists(Long id) {
        if (goViewGlobalMapper.selectById(id) == null) {
            throw exception(GO_VIEW_GLOBAL_NOT_EXISTS);
        }
    }
}
