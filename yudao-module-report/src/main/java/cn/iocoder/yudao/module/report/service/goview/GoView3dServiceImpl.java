package cn.iocoder.yudao.module.report.service.goview;

import cn.iocoder.yudao.module.report.controller.admin.goview.vo.threed.GoView3dSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.GoView3dConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.GoView3dDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.GoView3dMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_3D_NOT_EXISTS;

/**
 * GoView 3D大屏 Service 实现类
 *
 * 对标 avue-data blade_visual_3d，提供 3D 大屏的全生命周期管理
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
public class GoView3dServiceImpl implements GoView3dService {

    @Resource
    private GoView3dMapper goView3dMapper;

    @Override
    public Long create3d(GoView3dSaveReqVO reqVO) {
        GoView3dDO visual3d = GoView3dConvert.INSTANCE.convert(reqVO);
        goView3dMapper.insert(visual3d);
        return visual3d.getId();
    }

    @Override
    public void update3d(GoView3dSaveReqVO reqVO) {
        validate3dExists(reqVO.getId());
        GoView3dDO updateObj = GoView3dConvert.INSTANCE.convert(reqVO);
        goView3dMapper.updateById(updateObj);
    }

    @Override
    public void delete3d(Long id) {
        validate3dExists(id);
        goView3dMapper.deleteById(id);
    }

    @Override
    public GoView3dDO get3d(Long id) {
        return goView3dMapper.selectById(id);
    }

    @Override
    public List<GoView3dDO> get3dList() {
        return goView3dMapper.selectList();
    }

    private void validate3dExists(Long id) {
        if (goView3dMapper.selectById(id) == null) {
            throw exception(GO_VIEW_3D_NOT_EXISTS);
        }
    }
}
