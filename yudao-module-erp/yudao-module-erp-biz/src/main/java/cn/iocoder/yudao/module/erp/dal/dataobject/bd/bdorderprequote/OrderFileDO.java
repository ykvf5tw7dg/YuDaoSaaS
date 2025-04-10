package cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdorderprequote;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

import static com.baomidou.mybatisplus.annotation.IdType.ASSIGN_ID;

/**
 * Erp单据文件 DO
 *
 * @author Panda Shen
 */
@TableName("erp_order_file")
@KeySequence("erp_order_file_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderFileDO extends BaseDO {

    /**
     * 主键
     */
    @TableId(type =  ASSIGN_ID)
    private String id;
    /**
     * 关联单号
     */
    private String orderId;
    /**
     * 文件单据类型
     *
     * 枚举 {@link TODO erp_file_order_type 对应的类}
     */
    private Long fileTypeId;
    /**
     * 关联文件id
     */
    private Long infraFileId;

    private String url;

}