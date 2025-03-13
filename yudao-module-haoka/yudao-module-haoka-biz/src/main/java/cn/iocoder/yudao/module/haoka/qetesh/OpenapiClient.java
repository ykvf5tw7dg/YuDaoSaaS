package cn.iocoder.yudao.module.haoka.qetesh;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import feign.Headers;
import feign.Param;
import feign.QueryMap;
import feign.RequestLine;
import lombok.Data;
import lombok.Value;

import java.time.Instant;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

@Headers({
    "Content-Type: application/json"
})
public interface OpenapiClient {

    @RequestLine("POST /api/v1/speechskill/querySpeechSkillPage")
    ServiceResponse<?> getSpeechSkillList(GetSpeechSkillListRequest request);

    @Data
    class GetSpeechSkillListRequest {

        private int current = 1;

        private int size = 10;

    }

    @RequestLine("GET /cti/queryCpnList")
    ServiceResponse<List<GetCpnResponse>> getCpnList();

    @Data
    class GetCpnResponse {
        //线路id
        private Long id;
        private String cpnCode;
        private String contact;
        private Integer concurrent;
        private String explicitNumber;
        private String limitBeginTime;
        private String limitEndTime;
        private String expirationTime;
        private Integer useStatus;
        private Long createTime;
        private Integer cpnStatus;
        private String prefix;
    }

    /**
     * 创建普通任务
     * @param request
     * @return
     */
    @RequestLine("POST /outbound/tasks/temporary/fileless")
    ServiceResponse<String> createFilelessTask(CreateFilelessTaskRequest request);

    /**
     * 创建普通任务数据
     * @param request
     * @return
     */
    @RequestLine("POST /outbound/task/temporary/fileless/data")
    ServiceResponse<List<String>> createFilelessTaskData(CreateFilelessTaskDataRequest request);

    /**
     * 启动普通任务
     * @param taskId
     * @return
     */
    @RequestLine("PUT /outbound/task/temporary/fileless/{taskId}/start")
    ServiceResponse<?> startFilelessTask(@Param("taskId") String taskId);

    /**
     * 更新普通任务
     *
     * @return
     */
    @RequestLine("PUT /outbound/tasks/temporary/fileless")
    ServiceResponse<?> updateFilelessTask(UpdateFilelessTaskRequest request);

    /**
     * 更新任务状态
     * @param request
     * @return
     */
    @RequestLine("PUT /outbound/task/status")
    ServiceResponse<?> updateTaskStatus(UpdateTaskStatusRequest request);

    /**
     * 创建长期任务
     * @param request
     * @return
     */
    @RequestLine("POST /outbound/tasks/permanent")
    ServiceResponse<String> createPermanentTask(CreatePermanentTaskRequest request);

    /**
     * 创建长期任务数据
     * @param request
     * @return
     */
    @RequestLine("POST /outbound/task/permanent/data")
    ServiceResponse<List<String>> createPermanentTaskData(CreatePermanentTaskDataRequest request);

    /**
     * 更新长期任务
     * @param request
     * @return
     */
    @RequestLine("PUT /outbound/tasks/permanent")
    ServiceResponse<?> updatePermanentTask(UpdatePermanentTaskRequest request);

    @RequestLine("GET /outbound/tasks")
    ServiceResponse<?> queryTaskList(@QueryMap QueryTaskListRequest request);

    @Data
    class QueryTaskListRequest {
        private String taskId;

        private Long startTime;

        private Long endTime;

        private String taskName;

        private List<Integer> taskStatusList;

        private String sortName;

        private SortOrder sortOrder;

        int pageIndex = 1;

        int pageSize = 10;

        public enum SortOrder {
            ASC,DESC
        }


    }
    @Data
    class UpdatePermanentTaskRequest{
        private String taskId;

        /**
         * 名称
         */
        private String name;

        /**
         * 工作时间
         */
        private WorkTime workTime;

        /**
         * 起止时间
         */
        private Life life;

        private Boolean skipHolidays;
    }

    @Data
    class CreatePermanentTaskDataRequest {

        /**
         * 任务id
         */
        private String taskId;

        /**
         * 载体
         */
        private List<TaskDataPayload> payloads;

        /**
         * 优先级 只支持0和1
         */
        private int priority = 0;

        private Long speechSkillId;

