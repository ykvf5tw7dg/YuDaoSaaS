package cn.iocoder.yudao.module.fire.service.hitchlog;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.fire.controller.admin.hitchlog.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.hitchlog.HitchlogDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 主机点位故障日志 Service 接口
 *
 * @author eli
 */
@Deprecated
public interface HitchlogService {

    /**
     * 创建主机点位故障日志
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createHitchlog(@Valid HitchlogSaveReqVO createReqVO);

    /**
     * 更新主机点位故障日志
     *
     * @param updateReqVO 更新信息
     */
    void updateHitchlog(@Valid HitchlogSaveReqVO updateReqVO);

    /**
     * 删除主机点位故障日志
     *
     * @param id 编号
     */
    void deleteHitchlog(Long id);

    /**
     * 批量删除主机点位故障日志
     *
     * @param ids 编号
     */
    void deleteHitchlogListByIds(List<Long> ids);

    /**
     * 获得主机点位故障日志
     *
     * @param id 编号
     * @return 主机点位故障日志
     */
    HitchlogDO getHitchlog(Long id);

    /**
     * 获得主机点位故障日志分页
     *
     * @param pageReqVO 分页查询
     * @return 主机点位故障日志分页
     */
    PageResult<HitchlogDO> getHitchlogPage(HitchlogPageReqVO pageReqVO);

}
