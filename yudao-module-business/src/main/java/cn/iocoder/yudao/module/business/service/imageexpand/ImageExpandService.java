package cn.iocoder.yudao.module.business.service.imageexpand;

import java.io.IOException;
import java.util.*;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.*;
import cn.iocoder.yudao.module.business.controller.admin.imageexpand.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.imageexpand.ImageExpandDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 图片扩展 Service 接口
 *
 * @author 大红薯
 */
public interface ImageExpandService {

    /**
     * 创建图片扩展
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createImageExpand(@Valid ImageExpandSaveReqVO createReqVO);

    /**
     * 更新图片扩展
     *
     * @param updateReqVO 更新信息
     */
    void updateImageExpand(@Valid ImageExpandSaveReqVO updateReqVO);

    /**
     * 删除图片扩展
     *
     * @param id 编号
     */
    void deleteImageExpand(Long id);

    /**
    * 批量删除图片扩展
    *
    * @param ids 编号
    */
    void deleteImageExpandListByIds(List<Long> ids);

    /**
     * 获得图片扩展
     *
     * @param id 编号
     * @return 图片扩展
     */
    ImageExpandDO getImageExpand(Long id);

    /**
     * 获得图片扩展分页
     *
     * @param pageReqVO 分页查询
     * @return 图片扩展分页
     */
    PageResult<ImageExpandDO> getImageExpandPage(ImageExpandPageReqVO pageReqVO);

    /**
     * 下载图片扩展生成的图片（打包为ZIP）
     *
     * @param id 编号
     * @param response HTTP响应
     * @throws IOException IO异常
     */
    void downloadImageExpand(Long id, HttpServletResponse response) throws IOException;

}