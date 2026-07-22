package cn.iocoder.yudao.module.hrm.service.employee;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.file.HrmEmployeeFileSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeFileDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.employee.HrmEmployeeFileMapper;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_FILE_UPDATE_SUB_TYPE;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_FILE_UPDATE_SUCCESS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.HRM_EMPLOYEE_TYPE;

/**
 * HRM 员工材料附件 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmEmployeeFileServiceImpl implements HrmEmployeeFileService {

    @Resource
    private HrmEmployeeFileMapper employeeFileMapper;
    @Resource
    private HrmEmployeeService employeeService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_EMPLOYEE_TYPE, subType = HRM_EMPLOYEE_FILE_UPDATE_SUB_TYPE,
            bizNo = "{{#reqVO.employeeId}}", success = HRM_EMPLOYEE_FILE_UPDATE_SUCCESS)
    public void saveEmployeeFiles(HrmEmployeeFileSaveReqVO reqVO) {
        // 1. 校验员工
        HrmEmployeeDO employee = employeeService.validateEmployeeExists(reqVO.getEmployeeId());

        // 2. 重建指定类型的材料附件
        // TODO @AI：是不是不用 fileUrls.remove(null);、fileUrls.remove(""); 冗余了！最好是 diff 新增，修改，删除；
        employeeFileMapper.deleteByEmployeeIdAndType(reqVO.getEmployeeId(), reqVO.getType());
        Set<String> fileUrls = new LinkedHashSet<>(CollUtil.emptyIfNull(reqVO.getFileUrls()));
        fileUrls.remove(null);
        fileUrls.remove("");
        if (CollUtil.isNotEmpty(fileUrls)) {
            employeeFileMapper.insertBatch(convertList(fileUrls, fileUrl -> new HrmEmployeeFileDO()
                    .setEmployeeId(reqVO.getEmployeeId()).setType(reqVO.getType()).setUrl(fileUrl)));
        }
        LogRecordContext.putVariable("employee", employee);
    }

    @Override
    public List<HrmEmployeeFileDO> getEmployeeFileList(Long employeeId) {
        return employeeFileMapper.selectListByEmployeeId(employeeId);
    }

}
