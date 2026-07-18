package cn.iocoder.yudao.module.report.service.goview.pushchannel;

import cn.iocoder.yudao.module.report.controller.admin.goview.pushchannel.vo.GoViewPushChannelSaveReqVO;
import cn.iocoder.yudao.module.report.convert.goview.pushchannel.GoViewPushChannelConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.pushchannel.GoViewPushChannelDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.pushchannel.GoViewPushChannelMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_PUSH_CHANNEL_NOT_EXISTS;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 推送渠道 Service 实现类
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
@Slf4j
public class GoViewPushChannelServiceImpl implements GoViewPushChannelService {

    @Resource
    private GoViewPushChannelMapper goViewPushChannelMapper;

    @Override
    public Long createPushChannel(GoViewPushChannelSaveReqVO reqVO) {
        GoViewPushChannelDO pushChannel = GoViewPushChannelConvert.INSTANCE.convert(reqVO);
        goViewPushChannelMapper.insert(pushChannel);
        return pushChannel.getId();
    }

    @Override
    public void updatePushChannel(GoViewPushChannelSaveReqVO reqVO) {
        validatePushChannelExists(reqVO.getId());
        GoViewPushChannelDO updateObj = GoViewPushChannelConvert.INSTANCE.convert(reqVO);
        goViewPushChannelMapper.updateById(updateObj);
    }

    @Override
    public void deletePushChannel(Long id) {
        validatePushChannelExists(id);
        goViewPushChannelMapper.deleteById(id);
    }

    @Override
    public GoViewPushChannelDO getPushChannel(Long id) {
        return goViewPushChannelMapper.selectById(id);
    }

    @Override
    public List<GoViewPushChannelDO> getPushChannelList() {
        return goViewPushChannelMapper.selectList();
    }

    private void validatePushChannelExists(Long id) {
        if (goViewPushChannelMapper.selectById(id) == null) {
            throw exception(GO_VIEW_PUSH_CHANNEL_NOT_EXISTS);
        }
    }
}
