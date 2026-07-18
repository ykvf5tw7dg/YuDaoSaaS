package cn.iocoder.yudao.module.report.dal.mysql.goview.project;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.project.GoViewProjectDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;
import java.time.LocalDateTime;

@Mapper
public interface GoViewProjectMapper extends BaseMapperX<GoViewProjectDO> {

    default PageResult<GoViewProjectDO> selectPage(PageParam reqVO, Long userId) {
        return selectPage(reqVO, new LambdaQueryWrapperX<GoViewProjectDO>()
                .eq(GoViewProjectDO::getCreator, userId)
                .orderByAsc(GoViewProjectDO::getSort)
                .orderByDesc(GoViewProjectDO::getUpdateTime));
    }

    default PageResult<GoViewProjectDO> selectPage(Long workspaceId, Long folderId, String keyword,
                                                    PageParam reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<GoViewProjectDO>()
                .eqIfPresent(GoViewProjectDO::getWorkspaceId, workspaceId)
                .eqIfPresent(GoViewProjectDO::getFolderId, folderId)
                .likeIfPresent(GoViewProjectDO::getName, keyword)
                .orderByAsc(GoViewProjectDO::getSort)
                .orderByDesc(GoViewProjectDO::getUpdateTime));
    }

    @Select("SELECT * FROM report_go_view_project WHERE workspace_id = #{workspaceId} AND deleted = 1 ORDER BY update_time DESC")
    List<GoViewProjectDO> selectDeletedList(@Param("workspaceId") Long workspaceId);

    @Update("<script>UPDATE report_go_view_project SET deleted = 0 WHERE id IN " +
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>#{id}</foreach></script>")
    void restoreByIds(@Param("ids") List<Long> ids);

    @Update("UPDATE report_go_view_project SET deleted = 1, update_time = #{deleteTime} WHERE id = #{id} AND deleted = 0")
    int softDeleteById(@Param("id") Long id, @Param("deleteTime") LocalDateTime deleteTime);

    @Delete("<script>DELETE FROM report_go_view_project WHERE id IN " +
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>#{id}</foreach></script>")
    void deletePermanentlyByIds(@Param("ids") List<Long> ids);

    @Delete("DELETE FROM report_go_view_project WHERE deleted = 1 AND update_time < #{expiredBefore}")
    int deleteExpired(@Param("expiredBefore") LocalDateTime expiredBefore);

    @Select("SELECT id FROM report_go_view_project WHERE deleted = 1 AND update_time < #{expiredBefore}")
    List<Long> selectExpiredIds(@Param("expiredBefore") LocalDateTime expiredBefore);

}
