package cn.iocoder.yudao.module.system.dal.mysql.dict;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.system.controller.admin.dict.vo.data.DictDataPageReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.dict.DictDataDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.Collection;
import java.util.List;

@Mapper
public interface DictDataMapper extends BaseMapperX<DictDataDO> {

    String SELECT_COLUMNS = """
            d.dict_id AS id,
            d.sort,
            d.dict_name AS label,
            d.dict_code AS value,
            d.dict_type AS dictType,
            d.status,
            d.parent_id AS parentId,
            d.level,
            d.remark,
            d.ext_json AS extJson,
            d.create_time AS createTime,
            d.update_time AS updateTime,
            d.is_deleted AS deleted
            """;

    static Integer toDbStatus(Integer status) {
        if (status == null) {
            return null;
        }
        return status == 0 ? 1 : 0;
    }

    default PageResult<DictDataDO> selectPage(DictDataPageReqVO reqVO) {
        long total = selectDataCount(reqVO, toDbStatus(reqVO.getStatus()));
        if (total == 0) {
            return PageResult.empty();
        }
        Integer offset = reqVO.getPageSize() == -1 ? null : (reqVO.getPageNo() - 1) * reqVO.getPageSize();
        Integer limit = reqVO.getPageSize() == -1 ? null : reqVO.getPageSize();
        return new PageResult<>(selectDataPage(reqVO, toDbStatus(reqVO.getStatus()), offset, limit), total);
    }

    default List<DictDataDO> selectListByStatusAndDictType(Integer status, String dictType) {
        return selectListByDbStatusAndDictType(toDbStatus(status), dictType);
    }

    @Select("""
            <script>
            SELECT
            """ + SELECT_COLUMNS + """
            FROM sys_dictionary d
            WHERE d.is_deleted = 0
              AND (
                d.parent_id &gt; 0
                OR NOT EXISTS (
                  SELECT 1
                  FROM sys_dictionary child
                  WHERE child.is_deleted = 0
                    AND child.dict_type = d.dict_type
                    AND child.parent_id = d.dict_id
                )
              )
            <if test="reqVO.label != null and reqVO.label != ''">
              AND d.dict_name LIKE CONCAT('%', #{reqVO.label}, '%')
            </if>
            <if test="reqVO.dictType != null and reqVO.dictType != ''">
              AND d.dict_type = #{reqVO.dictType}
            </if>
            <if test="status != null">
              AND d.status = #{status}
            </if>
            ORDER BY d.dict_type DESC, d.sort DESC, d.dict_id DESC
            <if test="offset != null and limit != null">
              LIMIT #{offset}, #{limit}
            </if>
            </script>
            """)
    List<DictDataDO> selectDataPage(@Param("reqVO") DictDataPageReqVO reqVO,
                                    @Param("status") Integer status,
                                    @Param("offset") Integer offset,
                                    @Param("limit") Integer limit);

    @Select("""
            <script>
            SELECT COUNT(*)
            FROM sys_dictionary d
            WHERE d.is_deleted = 0
              AND (
                d.parent_id &gt; 0
                OR NOT EXISTS (
                  SELECT 1
                  FROM sys_dictionary child
                  WHERE child.is_deleted = 0
                    AND child.dict_type = d.dict_type
                    AND child.parent_id = d.dict_id
                )
              )
            <if test="reqVO.label != null and reqVO.label != ''">
              AND d.dict_name LIKE CONCAT('%', #{reqVO.label}, '%')
            </if>
            <if test="reqVO.dictType != null and reqVO.dictType != ''">
              AND d.dict_type = #{reqVO.dictType}
            </if>
            <if test="status != null">
              AND d.status = #{status}
            </if>
            </script>
            """)
    long selectDataCount(@Param("reqVO") DictDataPageReqVO reqVO, @Param("status") Integer status);

    @Select("""
            SELECT
            """ + SELECT_COLUMNS + """
            FROM sys_dictionary d
            WHERE d.is_deleted = 0
              AND d.dict_type = #{dictType}
              AND d.dict_code = #{value}
              AND (
                d.parent_id > 0
                OR NOT EXISTS (
                  SELECT 1
                  FROM sys_dictionary child
                  WHERE child.is_deleted = 0
                    AND child.dict_type = d.dict_type
                    AND child.parent_id = d.dict_id
                )
              )
            LIMIT 1
            """)
    DictDataDO selectByDictTypeAndValue(@Param("dictType") String dictType, @Param("value") String value);

    @Select("""
            SELECT
            """ + SELECT_COLUMNS + """
            FROM sys_dictionary d
            WHERE d.is_deleted = 0
              AND d.dict_type = #{dictType}
              AND d.dict_name = #{label}
              AND (
                d.parent_id > 0
                OR NOT EXISTS (
                  SELECT 1
                  FROM sys_dictionary child
                  WHERE child.is_deleted = 0
                    AND child.dict_type = d.dict_type
                    AND child.parent_id = d.dict_id
                )
              )
            LIMIT 1
            """)
    DictDataDO selectByDictTypeAndLabel(@Param("dictType") String dictType, @Param("label") String label);

    @Select("""
            <script>
            SELECT
            """ + SELECT_COLUMNS + """
            FROM sys_dictionary d
            WHERE d.is_deleted = 0
              AND d.dict_type = #{dictType}
              AND d.dict_code IN
              <foreach collection="values" item="value" open="(" separator="," close=")">
                #{value}
              </foreach>
              AND (
                d.parent_id &gt; 0
                OR NOT EXISTS (
                  SELECT 1
                  FROM sys_dictionary child
                  WHERE child.is_deleted = 0
                    AND child.dict_type = d.dict_type
                    AND child.parent_id = d.dict_id
                )
              )
            </script>
            """)
    List<DictDataDO> selectByDictTypeAndValues(@Param("dictType") String dictType,
                                               @Param("values") Collection<String> values);

    @Select("""
            SELECT COUNT(*)
            FROM sys_dictionary d
            WHERE d.is_deleted = 0
              AND d.dict_type = #{dictType}
              AND (
                d.parent_id > 0
                OR NOT EXISTS (
                  SELECT 1
                  FROM sys_dictionary child
                  WHERE child.is_deleted = 0
                    AND child.dict_type = d.dict_type
                    AND child.parent_id = d.dict_id
                )
              )
            """)
    long selectCountByDictType(String dictType);

    @Select("""
            <script>
            SELECT
            """ + SELECT_COLUMNS + """
            FROM sys_dictionary d
            WHERE d.is_deleted = 0
              AND (
                d.parent_id &gt; 0
                OR NOT EXISTS (
                  SELECT 1
                  FROM sys_dictionary child
                  WHERE child.is_deleted = 0
                    AND child.dict_type = d.dict_type
                    AND child.parent_id = d.dict_id
                )
              )
            <if test="status != null">
              AND d.status = #{status}
            </if>
            <if test="dictType != null and dictType != ''">
              AND d.dict_type = #{dictType}
            </if>
            ORDER BY d.dict_type ASC, d.sort ASC, d.dict_id ASC
            </script>
            """)
    List<DictDataDO> selectListByDbStatusAndDictType(@Param("status") Integer status,
                                                     @Param("dictType") String dictType);

}
