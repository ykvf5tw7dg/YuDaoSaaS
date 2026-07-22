package cn.iocoder.yudao.module.hrm.service.recruit;

import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.config.HrmRecruitEliminateReasonSaveReqVO;
import cn.iocoder.yudao.module.hrm.service.config.HrmConfigService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.List;

import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertLinkedSet;
import static cn.iocoder.yudao.module.hrm.enums.config.HrmConfigTypeEnum.RECRUIT_ELIMINATE;

/**
 * HRM 招聘设置 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmRecruitConfigServiceImpl implements HrmRecruitConfigService {

    @Resource
    private HrmConfigService configService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveRecruitEliminateReason(HrmRecruitEliminateReasonSaveReqVO saveReqVO) {
        // 1. 过滤并去重淘汰原因
        List<String> reasons = new ArrayList<>(convertLinkedSet(saveReqVO.getReasons(), String::trim,
                StringUtils::hasText));

        // 2. 保存淘汰原因
        configService.replaceConfigValueList(RECRUIT_ELIMINATE.getType(), reasons);
    }

    @Override
    public List<String> getRecruitEliminateReasonList() {
        return configService.getConfigValueList(RECRUIT_ELIMINATE.getType());
    }

}
