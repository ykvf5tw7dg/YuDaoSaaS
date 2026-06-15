package cn.iocoder.yudao.module.system.controller.admin.shift.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class MealRulesJson {
    @JsonProperty("MealName")
    private String mealName;
    @JsonProperty("StartTime")
    private String startTime;
    @JsonProperty("EndTime")
    private String endTime;
    @JsonProperty("DurationMinutes")
    private String durationMinutes;
}
