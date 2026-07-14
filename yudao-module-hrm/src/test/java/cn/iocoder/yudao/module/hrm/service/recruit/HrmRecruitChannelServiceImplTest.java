package cn.iocoder.yudao.module.hrm.service.recruit;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.channel.HrmRecruitChannelCreateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.channel.HrmRecruitChannelPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.channel.HrmRecruitChannelSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitChannelDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.recruit.HrmRecruitChannelMapper;
import jakarta.annotation.Resource;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

import java.util.List;

import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.assertPojoEquals;
import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.assertServiceException;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_CHANNEL_NOT_EXISTS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link HrmRecruitChannelServiceImpl} 的单元测试类
 *
 * @author 芋道源码
 */
@Import(HrmRecruitChannelServiceImpl.class)
public class HrmRecruitChannelServiceImplTest extends BaseDbUnitTest {

    @Resource
    private HrmRecruitChannelServiceImpl recruitChannelService;

    @Resource
    private HrmRecruitChannelMapper recruitChannelMapper;

    @Test
    public void testCreateRecruitChannel_success() {
        HrmRecruitChannelCreateReqVO createReqVO = createChannelReqVO("BOSS 直聘", 10);

        Long channelId = recruitChannelService.createRecruitChannel(createReqVO);

        assertNotNull(channelId);
        HrmRecruitChannelDO recruitChannel = recruitChannelMapper.selectById(channelId);
        assertPojoEquals(createReqVO, recruitChannel, "id", "systemFlag", "status");
        assertFalse(recruitChannel.getSystemFlag());
        assertEquals(CommonStatusEnum.ENABLE.getStatus(), recruitChannel.getStatus());
    }

    @Test
    public void testUpdateRecruitChannel_success() {
        HrmRecruitChannelDO dbRecruitChannel = createChannel("BOSS 直聘", 10,
                CommonStatusEnum.ENABLE.getStatus());
        HrmRecruitChannelSaveReqVO updateReqVO = new HrmRecruitChannelSaveReqVO()
                .setId(dbRecruitChannel.getId())
                .setStatus(CommonStatusEnum.DISABLE.getStatus());
        updateReqVO.setName("BOSS 直聘招聘");
        updateReqVO.setSort(20);
        updateReqVO.setRemark("暂停使用");

        recruitChannelService.updateRecruitChannel(updateReqVO);

        HrmRecruitChannelDO recruitChannel = recruitChannelMapper.selectById(dbRecruitChannel.getId());
        assertPojoEquals(updateReqVO, recruitChannel);
        assertFalse(recruitChannel.getSystemFlag());
    }

    @Test
    public void testUpdateRecruitChannel_notExists() {
        HrmRecruitChannelSaveReqVO updateReqVO = new HrmRecruitChannelSaveReqVO()
                .setId(Long.MAX_VALUE)
                .setStatus(CommonStatusEnum.ENABLE.getStatus());
        updateReqVO.setName("BOSS 直聘");
        updateReqVO.setSort(10);

        assertServiceException(() -> recruitChannelService.updateRecruitChannel(updateReqVO),
                RECRUIT_CHANNEL_NOT_EXISTS);
    }

    @Test
    public void testDeleteRecruitChannel_success() {
        HrmRecruitChannelDO dbRecruitChannel = createChannel("BOSS 直聘", 10,
                CommonStatusEnum.ENABLE.getStatus());

        recruitChannelService.deleteRecruitChannel(dbRecruitChannel.getId());

        assertNull(recruitChannelMapper.selectById(dbRecruitChannel.getId()));
    }

    @Test
    public void testGetRecruitChannelPage() {
        HrmRecruitChannelDO dbRecruitChannel = createChannel("BOSS 直聘", 10,
                CommonStatusEnum.ENABLE.getStatus());
        createChannel("猎聘网", 20, CommonStatusEnum.ENABLE.getStatus());
        createChannel("BOSS 停用渠道", 30, CommonStatusEnum.DISABLE.getStatus());
        HrmRecruitChannelPageReqVO pageReqVO = new HrmRecruitChannelPageReqVO();
        pageReqVO.setName("BOSS");
        pageReqVO.setStatus(CommonStatusEnum.ENABLE.getStatus());

        PageResult<HrmRecruitChannelDO> pageResult = recruitChannelService.getRecruitChannelPage(pageReqVO);

        assertEquals(1L, pageResult.getTotal());
        assertEquals(1, pageResult.getList().size());
        assertPojoEquals(dbRecruitChannel, pageResult.getList().get(0));
    }

    @Test
    public void testGetRecruitChannelSimpleList() {
        HrmRecruitChannelDO secondChannel = createChannel("猎聘网", 20,
                CommonStatusEnum.ENABLE.getStatus());
        HrmRecruitChannelDO firstChannel = createChannel("BOSS 直聘", 10,
                CommonStatusEnum.ENABLE.getStatus());
        createChannel("停用渠道", 1, CommonStatusEnum.DISABLE.getStatus());

        List<HrmRecruitChannelDO> list = recruitChannelService.getRecruitChannelSimpleList();

        assertEquals(List.of(firstChannel.getId(), secondChannel.getId()),
                list.stream().map(HrmRecruitChannelDO::getId).toList());
    }

    @Test
    public void testCreateRecruitChannel_sortRequired() {
        Validator validator = Validation.buildDefaultValidatorFactory().getValidator();
        HrmRecruitChannelCreateReqVO reqVO = createChannelReqVO("BOSS 直聘", 10);
        reqVO.setSort(null);

        assertEquals(1, validator.validate(reqVO).size());

        reqVO.setSort(0);
        assertTrue(validator.validate(reqVO).isEmpty());
    }

    private HrmRecruitChannelCreateReqVO createChannelReqVO(String name, Integer sort) {
        HrmRecruitChannelCreateReqVO reqVO = new HrmRecruitChannelCreateReqVO();
        reqVO.setName(name);
        reqVO.setSort(sort);
        return reqVO;
    }

    private HrmRecruitChannelDO createChannel(String name, Integer sort, Integer status) {
        HrmRecruitChannelDO channel = new HrmRecruitChannelDO()
                .setName(name)
                .setSort(sort)
                .setStatus(status)
                .setSystemFlag(Boolean.FALSE);
        recruitChannelMapper.insert(channel);
        return recruitChannelMapper.selectById(channel.getId());
    }

}
