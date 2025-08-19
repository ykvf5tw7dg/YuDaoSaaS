package com.ruoyi.phase4.hz.service;

import com.ruoyi.mes.equipment.domain.Equipment;
import com.ruoyi.phase4.hz.domain.MesHZ;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public interface MesHZService {

    /**
     * 根据ID查询
     */
    MesHZ getById(Long id);

    /**
     * 查询所有
     */
    List<MesHZ> getAll();

    /**
     * 条件查询
     */
    List<MesHZ> getByCondition(MesHZ mesHZ);

    /**
     * 新增
     */
    boolean save(MesHZ mesHZ);

    /**
     * 更新
     */
    boolean update(MesHZ mesHZ);

    /**
     * 根据ID删除
     */
    boolean removeById(Long id);

    /**
     * 批量删除
     */
    boolean removeBatch(List<Long> ids);

    /**
     * 导入用户数据
     *
     * @param userList 用户数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    String importData(List<MesHZ> userList, Boolean isUpdateSupport, String operName);

    /**
     * 导出数据
     */
    void exportData(HttpServletResponse response, MesHZ mesHZ) throws IOException;

}
