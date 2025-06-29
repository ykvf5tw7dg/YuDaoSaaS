package cn.iocoder.yudao.framework.web.core.version;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Builder
@Accessors(chain = true)
public class ApiVersionParams {

    private ApiVersionPathType apiVersionType;
    private String version;
    private boolean ignore;

}