        private List<Long> lineIds;


    }
    @Data
    class CreatePermanentTaskRequest {

        /**
         * 任务名称
         */
        private String name;

        /**
         * 起止设置
         */
        private Life life;

        /**
         * 工作时间设置
         */
        private WorkTime workTime;

    }

    @Data
    class UpdateTaskStatusRequest {

        /**
         * 任务id
         */
        private String taskId;

        /**
         * 状态 2:允许 3:暂停 8:删除
         */
        private Integer status;
    }
    @Data
    class UpdateFilelessTaskRequest {

        private List<Long> lineIds;

        private String taskId;

        /**
         * 起止时间
         */
        private Life life;

        /**
         * 工作时间
         */
        private WorkTime workTime;

        private Boolean skipHolidays;

    }

    /**
     * 任务的生命周期，何时开始，何时结束
     */
    @Value
    class Life {

        @JsonSerialize(using = CustomizeDatabind.InstantToLongSerializer.class)
        Instant begin;

        @JsonSerialize(using = CustomizeDatabind.InstantToLongSerializer.class)
        Instant end;

        @JsonCreator
        public Life(
            @JsonProperty("begin") @JsonDeserialize(using = CustomizeDatabind.LongToInstantDeserializer.class) Instant begin,
            @JsonProperty("end") @JsonDeserialize(using = CustomizeDatabind.LongToInstantDeserializer.class) Instant end) {
            if (!begin.isBefore(end)) {
                throw new LifeNotValidExp();
            }
            this.begin = begin;
            this.end = end;
        }

        public static Life forever() {
            return new Life(Instant.EPOCH, Instant.ofEpochMilli(2147483647000L));
        }

        public static class LifeNotValidExp extends RuntimeException {

        }
    }

    /**
     * 工作时间段列表
     */
    @Value
    class WorkTime {

        List<WorkHours> workHoursList;

        @JsonCreator
        public WorkTime(@JsonProperty("workHoursList") List<WorkHours> workHoursList) {
            this.workHoursList = workHoursList;
        }


        public static WorkTime allDay() {
            WorkHours partOne = new WorkHours(LocalTime.MIN, LocalTime.NOON);
            WorkHours partTwo = new WorkHours(LocalTime.NOON, LocalTime.MAX);
            return new WorkTime(Lists.newArrayList(partOne, partTwo));
        }

        /**
         * 一天中的一段时间
         */
        @Value
        public static class WorkHours {

            @JsonSerialize(using = CustomizeDatabind.LocalTimeToString.class)
            LocalTime begin;

            @JsonSerialize(using = CustomizeDatabind.LocalTimeToString.class)
            LocalTime end;

            @JsonCreator
            public WorkHours(
                @JsonProperty("begin") @JsonDeserialize(using = CustomizeDatabind.StringToLocalTime.class) LocalTime begin,
                @JsonProperty("end") @JsonDeserialize(using = CustomizeDatabind.StringToLocalTime.class) LocalTime end) {
                this.begin = begin;
                this.end = end;
            }
        }
    }

    @Data
    class RedialSetting {

        /**
         * 最大次数
         */
        Integer maxTimes;

        /**
         * 重播之间的间隔 单位ms
         */
        Long interval;

        /**
         * 需要重拨的结果类型
         */
        List<Integer> results;
    }

    @Data
    class CreateFilelessTaskRequest {

        /**
         * 任务名称，不要超过1024个字符
         */
        private String name;

        /**
         * 起止时间
         */
        private Life life;

        /**
         * 工作时间
         */
        private WorkTime workTime;

        /**
         * 话术id
         */
        private Long speechSkillId;//话术id

        /**
         * 重呼设置
         */
        private RedialSetting redialSetting;

        /**
         * 线路id列表
         */
        private List<Long> lineIds;

        /**
         * 跳过节假日
         */
        private Boolean skipHolidays;

    }

    @Value
    class TaskDataPayload {
        Map<String, Object> payload;

        @JsonCreator
        public TaskDataPayload(@JsonProperty("payload") Map<String, Object> payload) {
            Preconditions.checkNotNull(payload);
            this.payload = payload;
        }
    }

    @Data
    class CreateFilelessTaskDataRequest{
        /**
         * 任务id
         */
        private String taskId;

        /**
         * 数据列表
         */
        private List<TaskDataPayload> payloads;

    }

}
