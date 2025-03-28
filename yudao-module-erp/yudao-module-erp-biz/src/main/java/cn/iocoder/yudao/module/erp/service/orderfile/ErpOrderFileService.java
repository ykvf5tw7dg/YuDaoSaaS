package cn.iocoder.yudao.module.erp.service.orderfile;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * ERP 工单文件上传
 *
 * @author 芋道源码
 */
public interface ErpOrderFileService {
    String upload(MultipartFile file,String orderId) throws IOException;
}
