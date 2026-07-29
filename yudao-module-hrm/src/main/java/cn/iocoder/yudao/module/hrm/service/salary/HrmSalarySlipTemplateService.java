package cn.iocoder.yudao.module.hrm.service.salary;

import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.slip.HrmSalarySlipTemplateOptionVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.slip.HrmSalarySlipTemplateSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalarySlipTemplateDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * HRM 工资条模板 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmSalarySlipTemplateService {

    /**
     * 保存工资条模板
     *
     * @param reqVO 工资条模板信息
     * @return 工资条模板编号
     */
    Long saveSalarySlipTemplate(@Valid HrmSalarySlipTemplateSaveReqVO reqVO);

    /**
     * 删除工资条模板
     *
     * @param id 工资条模板编号
     */
    void deleteSalarySlipTemplate(Long id);

    /**
     * 获得工资条模板详情
     *
     * @param id 工资条模板编号
     * @return 工资条模板详情
     */
    HrmSalarySlipTemplateDO getSalarySlipTemplate(Long id);

    /**
     * 获得工资条模板列表
     *
     * @return 工资条模板列表
     */
    List<HrmSalarySlipTemplateDO> getSalarySlipTemplateList();

    /**
     * 构建工资条模板快照
     *
     * @param hideEmpty 是否隐藏空值
     * @param optionList 工资条模板项
     * @return 工资条模板快照
     */
    HrmSalarySlipTemplateDO buildSalarySlipTemplateSnapshot(
            Boolean hideEmpty, List<HrmSalarySlipTemplateOptionVO> optionList);

}
