package cn.iocoder.yudao.module.map.api.poirecord;

import cn.iocoder.yudao.module.map.mq.message.poirecord.PoiRecordMessage;

public interface MapPoiRecordApi {
    void doCreate(PoiRecordMessage message) ;
}
