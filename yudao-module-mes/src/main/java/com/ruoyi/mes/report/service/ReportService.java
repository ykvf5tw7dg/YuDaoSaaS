package com.ruoyi.mes.report.service;

import com.ruoyi.mes.report.domain.dto.ReportDTO;
import com.ruoyi.mes.report.domain.vo.ReportVO;

import java.util.List;

/**
 * Created by FanXY on 2024/8/26
 */
public interface ReportService {

    List<ReportDTO> listReportY(ReportDTO reportDTO);
    List<ReportDTO> listReportN(ReportDTO reportDTO);
    List<ReportDTO> listReportIsRepeat(ReportDTO reportDTO);
    List<ReportDTO> exportList(ReportDTO reportDTO);

    List<ReportDTO> listReportByTime(ReportDTO reportDTO);

    List<ReportDTO> listReport(ReportDTO reportDTO);

}
