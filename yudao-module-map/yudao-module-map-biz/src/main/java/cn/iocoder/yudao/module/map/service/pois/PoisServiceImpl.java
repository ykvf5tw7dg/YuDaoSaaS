package cn.iocoder.yudao.module.map.service.pois;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.map.controller.admin.pois.vo.*;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisDO;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisIndoorDO;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisBusinessDO;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisNaviDO;
import cn.iocoder.yudao.module.map.dal.dataobject.pois.PoisPhotosDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.map.dal.mysql.pois.PoisMapper;
import cn.iocoder.yudao.module.map.dal.mysql.pois.PoisIndoorMapper;
import cn.iocoder.yudao.module.map.dal.mysql.pois.PoisBusinessMapper;
import cn.iocoder.yudao.module.map.dal.mysql.pois.PoisNaviMapper;
import cn.iocoder.yudao.module.map.dal.mysql.pois.PoisPhotosMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.map.enums.ErrorCodeConstants.*;

/**
 * 高德POI基础信息 Service 实现类
 *
 * @author 安
 */
@Service
@Validated
public class PoisServiceImpl implements PoisService {

    @Resource
    private PoisMapper poisMapper;
    @Resource
    private PoisIndoorMapper poisIndoorMapper;
    @Resource
    private PoisBusinessMapper poisBusinessMapper;
    @Resource
    private PoisNaviMapper poisNaviMapper;
    @Resource
    private PoisPhotosMapper poisPhotosMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createPois(PoisSaveReqVO createReqVO) {
        // 插入
        PoisDO pois = BeanUtils.toBean(createReqVO, PoisDO.class);
        poisMapper.insert(pois);

        // 插入子表
        createPoisIndoor(pois.getId(), createReqVO.getPoisIndoor());
        createPoisBusiness(pois.getId(), createReqVO.getPoisBusiness());
        createPoisNavi(pois.getId(), createReqVO.getPoisNavi());
        createPoisPhotos(pois.getId(), createReqVO.getPoisPhotos());
        // 返回
        return pois.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updatePois(PoisSaveReqVO updateReqVO) {
        // 校验存在
        validatePoisExists(updateReqVO.getId());
        // 更新
        PoisDO updateObj = BeanUtils.toBean(updateReqVO, PoisDO.class);
        poisMapper.updateById(updateObj);

        // 更新子表
        updatePoisIndoor(updateReqVO.getId(), updateReqVO.getPoisIndoor());
        updatePoisBusiness(updateReqVO.getId(), updateReqVO.getPoisBusiness());
        updatePoisNavi(updateReqVO.getId(), updateReqVO.getPoisNavi());
        updatePoisPhotos(updateReqVO.getId(), updateReqVO.getPoisPhotos());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deletePois(Long id) {
        // 校验存在
        validatePoisExists(id);
        // 删除
        poisMapper.deleteById(id);

        // 删除子表
        deletePoisIndoorByPoisId(id);
        deletePoisBusinessByPoisId(id);
        deletePoisNaviByPoisId(id);
        deletePoisPhotosByPoisId(id);
    }

    private void validatePoisExists(Long id) {
        if (poisMapper.selectById(id) == null) {
            throw exception(POIS_NOT_EXISTS);
        }
    }

    @Override
    public PoisDO getPois(Long id) {
        return poisMapper.selectById(id);
    }

    @Override
    public PageResult<PoisDO> getPoisPage(PoisPageReqVO pageReqVO) {
        return poisMapper.selectPage(pageReqVO);
    }

    // ==================== 子表（高德POI室内信息） ====================

    @Override
    public PoisIndoorDO getPoisIndoorByPoisId(Long poisId) {
        return poisIndoorMapper.selectByPoisId(poisId);
    }

    private void createPoisIndoor(Long poisId, PoisIndoorDO poisIndoor) {
        if (poisIndoor == null) {
            return;
        }
        poisIndoor.setPoisId(poisId);
        poisIndoorMapper.insert(poisIndoor);
    }

    private void updatePoisIndoor(Long poisId, PoisIndoorDO poisIndoor) {
        if (poisIndoor == null) {
            return;
        }
        poisIndoor.setPoisId(poisId);
        poisIndoor.setUpdater(null).setUpdateTime(null); // 解决更新情况下：updateTime 不更新
        poisIndoorMapper.insertOrUpdate(poisIndoor);
    }

    private void deletePoisIndoorByPoisId(Long poisId) {
        poisIndoorMapper.deleteByPoisId(poisId);
    }

    // ==================== 子表（高德POI商业信息） ====================

    @Override
    public PoisBusinessDO getPoisBusinessByPoisId(Long poisId) {
        return poisBusinessMapper.selectByPoisId(poisId);
    }

    private void createPoisBusiness(Long poisId, PoisBusinessDO poisBusiness) {
        if (poisBusiness == null) {
            return;
        }
        poisBusiness.setPoisId(poisId);
        poisBusinessMapper.insert(poisBusiness);
    }

    private void updatePoisBusiness(Long poisId, PoisBusinessDO poisBusiness) {
        if (poisBusiness == null) {
            return;
        }
        poisBusiness.setPoisId(poisId);
        poisBusiness.setUpdater(null).setUpdateTime(null); // 解决更新情况下：updateTime 不更新
        poisBusinessMapper.insertOrUpdate(poisBusiness);
    }

    private void deletePoisBusinessByPoisId(Long poisId) {
        poisBusinessMapper.deleteByPoisId(poisId);
    }

    // ==================== 子表（高德POI导航信息） ====================

    @Override
    public PoisNaviDO getPoisNaviByPoisId(Long poisId) {
        return poisNaviMapper.selectByPoisId(poisId);
    }

    private void createPoisNavi(Long poisId, PoisNaviDO poisNavi) {
        if (poisNavi == null) {
            return;
        }
        poisNavi.setPoisId(poisId);
        poisNaviMapper.insert(poisNavi);
    }

    private void updatePoisNavi(Long poisId, PoisNaviDO poisNavi) {
        if (poisNavi == null) {
            return;
        }
        poisNavi.setPoisId(poisId);
        poisNavi.setUpdater(null).setUpdateTime(null); // 解决更新情况下：updateTime 不更新
        poisNaviMapper.insertOrUpdate(poisNavi);
    }

    private void deletePoisNaviByPoisId(Long poisId) {
        poisNaviMapper.deleteByPoisId(poisId);
    }

    // ==================== 子表（高德POI图片信息） ====================

    @Override
    public PoisPhotosDO getPoisPhotosByPoisId(Long poisId) {
        return poisPhotosMapper.selectByPoisId(poisId);
    }

    private void createPoisPhotos(Long poisId, PoisPhotosDO poisPhotos) {
        if (poisPhotos == null) {
            return;
        }
        poisPhotos.setPoisId(poisId);
        poisPhotosMapper.insert(poisPhotos);
    }

    private void updatePoisPhotos(Long poisId, PoisPhotosDO poisPhotos) {
        if (poisPhotos == null) {
            return;
        }
        poisPhotos.setPoisId(poisId);
        poisPhotos.setUpdater(null).setUpdateTime(null); // 解决更新情况下：updateTime 不更新
        poisPhotosMapper.insertOrUpdate(poisPhotos);
    }

    private void deletePoisPhotosByPoisId(Long poisId) {
        poisPhotosMapper.deleteByPoisId(poisId);
    }

}