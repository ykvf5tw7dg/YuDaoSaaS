package cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.resulttemplate;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceResultTemplateDO.Level;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Schema(description = "管理后台 - HRM 绩效结果模板保存 Request VO")
@Data
public class HrmPerformanceResultTemplateSaveReqVO {

    private static final BigDecimal MIN_SCORE = BigDecimal.ZERO;
    private static final BigDecimal MAX_SCORE = BigDecimal.valueOf(100);
    private static final BigDecimal SCORE_STEP = new BigDecimal("0.01");

    @Schema(description = "结果模板编号", example = "1024")
    private Long id;

    @Schema(description = "结果模板名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "季度绩效结果")
    @NotBlank(message = "结果模板名称不能为空")
    @Size(max = 255, message = "结果模板名称不能超过 255 个字符")
    private String name;

    @Schema(description = "结果等级列表", requiredMode = Schema.RequiredMode.REQUIRED)
    @Valid
    @NotEmpty(message = "至少需要一个结果等级")
    private List<@NotNull(message = "结果等级不能为空") Level> levels;

    /**
     * 校验结果等级名称唯一
     */
    @AssertTrue(message = "结果等级名称不能重复")
    @JsonIgnore
    public boolean isLevelNamesUnique() {
        if (CollUtil.isEmpty(levels)) {
            return true;
        }
        Set<String> names = new HashSet<>();
        for (Level level : levels) {
            if (level != null && StrUtil.isNotBlank(level.getName())
                    && !names.add(level.getName().trim())) {
                return false;
            }
        }
        return true;
    }

    /**
     * 校验结果等级分数区间连续覆盖 0 到 100 分
     */
    @AssertTrue(message = "结果等级分数区间必须连续覆盖 0 到 100 分")
    @JsonIgnore
    public boolean isScoreRangeContinuous() {
        if (CollUtil.isEmpty(levels)) {
            return true;
        }
        List<Level> sortedLevels = new ArrayList<>(levels);
        if (sortedLevels.stream().anyMatch(level -> level == null
                || level.getMinScore() == null || level.getMaxScore() == null)) {
            return true;
        }
        sortedLevels.sort(Comparator.comparing(Level::getMinScore));
        if (CollUtil.getFirst(sortedLevels).getMinScore().compareTo(MIN_SCORE) != 0) {
            return false;
        }
        for (int i = 1; i < sortedLevels.size(); i++) {
            Level previous = sortedLevels.get(i - 1);
            Level current = sortedLevels.get(i);
            if (current.getMinScore().compareTo(previous.getMaxScore().add(SCORE_STEP)) != 0) {
                return false;
            }
        }
        return CollUtil.getLast(sortedLevels).getMaxScore().compareTo(MAX_SCORE) == 0;
    }

}
