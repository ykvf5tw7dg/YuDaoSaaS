package cn.iocoder.yudao.module.crm.service.visitor;

import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorQrDeviceMapBatchSaveReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorQrDeviceMapChangeStatusSaveReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorQrDeviceMapPageReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorQrDeviceMapSaveReqVO;
import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorQrDO;
import cn.iocoder.yudao.module.crm.dal.mysql.visitor.CrmVisitorQrMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorQrDeviceMapDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.crm.dal.mysql.visitor.CrmVisitorQrDeviceMapMapper;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.crm.enums.ErrorCodeConstants.*;

/**
 * CRM 访客码授权 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class CrmVisitorQrDeviceMapServiceImpl implements CrmVisitorQrDeviceMapService {

    @Resource
    private CrmVisitorQrDeviceMapMapper crmVisitorQrDeviceMapMapper;

    @Resource
    private CrmVisitorQrMapper crmVisitorQrMapper;


    /**
     * 更改状态
     */
    @Override
    public Boolean changeStatus(CrmVisitorQrDeviceMapChangeStatusSaveReqVO changeStatusReqVO) {

        // 更新
        CrmVisitorQrDeviceMapDO updateObj = BeanUtils.toBean(changeStatusReqVO, CrmVisitorQrDeviceMapDO.class);
        int i = crmVisitorQrDeviceMapMapper.updateById(updateObj);
        return i > 0;
    }

    /**
     * 通过二维码id qrId查询访客码关联的所有设备
     */
    @Override
    public Map<Long,List<CrmVisitorQrDeviceMapDO>> getDeviceIdsByQrId(List<Long> qrId) {
        //构建查询添加条件
        LambdaQueryWrapper<CrmVisitorQrDeviceMapDO> crmVisitorQrDeviceMapDOLambdaQueryWrapper = Wrappers.lambdaQuery(CrmVisitorQrDeviceMapDO.class);
        crmVisitorQrDeviceMapDOLambdaQueryWrapper.in(CrmVisitorQrDeviceMapDO::getQrId, qrId);

        //执行查询
        List<CrmVisitorQrDeviceMapDO> crmVisitorQrDeviceMapDOS = crmVisitorQrDeviceMapMapper.selectList(crmVisitorQrDeviceMapDOLambdaQueryWrapper);
        //返回结果
        Map<Long, List<CrmVisitorQrDeviceMapDO>> listMap = crmVisitorQrDeviceMapDOS.stream().collect(Collectors.groupingBy(CrmVisitorQrDeviceMapDO::getQrId));
        return listMap;
    }


    /**
     * 批量新增
     *
     * @param createReqVO 创建信息
     * @return
     */
    @Override
    public Boolean createVisitorQrDeviceMapBatch(CrmVisitorQrDeviceMapBatchSaveReqVO createReqVO) {
        List<Long> deviceIds = createReqVO.getDeviceIds();
        CrmVisitorQrDO crmVisitorQrDO = crmVisitorQrMapper.selectById(createReqVO.getQrId());
        List<CrmVisitorQrDeviceMapDO> crmVisitorQrDeviceMapDOS = deviceIds.stream().map(id -> {
            CrmVisitorQrDeviceMapDO visitorQrDeviceMap = BeanUtils.toBean(createReqVO, CrmVisitorQrDeviceMapDO.class);
            visitorQrDeviceMap.setDeviceId(id);
            visitorQrDeviceMap.setExpiredTime(crmVisitorQrDO.getExpiredTime());
            return visitorQrDeviceMap;
        }).toList();

        validateVisitorQrDeviceMapQrIdDeviceIdExists(crmVisitorQrDeviceMapDOS);
        return crmVisitorQrDeviceMapMapper.insertBatch(crmVisitorQrDeviceMapDOS);
    }


    @Override
    public Long createVisitorQrDeviceMap(CrmVisitorQrDeviceMapSaveReqVO createReqVO) {
        // 插入
        CrmVisitorQrDeviceMapDO visitorQrDeviceMap = BeanUtils.toBean(createReqVO, CrmVisitorQrDeviceMapDO.class);
        crmVisitorQrDeviceMapMapper.insert(visitorQrDeviceMap);
        // 返回
        return visitorQrDeviceMap.getId();
    }

    @Override
    public void updateVisitorQrDeviceMap(CrmVisitorQrDeviceMapSaveReqVO updateReqVO) {
        // 校验存在
        validateVisitorQrDeviceMapExists(updateReqVO.getId());
        // 更新
        CrmVisitorQrDeviceMapDO updateObj = BeanUtils.toBean(updateReqVO, CrmVisitorQrDeviceMapDO.class);
        crmVisitorQrDeviceMapMapper.updateById(updateObj);
    }

    @Override
    public void deleteVisitorQrDeviceMap(Long id) {
        // 校验存在
        validateVisitorQrDeviceMapExists(id);
        // 删除
        crmVisitorQrDeviceMapMapper.deleteById(id);
    }

    private void validateVisitorQrDeviceMapExists(Long id) {
        if (crmVisitorQrDeviceMapMapper.selectById(id) == null) {
            throw exception(VISITOR_QR_DEVICE_MAP_NOT_EXISTS);
        }
    }

    private void validateVisitorQrDeviceMapQrIdDeviceIdExists(List<CrmVisitorQrDeviceMapDO> deviceMapDOS) {
        Set<Long> deviceId = deviceMapDOS.stream().map(CrmVisitorQrDeviceMapDO::getDeviceId).collect(Collectors.toSet());
        LambdaQueryWrapper<CrmVisitorQrDeviceMapDO> crmVisitorQrDeviceMapDOLambdaQueryWrapper = Wrappers.lambdaQuery(CrmVisitorQrDeviceMapDO.class);
        crmVisitorQrDeviceMapDOLambdaQueryWrapper.in(CrmVisitorQrDeviceMapDO::getDeviceId, deviceId);
        crmVisitorQrDeviceMapDOLambdaQueryWrapper.eq(CrmVisitorQrDeviceMapDO::getQrId,deviceMapDOS.get(0).getQrId());

        //执行查询
        List<CrmVisitorQrDeviceMapDO> crmVisitorQrDeviceMapDOS = crmVisitorQrDeviceMapMapper.selectList(crmVisitorQrDeviceMapDOLambdaQueryWrapper);
        //返回结果

        if (!crmVisitorQrDeviceMapDOS.isEmpty()) {
            throw exception(VISITOR_QR_DEVICE_MAP_EXISTS);
        }
    }

    @Override
    public CrmVisitorQrDeviceMapDO getVisitorQrDeviceMap(Long id) {
        return crmVisitorQrDeviceMapMapper.selectById(id);
    }

    @Override
    public PageResult<CrmVisitorQrDeviceMapDO> getVisitorQrDeviceMapPage(CrmVisitorQrDeviceMapPageReqVO pageReqVO) {
        return crmVisitorQrDeviceMapMapper.selectPage(pageReqVO);
    }

}