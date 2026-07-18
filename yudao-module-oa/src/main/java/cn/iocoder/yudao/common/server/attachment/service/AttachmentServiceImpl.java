package cn.iocoder.yudao.common.server.attachment.service;

import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.common.server.attachment.controller.vo.AttachmentSaveReqVO;
import cn.iocoder.yudao.common.server.attachment.controller.vo.AttachmentRespVO;
import cn.iocoder.yudao.common.server.attachment.dal.dataobject.AttachmentDO;
import cn.iocoder.yudao.common.server.attachment.dal.mysql.AttachmentMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 通用附件信息 Service 实现类
 *
 * @author 宇擎源码
 */
@Service
@Validated
public class AttachmentServiceImpl implements AttachmentService {

    @Resource
    private AttachmentMapper attachmentMapper;

    @Override
    public Long createAttachment(@Valid AttachmentSaveReqVO createReqVO) {
        AttachmentDO attachment = BeanUtils.toBean(createReqVO, AttachmentDO.class);
        if (attachment.getUploadTime() == null) {
            attachment.setUploadTime(LocalDateTime.now());
        }
        if (attachment.getSortOrder() == null) {
            attachment.setSortOrder(0);
        }
        attachmentMapper.insert(attachment);
        return attachment.getId();
    }

    @Override
    public void updateAttachment(@Valid AttachmentSaveReqVO updateReqVO) {
        validateAttachmentExists(updateReqVO.getId());
        AttachmentDO updateObj = BeanUtils.toBean(updateReqVO, AttachmentDO.class);
        attachmentMapper.updateById(updateObj);
    }

    @Override
    public void deleteAttachment(Long id) {
        validateAttachmentExists(id);
        attachmentMapper.deleteById(id);
    }

    private void validateAttachmentExists(Long id) {
        if (attachmentMapper.selectById(id) == null) {
            throw new RuntimeException("附件不存在");
        }
    }

    @Override
    public AttachmentDO getAttachment(Long id) {
        return attachmentMapper.selectById(id);
    }

    @Override
    public List<AttachmentRespVO> getAttachmentListByBusiness(String businessType, Long businessId) {
        List<AttachmentDO> list = attachmentMapper.selectListByBusiness(businessType, businessId);
        return BeanUtils.toBean(list, AttachmentRespVO.class);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveAttachmentList(String businessType, Long businessId, List<AttachmentSaveReqVO> attachments) {
        Set<Long> existingIds = attachmentMapper.selectListByBusiness(businessType, businessId)
                .stream()
                .map(AttachmentDO::getId)
                .collect(Collectors.toSet());

        Set<Long> processedIds = new HashSet<>();

        if (attachments != null && !attachments.isEmpty()) {
            List<AttachmentDO> attachmentDOList = attachments.stream()
                    .map(reqVO -> {
                        AttachmentDO attachmentDO = BeanUtils.toBean(reqVO, AttachmentDO.class);
                        attachmentDO.setBusinessType(businessType);
                        attachmentDO.setBusinessId(businessId);
                        if (attachmentDO.getId() == null && attachmentDO.getUploadTime() == null) {
                            attachmentDO.setUploadTime(LocalDateTime.now());
                        }
                        return attachmentDO;
                    })
                    .collect(Collectors.toList());

            for (int i = 0; i < attachmentDOList.size(); i++) {
                attachmentDOList.get(i).setSortOrder(i + 1);
            }

            for (AttachmentDO attachmentDO : attachmentDOList) {
                if (attachmentDO.getId() != null) {
                    AttachmentDO existing = attachmentMapper.selectById(attachmentDO.getId());
                    if (existing == null) {
                        throw new RuntimeException("附件不存在: " + attachmentDO.getId());
                    }
                    if (!businessType.equals(existing.getBusinessType())
                            || !businessId.equals(existing.getBusinessId())) {
                        throw new RuntimeException("无权操作他人附件: " + attachmentDO.getId());
                    }
                }
                attachmentMapper.insertOrUpdate(attachmentDO);
            }

            processedIds = attachmentDOList.stream()
                    .map(AttachmentDO::getId)
                    .filter(id -> id != null)
                    .collect(Collectors.toSet());
        }

        existingIds.removeAll(processedIds);
        if (!existingIds.isEmpty()) {
            attachmentMapper.deleteBatchIds(existingIds);
        }
    }

    @Override
    public void deleteAttachmentByBusiness(String businessType, Long businessId) {
        attachmentMapper.deleteByBusiness(businessType, businessId);
    }

    @Override
    public void deleteAttachmentByBusinessIds(String businessType, List<Long> businessIds) {
        if (businessIds != null && !businessIds.isEmpty()) {
            attachmentMapper.deleteByBusinessIds(businessType, businessIds);
        }
    }

}
