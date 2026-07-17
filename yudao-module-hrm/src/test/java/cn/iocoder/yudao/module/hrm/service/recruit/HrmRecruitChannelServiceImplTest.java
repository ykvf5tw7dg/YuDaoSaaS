package cn.iocoder.yudao.module.hrm.service.recruit;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.test.core.ut.BaseDbUnitTest;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.channel.HrmRecruitChannelDeleteReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.channel.HrmRecruitChannelPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.channel.HrmRecruitChannelSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.channel.HrmRecruitChannelStatusReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitChannelDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.recruit.HrmRecruitChannelMapper;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import jakarta.annotation.Resource;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.List;

import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.assertPojoEquals;
import static cn.iocoder.yudao.framework.test.core.util.AssertUtils.assertServiceException;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_CHANNEL_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_CHANNEL_SYSTEM_DELETE_FORBIDDEN;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_CHANNEL_SYSTEM_NAME_UPDATE_FORBIDDEN;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_CHANNEL_TRANSFER_DISABLED;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_CHANNEL_TRANSFER_SELF;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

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

    @MockitoBean
    private HrmEmployeeService employeeService;
    @MockitoBean
    private HrmRecruitCandidateService recruitCandidateService;

    @Test
    public void testCreateRecruitChannel_success() {
        HrmRecruitChannelSaveReqVO createReqVO = createChannelReqVO("BOSS 直聘", 10);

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
                CommonStatusEnum.ENABLE.getStatus(), false);
        HrmRecruitChannelSaveReqVO updateReqVO = new HrmRecruitChannelSaveReqVO()
                .setId(dbRecruitChannel.getId());
        updateReqVO.setName("BOSS 直聘招聘");
        updateReqVO.setSort(20);
        updateReqVO.setRemark("暂停使用");

        recruitChannelService.updateRecruitChannel(updateReqVO);

        HrmRecruitChannelDO recruitChannel = recruitChannelMapper.selectById(dbRecruitChannel.getId());
        assertPojoEquals(updateReqVO, recruitChannel);
        assertFalse(recruitChannel.getSystemFlag());
    }

    @Test
    public void testUpdateRecruitChannel_systemNameUpdateForbidden() {
        HrmRecruitChannelDO dbRecruitChannel = createChannel("人才招聘会", 10,
                CommonStatusEnum.ENABLE.getStatus(), true);
        HrmRecruitChannelSaveReqVO updateReqVO = createChannelReqVO("招聘会", 20)
                .setId(dbRecruitChannel.getId());

        assertServiceException(() -> recruitChannelService.updateRecruitChannel(updateReqVO),
                RECRUIT_CHANNEL_SYSTEM_NAME_UPDATE_FORBIDDEN);
    }

    @Test
    public void testUpdateRecruitChannel_notExists() {
        HrmRecruitChannelSaveReqVO updateReqVO = new HrmRecruitChannelSaveReqVO()
                .setId(Long.MAX_VALUE);
        updateReqVO.setName("BOSS 直聘");
        updateReqVO.setSort(10);

        assertServiceException(() -> recruitChannelService.updateRecruitChannel(updateReqVO),
                RECRUIT_CHANNEL_NOT_EXISTS);
    }

    @Test
    public void testUpdateRecruitChannelStatus_success() {
        HrmRecruitChannelDO dbRecruitChannel = createChannel("人才招聘会", 10,
                CommonStatusEnum.ENABLE.getStatus(), true);
        HrmRecruitChannelStatusReqVO statusReqVO = new HrmRecruitChannelStatusReqVO()
                .setId(dbRecruitChannel.getId())
                .setStatus(CommonStatusEnum.DISABLE.getStatus());

        recruitChannelService.updateRecruitChannelStatus(statusReqVO);

        assertEquals(CommonStatusEnum.DISABLE.getStatus(),
                recruitChannelMapper.selectById(dbRecruitChannel.getId()).getStatus());
    }

    @Test
    public void testDeleteRecruitChannel_success() {
        HrmRecruitChannelDO dbRecruitChannel = createChannel("BOSS 直聘", 10,
                CommonStatusEnum.ENABLE.getStatus(), false);
        HrmRecruitChannelDO transferChannel = createChannel("猎聘网", 20,
                CommonStatusEnum.ENABLE.getStatus(), true);
        HrmRecruitChannelDeleteReqVO deleteReqVO = new HrmRecruitChannelDeleteReqVO()
                .setId(dbRecruitChannel.getId())
                .setTransferChannelId(transferChannel.getId());

        recruitChannelService.deleteRecruitChannel(deleteReqVO);

        assertNull(recruitChannelMapper.selectById(dbRecruitChannel.getId()));
        assertNotNull(recruitChannelMapper.selectById(transferChannel.getId()));
        verify(employeeService).updateEmployeeChannelByChannelId(dbRecruitChannel.getId(), transferChannel.getId());
        verify(recruitCandidateService).updateRecruitCandidateChannelByChannelId(
                dbRecruitChannel.getId(), transferChannel.getId());
    }

    @Test
    public void testDeleteRecruitChannel_systemDeleteForbidden() {
        HrmRecruitChannelDO dbRecruitChannel = createChannel("人才招聘会", 10,
                CommonStatusEnum.ENABLE.getStatus(), true);
        HrmRecruitChannelDeleteReqVO deleteReqVO = new HrmRecruitChannelDeleteReqVO()
                .setId(dbRecruitChannel.getId())
                .setTransferChannelId(2L);

        assertServiceException(() -> recruitChannelService.deleteRecruitChannel(deleteReqVO),
                RECRUIT_CHANNEL_SYSTEM_DELETE_FORBIDDEN);
        verifyNoInteractions(employeeService, recruitCandidateService);
    }

    @Test
    public void testDeleteRecruitChannel_transferSelf() {
        HrmRecruitChannelDO dbRecruitChannel = createChannel("BOSS 直聘", 10,
                CommonStatusEnum.ENABLE.getStatus(), false);
        HrmRecruitChannelDeleteReqVO deleteReqVO = new HrmRecruitChannelDeleteReqVO()
                .setId(dbRecruitChannel.getId())
                .setTransferChannelId(dbRecruitChannel.getId());

        assertServiceException(() -> recruitChannelService.deleteRecruitChannel(deleteReqVO),
                RECRUIT_CHANNEL_TRANSFER_SELF);
        verifyNoInteractions(employeeService, recruitCandidateService);
    }

    @Test
    public void testDeleteRecruitChannel_transferDisabled() {
        HrmRecruitChannelDO dbRecruitChannel = createChannel("BOSS 直聘", 10,
                CommonStatusEnum.ENABLE.getStatus(), false);
        HrmRecruitChannelDO transferChannel = createChannel("停用渠道", 20,
                CommonStatusEnum.DISABLE.getStatus(), false);
        HrmRecruitChannelDeleteReqVO deleteReqVO = new HrmRecruitChannelDeleteReqVO()
                .setId(dbRecruitChannel.getId())
                .setTransferChannelId(transferChannel.getId());

        assertServiceException(() -> recruitChannelService.deleteRecruitChannel(deleteReqVO),
                RECRUIT_CHANNEL_TRANSFER_DISABLED);
        verifyNoInteractions(employeeService, recruitCandidateService);
    }

    @Test
    public void testGetRecruitChannelPage() {
        HrmRecruitChannelDO dbRecruitChannel = createChannel("BOSS 直聘", 10,
                CommonStatusEnum.ENABLE.getStatus(), false);
        createChannel("猎聘网", 20, CommonStatusEnum.ENABLE.getStatus(), false);
        createChannel("BOSS 停用渠道", 30, CommonStatusEnum.DISABLE.getStatus(), false);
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
                CommonStatusEnum.ENABLE.getStatus(), false);
        HrmRecruitChannelDO firstChannel = createChannel("BOSS 直聘", 10,
                CommonStatusEnum.ENABLE.getStatus(), false);
        createChannel("停用渠道", 1, CommonStatusEnum.DISABLE.getStatus(), false);

        List<HrmRecruitChannelDO> list = recruitChannelService.getRecruitChannelSimpleList();

        assertEquals(List.of(firstChannel.getId(), secondChannel.getId()),
                list.stream().map(HrmRecruitChannelDO::getId).toList());
    }

    @Test
    public void testGetRecruitChannelList_empty() {
        assertTrue(recruitChannelService.getRecruitChannelList(List.of()).isEmpty());
    }

    @Test
    public void testCreateRecruitChannel_sortRequired() {
        Validator validator = Validation.buildDefaultValidatorFactory().getValidator();
        HrmRecruitChannelSaveReqVO reqVO = createChannelReqVO("BOSS 直聘", 10);
        reqVO.setSort(null);

        assertEquals(1, validator.validate(reqVO).size());

        reqVO.setSort(0);
        assertTrue(validator.validate(reqVO).isEmpty());
    }

    private HrmRecruitChannelSaveReqVO createChannelReqVO(String name, Integer sort) {
        HrmRecruitChannelSaveReqVO reqVO = new HrmRecruitChannelSaveReqVO();
        reqVO.setName(name);
        reqVO.setSort(sort);
        return reqVO;
    }

    private HrmRecruitChannelDO createChannel(String name, Integer sort, Integer status, boolean systemFlag) {
        HrmRecruitChannelDO channel = new HrmRecruitChannelDO()
                .setName(name)
                .setSort(sort)
                .setStatus(status)
                .setSystemFlag(systemFlag);
        recruitChannelMapper.insert(channel);
        return recruitChannelMapper.selectById(channel.getId());
    }

}
