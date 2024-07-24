package com.jyc.module.pms.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.crm.controller.admin.clue.vo.CrmCluePageReqVO;
import cn.iocoder.yudao.module.crm.dal.dataobject.clue.CrmClueDO;
import com.jyc.module.pms.controller.admin.dto.request.ProjectPageRequest;
import com.jyc.module.pms.controller.admin.dto.request.ProjectSaveRequest;
import com.jyc.module.pms.dal.dataobject.PmsProjectDO;
import com.jyc.module.pms.dal.dataobject.PmsProjectMapper;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.apache.commons.lang3.RandomUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.springframework.boot.autoconfigure.web.format.DateTimeFormatters;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static com.jyc.module.pms.enums.LogRecordConstants.*;

@Service
@Validated
public class ProjectManageServiceImpl implements ProjectManageService {
    @Resource
    private PmsProjectMapper projectMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = PMS_PRJ_TYPE, subType = PMS_PRJ_CREATE_SUB_TYPE, bizNo = "{{#project.id}}",
            success = PMS_PRJ_CREATE_SUCCESS)
    public Long createProject(ProjectSaveRequest request) {
        //TODO 校验数据

        PmsProjectDO project = BeanUtils.toBean(request, PmsProjectDO.class);

        project.setNum(generatePrjNum(request.getType()));
        project.setCustomerId(0L);
        projectMapper.insert(project);

        //TODO 创建数据权限

        LogRecordContext.putVariable("project", project);
        return project.getId();
    }

    /**
     * 生成项目编号
     * JYP___YYYYmmDD____ = JoYang Project prjType YYYY MM DD sequence  共 18位
     *
     * @param prjType 项目类型
     * @return 项目编号
     */
    private String generatePrjNum(String prjType) {// 获取当前日期
        LocalDate today = LocalDate.now();
        // 定义日期格式（注意：应该是yyyyMMdd而不是YYYYMMDD，YYYY在Java时间格式化中不是标准格式）
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        // 格式化当前日期
        String formattedDate = today.format(formatter);
        return String.format("JYP%s%s%04d", prjType, formattedDate, RandomUtils.nextInt(0, 9999));
    }

    @Override
    public PageResult<PmsProjectDO> getProjectPage(ProjectPageRequest request, Long userId) {
        return projectMapper.selectPage(request, userId);
    }
}
