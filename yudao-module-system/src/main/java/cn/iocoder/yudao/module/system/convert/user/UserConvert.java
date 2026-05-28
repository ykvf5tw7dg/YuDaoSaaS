package cn.iocoder.yudao.module.system.convert.user;

import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.framework.common.util.collection.MapUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.system.controller.admin.dept.vo.dept.DeptSimpleRespVO;
import cn.iocoder.yudao.module.system.controller.admin.org.vo.org.OrgSimpleRespVO;
import cn.iocoder.yudao.module.system.controller.admin.dept.vo.post.PostSimpleRespVO;
import cn.iocoder.yudao.module.system.controller.admin.permission.vo.role.RoleSimpleRespVO;
import cn.iocoder.yudao.module.system.controller.admin.user.vo.profile.UserProfileRespVO;
import cn.iocoder.yudao.module.system.controller.admin.user.vo.user.UserRespVO;
import cn.iocoder.yudao.module.system.controller.admin.user.vo.user.UserSimpleRespVO;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.PostDO;
import cn.iocoder.yudao.module.system.dal.dataobject.org.OrgDO;
import cn.iocoder.yudao.module.system.dal.dataobject.permission.RoleDO;
import cn.iocoder.yudao.module.system.dal.dataobject.user.AdminUserDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.Map;

@Mapper
public interface UserConvert {

    UserConvert INSTANCE = Mappers.getMapper(UserConvert.class);

    default List<UserRespVO> convertList(List<AdminUserDO> list, Map<Long, OrgDO> orgMap) {
        return CollectionUtils.convertList(list, user -> convert(user, orgMap.get(user.getOrgId())));
    }

    default UserRespVO convert(AdminUserDO user, OrgDO org) {
        UserRespVO userVO = BeanUtils.toBean(user, UserRespVO.class);
        userVO.setDeptId(user.getOrgId());
        if (org != null) {
            userVO.setDeptName(org.getOrgName());
            userVO.setOrgName(org.getOrgName());
        }
        return userVO;
    }

    default List<UserSimpleRespVO> convertSimpleList(List<AdminUserDO> list, Map<Long, OrgDO> orgMap) {
        return CollectionUtils.convertList(list, user -> {
            UserSimpleRespVO userVO = BeanUtils.toBean(user, UserSimpleRespVO.class);
            userVO.setDeptId(user.getOrgId());
            MapUtils.findAndThen(orgMap, user.getOrgId(), org -> {
                userVO.setDeptName(org.getOrgName());
                userVO.setOrgName(org.getOrgName());
            });
            return userVO;
        });
    }

    default UserProfileRespVO convert(AdminUserDO user, List<RoleDO> userRoles,
                                      OrgDO org, List<PostDO> posts) {
        UserProfileRespVO userVO = BeanUtils.toBean(user, UserProfileRespVO.class);
        userVO.setRoles(BeanUtils.toBean(userRoles, RoleSimpleRespVO.class));
        if (org != null) {
            userVO.setDept(new DeptSimpleRespVO(org.getOrgId(), org.getOrgName(), org.getParentId()));
            userVO.setOrg(new OrgSimpleRespVO(org.getOrgId(), org.getOrgCode(), org.getOrgName(), org.getParentId()));
        }
        userVO.setPosts(BeanUtils.toBean(posts, PostSimpleRespVO.class));
        return userVO;
    }

}
