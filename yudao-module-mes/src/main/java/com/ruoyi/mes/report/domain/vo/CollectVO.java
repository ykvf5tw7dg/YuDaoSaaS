package com.ruoyi.mes.report.domain.vo;

import com.ruoyi.mes.report.domain.dto.CollectDTO;
import lombok.Data;

/**
 * Created by FanXY on 2024/9/12
 */
@Data
public class CollectVO {

    private Long id;
    private String workStatus;
    private String sendObj;
    private CollectDTO collectDTO;

}
