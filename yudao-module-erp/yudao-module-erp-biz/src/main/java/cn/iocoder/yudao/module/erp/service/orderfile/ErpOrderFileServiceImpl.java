package cn.iocoder.yudao.module.erp.service.orderfile;

import cn.hutool.core.io.IoUtil;
import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdorderprequote.OrderFileDO;
import cn.iocoder.yudao.module.erp.dal.mysql.bd.bdorderprequote.OrderFileMapper;
import cn.iocoder.yudao.module.infra.dal.dataobject.file.FileDO;
import cn.iocoder.yudao.module.infra.service.file.FileService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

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
    public FileDO upload(MultipartFile file) throws IOException {
        String originalfileName = file.getOriginalFilename();


        return fileService.createErpOrderFile(originalfileName, null, IoUtil.readBytes(file.getInputStream()));
    }

    @Override
    public void deleteOrderFile(String id) {
        orderFileMapper.deleteByOrderId(id);

    }

    @Override
    public List<OrderFileDO> getOrderFileListByOrderId(String orderId) {
        return orderFileMapper.selectListByOrderId(orderId);
    }
}
