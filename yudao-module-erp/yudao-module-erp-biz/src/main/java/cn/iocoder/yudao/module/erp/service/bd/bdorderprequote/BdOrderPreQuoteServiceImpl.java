package cn.iocoder.yudao.module.erp.service.bdorderprequote;

import cn.iocoder.yudao.framework.common.enums.erp.BdOrderPreQuoteStatusEnum;
import cn.iocoder.yudao.module.bpm.api.task.BpmProcessInstanceApi;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequote.vo.BdOrderPreQuoteExpeditedIfWinReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequote.vo.BdOrderPreQuotePageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequote.vo.BdOrderPreQuoteSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequote.vo.BdOrderPreQuoteUpdateStatusReqVO;
import cn.iocoder.yudao.module.erp.dal.redis.no.ErpNoRedisDAO;
import cn.iocoder.yudao.module.erp.service.bd.bdorderprequote.BdOrderPreQuoteService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdorderprequote.BdOrderPreQuoteDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdorderprequote.OrderFileDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.bd.bdorderprequote.BdOrderPreQuoteMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.bd.bdorderprequote.OrderFileMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * erp商务预报价 Service 实现类
 *
 * @author Panda Shen
 */
@Service
@Validated
public class BdOrderPreQuoteServiceImpl implements BdOrderPreQuoteService {

    @Resource
    private BdOrderPreQuoteMapper bdOrderPreQuoteMapper;
    @Resource
    private OrderFileMapper orderFileMapper;
    @Resource
    private ErpNoRedisDAO noRedisDAO;
    @Resource
    private BpmProcessInstanceApi processInstanceApi;

    public static final String PROCESS_KEY = "ybj";

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String createBdOrderPreQuote(BdOrderPreQuoteSaveReqVO createReqVO) {
        // 插入
        BdOrderPreQuoteDO bdOrderPreQuote = BeanUtils.toBean(createReqVO, BdOrderPreQuoteDO.class);
        // 1.4 生成入库单号，并校验唯一性
        String no = noRedisDAO.generate(ErpNoRedisDAO.BD_ORDER_PRE_QUOTE_PREFIX);
        if (bdOrderPreQuoteMapper.selectById(no) != null) {
            throw exception(BD_ORDER_PRE_QUOTE_EXISTS);
        }
        bdOrderPreQuote.setOrderId(no);
        bdOrderPreQuote.setOrderStatusId(BdOrderPreQuoteStatusEnum.WAIT_FP.getValue());
        bdOrderPreQuote.setIfWin(false);
        bdOrderPreQuoteMapper.insert(bdOrderPreQuote);
        // 插入子表
        createOrderFileList(bdOrderPreQuote.getOrderId(), createReqVO.getOrderFiles());

        // 发起 BPM 流程
        Map<String, Object> processInstanceVariables = new HashMap<>();
        String processInstanceId = processInstanceApi.createProcessInstance(getLoginUserId(),
                new BpmProcessInstanceCreateReqDTO().setProcessDefinitionKey(PROCESS_KEY)
                        .setVariables(processInstanceVariables).setBusinessKey(String.valueOf(bdOrderPreQuote.getOrderId()))

        );
        // 更新流程实例编号
        bdOrderPreQuote.setProcessInstanceId(processInstanceId);
        bdOrderPreQuoteMapper.updateById(bdOrderPreQuote);
        // 返回
        return bdOrderPreQuote.getOrderId();
    }

    @Override
    public void updateBdOrderPreQuoteStatus(BdOrderPreQuoteUpdateStatusReqVO updateReqVO) {
        // 校验存在
        validateBdOrderPreQuoteExists(updateReqVO.getOrderId());
        // 更新
        BdOrderPreQuoteDO updateObj = BeanUtils.toBean(updateReqVO, BdOrderPreQuoteDO.class);
        bdOrderPreQuoteMapper.updateById(updateObj);
    }

    @Override
    public void updateBdOrderPreQuoteExpeditedIfWin(BdOrderPreQuoteExpeditedIfWinReqVO updateReqVO) {
        // 校验存在
        validateBdOrderPreQuoteExists(updateReqVO.getOrderId());
        // 更新
        BdOrderPreQuoteDO updateObj = BeanUtils.toBean(updateReqVO, BdOrderPreQuoteDO.class);
        bdOrderPreQuoteMapper.updateById(updateObj);

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateBdOrderPreQuote(BdOrderPreQuoteSaveReqVO updateReqVO) {
        // 校验存在
        validateBdOrderPreQuoteExists(updateReqVO.getOrderId());
        // 更新
        BdOrderPreQuoteDO updateObj = BeanUtils.toBean(updateReqVO, BdOrderPreQuoteDO.class);
        bdOrderPreQuoteMapper.updateById(updateObj);

        // 更新子表
        updateOrderFileList(updateReqVO.getOrderId(), updateReqVO.getOrderFiles());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteBdOrderPreQuote(String id) {
        // 校验存在
        validateBdOrderPreQuoteExists(id);
        // 删除
        bdOrderPreQuoteMapper.deleteById(id);

        // 删除子表
        deleteOrderFileByOrderId(id);
    }

    private void validateBdOrderPreQuoteExists(String id) {
        if (bdOrderPreQuoteMapper.selectById(id) == null) {
            throw exception(BD_ORDER_PRE_QUOTE_NOT_EXISTS);
        }
    }

    @Override
    public BdOrderPreQuoteDO getBdOrderPreQuote(String id) {
        return bdOrderPreQuoteMapper.selectById(id);
    }

    @Override
    public PageResult<BdOrderPreQuoteDO> getBdOrderPreQuotePage(BdOrderPreQuotePageReqVO pageReqVO) {
        return bdOrderPreQuoteMapper.selectPage(pageReqVO);
    }

    @Override
    public void updatePickUser(BdOrderPreQuoteSaveReqVO updateReqVO) {
        String orderId = updateReqVO.getOrderId();
        BdOrderPreQuoteDO bdOrderPreQuoteDO = bdOrderPreQuoteMapper.selectById(orderId);
        if (bdOrderPreQuoteDO==null){
            throw exception(BD_ORDER_PRE_QUOTE_NOT_EXISTS);
        }
        LocalDateTime now = LocalDateTime.now();
        bdOrderPreQuoteDO.setPickUserId(updateReqVO.getPickUserId());
        bdOrderPreQuoteDO.setDispUserId(getLoginUserId());
        bdOrderPreQuoteDO.setPickOrderTime(now);
        bdOrderPreQuoteMapper.updateById(bdOrderPreQuoteDO);
    }
    // ==================== 子表（Erp单据文件） ====================

    @Override
    public List<OrderFileDO> getOrderFileListByOrderId(String orderId) {
        return orderFileMapper.selectListByOrderId(orderId);
    }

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