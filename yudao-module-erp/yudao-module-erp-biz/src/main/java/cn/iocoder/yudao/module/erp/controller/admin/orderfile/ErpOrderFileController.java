package cn.iocoder.yudao.module.erp.controller.admin.orderfile;

import cn.hutool.core.io.IoUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.erp.controller.admin.finance.vo.account.ErpAccountSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.orderfile.vo.ErpOrderFileReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.orderfile.vo.ErpOrderFileRespVo;
import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdorderprequote.OrderFileDO;
import cn.iocoder.yudao.module.erp.service.finance.ErpAccountService;
import cn.iocoder.yudao.module.erp.service.orderfile.ErpOrderFileService;
import cn.iocoder.yudao.module.infra.controller.app.file.vo.AppFileUploadReqVO;
import cn.iocoder.yudao.module.infra.dal.dataobject.file.FileDO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - ERP 工单文件上传")
@RestController
@RequestMapping("/erp/order-file")
@Validated
public class ErpOrderFileController {
    @Resource
    private ErpOrderFileService erpOrderFileService;

    @PostMapping("/upload")
    @Operation(summary = "上传工单文件")
    @PermitAll
    public CommonResult<FileDO> uploadFile(ErpOrderFileReqVO uploadReqVO) throws Exception {
        return success(erpOrderFileService.upload(uploadReqVO.getFile()));
    }
    @GetMapping("/list-by-order-id")
    @Operation(summary = "获得Erp单据文件列表")
    @Parameter(name = "orderId", description = "关联单号")
    public CommonResult<List<ErpOrderFileRespVo>> getOrderFileListByOrderId(@RequestParam("orderId") String orderId) {
        return success(erpOrderFileService.getOrderFileListByOrderId(orderId));
    }
}
