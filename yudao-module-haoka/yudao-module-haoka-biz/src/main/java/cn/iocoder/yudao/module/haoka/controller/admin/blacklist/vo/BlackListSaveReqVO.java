package cn.iocoder.yudao.module.haoka.controller.admin.blacklist.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 黑名单新增/修改 Request VO")
@Data
public class BlackListSaveReqVO {

 private Long id;

    private Integer operation;


    private String addressPhone;

 private String personIdCard;

  private Long deptId;

}
