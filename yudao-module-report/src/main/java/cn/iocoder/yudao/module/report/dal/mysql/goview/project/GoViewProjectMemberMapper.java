package cn.iocoder.yudao.module.report.dal.mysql.goview.project;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.project.GoViewProjectMemberDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface GoViewProjectMemberMapper extends BaseMapperX<GoViewProjectMemberDO> {

    @Delete("DELETE FROM report_go_view_project_member WHERE id = #{id}")
    int deletePermanentlyById(@Param("id") Long id);

    @Delete("<script>DELETE FROM report_go_view_project_member WHERE project_id IN " +
            "<foreach collection='projectIds' item='projectId' open='(' separator=',' close=')'>#{projectId}</foreach></script>")
    int deletePermanentlyByProjectIds(@Param("projectIds") List<Long> projectIds);
}
