package cn.iocoder.yudao.framework.excel.core.function;

import java.util.List;

/**
 * @USER: LiLiang
 * @DATE: 2022/11/5 10:17
 * @DESCRIPTION: EasyExcel大数据量分页导出实现接口
 */
public interface IEasyExcelExportServer {
    List selectForExcelExport (Object param, int pageNum);
}
