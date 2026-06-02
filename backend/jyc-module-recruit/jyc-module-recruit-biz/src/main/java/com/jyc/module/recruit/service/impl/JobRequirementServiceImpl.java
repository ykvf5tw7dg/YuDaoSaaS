package com.jyc.module.recruit.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jyc.module.recruit.controller.admin.vo.JobRequirementPageReqVO;
import com.jyc.module.recruit.controller.admin.vo.JobRequirementSaveReqVO;
import com.jyc.module.recruit.controller.admin.dto.response.ImportJobResult;
import com.jyc.module.recruit.convert.JobRequirementConverter;
import com.jyc.module.recruit.dal.dataobject.CompanyInfoDO;
import com.jyc.module.recruit.dal.dataobject.JobRequirementDO;
import com.jyc.module.recruit.dal.dataobject.JobTagDO;
import com.jyc.module.recruit.dal.dataobject.JobTagRelationDO;
import com.jyc.module.recruit.dal.mysql.CompanyInfoMapper;
import com.jyc.module.recruit.dal.mysql.JobRequirementMapper;
import com.jyc.module.recruit.dal.mysql.JobTagMapper;
import com.jyc.module.recruit.dal.mysql.JobTagRelationMapper;
import com.jyc.module.recruit.dto.JobPublishResultDTO;
import com.jyc.module.recruit.dto.JobRequirementWithCompanyDTO;
import com.jyc.module.recruit.dto.OperationResultDTO;
import com.jyc.module.recruit.service.JobRequirementService;
import com.jyc.module.recruit.service.TencentGisService;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.jyc.module.recruit.enums.RecruitErrorCodeConstants.*;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * 职位要求 Service 实现
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class JobRequirementServiceImpl extends ServiceImpl<JobRequirementMapper, JobRequirementDO> implements JobRequirementService {

    private final CompanyInfoMapper companyInfoMapper;
    private final TencentGisService tencentGisService;
    private final JobRequirementMapper jobRequirementMapper;
    private final JobTagMapper jobTagMapper;
    private final JobTagRelationMapper jobTagRelationMapper;

    @Override
    public List<JobRequirementDO> getAllJobRequirements() {
        return this.lambdaQuery()
                .eq(JobRequirementDO::getDeleted, 0)
                .orderByDesc(JobRequirementDO::getCreateTime)
                .list();
    }

    @Override
    public JobRequirementDO getJobRequirementById(Integer jobId) {
        return this.lambdaQuery()
                .eq(JobRequirementDO::getId, jobId)
                .eq(JobRequirementDO::getDeleted, 0)
                .one();
    }

    @Override
    public PageResult<JobRequirementWithCompanyDTO> getJobRequirementsWithFullCompanyPaginated(JobRequirementPageReqVO reqVO) {
        // 1. 确定公司过滤条件：优先用 companyInfoId（精确），其次用 companyName（模糊）
        List<Integer> filterCompanyIds = null;
        if (reqVO.getCompanyInfoId() != null) {
            filterCompanyIds = Collections.singletonList(reqVO.getCompanyInfoId());
        } else if (StringUtils.hasText(reqVO.getCompanyName())) {
            List<CompanyInfoDO> matchedCompanies = companyInfoMapper.selectList(
                    new LambdaQueryWrapper<CompanyInfoDO>()
                            .like(CompanyInfoDO::getCompanyName, reqVO.getCompanyName())
                            .eq(CompanyInfoDO::getDeleted, 0)
            );
            filterCompanyIds = matchedCompanies.stream()
                    .map(CompanyInfoDO::getId)
                    .collect(Collectors.toList());
            // 若没有匹配的公司，直接返回空结果
            if (filterCompanyIds.isEmpty()) {
                return new PageResult<>(Collections.emptyList(), 0L);
            }
        }

        // 1.1 若有标签过滤条件，先查出匹配的 jobIds
        List<Integer> filterJobIds = null;
        if (reqVO.getTagId() != null) {
            filterJobIds = jobTagRelationMapper.selectJobIdsByTagId(reqVO.getTagId());
            // 若没有匹配的职位，直接返回空结果
            if (filterJobIds.isEmpty()) {
                return new PageResult<>(Collections.emptyList(), 0L);
            }
        }

        // 2. 分页查询 JobRequirementDO（带过滤条件）
        final List<Integer> finalFilterCompanyIds = filterCompanyIds;
        final List<Integer> finalFilterJobIds = filterJobIds;
        Page<JobRequirementDO> pageParam = new Page<>(reqVO.getPageNo(), reqVO.getPageSize());
        IPage<JobRequirementDO> jobPage = this.lambdaQuery()
                .eq(JobRequirementDO::getDeleted, 0)
                .like(StringUtils.hasText(reqVO.getPositionName()), JobRequirementDO::getPositionName, reqVO.getPositionName())
                .eq(StringUtils.hasText(reqVO.getPositionType()), JobRequirementDO::getPositionType, reqVO.getPositionType())
                .eq(StringUtils.hasText(reqVO.getPriority()), JobRequirementDO::getPriority, reqVO.getPriority())
                .in(finalFilterCompanyIds != null, JobRequirementDO::getCompanyInfoId, finalFilterCompanyIds != null ? finalFilterCompanyIds : Collections.emptyList())
                .in(finalFilterJobIds != null, JobRequirementDO::getId, finalFilterJobIds != null ? finalFilterJobIds : Collections.emptyList())
                // 发布日期区间过滤
                .ge(reqVO.getPublishStartTime() != null, JobRequirementDO::getPublishDate, reqVO.getPublishStartTime())
                .le(reqVO.getPublishEndTime() != null, JobRequirementDO::getPublishDate, reqVO.getPublishEndTime())
                // 发布状态精确匹配
                .eq(reqVO.getPublishStatus() != null, JobRequirementDO::getPublishStatus, reqVO.getPublishStatus())
                .orderByDesc(JobRequirementDO::getCreateTime)
                .page(pageParam);

        // 3. 批量查询关联公司信息（减少数据库查询次数）
        List<Integer> companyIds = jobPage.getRecords().stream()
                .map(JobRequirementDO::getCompanyInfoId)
                .filter(Objects::nonNull)
                .distinct()
                .collect(Collectors.toList());

        Map<Integer, CompanyInfoDO> companyMap = Collections.emptyMap();
        if (!companyIds.isEmpty()) {
            companyMap = companyInfoMapper.selectBatchIds(companyIds).stream()
                    .collect(Collectors.toMap(CompanyInfoDO::getId, Function.identity()));
        }

        // 4. 批量查询职位标签关联
        List<Integer> jobIds = jobPage.getRecords().stream()
                .map(JobRequirementDO::getId)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        Map<Integer, List<Long>> jobTagIdsMap = Collections.emptyMap();
        if (!jobIds.isEmpty()) {
            jobTagIdsMap = jobIds.stream()
                    .collect(Collectors.toMap(
                            jobId -> jobId,
                            jobId -> jobTagRelationMapper.selectTagIdsByJobId(jobId)
                    ));
        }

        // 5. 使用与 getJobRequirementWithCompanyById 一致的转换器转换为 DTO
        final Map<Integer, CompanyInfoDO> finalCompanyMap = companyMap;
        final Map<Integer, List<Long>> finalJobTagIdsMap = jobTagIdsMap;
        List<JobRequirementWithCompanyDTO> dtoList = jobPage.getRecords().stream()
                .map(job -> {
                    CompanyInfoDO company = job.getCompanyInfoId() != null ?
                            finalCompanyMap.get(job.getCompanyInfoId()) : null;
                    JobRequirementWithCompanyDTO dto = JobRequirementConverter.INSTANCE.convert(job, company);
                    dto.setTagIds(finalJobTagIdsMap.getOrDefault(job.getId(), Collections.emptyList()));
                    return dto;
                })
                .collect(Collectors.toList());

        return new PageResult<>(dtoList, jobPage.getTotal());
    }

    @Override
    public JobRequirementWithCompanyDTO getJobRequirementWithCompanyById(Integer jobId) {
        // 1. 查询职位信息
        JobRequirementDO job = this.lambdaQuery()
                .eq(JobRequirementDO::getId, jobId)
                .eq(JobRequirementDO::getDeleted, 0)
                .one();

        if (job == null) {
            throw new RuntimeException("职位要求不存在");
        }

        // 2. 查询关联的公司信息
        CompanyInfoDO company = null;
        if (job.getCompanyInfoId() != null) {
            company = companyInfoMapper.selectById(job.getCompanyInfoId());
        }

        // 3. 使用MapStruct转换器转换为DTO
        JobRequirementWithCompanyDTO dto = JobRequirementConverter.INSTANCE.convert(job, company);

        // 4. 查询标签ID列表
        dto.setTagIds(jobTagRelationMapper.selectTagIdsByJobId(jobId));

        return dto;
    }

    @Override
    public List<JobRequirementDO> getJobRequirementsByCompany(Integer companyId) {
        return this.lambdaQuery()
                .eq(JobRequirementDO::getCompanyInfoId, companyId)
                .eq(JobRequirementDO::getDeleted, 0)
                .list();
    }

    @Override
    @Transactional
    public JobRequirementDO createJobRequirement(JobRequirementSaveReqVO reqVO) {
        // 使用 MapStruct 转换基础字段
        JobRequirementDO job = JobRequirementConverter.INSTANCE.toJobRequirementDO(reqVO);

        // 面议时保留原值，否则根据结构化字段生成
        if ("面议".equals(reqVO.getSalaryRange())) {
            job.setSalaryRange("面议");
        } else {
            job.setSalaryRange(buildSalaryRangeString(reqVO.getSalaryMin(), reqVO.getSalaryMax(), reqVO.getSalaryMonths()));
        }

        // 处理工作地点和经纬度（需要调用 GIS 服务，由 Service 层处理）
        if (StringUtils.hasText(reqVO.getWorkLocation())) {
            Map<String, BigDecimal> coordinates = tencentGisService.getCoordinates(reqVO.getWorkLocation());
            if (coordinates != null) {
                job.setLatitude(coordinates.get("latitude"));
                job.setLongitude(coordinates.get("longitude"));
            }
        }

        // 设置创建时的默认字段
        job.setPublishStatus(0);
        job.setCreator("system");
        job.setCreateTime(LocalDateTime.now());
        job.setDeleted(0);

        this.save(job);
        return job;
    }

    @Override
    @Transactional
    public JobRequirementDO updateJobRequirement(Integer jobId, JobRequirementSaveReqVO reqVO) {
        JobRequirementDO job = this.lambdaQuery()
                .eq(JobRequirementDO::getId, jobId)
                .eq(JobRequirementDO::getDeleted, 0)
                .one();

        if (job == null) {
            throw new RuntimeException("职位要求不存在");
        }

        // 使用 MapStruct 将 VO 字段更新到已有 DO（忽略 id/audit 等字段）
        JobRequirementConverter.INSTANCE.updateJobRequirementDO(reqVO, job);

        // 面议时保留原值，否则根据结构化字段生成
        if ("面议".equals(reqVO.getSalaryRange())) {
            job.setSalaryRange("面议");
        } else {
            job.setSalaryRange(buildSalaryRangeString(reqVO.getSalaryMin(), reqVO.getSalaryMax(), reqVO.getSalaryMonths()));
        }

        // 处理工作地点和经纬度（需要调用 GIS 服务，由 Service 层处理）
        if (StringUtils.hasText(reqVO.getWorkLocation())) {
            Map<String, BigDecimal> coordinates = tencentGisService.getCoordinates(reqVO.getWorkLocation());
            if (coordinates != null) {
                job.setLatitude(coordinates.get("latitude"));
                job.setLongitude(coordinates.get("longitude"));
            } else {
                job.setLatitude(null);
                job.setLongitude(null);
            }
        } else {
            job.setLatitude(null);
            job.setLongitude(null);
        }

        job.setUpdater("system");
        job.setUpdateTime(LocalDateTime.now());

        this.updateById(job);
        return job;
    }

    @Override
    @Transactional
    public OperationResultDTO deleteJobRequirement(Integer jobId) {
        // 1. 检查职位是否存在
        JobRequirementDO job = this.lambdaQuery()
                .eq(JobRequirementDO::getId, jobId)
                .eq(JobRequirementDO::getDeleted, 0)
                .one();

        if (job == null) {
            return OperationResultDTO.failure(JOB_REQUIREMENT_NOT_FOUND, "职位信息不存在");
        }

        // 2. 执行软删除（使用 Mapper 的精准更新方法）
        int rows = jobRequirementMapper.softDeleteById(jobId);
        if (rows == 0) {
            return OperationResultDTO.failure(JOB_REQUIREMENT_NOT_FOUND, "职位信息不存在或已被删除");
        }
        
        return OperationResultDTO.success("删除成功");
    }

    @Override
    @Transactional
    public boolean updatePublishStatus(Integer jobId, Integer publishStatus) {
        JobRequirementDO job = this.lambdaQuery()
                .eq(JobRequirementDO::getId, jobId)
                .eq(JobRequirementDO::getDeleted, 0)
                .one();

        if (job == null) {
            return false;
        }

        job.setPublishStatus(publishStatus);
        // 如果状态改为已发布，设置发布日期
        if (publishStatus == 2) {
            job.setPublishDate(LocalDateTime.now());
        }
        job.setUpdater("system");
        job.setUpdateTime(LocalDateTime.now());

        return this.updateById(job);
    }

    @Override
    @Transactional
    public JobPublishResultDTO publish(Integer jobId, Integer publishType) {
        if (publishType == 1) {
            // 类型1：仅修改发布状态为已发布
            boolean success = updatePublishStatus(jobId, 2);
            JobPublishResultDTO result = new JobPublishResultDTO();
            result.setSuccess(success);
            result.setMessage(success ? "发布状态更新成功" : "职位要求不存在");
            return result;
        } else if (publishType == 2) {
            // 类型2：调用原有的 WordPress 发布方法
            return publishJobToWordpress(jobId);
        } else {
            throw new RuntimeException("发布类型参数错误，只能是1或2");
        }
    }

    @Transactional
    public JobPublishResultDTO publishJobToWordpress(Integer jobId) {
        JobRequirementDO job = this.lambdaQuery()
                .eq(JobRequirementDO::getId, jobId)
                .eq(JobRequirementDO::getDeleted, 0)
                .one();

        if (job == null) {
            throw new RuntimeException("职位要求不存在");
        }

        // 模拟发布到WordPress
        job.setPublishStatus(1);
        job.setPublishDate(LocalDateTime.now());
        job.setWordpressPostId(1000 + jobId); // 模拟WordPress文章ID
        job.setWordpressPostUrl("https://example.com/job/" + jobId);
        job.setUpdater("system");
        job.setUpdateTime(LocalDateTime.now());

        this.updateById(job);

        JobPublishResultDTO result = new JobPublishResultDTO();
        result.setSuccess(true);
        result.setMessage("职位发布成功");
        result.setWordpressPostId(job.getWordpressPostId());
        result.setWordpressPostUrl(job.getWordpressPostUrl());
        return result;
    }

    @Override
    @Transactional
    public JobPublishResultDTO unpublish(Integer jobId) {
        // 类型1：仅修改发布状态为已发布
        boolean success = updatePublishStatus(jobId, 0);
        JobPublishResultDTO result = new JobPublishResultDTO();
        result.setSuccess(success);
        result.setMessage(success ? "发布状态更新成功" : "职位要求不存在");
        return result;
    }

    @Override
    @Transactional
    public void updateJobTags(Integer jobId, List<Long> tagIds) {
        // 1. 校验职位是否存在
        JobRequirementDO job = this.lambdaQuery()
                .eq(JobRequirementDO::getId, jobId)
                .eq(JobRequirementDO::getDeleted, 0)
                .one();
        if (job == null) {
            throw exception(JOB_REQUIREMENT_NOT_FOUND);
        }

        // 2. 校验标签数量（最多5个）
        if (tagIds != null && tagIds.size() > 5) {
            throw exception(JOB_TAG_LIMIT_EXCEEDED);
        }

        // 3. 校验标签是否存在
        if (CollUtil.isNotEmpty(tagIds)) {
            List<JobTagDO> tags = jobTagMapper.selectBatchIds(tagIds);
            if (tags.size() != tagIds.size()) {
                throw exception(JOB_TAG_NOT_EXISTS);
            }
        }

        // 4. 删除原有关联
        jobTagRelationMapper.deleteByJobId(jobId);

        // 5. 新建关联
        if (CollUtil.isNotEmpty(tagIds)) {
            Long tenantId = TenantContextHolder.getTenantId();
            List<JobTagRelationDO> relations = tagIds.stream()
                    .map(tagId -> {
                        JobTagRelationDO relation = new JobTagRelationDO(jobId, tagId);
                        relation.setTenantId(tenantId);
                        relation.setDeleted(false);
                        return relation;
                    })
                    .collect(Collectors.toList());
            jobTagRelationMapper.insertBatch(relations);
        }
    }

    @Override
    public List<Long> getJobTagIds(Integer jobId) {
        return jobTagRelationMapper.selectTagIdsByJobId(jobId);
    }

    @Override
    public List<ImportJobResult> importJobsFromExcel(List<MultipartFile> files, Integer companyInfoId) {
        if (files == null || files.isEmpty()) {
            log.warn("批量导入岗位Excel：文件列表为空");
            return new ArrayList<>();
        }

        int totalFiles = files.size();
        log.info("开始批量导入岗位Excel，共{}个文件，公司ID: {}", totalFiles, companyInfoId);

        // 创建固定大小为5的线程池，用于并发处理
        ExecutorService executor = new ThreadPoolExecutor(
                5, 5, 60L, TimeUnit.SECONDS,
                new LinkedBlockingQueue<>(),
                r -> {
                    Thread t = new Thread(r, "job-import-batch");
                    t.setDaemon(true);
                    return t;
                });

        // 线程安全的结果列表
        List<ImportJobResult> results = Collections.synchronizedList(new ArrayList<>());
        List<CompletableFuture<Void>> futures = new ArrayList<>(totalFiles);

        try {
            for (MultipartFile file : files) {
                CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
                    processExcelFile(file, companyInfoId, results);
                }, executor);
                futures.add(future);
            }

            // 等待所有任务完成，总超时120秒
            CompletableFuture<Void> allFutures = CompletableFuture.allOf(
                    futures.toArray(new CompletableFuture[0]));

            try {
                allFutures.get(120, TimeUnit.SECONDS);
            } catch (TimeoutException e) {
                log.warn("批量导入岗位：部分任务超时，已完成{}条", results.size());
            }

        } catch (Exception e) {
            log.error("批量导入岗位：处理过程异常", e);
        } finally {
            // 关闭线程池
            executor.shutdown();
            try {
                if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                    executor.shutdownNow();
                }
            } catch (InterruptedException e) {
                executor.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }

        long successCount = results.stream().filter(ImportJobResult::isSuccess).count();
        long failCount = results.stream().filter(r -> !r.isSuccess()).count();
        log.info("批量导入岗位完成 - 成功: {}, 失败: {}", successCount, failCount);

        return results;
    }

    /**
     * 处理单个Excel文件，逐行解析并创建岗位
     */
    private void processExcelFile(MultipartFile file, Integer companyInfoId, List<ImportJobResult> results) {
        String fileName = file.getOriginalFilename();
        long fileSize = file.getSize();

        log.info("[岗位导入] 开始处理文件: {}", fileName);

        try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0);
            if (sheet == null) {
                ImportJobResult result = buildErrorResult(fileName, fileSize, "Excel文件中没有找到工作表");
                results.add(result);
                return;
            }

            // 解析表头行，建立列名→列索引映射
            Row headerRow = sheet.getRow(0);
            if (headerRow == null) {
                ImportJobResult result = buildErrorResult(fileName, fileSize, "Excel文件中没有表头行");
                results.add(result);
                return;
            }

            Map<String, Integer> columnMap = buildColumnMap(headerRow);
            int totalRows = sheet.getLastRowNum();

            // 逐行处理数据（从第1行开始，跳过表头）
            for (int rowIndex = 1; rowIndex <= totalRows; rowIndex++) {
                Row row = sheet.getRow(rowIndex);
                if (row == null || isRowEmpty(row)) {
                    continue; // 跳过空行
                }

                ImportJobResult result = new ImportJobResult();
                result.setFileName(fileName);
                result.setSize(fileSize);

                try {
                    JobRequirementSaveReqVO reqVO = parseRowToReqVO(row, columnMap, companyInfoId);
                    if (reqVO == null) {
                        result.setSuccess(false);
                        result.setError("岗位名称为空，跳过");
                        results.add(result);
                        continue;
                    }

                    JobRequirementDO job = this.createJobRequirement(reqVO);
                    result.setSuccess(true);
                    result.setPositionName(job.getPositionName());
                    result.setJobId(job.getId());

                    log.info("[岗位导入] 文件: {}, 行{}: 岗位「{}」创建成功, ID={}",
                            fileName, rowIndex + 1, job.getPositionName(), job.getId());
                } catch (Exception e) {
                    result.setSuccess(false);
                    result.setError(e.getMessage() != null ? e.getMessage() : "未知错误");
                    log.error("[岗位导入] 文件: {}, 行{}: 创建失败 - {}",
                            fileName, rowIndex + 1, e.getMessage());
                }

                results.add(result);
            }

            log.info("[岗位导入] 文件处理完成: {}", fileName);
        } catch (Exception e) {
            log.error("[岗位导入] 文件读取失败: {} - {}", fileName, e.getMessage());
            ImportJobResult result = buildErrorResult(fileName, fileSize,
                    "文件读取失败: " + (e.getMessage() != null ? e.getMessage() : "未知错误"));
            results.add(result);
        }
    }

    /**
     * 构建表头列名到列索引的映射
     */
    private Map<String, Integer> buildColumnMap(Row headerRow) {
        Map<String, Integer> columnMap = new LinkedHashMap<>();
        for (int i = 0; i < headerRow.getLastCellNum(); i++) {
            Cell cell = headerRow.getCell(i);
            if (cell != null) {
                String header = getCellValueAsString(cell).trim();
                if (!header.isEmpty()) {
                    columnMap.put(header, i);
                }
            }
        }
        log.debug("[岗位导入] 表头映射: {}", columnMap);
        return columnMap;
    }

    /**
     * 将Excel行数据解析为JobRequirementSaveReqVO
     */
    private JobRequirementSaveReqVO parseRowToReqVO(Row row, Map<String, Integer> columnMap, Integer companyInfoId) {
        JobRequirementSaveReqVO reqVO = new JobRequirementSaveReqVO();

        // 岗位名称（必填）
        String positionName = getCellValue(columnMap, row, "岗位名称");
        if (positionName == null || positionName.trim().isEmpty()) {
            return null;
        }
        reqVO.setPositionName(positionName.trim());

        // 工作地点
        String workLocation = getCellValue(columnMap, row, "工作地点");
        if (workLocation != null) {
            reqVO.setWorkLocation(workLocation.trim());
        }

        // 薪酬范围（解析格式如 "15-25K" → salaryMin/salaryMax）
        String salaryRange = getCellValue(columnMap, row, "薪酬范围");
        if (salaryRange != null && !salaryRange.trim().isEmpty()) {
            reqVO.setSalaryRange(salaryRange.trim());
            parseSalaryRange(salaryRange.trim(), reqVO);
        }

        // 人数
        String headcount = getCellValue(columnMap, row, "人数");
        if (headcount != null) {
            reqVO.setHeadcount(headcount.trim());
        }

        // 优先级
        String priority = getCellValue(columnMap, row, "优先级");
        if (priority != null) {
            reqVO.setPriority(priority.trim());
        }

        // 工作描述 JD
        String jobDescription = getCellValue(columnMap, row, "工作描述 JD");

        // 构建备注信息：部门、Q1-Q4招聘计划
        StringBuilder remarks = new StringBuilder();
        String department = getCellValue(columnMap, row, "部门");
        String q1 = getCellValue(columnMap, row, "Q1招聘计划");
        String q2 = getCellValue(columnMap, row, "Q2招聘计划");
        String q3 = getCellValue(columnMap, row, "Q3招聘计划");
        String q4 = getCellValue(columnMap, row, "Q4招聘计划");

        boolean hasRemarks = (department != null && !department.trim().isEmpty())
                || (q1 != null && !q1.trim().isEmpty())
                || (q2 != null && !q2.trim().isEmpty())
                || (q3 != null && !q3.trim().isEmpty())
                || (q4 != null && !q4.trim().isEmpty());

        if (hasRemarks) {
            remarks.append("\n---\n【Excel备注信息】");
            if (department != null && !department.trim().isEmpty()) {
                remarks.append("\n部门: ").append(department.trim());
            }
            if (q1 != null && !q1.trim().isEmpty()) {
                remarks.append("\nQ1: ").append(q1.trim());
            }
            if (q2 != null && !q2.trim().isEmpty()) {
                remarks.append("\nQ2: ").append(q2.trim());
            }
            if (q3 != null && !q3.trim().isEmpty()) {
                remarks.append("\nQ3: ").append(q3.trim());
            }
            if (q4 != null && !q4.trim().isEmpty()) {
                remarks.append("\nQ4: ").append(q4.trim());
            }
        }

        // 合并JD原文 + 备注信息
        String finalDescription = (jobDescription != null ? jobDescription.trim() : "");
        if (hasRemarks) {
            finalDescription = finalDescription + remarks.toString();
        }
        reqVO.setJobDescription(finalDescription);

        // 设置公司ID
        reqVO.setCompanyInfoId(companyInfoId);

        return reqVO;
    }

    /**
     * 解析薪酬范围字符串，提取salaryMin和salaryMax
     * 支持格式: "15-25K", "15K", "面议"
     */
    private void parseSalaryRange(String salaryStr, JobRequirementSaveReqVO reqVO) {
        if (salaryStr == null || salaryStr.trim().isEmpty() || "面议".equals(salaryStr.trim())) {
            return;
        }

        String cleaned = salaryStr.trim()
                .replace("K", "").replace("k", "")
                .replace("千", "").replace("万", "")
                .replace(" ", "");

        try {
            if (cleaned.contains("-")) {
                String[] parts = cleaned.split("-");
                if (parts.length >= 2) {
                    reqVO.setSalaryMin(parseIntSafe(parts[0]));
                    reqVO.setSalaryMax(parseIntSafe(parts[1]));
                }
            } else {
                // 单一数值，当作最低薪资
                reqVO.setSalaryMin(parseIntSafe(cleaned));
            }
        } catch (Exception e) {
            log.debug("[岗位导入] 薪酬格式解析失败: {}", salaryStr);
        }
    }

    /**
     * 安全地将字符串转为Integer，解析失败返回null
     */
    private Integer parseIntSafe(String str) {
        if (str == null || str.trim().isEmpty()) {
            return null;
        }
        try {
            return Integer.parseInt(str.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /**
     * 根据列名从Excel行中获取单元格值
     */
    private String getCellValue(Map<String, Integer> columnMap, Row row, String columnName) {
        Integer colIndex = columnMap.get(columnName);
        if (colIndex == null) {
            return null;
        }
        Cell cell = row.getCell(colIndex);
        return getCellValueAsString(cell);
    }

    /**
     * 将单元格值转为字符串
     */
    private String getCellValueAsString(Cell cell) {
        if (cell == null) {
            return null;
        }
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                // 处理数字，避免科学计数法
                double numVal = cell.getNumericCellValue();
                if (numVal == Math.floor(numVal) && !Double.isInfinite(numVal)) {
                    return String.valueOf((long) numVal);
                }
                return String.valueOf(numVal);
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                try {
                    return cell.getStringCellValue();
                } catch (Exception e) {
                    return String.valueOf(cell.getNumericCellValue());
                }
            default:
                return null;
        }
    }

    /**
     * 判断行是否为空（所有单元格都没有值）
     */
    private boolean isRowEmpty(Row row) {
        if (row == null) {
            return true;
        }
        for (int i = row.getFirstCellNum(); i < row.getLastCellNum(); i++) {
            Cell cell = row.getCell(i);
            if (cell != null && cell.getCellType() != CellType.BLANK
                    && getCellValueAsString(cell) != null && !getCellValueAsString(cell).trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /**
     * 构建文件级别的错误结果
     */
    private ImportJobResult buildErrorResult(String fileName, long fileSize, String error) {
        ImportJobResult result = new ImportJobResult();
        result.setFileName(fileName);
        result.setSize(fileSize);
        result.setSuccess(false);
        result.setError(error);
        return result;
    }

    /**
     * 根据结构化薪资字段生成展示字符串
     */
    private String buildSalaryRangeString(Integer min, Integer max, Integer months) {
        if (min == null && max == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (min != null) {
            sb.append(min);
        }
        if (max != null) {
            if (min != null) {
                sb.append("-");
            }
            sb.append(max).append("K");
        } else if (min != null) {
            sb.append("K");
        }
        if (months != null) {
            sb.append("·").append(months).append("薪");
        }
        return sb.toString();
    }
}
