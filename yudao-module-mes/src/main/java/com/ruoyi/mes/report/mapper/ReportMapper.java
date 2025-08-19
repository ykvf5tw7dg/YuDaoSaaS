package com.ruoyi.mes.report.mapper;

import com.ruoyi.mes.report.domain.dto.ReportDTO;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * Created by FanXY on 2024/8/26
 */
public interface ReportMapper {

    List<ReportDTO> listReportY(ReportDTO reportDTO);
    List<ReportDTO> listReportN(ReportDTO reportDTO);
    List<ReportDTO> listReportIsRepeat(ReportDTO reportDTO);

    List<ReportDTO> listReportByTime(ReportDTO reportDTO);

    List<ReportDTO> exportList(ReportDTO reportDTO);

    List<ReportDTO> listReport(ReportDTO reportDTO);

    Long listReportY_COUNT(ReportDTO reportDTO);

}
