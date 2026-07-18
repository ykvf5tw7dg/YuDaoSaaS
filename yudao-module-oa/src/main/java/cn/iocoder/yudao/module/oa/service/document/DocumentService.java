package cn.iocoder.yudao.module.oa.service.document;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.oa.controller.admin.document.vo.*;
import cn.iocoder.yudao.module.oa.dal.dataobject.document.DocumentDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 公文 Service 接口
 *
 * @author gnomeshgh
 */
public interface DocumentService {

    /**
     * 创建公文
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDocument(@Valid DocumentSaveReqVO createReqVO);

    /**
     * 更新公文
     *
     * @param updateReqVO 更新信息
     */
    void updateDocument(@Valid DocumentSaveReqVO updateReqVO);

    /**
     * 删除公文
     *
     * @param id 编号
     */
    void deleteDocument(Long id);

    /**
     * 批量删除公文
     *
     * @param ids 编号列表
     */
    void deleteDocumentListByIds(List<Long> ids);

    /**
     * 获得公文
     *
     * @param id 编号
     * @return 公文
     */
    DocumentDO getDocument(Long id);

    /**
     * 获得公文分页
     *
     * @param pageReqVO 分页查询
     * @return 公文分页
     */
    PageResult<DocumentDO> getDocumentPage(DocumentPageReqVO pageReqVO);

    /**
     * 发布公文
     *
     * @param id 编号
     */
    void publishDocument(Long id);

    /**
     * 归档公文
     *
     * @param id 编号
     */
    void archiveDocument(Long id);

}
