package cn.iocoder.yudao.module.report.dal.mysql.goview.workspace;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.workspace.GoViewWorkspaceMemberDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface GoViewWorkspaceMemberMapper extends BaseMapperX<GoViewWorkspaceMemberDO> {

    /**
     * 成员关系允许同一用户反复加入工作空间，因此删除时直接移除关系记录。
     * 若使用逻辑删除，唯一键 (tenant_id, workspace_id, user_id, deleted)
     * 会在第二次删除时产生冲突。
     */
    @Delete("DELETE FROM report_go_view_workspace_member WHERE id = #{id}")
    int deleteByIdPhysically(@Param("id") Long id);
}
