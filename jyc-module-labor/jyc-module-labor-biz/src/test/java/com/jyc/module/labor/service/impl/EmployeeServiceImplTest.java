package com.jyc.module.labor.service.impl;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.alibaba.excel.read.listener.PageReadListener;
import com.alibaba.excel.read.listener.ReadListener;
import com.jyc.module.labor.controller.admin.dto.excel.EmployeeImportDTO;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.List;
import java.util.Map;

class EmployeeServiceImplTest {

    @Test
    void test() {
        final String fileName = "/Users/liuqingen/Desktop/1.xlsx";
        EasyExcel.read(fileName, EmployeeImportDTO.class, new AnalysisEventListener<EmployeeImportDTO>() {
            @Override
            public void invoke(EmployeeImportDTO data, AnalysisContext context) {
                System.out.println("读取到对象: " + data);
            }

            @Override
            public void invokeHeadMap(Map<Integer, String> headMap, AnalysisContext context){
                headMap.forEach((k, v) -> {
                    System.out.println("列 " + k + " = [" + v + "]");
                    System.out.print("字符编码：");
                    for (char c : v.toCharArray()) {
                        System.out.print((int) c + " ");
                    }
                    System.out.println();
                });
            }

            @Override
            public void doAfterAllAnalysed(AnalysisContext context) {
                System.out.println("读取完成！");
            }
        }).sheet().headRowNumber(1).doRead();


        EasyExcel.read(fileName, new PageReadListener<Map<Integer,String>>(dataList -> {
            for (Map<Integer, String> row : dataList) {
                System.out.println("原始行数据：" + row);
            }
        })).sheet().doRead();
    }

    @AfterEach
    void tearDown() {
    }
}