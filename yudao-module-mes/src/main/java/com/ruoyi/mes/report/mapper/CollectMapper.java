package com.ruoyi.mes.report.mapper;

import com.ruoyi.mes.report.domain.dto.CollectDTO;
import com.ruoyi.mes.report.domain.dto.CollectOtherDTO;
import com.ruoyi.mes.report.domain.po.Collect;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * Created by FanXY on 2024/9/12
 */
public interface CollectMapper {

    List<Collect> listCollect(Collect collect);

    Collect getCollect(@Param("id") Long id, @Param("tableName") String tableName);
    Collect getCollectByBarCode(@Param("barCode") Long barCode, @Param("tableName") String tableName);

    @Select("select mes_code as mesCode, update_time as updateTime, field_value as fieldValue from ${tableName} where field_id = 'A1'")
    List<CollectOtherDTO> listByA1(@Param("tableName") String tableName);

    @Select("select field_value as fieldValue from ${tableName} where field_id = 'A2'")
    List<CollectOtherDTO> listByA2(@Param("tableName") String tableName);

    int insertCollect(Collect collect);

    @Update("update mes_collect_base set work_status = #{workStatus} , remark = #{remark}, update_time = #{updateTime} where id = #{id}")
    int updateCollectBase(Collect collect);
    @Update("update mes_collect_other set field_value = #{fieldValue} , update_time = #{updateTime} where mes_id = #{id} and field_id = #{fieldId}")
    int updateCollectOther(CollectOtherDTO collectOther);
    @Update("update ${tableName} set work_status = #{workStatus} , remark = #{remark}, update_time = #{updateTime} where id = #{id}")
    int updateCollectBaseEntry(Collect collect);
    @Update("update ${tableName} set field_value = #{fieldValue} , update_time = #{updateTime} where mes_id = #{id} and field_id = #{fieldId}")
    int updateCollectOtherEntry(CollectOtherDTO collectOther);

    int deleteCollect(Collect collect);

}
