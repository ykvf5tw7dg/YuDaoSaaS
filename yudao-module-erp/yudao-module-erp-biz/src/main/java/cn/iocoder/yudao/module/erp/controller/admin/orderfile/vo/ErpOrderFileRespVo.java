package cn.iocoder.yudao.module.erp.controller.admin.orderfile.vo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.apache.ibatis.type.JdbcType;

import java.time.LocalDateTime;

import static com.baomidou.mybatisplus.annotation.IdType.ASSIGN_ID;

@Data
public class ErpOrderFileRespVo {
    /**
     * 主键
     */
    @TableId(type =  ASSIGN_ID)
    private String id;
    /**
     * 关联单号
     */
    private String orderId;

    private Long fileTypeId;
    /**
     * 关联文件id
     */
    private Long infraFileId;

    private String url;
    /**
     * 原文件名
     */
    private String name;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    /**
     * 最后更新时间
     */
    private LocalDateTime updateTime;
    /**
     * 创建者，目前使用 SysUser 的 id 编号
     * 。
     */
    private String creator;
}
