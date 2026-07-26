package cn.iocoder.yudao.module.hrm.service.salary;

import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.option.HrmSalaryOptionSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryOptionDO;

import java.util.List;

/**
 * HRM 工资表薪资项 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmSalaryOptionService {

    /**
     * 创建自定义薪资项
     *
     * @param createReqVO 创建信息
     * @return 薪资项编号
     */
    Long createSalaryOption(HrmSalaryOptionSaveReqVO createReqVO);

    /**
     * 更新自定义薪资项
     *
     * @param updateReqVO 更新信息
     */
    void updateSalaryOption(HrmSalaryOptionSaveReqVO updateReqVO);

    /**
     * 更新薪资项启用状态
     *
     * @param id      薪资项编号
     * @param enabled 是否启用
     */
    void updateSalaryOptionEnabled(Long id, Boolean enabled);

    /**
     * 更新薪资项显示状态
     *
     * @param id      薪资项编号
     * @param visible 是否显示
     */
    void updateSalaryOptionVisible(Long id, Boolean visible);

    /**
     * 删除自定义薪资项
     *
     * @param id 薪资项编号
     */
    void deleteSalaryOption(Long id);

    /**
     * 获得已启用的薪资项列表
     *
     * @return 薪资项列表
     */
    List<HrmSalaryOptionDO> getSalaryOptionList();

    /**
     * 获得用于工资表展示的薪资项树
     *
     * @return 薪资项树
     */
    List<HrmSalaryOptionTreeNode> getSalaryOptionTree();

    /**
     * 获得完整薪资项目录树
     *
     * @return 薪资项目录树
     */
    List<HrmSalaryOptionTreeNode> getSalaryOptionCatalogTree();

}
