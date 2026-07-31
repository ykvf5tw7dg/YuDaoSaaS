package cn.iocoder.yudao.module.fire.service.firelog;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import cn.iocoder.yudao.module.fire.controller.admin.firelog.vo.FireFeedbackLogPageReqVO;
import cn.iocoder.yudao.module.fire.controller.admin.firelog.vo.FireFeedbackLogRespVO;
import cn.iocoder.yudao.module.fire.dal.dataobject.firelog.FireFeedbackLogDO;
import cn.iocoder.yudao.module.fire.dal.tdengine.FireFeedbackLogMapper;
import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.io.IOException;
import java.util.List;

/**
 * 消防反馈日志 Service 实现类
 *
 * @author eli
 */
@Deprecated // 已切换到 MySQL 方案（service/feedbacklog/FeedbacklogServiceImpl），保留供未来时序库聚合统计场景参考
@Service
@Validated
@Slf4j
public class FireFeedbackLogServiceImpl implements FireFeedbackLogService {

    @Resource
    private FireFeedbackLogMapper feedbackLogMapper;

    @Override
    public PageResult<FireFeedbackLogRespVO> getFeedbackLogPage(FireFeedbackLogPageReqVO reqVO) {
        IPage<FireFeedbackLogDO> page = new Page<>(reqVO.getPageNo(), reqVO.getPageSize());
        try {
            page = feedbackLogMapper.selectPage(page, reqVO);
        } catch (Exception e) {
            // TDengine 子表在首次 INSERT 时自动创建，查询不存在的子表会报 "Table does not exist"(0x2603)
            if (isTableNotExists(e)) {
                log.warn("[getFeedbackLogPage][feedback table for device {} not found, return empty]",
                        reqVO.getDeviceId());
                return new PageResult<>(List.of(), 0L);
            }
            throw e;
        }
        List<FireFeedbackLogRespVO> respList = BeanUtils.toBean(page.getRecords(), FireFeedbackLogRespVO.class);
        return new PageResult<>(respList, page.getTotal());
    }

    @Override
    public List<FireFeedbackLogRespVO> getFeedbackLogListByDeviceId(Long deviceId, Integer limit) {
        long endTime = System.currentTimeMillis();
        long startTime = endTime - 7L * 24 * 60 * 60 * 1000; // 默认最近 7 天
        List<FireFeedbackLogDO> list;
        try {
            list = feedbackLogMapper.selectListByDeviceIdAndTimeRange(deviceId, startTime, endTime);
        } catch (Exception e) {
            if (isTableNotExists(e)) {
                log.warn("[getFeedbackLogListByDeviceId][feedback table for device {} not found, return empty]",
                        deviceId);
                return List.of();
            }
            throw e;
        }
        List<FireFeedbackLogRespVO> respList = BeanUtils.toBean(list, FireFeedbackLogRespVO.class);
        if (limit != null && limit > 0 && respList.size() > limit) {
            return respList.subList(0, limit);
        }
        return respList;
    }

    @Override
    public void exportFeedbackLogExcel(FireFeedbackLogPageReqVO reqVO, HttpServletResponse response) throws IOException {
        reqVO.setPageSize(PageParam.PAGE_SIZE_NONE); // 不分页，查全量
        reqVO.setPageNo(1);
        IPage<FireFeedbackLogDO> page = new Page<>(reqVO.getPageNo(), reqVO.getPageSize());
        try {
            page = feedbackLogMapper.selectPage(page, reqVO);
        } catch (Exception e) {
            if (isTableNotExists(e)) {
                log.warn("[exportFeedbackLogExcel][feedback table for device {} not found, export empty]",
                        reqVO.getDeviceId());
                ExcelUtils.write(response, "反馈日志.xls", "数据", FireFeedbackLogRespVO.class, List.of());
                return;
            }
            throw e;
        }
        List<FireFeedbackLogRespVO> respList = BeanUtils.toBean(page.getRecords(), FireFeedbackLogRespVO.class);
        ExcelUtils.write(response, "反馈日志.xls", "数据", FireFeedbackLogRespVO.class, respList);
    }

    /**
     * 判断异常是否为 TDengine 子表不存在（错误码 0x2603）
     *
     * TDengine 子表在首次 INSERT 时自动创建，查询不存在的子表会报此错误
     */
    private static boolean isTableNotExists(Throwable e) {
        while (e != null) {
            String msg = e.getMessage();
            if (msg != null && (msg.contains("Table does not exist") || msg.contains("0x2603"))) {
                return true;
            }
            e = e.getCause();
        }
        return false;
    }

    @Override
    public void insertPlatformEvent(Long deviceId, String eventType, String operator, String handleResult) {
        FireFeedbackLogDO feedback = FireFeedbackLogDO.builder()
                .ts(System.currentTimeMillis())
                .eventId(IdUtil.fastSimpleUUID())
                .eventType(eventType)
                .eventSource("platform")
                .eventLabel("平台事件")
                .operator(operator)
                .handleResult(handleResult)
                .feedbackContent("平台事件：" + eventType + "，处理结果：" + handleResult)
                .deviceId(deviceId)
                .tenantId(TenantContextHolder.getTenantId())
                .build();
        feedbackLogMapper.insert(feedback);
    }

}
