package cn.iocoder.yudao.module.report.dal.mysql.goview.component;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.component.GoViewComponentDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;
import java.time.LocalDateTime;

@Mapper
public interface GoViewComponentMapper extends BaseMapperX<GoViewComponentDO> {

    @Select("SELECT * FROM report_go_view_component WHERE workspace_id = #{workspaceId} AND deleted = 1 ORDER BY update_time DESC")
    List<GoViewComponentDO> selectDeletedList(@Param("workspaceId") Long workspaceId);

    @Update("<script>UPDATE report_go_view_component SET deleted = 0 WHERE id IN " +
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>#{id}</foreach></script>")
    void restoreByIds(@Param("ids") List<Long> ids);

    @Update("UPDATE report_go_view_component SET deleted = 1, update_time = #{deleteTime} WHERE id = #{id} AND deleted = 0")
    int softDeleteById(@Param("id") Long id, @Param("deleteTime") LocalDateTime deleteTime);

    @Delete("<script>DELETE FROM report_go_view_component WHERE id IN " +
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>#{id}</foreach></script>")
    void deletePermanentlyByIds(@Param("ids") List<Long> ids);

    @Delete("DELETE FROM report_go_view_component WHERE deleted = 1 AND update_time < #{expiredBefore}")
    int deleteExpired(@Param("expiredBefore") LocalDateTime expiredBefore);
}
