package cn.iocoder.yudao.module.system.dal.mysql.permission;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.system.controller.admin.permission.vo.menu.MenuListReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.permission.MenuDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MenuMapper extends BaseMapperX<MenuDO> {

    Long YUDAO_MENU_ID_START = 10000L;

    default MenuDO selectByParentIdAndName(Long parentId, String name) {
        LambdaQueryWrapperX<MenuDO> query = new LambdaQueryWrapperX<MenuDO>();
        query.ge(MenuDO::getId, YUDAO_MENU_ID_START)
                .eq(MenuDO::getParentId, parentId)
                .eq(MenuDO::getName, name);
        return selectOne(query);
    }

    default Long selectCountByParentId(Long parentId) {
        LambdaQueryWrapperX<MenuDO> query = new LambdaQueryWrapperX<MenuDO>();
        query.ge(MenuDO::getId, YUDAO_MENU_ID_START)
                .eq(MenuDO::getParentId, parentId);
        return selectCount(query);
    }

    default List<MenuDO> selectYudaoList() {
        LambdaQueryWrapperX<MenuDO> query = new LambdaQueryWrapperX<MenuDO>();
        query.ge(MenuDO::getId, YUDAO_MENU_ID_START);
        return selectList(query);
    }

    default List<MenuDO> selectList(MenuListReqVO reqVO) {
        LambdaQueryWrapperX<MenuDO> query = new LambdaQueryWrapperX<MenuDO>();
        query.ge(MenuDO::getId, YUDAO_MENU_ID_START);
        query.likeIfPresent(MenuDO::getName, reqVO.getName())
                .eqIfPresent(MenuDO::getStatus, reqVO.getStatus());
        return selectList(query);
    }

    default List<MenuDO> selectListByPermission(String permission) {
        LambdaQueryWrapperX<MenuDO> query = new LambdaQueryWrapperX<MenuDO>();
        query.ge(MenuDO::getId, YUDAO_MENU_ID_START)
                .eq(MenuDO::getPermission, permission);
        return selectList(query);
    }

    default MenuDO selectByComponentName(String componentName) {
        LambdaQueryWrapperX<MenuDO> query = new LambdaQueryWrapperX<MenuDO>();
        query.ge(MenuDO::getId, YUDAO_MENU_ID_START)
                .eq(MenuDO::getComponentName, componentName);
        return selectOne(query);
    }

}
