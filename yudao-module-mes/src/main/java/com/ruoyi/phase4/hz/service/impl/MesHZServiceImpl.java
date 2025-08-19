package com.ruoyi.phase4.hz.service.impl;

import cn.hutool.core.date.DateUtil;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DictUtils;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.mes.equipment.domain.Equipment;
import com.ruoyi.phase4.hz.domain.MesHZ;
import com.ruoyi.phase4.hz.domain.MesHZEntry;
import com.ruoyi.phase4.hz.mapper.MesHZEntryMapper;
import com.ruoyi.phase4.hz.mapper.MesHZMapper;
import com.ruoyi.phase4.hz.service.MesHZEntryService;
import com.ruoyi.phase4.hz.service.MesHZService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class MesHZServiceImpl implements MesHZService {

    @Autowired
    private MesHZMapper mesHZMapper;
    @Autowired
    private MesHZEntryMapper mesHZEntryMapper;
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public MesHZ getById(Long id) {
        return mesHZMapper.selectById(id);
    }

    @Override
    public List<MesHZ> getAll() {
        return mesHZMapper.selectAll();
    }

    @Override
    public List<MesHZ> getByCondition(MesHZ mesHZ) {
        return mesHZMapper.selectByCondition(mesHZ);
    }

    @Override
    public boolean save(MesHZ mesHZ) {
        // 设置创建时间和创建人
        mesHZ.setCreateTime(new Date());
        // 实际应用中应该从当前登录用户获取
        mesHZ.setCreateBy(ShiroUtils.getLoginName());
        return mesHZMapper.insert(mesHZ) > 0;
    }

    @Override
    public boolean update(MesHZ mesHZ) {
        // 设置更新时间和更新人
        mesHZ.setUpdateTime(new Date());
        // 实际应用中应该从当前登录用户获取
        mesHZ.setUpdateBy(ShiroUtils.getLoginName());
        return mesHZMapper.update(mesHZ) > 0;
    }

    @Override
    public boolean removeById(Long id) {
        return mesHZMapper.deleteById(id) > 0;
    }

    @Override
    public boolean removeBatch(List<Long> ids) {
        return mesHZMapper.deleteBatch(ids) > 0;
    }

    /**
     * 导入用户数据
     *
     * @param userList 用户数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    @Override
    public String importData(List<MesHZ> userList, Boolean isUpdateSupport, String operName)
    {
        if (StringUtils.isNull(userList) || userList.size() == 0)
        {
            throw new ServiceException("导入数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        String tableName = "mes_hz_" + DateUtil.thisYear()+String.format("%02d", DateUtil.thisMonth() + 1);
        for (MesHZ hz : userList)
        {
            try
            {
                hz.setCreateBy(operName);
                hz.setTableName(tableName);
                hz.setStatus("0");
                this.save(hz);
                Long pid = hz.getId();
                Integer startSort = hz.getStartSort();
                Integer endSort = hz.getEndSort();
                List<MesHZEntry> entryList = new ArrayList<>();
                for (int i = startSort; i <= endSort; i++) {
                    MesHZEntry entry = new MesHZEntry();
                    entry.setPid(pid);
                    entry.setSort(i);
                    entryList.add(entry);
                }
                mesHZEntryMapper.batchInsert(entryList, tableName);
                successNum++;
                successMsg.append("<br/>" + successNum + "、数据 " + hz.getItemName() + " 导入成功");
            }
            catch (Exception e)
            {
                failureNum++;
                String msg = "<br/>" + failureNum + "、数据 " + hz.getItemName() + " 导入失败：";
                failureMsg.append(msg + e.getMessage());
            }
        }
        if (failureNum > 0)
        {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
            throw new ServiceException(failureMsg.toString());
        }
        else
        {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }


    /**
     * 导出数据（使用若依ExcelUtils）
     */
    @Override
    public void exportData(HttpServletResponse response, MesHZ mesHZ) {
        // 查询需要导出的数据
        List<MesHZ> list = getByCondition(mesHZ);

        // 使用若依的ExcelUtil进行导出
        ExcelUtil<MesHZ> util = new ExcelUtil<>(MesHZ.class);
        util.exportExcel(response, list, "MesHZ数据");
    }

}
