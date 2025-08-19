package com.ruoyi.mes.report.service.impl;

import com.ruoyi.mes.report.domain.dto.ReportDTO;
import com.ruoyi.mes.report.mapper.ReportMapper;
import com.ruoyi.mes.report.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * Created by FanXY on 2024/8/26
 */
@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {


    private final ReportMapper reportMapper;


    @Override
    public List<ReportDTO> listReportY(ReportDTO reportDTO) {
        return reportMapper.listReportY(reportDTO);
    }

    @Override
    public List<ReportDTO> listReportN(ReportDTO reportDTO) {
        return reportMapper.listReportN(reportDTO);
    }

    @Override
    public List<ReportDTO> listReportIsRepeat(ReportDTO reportDTO) {
        return reportMapper.listReportIsRepeat(reportDTO);
    }

    @Override
    public List<ReportDTO> exportList(ReportDTO reportDTO) {
        return reportMapper.exportList(reportDTO);
    }

    @Override
    public List<ReportDTO> listReportByTime(ReportDTO reportDTO) {
        return reportMapper.listReportByTime(reportDTO);
    }

    @Override
    public List<ReportDTO> listReport(ReportDTO reportDTO) {
        return reportMapper.listReport(reportDTO);
    }
}
