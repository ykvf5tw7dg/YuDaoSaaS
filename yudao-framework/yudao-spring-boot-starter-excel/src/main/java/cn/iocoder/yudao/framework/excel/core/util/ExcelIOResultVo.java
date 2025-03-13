package cn.iocoder.yudao.framework.excel.core.util;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 导出结果
 *
 * @author LiLiang
 * @since 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExcelIOResultVo implements Serializable {

    private static final long serialVersionUID = 8552255701105369006L;

    /**
     * 文件地址
     */
    private String filePath;
    /**
     * 描述
     */
    private String description;
    /**
     * 全局唯一id
     */
    private String uid;

    /**
     * 总条数
     */
    private Integer total;
    /**
     * 进度数
     */
    private Integer sheduleNum;
    /**
     * 成功条数
     */
    private Integer successNum;
    /**
     * 失败条数
     */
    private Integer failNum;
    /**
     * 结束标志
     */
    private boolean end = false;

}