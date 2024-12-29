package cn.iocoder.yudao.module.haoka.service.api;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiDealResp<T> {
    private Boolean success;
    private String msg;
    private T data;
}
