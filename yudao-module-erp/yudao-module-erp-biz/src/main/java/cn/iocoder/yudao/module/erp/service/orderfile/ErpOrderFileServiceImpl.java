package cn.iocoder.yudao.module.erp.service.orderfile;

import cn.hutool.core.io.IoUtil;
import cn.iocoder.yudao.framework.common.util.collection.MapUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.module.erp.controller.admin.orderfile.vo.ErpOrderFileRespVo;
import cn.iocoder.yudao.module.erp.dal.dataobject.bd.bdorderprequote.OrderFileDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.sale.ErpSaleOutItemsQrDO;
import cn.iocoder.yudao.module.erp.dal.mysql.bd.bdorderprequote.OrderFileMapper;
import cn.iocoder.yudao.module.infra.dal.dataobject.file.FileDO;
import cn.iocoder.yudao.module.infra.service.file.FileService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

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
    public List<ErpOrderFileRespVo> getOrderFileListByOrderId(String orderId) {
        List<OrderFileDO> orderFileDOS = orderFileMapper.selectListByOrderId(orderId);
        if (orderFileDOS.isEmpty()){
            return new ArrayList<>();
        }
        Set<Long> infraFileId = orderFileDOS.stream().map(OrderFileDO::getInfraFileId).collect(Collectors.toSet());
        Map<Long, FileDO> fileMap = fileService.getFileMap(infraFileId);
        return BeanUtils.toBean(orderFileDOS, ErpOrderFileRespVo.class,
                erpOrderFileRespVo -> MapUtils.findAndThen(fileMap,erpOrderFileRespVo.getInfraFileId(), fileMapDO -> erpOrderFileRespVo.setName(fileMapDO.getName()))
                );
    }

    @Override
    public boolean insertBatch(List<OrderFileDO> orderFileDOs) {
        return orderFileMapper.insertBatch(orderFileDOs);
    }

    @Override
    public List<OrderFileDO> selectList(String orderId) {
        LambdaQueryWrapper<OrderFileDO> orderFileDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        orderFileDOLambdaQueryWrapper.eq(OrderFileDO::getOrderId, orderId);
        return orderFileMapper.selectList(orderFileDOLambdaQueryWrapper);
    }

    @Override
    public boolean deleteByUrlIds(List<Long> ids) {
        LambdaUpdateWrapper<OrderFileDO> orderFileDOLambdaUpdateWrapper = new LambdaUpdateWrapper<>();
        orderFileDOLambdaUpdateWrapper.in(OrderFileDO::getInfraFileId, ids)
                .set(BaseDO::getDeleted, 1);
        return orderFileMapper.update(null, orderFileDOLambdaUpdateWrapper) > 0;
    }
}
