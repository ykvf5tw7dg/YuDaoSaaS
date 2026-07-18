package cn.iocoder.yudao.common.server.attachment.service;

import cn.iocoder.yudao.common.server.attachment.controller.vo.AttachmentSaveReqVO;
import cn.iocoder.yudao.common.server.attachment.dal.dataobject.AttachmentDO;
import cn.iocoder.yudao.common.server.attachment.controller.vo.AttachmentRespVO;

import jakarta.validation.Valid;
import java.util.List;

/**
 * 通用附件信息 Service 接口
 *
 * @author 宇擎源码
 */
public interface AttachmentService {

    Long createAttachment(@Valid AttachmentSaveReqVO createReqVO);

    void updateAttachment(@Valid AttachmentSaveReqVO updateReqVO);

    void deleteAttachment(Long id);

    AttachmentDO getAttachment(Long id);

    List<AttachmentRespVO> getAttachmentListByBusiness(String businessType, Long businessId);

    void saveAttachmentList(String businessType, Long businessId, List<AttachmentSaveReqVO> attachments);

    void deleteAttachmentByBusiness(String businessType, Long businessId);

    void deleteAttachmentByBusinessIds(String businessType, List<Long> businessIds);

}
