package cn.iocoder.yudao.module.fire.service.firelog;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.fire.controller.admin.firelog.vo.FireFeedbackLogPageReqVO;
import cn.iocoder.yudao.module.fire.controller.admin.firelog.vo.FireFeedbackLogRespVO;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

/**
 * 消防反馈日志 Service 接口
 *
 * 数据存储在 TDengine。反馈日志无推导字段，直接输出原始数据。
 *
 * @author eli
 */
@Deprecated // 已切换到 MySQL 方案（service/feedbacklog/FeedbacklogService），保留供未来时序库聚合统计场景参考
public interface FireFeedbackLogService {

    /**
     * 获得反馈日志分页
     *
     * @param reqVO 分页查询条件
     * @return 反馈日志分页
     */
    PageResult<FireFeedbackLogRespVO> getFeedbackLogPage(FireFeedbackLogPageReqVO reqVO);

    /**
     * 按设备查询反馈日志列表（限制条数）
     *
     * @param deviceId 设备编号
     * @param limit 限制条数
     * @return 反馈日志列表
     */
    List<FireFeedbackLogRespVO> getFeedbackLogListByDeviceId(Long deviceId, Integer limit);

    /**
     * 导出反馈日志 Excel
     *
     * @param reqVO 查询条件
     * @param response 响应
     */
    void exportFeedbackLogExcel(FireFeedbackLogPageReqVO reqVO, HttpServletResponse response) throws IOException;

    /**
     * 平台写入一条反馈事件
     *
     * @param deviceId 设备编号
     * @param eventType 事件类型
     * @param operator 操作人（登录账号）
     * @param handleResult 处理结果
     */
    void insertPlatformEvent(Long deviceId, String eventType, String operator, String handleResult);

}
