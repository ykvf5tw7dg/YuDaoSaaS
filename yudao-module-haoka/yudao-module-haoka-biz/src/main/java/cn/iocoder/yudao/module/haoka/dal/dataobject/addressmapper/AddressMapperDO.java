package cn.iocoder.yudao.module.haoka.dal.dataobject.addressmapper;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 打卡记录 DO
 *
 * @author 超级管理员
 */
@TableName("haoka_address_mapper")
@KeySequence("haoka_address_mapper_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressMapperDO extends BaseDO {

    /**
     * ID
     */
    @TableId
    private Long id;
    /**
     * API来源
     */
    private Long apiId;
    /**
     * 通用地址编码
     */
    private String commonAddressCode;
    /**
     * AIP地址编码
     */
    private String apiAddressCode;
    /**
     * 部门ID
     */
    private Long deptId;

}