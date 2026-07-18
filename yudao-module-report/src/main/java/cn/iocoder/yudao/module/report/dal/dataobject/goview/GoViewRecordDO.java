package cn.iocoder.yudao.module.report.dal.dataobject.goview;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

@TableName(value = "report_go_view_record", autoResultMap = true)
@KeySequence("report_go_view_record_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewRecordDO extends BaseDO {

    @TableId
    private Long id;
    private String name;
    private String url;
    private String dataModule;
    private Integer dataType;
    private String dataMethod;
    private String dataHeader;
    private String dataData;
    private String dataQuery;
    private String dataQueryType;
    private String dataFormatter;
    private String wsUrl;
    private String mqttUrl;
    private String mqttConfig;
    private String remark;
}
