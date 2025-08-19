package com.ruoyi.mes.report.domain.po;

import com.ruoyi.mes.report.domain.dto.CollectDTO;
import lombok.Data;

/**
 * Created by FanXY on 2024/9/12
 */
@Data
public class Collect {

   private Long id;
   private String mesCode;
   private String remark;
   private String updateTime;
   private String workStatus;
   private String tableName;
   private CollectDTO collectDTO;

}
