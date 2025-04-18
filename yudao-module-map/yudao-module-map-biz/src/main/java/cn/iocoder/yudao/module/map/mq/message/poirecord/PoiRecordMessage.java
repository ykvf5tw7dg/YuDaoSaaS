package cn.iocoder.yudao.module.map.mq.message.poirecord;
import lombok.Data;
import jakarta.validation.constraints.NotNull;

@Data
public class PoiRecordMessage {

    /**
     * 高德返回数据
     */
    private String keywords;
    private String location;
    private String region;
    private String types;
    private Boolean cityLimit;
    private Integer pageSize;
    private Integer pageNum;

    /**
     * 地图原始数据
     */
    private String poiData;


}
