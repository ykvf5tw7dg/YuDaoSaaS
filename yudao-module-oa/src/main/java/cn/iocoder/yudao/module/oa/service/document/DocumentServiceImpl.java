package cn.iocoder.yudao.module.oa.service.document;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.oa.controller.admin.document.vo.*;
import cn.iocoder.yudao.module.oa.convert.DocumentConvert;
import cn.iocoder.yudao.module.oa.dal.dataobject.document.DocumentDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

import cn.iocoder.yudao.module.oa.dal.mysql.document.DocumentMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.oa.enums.ErrorCodeConstants.*;

/**
 * 公文 Service 实现类
 *
 * @author gnomeshgh
 */
@Service
@Validated
public class DocumentServiceImpl implements DocumentService {

    @Resource
    private DocumentMapper documentMapper;

    @Override
    public Long createDocument(DocumentSaveReqVO createReqVO) {
        // 插入
        DocumentDO document = DocumentConvert.INSTANCE.convert(createReqVO);
        document.setStatus("draft");
        documentMapper.insert(document);
        // 返回
        return document.getId();
    }

    @Override
    public void updateDocument(DocumentSaveReqVO updateReqVO) {
        // 校验存在
        validateDocumentExists(updateReqVO.getId());
        // 更新
        DocumentDO updateObj = DocumentConvert.INSTANCE.convert(updateReqVO);
        documentMapper.updateById(updateObj);
    }

    @Override
    public void deleteDocument(Long id) {
        // 校验存在
        validateDocumentExists(id);
        // 删除
        documentMapper.deleteById(id);
    }

    @Override
    public void deleteDocumentListByIds(List<Long> ids) {
        // 校验存在
        validateDocumentExists(ids);
        // 删除
        documentMapper.deleteByIds(ids);
    }

    private void validateDocumentExists(List<Long> ids) {
        List<DocumentDO> list = documentMapper.selectByIds(ids);
        if (CollUtil.isEmpty(list) || list.size() != ids.size()) {
            throw exception(DOCUMENT_NOT_EXISTS);
        }
    }

    private void validateDocumentExists(Long id) {
        if (documentMapper.selectById(id) == null) {
            throw exception(DOCUMENT_NOT_EXISTS);
        }
    }

    @Override
    public DocumentDO getDocument(Long id) {
        return documentMapper.selectById(id);
    }

    @Override
    public PageResult<DocumentDO> getDocumentPage(DocumentPageReqVO pageReqVO) {
        return documentMapper.selectPage(pageReqVO);
    }

    @Override
    public void publishDocument(Long id) {
        // 校验存在
        validateDocumentExists(id);
        // 发布
        DocumentDO document = documentMapper.selectById(id);
        document.setStatus("published");
        documentMapper.updateById(document);
    }

    @Override
    public void archiveDocument(Long id) {
        // 校验存在
        validateDocumentExists(id);
        // 归档
        DocumentDO document = documentMapper.selectById(id);
        document.setStatus("archived");
        documentMapper.updateById(document);
    }

}
