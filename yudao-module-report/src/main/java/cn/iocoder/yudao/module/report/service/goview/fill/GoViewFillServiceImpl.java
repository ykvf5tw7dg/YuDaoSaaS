package cn.iocoder.yudao.module.report.service.goview.fill;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.report.controller.admin.goview.fill.vo.*;
import cn.iocoder.yudao.module.report.convert.goview.fill.GoViewFillConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.fill.GoViewFillDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.fill.GoViewFillDataDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.fill.GoViewFillDataMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.fill.GoViewFillMapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.*;

@Service
@Validated
public class GoViewFillServiceImpl implements GoViewFillService {

    @Resource
    private GoViewFillMapper fillMapper;
    @Resource
    private GoViewFillDataMapper fillDataMapper;

    @Override
    public Long createFill(GoViewFillSaveReqVO reqVO) {
        GoViewFillDO fill = GoViewFillConvert.INSTANCE.convert(reqVO);
        fillMapper.insert(fill);
        return fill.getId();
    }

    @Override
    public void updateFill(GoViewFillSaveReqVO reqVO) {
        validateFillExists(reqVO.getId());
        fillMapper.updateById(GoViewFillConvert.INSTANCE.convert(reqVO));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteFill(Long id) {
        validateFillExists(id);
        fillMapper.deleteById(id);
        fillDataMapper.delete(Wrappers.<GoViewFillDataDO>lambdaQuery().eq(GoViewFillDataDO::getFillId, id));
    }

    @Override
    public GoViewFillDO getFill(Long id) {
        return fillMapper.selectById(id);
    }

    @Override
    public PageResult<GoViewFillDO> getFillPage(GoViewFillPageReqVO reqVO) {
        return fillMapper.selectPage(reqVO);
    }

    @Override
    public List<GoViewFillDO> getEnabledFillList(Long workspaceId) {
        return fillMapper.selectList(Wrappers.<GoViewFillDO>lambdaQuery()
                .eq(workspaceId != null, GoViewFillDO::getWorkspaceId, workspaceId)
                .eq(GoViewFillDO::getStatus, 1)
                .orderByAsc(GoViewFillDO::getSort)
                .orderByDesc(GoViewFillDO::getId));
    }

    @Override
    public Long createFillData(GoViewFillDataSaveReqVO reqVO) {
        GoViewFillDO fill = validateFillExists(reqVO.getFillId());
        if (!Integer.valueOf(1).equals(fill.getStatus())) {
            throw exception(GO_VIEW_FILL_DISABLED);
        }
        GoViewFillDataDO data = GoViewFillConvert.INSTANCE.convert(reqVO);
        data.setSubmitterId(SecurityFrameworkUtils.getLoginUserId());
        data.setStatus(reqVO.getStatus() == null ? 1 : reqVO.getStatus());
        data.setVersion(1);
        fillDataMapper.insert(data);
        return data.getId();
    }

    @Override
    public void updateFillData(GoViewFillDataSaveReqVO reqVO) {
        GoViewFillDataDO oldData = validateFillDataExists(reqVO.getId());
        GoViewFillDataDO update = GoViewFillConvert.INSTANCE.convert(reqVO);
        update.setVersion(oldData.getVersion() == null ? 1 : oldData.getVersion() + 1);
        fillDataMapper.updateById(update);
    }

    @Override
    public void deleteFillData(Long id) {
        validateFillDataExists(id);
        fillDataMapper.deleteById(id);
    }

    @Override
    public GoViewFillDataDO getFillData(Long id) {
        return fillDataMapper.selectById(id);
    }

    @Override
    public PageResult<GoViewFillDataDO> getFillDataPage(GoViewFillDataPageReqVO reqVO) {
        validateFillExists(reqVO.getFillId());
        return fillDataMapper.selectPage(reqVO);
    }

    private GoViewFillDO validateFillExists(Long id) {
        GoViewFillDO fill = id == null ? null : fillMapper.selectById(id);
        if (fill == null) throw exception(GO_VIEW_FILL_NOT_EXISTS);
        return fill;
    }

    private GoViewFillDataDO validateFillDataExists(Long id) {
        GoViewFillDataDO data = id == null ? null : fillDataMapper.selectById(id);
        if (data == null) throw exception(GO_VIEW_FILL_DATA_NOT_EXISTS);
        return data;
    }
}
