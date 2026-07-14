package cn.iocoder.yudao.module.hrm.service.recruit;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.channel.HrmRecruitChannelCreateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.channel.HrmRecruitChannelPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.channel.HrmRecruitChannelSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitChannelDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.recruit.HrmRecruitChannelMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_CHANNEL_NOT_EXISTS;

/**
 * 招聘渠道 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmRecruitChannelServiceImpl implements HrmRecruitChannelService {

    @Resource
    private HrmRecruitChannelMapper recruitChannelMapper;

    @Override
    public Long createRecruitChannel(HrmRecruitChannelCreateReqVO createReqVO) {
        // 插入招聘渠道
        HrmRecruitChannelDO recruitChannel = BeanUtils.toBean(createReqVO, HrmRecruitChannelDO.class)
                .setSystemFlag(Boolean.FALSE).setStatus(CommonStatusEnum.ENABLE.getStatus());
        recruitChannelMapper.insert(recruitChannel);
        return recruitChannel.getId();
    }

    @Override
    public void updateRecruitChannel(HrmRecruitChannelSaveReqVO updateReqVO) {
        // 校验招聘渠道是否存在
        validateRecruitChannelExists(updateReqVO.getId());

        // 更新招聘渠道
        recruitChannelMapper.updateById(BeanUtils.toBean(updateReqVO, HrmRecruitChannelDO.class));
    }

    @Override
    public void deleteRecruitChannel(Long id) {
        // 校验招聘渠道是否存在
        validateRecruitChannelExists(id);

        // 删除招聘渠道
        recruitChannelMapper.deleteById(id);
    }

    @Override
    public HrmRecruitChannelDO getRecruitChannel(Long id) {
        return recruitChannelMapper.selectById(id);
    }

    @Override
    public PageResult<HrmRecruitChannelDO> getRecruitChannelPage(HrmRecruitChannelPageReqVO pageReqVO) {
        return recruitChannelMapper.selectPage(pageReqVO);
    }

    @Override
    public List<HrmRecruitChannelDO> getRecruitChannelSimpleList() {
        return recruitChannelMapper.selectListByStatus(CommonStatusEnum.ENABLE.getStatus());
    }

    private void validateRecruitChannelExists(Long id) {
        if (id == null || recruitChannelMapper.selectById(id) == null) {
            throw exception(RECRUIT_CHANNEL_NOT_EXISTS);
        }
    }

}
