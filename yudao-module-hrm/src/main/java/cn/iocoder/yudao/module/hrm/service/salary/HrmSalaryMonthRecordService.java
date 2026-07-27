package cn.iocoder.yudao.module.hrm.service.salary;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.archive.HrmSalaryOptionValueVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.history.HrmSalaryHistoryRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.HrmSalaryInitializationRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.HrmSalaryMonthRecordCreateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.HrmSalaryMonthRecordRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.HrmSalaryPayrollReadinessRespVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryMonthEmployeeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryMonthRecordDO;

import java.util.List;
import java.util.Map;

// TODO DONE @AI：Service 接口及方法 JavaDoc 已对齐 System、社保模块风格。
/**
 * HRM 月度工资 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmSalaryMonthRecordService {

    /**
     * 创建月度工资表
     *
     * @param reqVO 创建信息
     * @return 月度工资表编号
     */
    Long createMonthRecord(HrmSalaryMonthRecordCreateReqVO reqVO);

    /**
     * 创建下月工资表
     *
     * @return 月度工资表编号
     */
    Long createNextMonthRecord();

    /**
     * 核算月度工资表
     *
     * @param id 月度工资表编号
     */
    void computeMonthRecord(Long id);

    /**
     * 使用导入数据核算月度工资表
     *
     * @param id 月度工资表编号
     * @param attendanceRows 考勤导入数据
     * @param additionalDeductionRows 专项附加扣除导入数据
     * @param cumulativeTaxRows 累计个税导入数据
     */
    void computeMonthRecord(Long id, List<Map<Integer, String>> attendanceRows,
                            List<Map<Integer, String>> additionalDeductionRows,
                            List<Map<Integer, String>> cumulativeTaxRows);

    /**
     * 核算月度工资表
     *
     * @param id 月度工资表编号
     * @param syncInsuranceData 是否同步社保数据
     * @param syncAttendanceData 是否同步考勤数据
     * @param attendanceRows 考勤导入数据
     * @param additionalDeductionRows 专项附加扣除导入数据
     * @param cumulativeTaxRows 累计个税导入数据
     */
    void computeMonthRecord(Long id, boolean syncInsuranceData, boolean syncAttendanceData,
                            List<Map<Integer, String>> attendanceRows,
                            List<Map<Integer, String>> additionalDeductionRows,
                            List<Map<Integer, String>> cumulativeTaxRows);

    /**
     * 提交月度工资表审批
     *
     * @param userId 用户编号
     * @param id 月度工资表编号
     * @return 流程实例编号
     */
    String submitMonthRecordApproval(Long userId, Long id);

    /**
     * 撤回月度工资表审批
     *
     * @param userId 用户编号
     * @param id 月度工资表编号
     * @param reason 撤回原因
     */
    void cancelMonthRecordApproval(Long userId, Long id, String reason);

    /**
     * 更新月度工资表审批状态
     *
     * @param id 月度工资表编号
     * @param processInstanceId 流程实例编号
     * @param status 审批状态
     * @param reason 审批原因
     */
    void updateMonthRecordApprovalStatus(Long id, String processInstanceId, Integer status, String reason);

    /**
     * 删除月度工资表
     *
     * @param id 月度工资表编号
     */
    void deleteMonthRecord(Long id);

    /**
     * 获得月度工资表
     *
     * @param id 月度工资表编号
     * @return 月度工资表
     */
    HrmSalaryMonthRecordRespVO getMonthRecord(Long id);

    /**
     * 获得最近月度工资表
     *
     * @return 最近月度工资表
     */
    HrmSalaryMonthRecordRespVO getLastMonthRecord();

    /**
     * 获得工资核算准备情况
     *
     * @param monthRecordId 月度工资表编号
     * @return 工资核算准备情况
     */
    HrmSalaryPayrollReadinessRespVO getPayrollReadiness(Long monthRecordId);

    /**
     * 获得工资表初始化状态
     *
     * @return 工资表初始化状态
     */
    HrmSalaryInitializationRespVO getInitialization();

    /**
     * 获得考勤导入表头
     *
     * @return 导入表头
     */
    List<List<String>> getAttendanceImportHead();

    /**
     * 获得考勤导入模板数据
     *
     * @param monthRecordId 月度工资表编号
     * @return 导入模板数据
     */
    List<List<Object>> getAttendanceImportTemplateData(Long monthRecordId);

    // TODO @AI：看看是不是放在 controller？
    /**
     * 获得累计个税导入表头
     *
     * @return 导入表头
     */
    List<List<String>> getCumulativeTaxImportHead();

    // TODO @AI：看看是不是放在 controller？
    /**
     * 获得累计个税导入模板数据
     *
     * @param monthRecordId 月度工资表编号
     * @return 导入模板数据
     */
    List<List<Object>> getCumulativeTaxImportTemplateData(Long monthRecordId);

    // TODO @AI：看看是不是放在 controller？
    /**
     * 获得专项附加扣除导入表头
     *
     * @return 导入表头
     */
    List<List<String>> getAdditionalDeductionImportHead();

    // TODO @AI：看看是不是放在 controller？
    /**
     * 获得专项附加扣除导入模板数据
     *
     * @param monthRecordId 月度工资表编号
     * @return 导入模板数据
     */
    List<List<Object>> getAdditionalDeductionImportTemplateData(Long monthRecordId);

    /**
     * 获得月度工资项汇总
     *
     * @param monthRecordId 月度工资表编号
     * @return 工资项汇总
     */
    List<HrmSalaryOptionValueVO> getMonthOptionSummary(Long monthRecordId);

    /**
     * 获得历史工资表分页
     *
     * @param reqVO 分页查询
     * @return 历史工资表分页
     */
    PageResult<HrmSalaryMonthRecordRespVO> getHistoryMonthRecordPage(
            HrmSalaryHistoryRecordPageReqVO reqVO);

    /**
     * 获得历史工资表
     *
     * @param id 月度工资表编号
     * @return 历史工资表
     */
    HrmSalaryMonthRecordRespVO getHistoryMonthRecord(Long id);

    /**
     * 获得历史工资项汇总
     *
     * @param monthRecordId 月度工资表编号
     * @return 工资项汇总
     */
    List<HrmSalaryOptionValueVO> getHistoryMonthOptionSummary(Long monthRecordId);

    /**
     * 获得指定状态的月度工资表列表
     *
     * @param status 状态
     * @return 月度工资表列表
     */
    List<HrmSalaryMonthRecordDO> getMonthRecordListByStatus(Integer status);

    /**
     * 校验月度工资表是否存在
     *
     * @param id 月度工资表编号
     * @return 月度工资表
     */
    HrmSalaryMonthRecordDO validateMonthRecordExists(Long id);

    /**
     * 校验月度工资表是否可编辑
     *
     * @param id 月度工资表编号
     * @return 月度工资表
     */
    HrmSalaryMonthRecordDO validateMonthRecordEditable(Long id);

    /**
     * 校验月度工资表是否为历史工资
     *
     * @param id 月度工资表编号
     * @return 月度工资表
     */
    HrmSalaryMonthRecordDO validateHistoryMonthRecord(Long id);

    /**
     * 重新计算员工月度工资
     *
     * @param employeeRecord 员工月度工资记录
     * @param optionValues 薪资项值
     * @return 员工月度工资记录
     */
    HrmSalaryMonthEmployeeRecordDO calculateMonthEmployeeRecord(
            HrmSalaryMonthEmployeeRecordDO employeeRecord, List<HrmSalaryOptionValueVO> optionValues);

    /**
     * 更新月度工资表汇总
     *
     * @param id 月度工资表编号
     */
    void updateMonthRecordSummary(Long id);

}
