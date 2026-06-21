package cn.iocoder.yudao.module.shop.service.member;

import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.shop.controller.admin.member.vo.ShopMemberPointAdjustReqVO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.shop.controller.admin.member.vo.ShopMemberPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.member.vo.ShopMemberSaveReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.member.ShopMemberDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.point.ShopMemberPointRecordDO;
import cn.iocoder.yudao.module.shop.dal.mysql.member.ShopMemberMapper;
import cn.iocoder.yudao.module.shop.dal.mysql.point.ShopMemberPointRecordMapper;
import cn.iocoder.yudao.module.shop.enums.point.ShopPointBizTypeEnum;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.SHOP_MEMBER_MOBILE_DUPLICATE;
import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.SHOP_MEMBER_NOT_EXISTS;
import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.SHOP_MEMBER_POINT_DELTA_ZERO;
import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.SHOP_MEMBER_POINT_NOT_ENOUGH;
import static cn.iocoder.yudao.module.shop.enums.ShopLogRecordConstants.*;

/**
 * 会员 Service 实现类。
 */
@Service
public class ShopMemberServiceImpl implements ShopMemberService {

    private static final DateTimeFormatter POINT_BIZ_NO_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");

    @Resource
    private ShopMemberMapper memberMapper;
    @Resource
    private ShopMemberPointRecordMapper pointRecordMapper;

    @Override
    @LogRecord(type = SHOP_MEMBER_TYPE, subType = SHOP_MEMBER_CREATE_SUB_TYPE, bizNo = "{{#member.id}}",
            success = "创建会员 {{#member.name}}")
    public Long createMember(ShopMemberSaveReqVO createReqVO) {
        validateMobileUnique(null, createReqVO.getMobile());
        ShopMemberDO member = BeanUtils.toBean(createReqVO, ShopMemberDO.class);
        member.setPoint(0);
        memberMapper.insert(member);
        LogRecordContext.putVariable("member", member);
        return member.getId();
    }

    @Override
    @LogRecord(type = SHOP_MEMBER_TYPE, subType = SHOP_MEMBER_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}",
            success = "修改会员 {{#updateReqVO.name}}")
    public void updateMember(ShopMemberSaveReqVO updateReqVO) {
        validateMemberExists(updateReqVO.getId());
        validateMobileUnique(updateReqVO.getId(), updateReqVO.getMobile());
        ShopMemberDO updateObj = BeanUtils.toBean(updateReqVO, ShopMemberDO.class);
        memberMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = SHOP_MEMBER_TYPE, subType = SHOP_MEMBER_ADJUST_POINT_SUB_TYPE, bizNo = "{{#adjustReqVO.memberId}}",
            success = "调整会员积分 {{#adjustReqVO.memberId}}，变动 {{#adjustReqVO.pointDelta}}")
    public void adjustMemberPoint(ShopMemberPointAdjustReqVO adjustReqVO) {
        if (adjustReqVO.getPointDelta() == 0) {
            throw exception(SHOP_MEMBER_POINT_DELTA_ZERO);
        }
        ShopMemberDO member = memberMapper.selectById(adjustReqVO.getMemberId());
        if (member == null) {
            throw exception(SHOP_MEMBER_NOT_EXISTS);
        }
        int pointAfter = member.getPoint() + adjustReqVO.getPointDelta();
        if (pointAfter < 0) {
            throw exception(SHOP_MEMBER_POINT_NOT_ENOUGH);
        }
        ShopMemberDO updateObj = new ShopMemberDO();
        updateObj.setId(member.getId());
        updateObj.setPoint(pointAfter);
        memberMapper.updateById(updateObj);

        ShopMemberPointRecordDO record = new ShopMemberPointRecordDO();
        record.setMemberId(member.getId());
        record.setBizType(adjustReqVO.getPointDelta() > 0
                ? ShopPointBizTypeEnum.ADMIN_ADD.getType()
                : ShopPointBizTypeEnum.ADMIN_DEDUCT.getType());
        record.setBizId(member.getId().toString());
        record.setBizNo("MANUAL-" + LocalDateTime.now().format(POINT_BIZ_NO_FORMATTER));
        record.setPointDelta(adjustReqVO.getPointDelta());
        record.setPointAfter(pointAfter);
        record.setReason(adjustReqVO.getReason());
        record.setOperatorId(getOperatorId());
        pointRecordMapper.insert(record);
    }

    @Override
    @LogRecord(type = SHOP_MEMBER_TYPE, subType = SHOP_MEMBER_DELETE_SUB_TYPE, bizNo = "{{#id}}",
            success = "删除会员 {{#id}}")
    public void deleteMember(Long id) {
        validateMemberExists(id);
        memberMapper.deleteById(id);
    }

    @Override
    @LogRecord(type = SHOP_MEMBER_TYPE, subType = SHOP_MEMBER_DELETE_LIST_SUB_TYPE, bizNo = "0",
            success = "批量删除会员 {{#ids}}")
    public void deleteMemberList(List<Long> ids) {
        ids.forEach(this::validateMemberExists);
        memberMapper.deleteByIds(ids);
    }

    @Override
    public PageResult<ShopMemberDO> getMemberPage(ShopMemberPageReqVO pageReqVO) {
        return memberMapper.selectPage(pageReqVO);
    }

    @Override
    public ShopMemberDO getMember(Long id) {
        return memberMapper.selectById(id);
    }

    @Override
    public void validateMemberExists(Long id) {
        if (id == null || memberMapper.selectById(id) == null) {
            throw exception(SHOP_MEMBER_NOT_EXISTS);
        }
    }

    private void validateMobileUnique(Long id, String mobile) {
        ShopMemberDO member = memberMapper.selectByMobile(mobile);
        if (member == null) {
            return;
        }
        if (!Objects.equals(member.getId(), id)) {
            throw exception(SHOP_MEMBER_MOBILE_DUPLICATE, mobile);
        }
    }

    private Long getOperatorId() {
        Long loginUserId = SecurityFrameworkUtils.getLoginUserId();
        return loginUserId != null ? loginUserId : 0L;
    }

}
