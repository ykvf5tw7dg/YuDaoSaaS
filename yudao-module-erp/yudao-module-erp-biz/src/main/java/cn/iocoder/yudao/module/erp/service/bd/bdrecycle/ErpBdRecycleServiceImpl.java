package cn.iocoder.yudao.module.erp.service.bd.bdrecycle;

import cn.hutool.core.bean.BeanUtil;
import cn.iocoder.yudao.module.erp.controller.admin.bd.bdrecycle.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdorderprequote.OrderFileDO;
import cn.iocoder.yudao.module.erp.dal.mysql.bd.bdorderprequote.OrderFileMapper;
import cn.iocoder.yudao.module.erp.dal.redis.no.ErpNoRedisDAO;
import cn.iocoder.yudao.module.erp.enums.ErpBdRecycle.ErpBdRecycle;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdrecycle.ErpBdRecycleDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.bd.bdrecycle.ErpBdRecycleMapper;

import java.time.LocalDateTime;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * ERP 回收单 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class ErpBdRecycleServiceImpl implements ErpBdRecycleService {

    @Resource
    private ErpBdRecycleMapper bdRecycleMapper;

    @Resource
    private ErpNoRedisDAO noRedisDAO;
    @Resource
    private OrderFileMapper orderFileMapper;

    @Override
    public Long createBdRecycle(ErpBdRecycleSaveReqVO createReqVO) {
        // 插入
        ErpBdRecycleDO bdRecycle = BeanUtils.toBean(createReqVO, ErpBdRecycleDO.class);

        // 1.4 生成订单号，并校验唯一性
        String no = noRedisDAO.generate(ErpNoRedisDAO.BD_RECYCLE_NO_PREFIX);
        if (bdRecycleMapper.selectByNo(no) != null) {
            throw exception(BD_RECYCLE_NO_EXISTS);
        }
        bdRecycle.setNo(no);
        bdRecycleMapper.insert(bdRecycle);
        // 返回
        return bdRecycle.getId();
    }

    @Override
    public void updateBdRecycle(ErpBdRecycleSaveReqVO updateReqVO) {
        // 校验存在
        validateBdRecycleExists(updateReqVO.getId());
        // 更新
        ErpBdRecycleDO updateObj = BeanUtils.toBean(updateReqVO, ErpBdRecycleDO.class);
        bdRecycleMapper.updateById(updateObj);
    }

    @Override
    public void deleteBdRecycle(Long id) {
        // 校验存在
        validateBdRecycleExists(id);
        // 删除
        bdRecycleMapper.deleteById(id);
    }

    private void validateBdRecycleExists(Long id) {
        if (bdRecycleMapper.selectById(id) == null) {
            throw exception(BD_RECYCLE_NOT_EXISTS);
        }
    }

    @Override
    public ErpBdRecycleDO getBdRecycle(Long id) {
        return bdRecycleMapper.selectById(id);
    }

    @Override
    public PageResult<ErpBdRecycleDO> getBdRecyclePage(ErpBdRecyclePageReqVO pageReqVO) {
        return bdRecycleMapper.selectPage(pageReqVO);
    }

    @Override
    public void updateBdRecycleFp(ErpBdRecycleFpSaveReqVo updateReqVO) {
        ErpBdRecycleDO erpBdRecycleDO = bdRecycleMapper.selectById(updateReqVO.getId());
        if (erpBdRecycleDO==null){
            throw exception(BD_RECYCLE_NOT_EXISTS);
        }else {
            LocalDateTime nowDate = LocalDateTime.now();
            erpBdRecycleDO.setFpTime(nowDate);
            erpBdRecycleDO.setRecycleUserId(updateReqVO.getRecycleUserId());
            bdRecycleMapper.updateBatch(erpBdRecycleDO);
        }
    }

    @Override
    public void updateBdRecycleWeight(ErpBdRecycleWeightSaveReqVo updateReqVO) {
        ErpBdRecycleDO erpBdRecycleDO = bdRecycleMapper.selectById(updateReqVO.getId());
        if (erpBdRecycleDO==null){
            throw exception(BD_RECYCLE_NOT_EXISTS);
        }else {

            LocalDateTime nowDate = LocalDateTime.now();
            erpBdRecycleDO.setArriveWarehouseTime(nowDate);
            erpBdRecycleDO.setTotalWeight(updateReqVO.getTotalWeight());
            bdRecycleMapper.updateBatch(erpBdRecycleDO);
            // 更新子表
            updateOrderFileList(updateReqVO.getNo(), updateReqVO.getOrderFiles());
        }
    }

    //a).methodName = ‘pick_up’,接单：记录pick_order_time
//b).methodName = ‘arrive’,到场：记录到场时间 arrive_time
//c).methodName = 'startRecycleTime',开始回收： 记录开始回收时间 start_recycle_time
//d).methodName = 'endRecycleTime',结束回收：记录结束回收时间 end_recycle_time
    @Override
    public void updateBdRecycleTime(ErpBdRecycleTimeSaveReqVo updateReqVO) {
        ErpBdRecycleDO erpBdRecycleDO = bdRecycleMapper.selectById(updateReqVO.getId());
        if (erpBdRecycleDO==null){
            throw exception(BD_RECYCLE_NOT_EXISTS);
        }else {
            LocalDateTime nowDate = LocalDateTime.now();
            if (updateReqVO.getMethodName().equals(ErpBdRecycle.ERP_BD_RECYCLE_PICK_UP.getName())){
                erpBdRecycleDO.setPickOrderTime(nowDate);
            }else if (updateReqVO.getMethodName().equals(ErpBdRecycle.ERP_BD_RECYCLE_ARRIVE.getName())){
                erpBdRecycleDO.setArriveCustomerTime(nowDate);
            }else if (updateReqVO.getMethodName().equals(ErpBdRecycle.ERP_BD_RECYCLE_START_RECYCLE_TIME.getName())){
                erpBdRecycleDO.setStartRecycleTime(nowDate);
            }else if (updateReqVO.getMethodName().equals(ErpBdRecycle.ERP_BD_RECYCLE_END_RECYCLE_TIME.getName())){
                erpBdRecycleDO.setEndRecycleTime(nowDate);
            }else {
                throw exception(METHOND_NAME_NOT_DEFINED);
            }
            bdRecycleMapper.updateBatch(erpBdRecycleDO);
        }
    }


    // ==================== 子表（Erp单据文件） ====================

    private void createOrderFileList(String orderId, List<OrderFileDO> list) {
        list.forEach(o -> o.setOrderId(orderId));
        orderFileMapper.insertBatch(list);
    }

    private void updateOrderFileList(String orderId, List<OrderFileDO> list) {
        deleteOrderFileByOrderId(orderId);
        list.forEach(o -> o.setId(null).setUpdater(null).setUpdateTime(null)); // 解决更新情况下：1）id 冲突；2）updateTime 不更新
        createOrderFileList(orderId, list);
    }

    private void deleteOrderFileByOrderId(String orderId) {
        orderFileMapper.deleteByOrderId(orderId);
    }

}