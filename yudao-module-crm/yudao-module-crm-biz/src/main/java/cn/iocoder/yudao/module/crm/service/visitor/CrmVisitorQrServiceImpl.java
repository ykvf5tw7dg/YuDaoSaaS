package cn.iocoder.yudao.module.crm.service.visitor;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.*;
import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorDO;
import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorQrDeviceMapDO;
import cn.iocoder.yudao.module.crm.dal.mysql.visitor.CrmVisitorMapper;
import cn.iocoder.yudao.module.crm.enums.common.CrmVisitorQrStatusEnum;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorQrDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.crm.dal.mysql.visitor.CrmVisitorQrMapper;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.crm.enums.ErrorCodeConstants.*;

/**
 * CRM 访客码 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class CrmVisitorQrServiceImpl implements CrmVisitorQrService {

    @Resource
    private CrmVisitorQrMapper crmVisitorQrMapper;

    @Resource
    private CrmVisitorMapper crmVisitorMapper;

    @Resource
    private CrmVisitorQrDeviceMapService crmVisitorQrDeviceMapService;

    /**
     * 通过手机号查询访客码
     */
    @Override
    public CrmVisitorQrDO selectByPhone(String mobile) {
        LambdaQueryWrapper<CrmVisitorDO> crmVisitorDOLambdaQueryWrapper = Wrappers.lambdaQuery(CrmVisitorDO.class);
        crmVisitorDOLambdaQueryWrapper.eq(CrmVisitorDO::getMobile, mobile);
        List<CrmVisitorDO> crmVisitorDOS = crmVisitorMapper.selectList(crmVisitorDOLambdaQueryWrapper);
        if (CollUtil.isEmpty(crmVisitorDOS)) {
            throw exception(VISITOR_NOT_EXISTS);
        }
        CrmVisitorDO crmVisitorDO = crmVisitorDOS.get(0);
        LambdaQueryWrapper<CrmVisitorQrDO> crmVisitorQrDOLambdaQueryWrapper = Wrappers.lambdaQuery(CrmVisitorQrDO.class);
        crmVisitorQrDOLambdaQueryWrapper.eq(CrmVisitorQrDO::getVisitorId, crmVisitorDO.getId());
        List<CrmVisitorQrDO> crmVisitorQrDOS = crmVisitorQrMapper.selectList(crmVisitorQrDOLambdaQueryWrapper);
        if (CollUtil.isEmpty(crmVisitorQrDOS)) {
            throw exception(CRM_VISITOR_QR_NOT_EXISTS);
        }
        CrmVisitorQrDO crmVisitorQrDO = crmVisitorQrDOS.get(0);
        if(!crmVisitorQrDO.getStatus().equals(CrmVisitorQrStatusEnum.NOT_EXPIRED.getStatus())) {
            throw exception(CRM_VISITOR_QR_EXPIRED);
        }
        return crmVisitorQrDO;
    }

    /**
     * 检测访客码是否合法
     */
    @Override
    public CrmVisitorQrDO checkQr(String qrCode) {
        LambdaQueryWrapper<CrmVisitorQrDO> crmVisitorQrDOLambdaQueryWrapper = Wrappers.lambdaQuery(CrmVisitorQrDO.class);
        crmVisitorQrDOLambdaQueryWrapper.eq(CrmVisitorQrDO::getQrUrl, qrCode);
        List<CrmVisitorQrDO> crmVisitorQrDOS = crmVisitorQrMapper.selectList(crmVisitorQrDOLambdaQueryWrapper);
        if (CollUtil.isEmpty(crmVisitorQrDOS)) {
            throw exception(CRM_VISITOR_QR_NOT_EXISTS);
        }
        CrmVisitorQrDO crmVisitorQrDO = crmVisitorQrDOS.get(0);
        if(!crmVisitorQrDO.getStatus().equals(CrmVisitorQrStatusEnum.NOT_EXPIRED.getStatus())) {
            throw exception(CRM_VISITOR_QR_ERROR);
        }
        if(crmVisitorQrDO.getExpiredTime().isBefore(LocalDateTime.now())) {

            // 如果过期了，就把状态改为过期
            CrmVisitorQrChangeStatusReqVO crmVisitorQrChangeStatusReqVO = new CrmVisitorQrChangeStatusReqVO();
            crmVisitorQrChangeStatusReqVO.setId(crmVisitorQrDO.getId());
            crmVisitorQrChangeStatusReqVO.setStatus(CrmVisitorQrStatusEnum.EXPIRED.getStatus());
            changeStatus(crmVisitorQrChangeStatusReqVO);
            throw exception(CRM_VISITOR_QR_EXPIRED);

        }
        return crmVisitorQrDO;

    }

    /**
     * 续期
     * @param crmVisitorQrChangeTimeReqVO
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean xq(CrmVisitorQrChangeTimeReqVO crmVisitorQrChangeTimeReqVO) {
        //判断新的时间是否大于老的过期时间
        if(crmVisitorQrChangeTimeReqVO.getExpiredTimeNew().isBefore(crmVisitorQrChangeTimeReqVO.getExpiredTime())){
            throw exception(CRM_VISITOR_QR_EXPIRED_TIME_TOO_EARLY);
        }
        crmVisitorQrChangeTimeReqVO.setExpiredTime(crmVisitorQrChangeTimeReqVO.getExpiredTimeNew());

//        构建更新对象
        CrmVisitorQrDO updateObj = BeanUtils.toBean(crmVisitorQrChangeTimeReqVO, CrmVisitorQrDO.class);
        int i = crmVisitorQrMapper.updateById(updateObj);
        return i > 0;
    }

    @Override
    public Boolean changeStatus(CrmVisitorQrChangeStatusReqVO changeStatusReqVO) {

//        构建更新对象
        CrmVisitorQrDO updateObj = BeanUtils.toBean(changeStatusReqVO, CrmVisitorQrDO.class);
        int i = crmVisitorQrMapper.updateById(updateObj);
        // 如果是取消状态，需要把设备的状态也取消
        if (changeStatusReqVO.getStatus().equals(CrmVisitorQrStatusEnum.CANCEL.getStatus())) {
            // 通过qrId查询设备id
            Map<Long, List<CrmVisitorQrDeviceMapDO>> deviceIdsByQrId = crmVisitorQrDeviceMapService.getDeviceIdsByQrId(Arrays.asList(changeStatusReqVO.getId()));
            List<CrmVisitorQrDeviceMapDO> crmVisitorQrDeviceMapDOS = deviceIdsByQrId.get(changeStatusReqVO.getId());
            if(CollUtil.isEmpty(crmVisitorQrDeviceMapDOS)){
                return Boolean.TRUE;
            }
            List<Long> ids = crmVisitorQrDeviceMapDOS.stream().map(CrmVisitorQrDeviceMapDO::getId).toList();
            if(CollUtil.isEmpty(ids)){
                return Boolean.TRUE;
            }
            ids.forEach(id ->{
                // 构建取消状态对象
                CrmVisitorQrDeviceMapChangeStatusSaveReqVO crmVisitorQrDeviceMapChangeStatusSaveReqVO = new CrmVisitorQrDeviceMapChangeStatusSaveReqVO();
                crmVisitorQrDeviceMapChangeStatusSaveReqVO.setId(id);
                crmVisitorQrDeviceMapChangeStatusSaveReqVO.setStatus(CrmVisitorQrStatusEnum.CANCEL.getStatus());
                crmVisitorQrDeviceMapService.changeStatus(crmVisitorQrDeviceMapChangeStatusSaveReqVO);
            });
            return Boolean.TRUE;

        }
        return i > 0;
    }

    @Override
    public Long createCrmVisitorQr(CrmVisitorQrSaveReqVO createReqVO) {
        // 插入
        CrmVisitorQrDO crmVisitorQr = BeanUtils.toBean(createReqVO, CrmVisitorQrDO.class);
        crmVisitorQrMapper.insert(crmVisitorQr);
        // 返回
        return crmVisitorQr.getId();
    }

    @Override
    public void updateCrmVisitorQr(CrmVisitorQrSaveReqVO updateReqVO) {
        // 校验存在
        validateCrmVisitorQrExists(updateReqVO.getId());
        // 更新
        CrmVisitorQrDO updateObj = BeanUtils.toBean(updateReqVO, CrmVisitorQrDO.class);
        crmVisitorQrMapper.updateById(updateObj);
    }

    @Override
    public void deleteCrmVisitorQr(Long id) {
        // 校验存在
        validateCrmVisitorQrExists(id);
        // 删除
        crmVisitorQrMapper.deleteById(id);
    }

    private void validateCrmVisitorQrExists(Long id) {
        if (crmVisitorQrMapper.selectById(id) == null) {
            throw exception(CRM_VISITOR_QR_NOT_EXISTS);
        }
    }

    @Override
    public CrmVisitorQrDO getCrmVisitorQr(Long id) {
        return crmVisitorQrMapper.selectById(id);
    }

    @Override
    public PageResult<CrmVisitorQrDO> getCrmVisitorQrPage(CrmVisitorQrPageReqVO pageReqVO) {
        return crmVisitorQrMapper.selectPage(pageReqVO);
    }

}