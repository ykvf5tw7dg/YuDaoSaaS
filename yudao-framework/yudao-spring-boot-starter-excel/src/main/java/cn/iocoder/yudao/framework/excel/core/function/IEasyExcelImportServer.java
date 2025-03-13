package cn.iocoder.yudao.framework.excel.core.function;


import cn.iocoder.yudao.framework.excel.core.util.ExcelIOResultVo;

import java.util.List;

/**
 * @USER: LiLiang
 * @DATE: 2022/11/5 10:17
 * @DESCRIPTION: EasyExcel大数据量分批导入实现接口
 */
public interface IEasyExcelImportServer <T,R>{
    /**
     * 批量数据库校验去重查询，in一次控制在1000条数据
     * @param onlyCode
     * @return
     */
    List<R> batchCheckByOnlyCode(List<R> onlyCode);

    /**
     * 批量持久化导入数据
     * @param list
     */
    void importBatchSave(List<T> list);

    void syncSaveSchedule(ExcelIOResultVo excelIoResultVo);
}
