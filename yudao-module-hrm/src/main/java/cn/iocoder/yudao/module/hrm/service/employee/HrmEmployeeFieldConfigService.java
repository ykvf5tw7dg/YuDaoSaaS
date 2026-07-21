package cn.iocoder.yudao.module.hrm.service.employee;

import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.config.HrmEmployeeArchiveFieldConfigSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.config.HrmEmployeeCreateFieldConfigSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.config.HrmEmployeeFieldConfigRespVO;

import java.util.List;
import java.util.Set;

/**
 * HRM 员工字段配置 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmEmployeeFieldConfigService {

    /**
     * 获得新建员工字段配置
     *
     * @param entryStatus 入职状态
     * @return 字段配置列表
     */
    List<HrmEmployeeFieldConfigRespVO> getEmployeeCreateFieldConfigList(Integer entryStatus);

    /**
     * 保存新建员工字段配置
     *
     * @param reqVO 字段配置
     */
    void saveEmployeeCreateFieldConfig(HrmEmployeeCreateFieldConfigSaveReqVO reqVO);

    /**
     * 获得员工档案字段配置
     *
     * @return 字段配置列表
     */
    List<HrmEmployeeFieldConfigRespVO> getEmployeeArchiveFieldConfigList();

    /**
     * 保存员工档案字段配置
     *
     * @param reqVO 字段配置
     */
    void saveEmployeeArchiveFieldConfig(HrmEmployeeArchiveFieldConfigSaveReqVO reqVO);

    /**
     * 获得允许员工编辑的档案字段名
     *
     * @return 字段名集合
     */
    Set<String> getEditableArchiveFieldNames();

}
