package cn.iocoder.yudao.framework.excel.core.util;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.ReflectUtil;
import cn.iocoder.yudao.framework.common.exception.CustomException;
import cn.iocoder.yudao.framework.excel.core.function.IEasyExcelExportServer;
import cn.iocoder.yudao.framework.excel.core.function.IEasyExcelImportServer;
import cn.iocoder.yudao.framework.excel.core.handler.AbstractEasyExcelImportValidHandler;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.read.listener.ReadListener;
import com.alibaba.excel.support.ExcelTypeEnum;
import com.alibaba.excel.util.ListUtils;
import com.alibaba.excel.write.handler.WriteHandler;
import com.alibaba.excel.write.metadata.WriteSheet;
import jakarta.servlet.http.HttpServletResponse;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.multipart.MultipartFile;

import cn.iocoder.yudao.framework.common.util.servlet.ServletUtils;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @USER: LiLiang
 * @DATE: 2022/11/5 10:17
 * @DESCRIPTION: Excel大数据量处理工具类
 */
@Slf4j
public class EasyExcelUtil {

    private static final String LOCAL_PATH = System.getProperty("user.dir") + File.separator + "temp";

    /**
     * 每隔1000条存储数据库，然后清理list，方便内存回收
     */
    private static final int BATCH_COUNT = 1000;

    /**
     * 大数据量分页导出
     *
     * @param pageParams
     * @return
     */
    public static <T> void bigDataExport(IEasyExcelExportServer excelExportServer, Class<T> cls, Object pageParams, String fileName, long total, int thresholdValue, List<String> ignoreColumns) {
        File file = new File(LOCAL_PATH);
        if (!file.exists()) {
            file.mkdir();
        }

        long st = System.currentTimeMillis();
        String filePath = LOCAL_PATH + File.separator + fileName + st + ".xlsx";
        String path = null;
        thresholdValue = Optional.ofNullable(thresholdValue).orElse(10000);
        ExcelWriter excelWriter = null;
        try {
            long st1 = System.currentTimeMillis();
            excelWriter = EasyExcel.write(filePath, cls).excludeColumnFieldNames(ignoreColumns).build();
            WriteSheet writeSheet = EasyExcel.writerSheet(fileName).build();
            // 避免内存溢出，大于1万条数据采用分页分批导出，底层workbook会随时往磁盘写入数据，内存中始终保持恒定数据量
            for (int pageNum = 1; pageNum <= total / thresholdValue + (total % thresholdValue > 0 ? 1 : 0); pageNum++) {
                List list = excelExportServer.selectForExcelExport(pageParams, pageNum);
                excelWriter.write(list, writeSheet);
                log.info(fileName + "分批导出当前次数{} " + pageNum + "次");
            }
            // 调用此方法后后续才能读取文件，并在线程结束后自动关闭流
            excelWriter.finish();
            log.info("导出excel耗时:{}ms", System.currentTimeMillis() - st1);
            HttpServletResponse response = ServletUtils.getResponse();
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            FileUtil.writeToStream(filePath, response.getOutputStream());
        } catch (Exception e) {
            log.error(fileName + "导出失败，失败原因：{}", e);
        } finally {
            // 删除临时文件
            FileUtil.del(filePath);
        }
    }


    /**
     * @param multipartFile      导入文件
     * @param excelImportServer  导入服务实现
     * @param importValidHandler 导入校验器
     * @param businessName       业务名称
     * @param cls                实体类型
     * @param onlyCodeFun        去重字段
     * @param remarkFiledName    错误备注字段
     * @return
     * @throws IOException
     */
    public static <T, R> void bigDataImport(MultipartFile multipartFile, IEasyExcelImportServer<T, R> excelImportServer, AbstractEasyExcelImportValidHandler importValidHandler, String businessName, Class<T> cls, Function<T, R> onlyCodeFun, String remarkFiledName) throws IOException {

        try {
            EasyExcel.read(multipartFile.getInputStream(),
                    cls,
                    new ReadListener<T>() {
                        // 缓存的数据
                        private List<T> cachedDataList = ListUtils.newArrayListWithExpectedSize(BATCH_COUNT);

                        // 初始化变量
                        Long st = System.currentTimeMillis();
                        File file = new File(LOCAL_PATH);

                        {
                            if (!file.exists()) {
                                file.mkdir();
                            }
                        }

                        final String fileName = businessName + "校验失败";
                        final String filePath = LOCAL_PATH + File.separator + fileName + st + ".xlsx";
                        final WriteSheet writeSheet = EasyExcel.writerSheet(fileName).build();
                        ExcelWriter excelWriter = EasyExcel.write(filePath, cls).build();
                        Map<Integer, String> sortedMap = new TreeMap();
                        Integer successRowNum = 0;
                        Integer failRowNum = 0;
                        Integer currentNum = 0;

                        @SneakyThrows
                        @Override
                        public void invoke(T t, AnalysisContext analysisContext) {
                            try {
                                // 导入自定义校验
                                importValidHandler.valid(t);
                            } catch (CustomException e) {
                                // 获取当前行号
                                Integer rowIndex = analysisContext.readRowHolder().getRowIndex();
                                // 设置行号和导入校验提示的映射
                                sortedMap.put(rowIndex, e.getMessage());
                            }

                            cachedDataList.add(t);
                            currentNum = analysisContext.readRowHolder().getRowIndex();

                            // 达到BATCH_COUNT了，需要去存储一次数据库，防止数据几万条数据在内存，容易OOM
                            if (cachedDataList.size() >= BATCH_COUNT) {
                                ExcelIOResultVo excelIoResultVo = importExecutor(cachedDataList, onlyCodeFun, excelImportServer, sortedMap, remarkFiledName
                                        , currentNum, successRowNum, failRowNum, excelWriter, writeSheet);

                                // 异步保存导入结果，通常保存到redis中
                                excelImportServer.syncSaveSchedule(excelIoResultVo);
                            }
                        }

                        @Override
                        public void doAfterAllAnalysed(AnalysisContext analysisContext) {

                            ExcelIOResultVo resultVo = importExecutor(cachedDataList, onlyCodeFun, excelImportServer, sortedMap, remarkFiledName
                                    , currentNum, successRowNum, failRowNum, excelWriter, writeSheet);

                            // 关闭校验文件写出流
                            excelWriter.finish();

                            String uploadPath = null;
                            // 保存导入结果，通常保存到redis中
                            resultVo.setFilePath(uploadPath);
                            resultVo.setEnd(true);
                            excelImportServer.syncSaveSchedule(resultVo);
                        }
                    }).doReadAll();
        } catch (Exception e) {
            log.error(businessName + "解析异常{}", e);
            throw e;
        }
    }


