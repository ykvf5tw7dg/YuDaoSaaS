package cn.iocoder.yudao.module.report.service.goview.banner;

import cn.iocoder.yudao.module.report.controller.admin.goview.banner.vo.GoViewBannerSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.banner.GoViewBannerConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.banner.GoViewBannerDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.banner.GoViewBannerMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_BANNER_NOT_EXISTS;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 轮播配置 Service 实现类
 *
 * 对标 avue-data blade_visual_banner，提供轮播配置的全生命周期管理
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
@Slf4j
public class GoViewBannerServiceImpl implements GoViewBannerService {

    @Resource
    private GoViewBannerMapper goViewBannerMapper;

    @Override
    public Long createBanner(GoViewBannerSaveReqVO reqVO) {
        GoViewBannerDO banner = GoViewBannerConvert.INSTANCE.convert(reqVO);
        goViewBannerMapper.insert(banner);
        return banner.getId();
    }

    @Override
    public void updateBanner(GoViewBannerSaveReqVO reqVO) {
        validateBannerExists(reqVO.getId());
        GoViewBannerDO updateObj = GoViewBannerConvert.INSTANCE.convert(reqVO);
        goViewBannerMapper.updateById(updateObj);
    }

    @Override
    public void deleteBanner(Long id) {
        validateBannerExists(id);
        goViewBannerMapper.deleteById(id);
    }

    @Override
    public GoViewBannerDO getBanner(Long id) {
        return goViewBannerMapper.selectById(id);
    }

    @Override
    public List<GoViewBannerDO> getBannerList() {
        return goViewBannerMapper.selectList();
    }

    private void validateBannerExists(Long id) {
        if (goViewBannerMapper.selectById(id) == null) {
            throw exception(GO_VIEW_BANNER_NOT_EXISTS);
        }
    }
}
