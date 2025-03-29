package cn.iocoder.yudao.module.erp.service.orderfile;

import cn.hutool.core.io.IoUtil;
import cn.iocoder.yudao.module.erp.dal.dataobject.bdorderprequote.OrderFileDO;
import cn.iocoder.yudao.module.erp.dal.mysql.bdorderprequote.OrderFileMapper;
import cn.iocoder.yudao.module.infra.dal.dataobject.file.FileDO;
import cn.iocoder.yudao.module.infra.service.file.FileService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * ERP 工单文件上传
 *
 * @author 芋道源码
 */
@Service
@Validated
public class ErpOrderFileServiceImpl implements ErpOrderFileService {
    @Resource
    private FileService fileService;
    @Resource
    private OrderFileMapper orderFileMapper;


    @Override
    @Transactional
    public String upload(MultipartFile file, String orderId) throws IOException {
        String originalfileName = file.getOriginalFilename();

        FileDO fileDO = fileService.createErpOrderFile(originalfileName, null, IoUtil.readBytes(file.getInputStream()));

        OrderFileDO orderFileDO = new OrderFileDO();
        orderFileDO.setOrderId(orderId);
        orderFileDO.setInfraFileId(fileDO.getId());

        orderFileMapper.insert(orderFileDO);
        return orderFileDO.getId();
    }
}
