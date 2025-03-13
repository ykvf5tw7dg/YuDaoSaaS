package cn.iocoder.yudao.module.haoka.service.blacklist;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.haoka.controller.admin.blacklist.vo.BlackListPageReqVO;
import cn.iocoder.yudao.module.haoka.controller.admin.blacklist.vo.BlackListSaveReqVO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.blacklist.BlackListDO;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.validation.Valid;

/**
 * 黑名单 Service 接口
 *
 * @author 超级管理员
 */
public interface BlackListService extends IService<BlackListDO> {

    /**
     * 创建黑名单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createBlackList(@Valid BlackListSaveReqVO createReqVO);

    /**
     * 更新黑名单
     *
     * @param updateReqVO 更新信息
     */
    void updateBlackList(@Valid BlackListSaveReqVO updateReqVO);

    /**
     * 删除黑名单
     *
     * @param id 编号
     */
    void deleteBlackList(Long id);

    /**
     * 获得黑名单
     *
     * @param id 编号
     * @return 黑名单
     */
    BlackListDO getBlackList(Long id);

    /**
     * 获得黑名单分页
     *
     * @param pageReqVO 分页查询
     * @return 黑名单分页
     */
    PageResult<BlackListDO> getBlackListPage(BlackListPageReqVO pageReqVO);

}
