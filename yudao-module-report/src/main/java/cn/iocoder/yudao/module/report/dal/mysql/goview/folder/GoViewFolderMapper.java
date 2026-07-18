package cn.iocoder.yudao.module.report.dal.mysql.goview.folder;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.folder.GoViewFolderDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;
import java.time.LocalDateTime;

@Mapper
public interface GoViewFolderMapper extends BaseMapperX<GoViewFolderDO> {

    @Select("SELECT f.*, " +
            "((SELECT COUNT(*) FROM report_go_view_project p " +
            "  WHERE p.folder_id = f.id AND p.deleted = 0) + " +
            " (SELECT COUNT(*) FROM report_go_view_folder c " +
            "  WHERE c.parent_id = f.id AND c.deleted = 0)) AS item_count " +
            "FROM report_go_view_folder f " +
            "WHERE f.workspace_id = #{workspaceId} AND f.parent_id = #{parentId} AND f.deleted = 0 " +
            "ORDER BY f.sort ASC, f.update_time DESC")
    List<GoViewFolderDO> selectListWithItemCount(@Param("workspaceId") Long workspaceId,
                                                 @Param("parentId") Long parentId);

    @Select("SELECT * FROM report_go_view_folder WHERE workspace_id = #{workspaceId} AND deleted = 1 ORDER BY update_time DESC")
    List<GoViewFolderDO> selectDeletedList(@Param("workspaceId") Long workspaceId);

    @Update("<script>UPDATE report_go_view_folder SET deleted = 0 WHERE id IN " +
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>#{id}</foreach></script>")
    void restoreByIds(@Param("ids") List<Long> ids);

    @Update("UPDATE report_go_view_folder SET deleted = 1, update_time = #{deleteTime} WHERE id = #{id} AND deleted = 0")
    int softDeleteById(@Param("id") Long id, @Param("deleteTime") LocalDateTime deleteTime);

    @Delete("<script>DELETE FROM report_go_view_folder WHERE id IN " +
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>#{id}</foreach></script>")
    void deletePermanentlyByIds(@Param("ids") List<Long> ids);

    @Delete("DELETE FROM report_go_view_folder WHERE deleted = 1 AND update_time < #{expiredBefore}")
    int deleteExpired(@Param("expiredBefore") LocalDateTime expiredBefore);
}
