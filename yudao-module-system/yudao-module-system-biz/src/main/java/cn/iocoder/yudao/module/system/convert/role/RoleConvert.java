package cn.iocoder.yudao.module.system.convert.role;

import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.system.controller.admin.permission.vo.role.RoleRespVO;
import cn.iocoder.yudao.module.system.dal.dataobject.permission.RoleDO;
import cn.iocoder.yudao.module.system.dal.dataobject.permission.RoleMenuDO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.Map;

import static org.apache.commons.collections4.CollectionUtils.isNotEmpty;

@Mapper
public interface RoleConvert {
    RoleConvert INSTANCE = Mappers.getMapper(RoleConvert.class);

    default List<RoleRespVO> convertList(List<RoleDO> list, Map<Long, List<RoleMenuDO>> menuMap){
        return CollectionUtils.convertList(list, role -> convert(role, menuMap.get(role.getId())));
    }

    default RoleRespVO convert(RoleDO role, List<RoleMenuDO> menus ){
        RoleRespVO roleVO = BeanUtils.toBean(role, RoleRespVO.class);
        if(isNotEmpty(menus)){
            roleVO.setMenuIds(CollectionUtils.convertList(menus, RoleMenuDO::getMenuId));
        }

        return roleVO;
    }
}
