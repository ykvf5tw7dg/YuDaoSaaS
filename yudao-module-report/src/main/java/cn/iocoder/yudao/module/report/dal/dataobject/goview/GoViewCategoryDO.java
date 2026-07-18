package cn.iocoder.yudao.module.report.dal.dataobject.goview;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

@TableName(value = "report_go_view_category", autoResultMap = true)
@KeySequence("report_go_view_category_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewCategoryDO extends BaseDO {

    @TableId
    private Long id;
    private String module;
    private String categoryKey;
    private String categoryValue;
    private Integer sort;
}
