package cn.iocoder.yudao.module.report.api.goview.dto;

import lombok.Data;

/**
 * GoView 项目 Response DTO
 *
 * @author 芋道源码
 */
@Data
public class GoViewProjectRespDTO {

    /**
     * 项目编号
     */
    private Long id;

    /**
     * 项目名称
     */
    private String name;

    /**
     * 项目状态
     */
    private Integer status;

    /**
     * 工作空间编号
     */
    private Long workspaceId;

    /**
     * 预览图片
     */
    private String picUrl;

    /**
     * 项目备注
     */
    private String remark;

}
