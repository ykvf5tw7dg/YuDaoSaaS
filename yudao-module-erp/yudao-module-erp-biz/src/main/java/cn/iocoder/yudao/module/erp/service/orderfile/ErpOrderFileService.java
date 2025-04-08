package cn.iocoder.yudao.module.erp.service.orderfile;

import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdorderprequote.OrderFileDO;
import cn.iocoder.yudao.module.infra.dal.dataobject.file.FileDO;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

/**
 * ERP 工单文件上传
 *
 * @author 芋道源码
 */
public interface ErpOrderFileService {
    FileDO upload(MultipartFile file) throws IOException;

    void deleteOrderFile(String id);

    List<OrderFileDO> getOrderFileListByOrderId(String orderId);
}