    /**
     * 校验、保存进度、持久化数据、导出错误文件
     *
     * @param cachedDataList
     * @param onlyCodeFun
     * @param excelImportServer
     * @param sortedMap
     * @param remarkFiledName
     * @param successRowNum
     * @param failRowNum
     * @param excelWriter
     * @param writeSheet
     */
    private static <T, R> ExcelIOResultVo importExecutor(List<T> cachedDataList, Function<T, R> onlyCodeFun, IEasyExcelImportServer excelImportServer, Map<Integer, String> sortedMap, String remarkFiledName, Integer currentNum, Integer successRowNum, Integer failRowNum, ExcelWriter excelWriter, WriteSheet writeSheet) {
        // 二次校验，批量去重
        List<R> onlyCodes = cachedDataList.stream().map(onlyCodeFun).collect(Collectors.toList());
        // 数据库中存在的数据
        List<R> onlyCodeList = Optional.ofNullable(excelImportServer.batchCheckByOnlyCode(onlyCodes)).orElse(new ArrayList<R>());
        Map<R, T> groupMap = cachedDataList.stream().collect(Collectors
                .groupingBy(onlyCodeFun, Collectors.collectingAndThen(Collectors.toList(), value -> value.get(0))));

        List<T> validErrorList = new ArrayList<>();
        // 设置校验失败列提示
        for (int i = 0; i < cachedDataList.size(); i++) {
            if (sortedMap.containsKey(i + 1)) {
                T var = cachedDataList.get(i);
                ReflectUtil.setFieldValue(var, remarkFiledName, sortedMap.get(i + 1));
                validErrorList.add(var);
            }
        }

        // 设置重复数据列提示
        for (R onlyCode : onlyCodeList) {
            int index = onlyCodes.indexOf(onlyCode);
            String value = sortedMap.get(index + 1);
            // 校验不通过列数据不重复设置提示
            if (value == null) {
                T var = groupMap.get(onlyCode);
                ReflectUtil.setFieldValue(var, remarkFiledName, "数据重复");
                validErrorList.add(var);
            }
        }

        // 剔除校验不通过的数据
        cachedDataList.removeAll(validErrorList);

        if (CollectionUtil.isNotEmpty(validErrorList)) {
            failRowNum += validErrorList.size();
            // 写出错误校验文件
            excelWriter.write(validErrorList, writeSheet);
        }

        // 批量入库
        if (CollectionUtil.isNotEmpty(cachedDataList)) {
            excelImportServer.importBatchSave(cachedDataList);
        }
        successRowNum += cachedDataList.size();

        // 异步保存导入结果，通常保存到redis中
        ExcelIOResultVo excelIoResultVo = new ExcelIOResultVo();
        excelIoResultVo.setTotal(currentNum);
        excelIoResultVo.setSheduleNum(currentNum);
        excelIoResultVo.setSuccessNum(successRowNum);
        excelIoResultVo.setFailNum(failRowNum);
        excelIoResultVo.setEnd(false);

        // 处理完成清理 list
        cachedDataList = ListUtils.newArrayListWithExpectedSize(BATCH_COUNT);
        return excelIoResultVo;
    }

    public static void write(HttpServletResponse response, Class<?> headClazz, List<?> data,
                             WriteHandler writeHandler, String sheetName, String fileName) throws Exception {

        EasyExcel.write(getOutputStream(fileName, response), headClazz)
                .excelType(ExcelTypeEnum.XLSX)
                .registerWriteHandler(writeHandler)
                .sheet(sheetName)
                .doWrite(data);
    }

    private static OutputStream getOutputStream(String fileName, HttpServletResponse response) throws Exception {
        try {
            fileName = URLEncoder.encode(fileName, "UTF-8");
            response.setContentType("application/vnd.ms-excel");
            response.setCharacterEncoding("utf8");
            response.setHeader("Content-Disposition", "attachment; filename=" + fileName + ".xlsx");
            response.setHeader("Pragma", "public");
            response.setHeader("Cache-Control", "no-store");
            response.addHeader("Cache-Control", "max-age=0");
            return response.getOutputStream();
        } catch (IOException var3) {
            resetResponse(response, var3);
            return null;
        }
    }

    private static void resetResponse(HttpServletResponse response, Exception e) {
        response.reset();
        response.setContentType("application/json");
        response.setCharacterEncoding("utf-8");
        throw new RuntimeException("导出Excel异常:", e);
    }

}
