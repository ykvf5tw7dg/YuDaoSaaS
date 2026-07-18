package cn.iocoder.yudao.module.report.service.goview.fun;

import cn.iocoder.yudao.module.report.controller.admin.goview.fun.vo.GoViewFunSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.fun.GoViewFunConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.fun.GoViewFunDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.fun.GoViewFunMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_FUN_NOT_EXISTS;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 函数库 Service 实现类
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
@Slf4j
public class GoViewFunServiceImpl implements GoViewFunService {

    @Resource
    private GoViewFunMapper goViewFunMapper;

    @Override
    public Long createFun(GoViewFunSaveReqVO reqVO) {
        GoViewFunDO fun = GoViewFunConvert.INSTANCE.convert(reqVO);
        goViewFunMapper.insert(fun);
        return fun.getId();
    }

    @Override
    public void updateFun(GoViewFunSaveReqVO reqVO) {
        validateFunExists(reqVO.getId());
        GoViewFunDO updateObj = GoViewFunConvert.INSTANCE.convert(reqVO);
        goViewFunMapper.updateById(updateObj);
    }

    @Override
    public void deleteFun(Long id) {
        validateFunExists(id);
        goViewFunMapper.deleteById(id);
    }

    @Override
    public GoViewFunDO getFun(Long id) {
        return goViewFunMapper.selectById(id);
    }

    @Override
    public List<GoViewFunDO> getFunList(Long workspaceId) {
        return goViewFunMapper.selectList(new LambdaQueryWrapper<GoViewFunDO>()
                .eq(workspaceId != null, GoViewFunDO::getWorkspaceId, workspaceId)
                .orderByDesc(GoViewFunDO::getUpdateTime));
    }

    private void validateFunExists(Long id) {
        if (goViewFunMapper.selectById(id) == null) {
            throw exception(GO_VIEW_FUN_NOT_EXISTS);
        }
    }
}
