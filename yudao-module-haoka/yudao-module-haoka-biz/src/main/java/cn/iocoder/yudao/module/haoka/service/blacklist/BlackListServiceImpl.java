package cn.iocoder.yudao.module.haoka.service.blacklist;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.haoka.controller.admin.blacklist.vo.BlackListPageReqVO;
import cn.iocoder.yudao.module.haoka.controller.admin.blacklist.vo.BlackListSaveReqVO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.blacklist.BlackListDO;
import cn.iocoder.yudao.module.haoka.dal.mysql.blacklist.BlackListMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.haoka.enums.ErrorCodeConstants.BLACK_LIST_NOT_EXISTS;

/**
 * 黑名单 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class BlackListServiceImpl extends ServiceImpl<BlackListMapper, BlackListDO> implements BlackListService {

    @Resource
    private BlackListMapper blackListMapper;

    @Override
    public Long createBlackList(BlackListSaveReqVO createReqVO) {
        // 插入
        BlackListDO blackList = BeanUtils.toBean(createReqVO, BlackListDO.class);
        blackListMapper.insert(blackList);
        // 返回
        return blackList.getId();
    }

    @Override
    public void updateBlackList(BlackListSaveReqVO updateReqVO) {
        // 校验存在
        validateBlackListExists(updateReqVO.getId());
        // 更新
        BlackListDO updateObj = BeanUtils.toBean(updateReqVO, BlackListDO.class);
        blackListMapper.updateById(updateObj);
    }

    @Override
    public void deleteBlackList(Long id) {
        // 校验存在
        validateBlackListExists(id);
        // 删除
        blackListMapper.deleteById(id);
    }

    private void validateBlackListExists(Long id) {
        if (blackListMapper.selectById(id) == null) {
            throw exception(BLACK_LIST_NOT_EXISTS);
        }
    }

    @Override
    public BlackListDO getBlackList(Long id) {
        return blackListMapper.selectById(id);
    }

    @Override
    public PageResult<BlackListDO> getBlackListPage(BlackListPageReqVO pageReqVO) {
        return blackListMapper.selectPage(pageReqVO);
    }

}
