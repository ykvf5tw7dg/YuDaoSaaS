package com.jyc.module.recruit.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.vo.poster.PosterGenerateReqVO;
import com.jyc.module.recruit.controller.admin.vo.poster.PosterTemplateCreateReqVO;
import com.jyc.module.recruit.controller.admin.vo.poster.PosterTemplatePageReqVO;
import com.jyc.module.recruit.controller.admin.vo.poster.PosterTemplateUpdateReqVO;
import com.jyc.module.recruit.dal.dataobject.PosterTemplateDO;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

/**
 * 海报模板 Service 接口
 */
public interface PosterTemplateService {

    /**
     * 创建海报模板
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createTemplate(@Valid PosterTemplateCreateReqVO createReqVO);

    /**
     * 更新海报模板
     *
     * @param updateReqVO 更新信息
     */
    void updateTemplate(@Valid PosterTemplateUpdateReqVO updateReqVO);

    /**
     * 删除海报模板
     *
     * @param id 编号
     */
    void deleteTemplate(Long id);

    /**
     * 获得海报模板
     *
     * @param id 编号
     * @return 海报模板
     */
    PosterTemplateDO getTemplate(Long id);

    /**
     * 根据templateId获取海报模板
     *
     * @param templateId 模板唯一标识
     * @return 海报模板
     */
    PosterTemplateDO getTemplateByTemplateId(String templateId);

    /**
     * 获得海报模板分页
     *
     * @param pageReqVO 分页查询
     * @return 海报模板分页
     */
    PageResult<PosterTemplateDO> getTemplatePage(PosterTemplatePageReqVO pageReqVO);

    /**
     * 获取所有启用的模板列表
     *
     * @return 模板列表
     */
    List<PosterTemplateDO> getActiveTemplateList();

    /**
     * 上传海报背景图片
     *
     * @param file 图片文件
     * @return objectName
     */
    String uploadBackground(MultipartFile file) throws IOException;

    /**
     * 获取海报背景图片内容
     *
     * @param objectName objectName
     * @return 图片字节
     */
    byte[] getBackgroundImage(String objectName) throws IOException;

    /**
     * 切换模板状态（启用/禁用）
     *
     * @param id 编号
     * @return 更新后的模板
     */
    PosterTemplateDO toggleStatus(Long id);

    /**
     * 生成职位海报
     *
     * @param reqVO 海报生成请求参数
     * @return 海报图片OSS URL
     */
    String generatePoster(@Valid PosterGenerateReqVO reqVO);
}