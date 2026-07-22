package cn.iocoder.yudao.module.hrm.service.employee;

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

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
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

        // 2.1 查询并去重指定类型的材料附件
        // TODO DONE @AI：请求已校验附件地址非空；按 URL 计算增删差异，保留未变化附件的原记录。
        List<HrmEmployeeFileDO> dbFiles = employeeFileMapper.selectListByEmployeeIdAndType(
                reqVO.getEmployeeId(), reqVO.getType());
        Set<String> fileUrls = new LinkedHashSet<>(reqVO.getFileUrls());
        Map<String, HrmEmployeeFileDO> dbFileMap = new LinkedHashMap<>();
        List<Long> deleteIds = new ArrayList<>();
        for (HrmEmployeeFileDO dbFile : dbFiles) {
            if (!fileUrls.contains(dbFile.getUrl()) || dbFileMap.putIfAbsent(dbFile.getUrl(), dbFile) != null) {
                deleteIds.add(dbFile.getId());
            }
        }
        // 2.2 新增请求中增加的附件
        Set<String> createFileUrls = new LinkedHashSet<>(fileUrls);
        createFileUrls.removeAll(dbFileMap.keySet());
        if (!createFileUrls.isEmpty()) {
            employeeFileMapper.insertBatch(convertList(createFileUrls, fileUrl -> new HrmEmployeeFileDO()
                    .setEmployeeId(reqVO.getEmployeeId()).setType(reqVO.getType()).setUrl(fileUrl)));
        }
        // 2.3 删除请求中移除的附件及历史重复附件
        if (!deleteIds.isEmpty()) {
            employeeFileMapper.deleteByIds(deleteIds);
        }

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("employee", employee);
    }

    @Override
    public List<HrmEmployeeFileDO> getEmployeeFileList(Long employeeId) {
        return employeeFileMapper.selectListByEmployeeId(employeeId);
    }

}
