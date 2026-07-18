package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.fun.GoViewFunSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.GoViewFunConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoViewFunDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoViewFunMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_FUN_NOT_EXISTS;

/**
 * GoView 函数库 Service 实现类
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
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
    public List<GoViewFunDO> getFunList() {
        return goViewFunMapper.selectList();
    }

    private void validateFunExists(Long id) {
        if (goViewFunMapper.selectById(id) == null) {
            throw exception(GO_VIEW_FUN_NOT_EXISTS);
        }
    }
}
