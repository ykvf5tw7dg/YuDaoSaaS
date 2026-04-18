package com.jyc.module.recruit.service;

/**
 * 简历水印服务接口
 */
public interface ResumeWatermarkService {

    /**
     * 为PDF添加水印
     * @param pdfBytes PDF文件字节
     * @return 带水印的PDF字节
     */
    byte[] addWatermark(byte[] pdfBytes);
}