package com.ruoyi.mes.QRcode.service;


import java.util.List;
import java.util.Map;

import com.ruoyi.mes.QRcode.domain.MesQrcodeInfo;
import org.apache.ibatis.annotations.Param;

/**
 * 二维码Service接口
 *
 * @author ruoyi
 * @date 2024-12-06
 */
public interface IMesQrcodeInfoService
{
    /**
     * 查询二维码
     *
     * @param id 二维码主键
     * @return 二维码
     */
    public MesQrcodeInfo selectMesQrcodeInfoById(Long id);

    /**
     * 查询二维码列表
     *
     * @param mesQrcodeInfo 二维码
     * @return 二维码集合
     */
    public List<MesQrcodeInfo> selectMesQrcodeInfoList(MesQrcodeInfo mesQrcodeInfo);

    /**
     * 新增二维码
     *
     * @param mesQrcodeInfo 二维码
     * @return 结果
     */
    public int insertMesQrcodeInfo(MesQrcodeInfo mesQrcodeInfo);

    /**
     * 修改二维码
     *
     * @param mesQrcodeInfo 二维码
     * @return 结果
     */
    public int updateMesQrcodeInfo(MesQrcodeInfo mesQrcodeInfo);

    /**
     * 批量删除二维码
     *
     * @param ids 需要删除的二维码主键集合
     * @return 结果
     */
    public int deleteMesQrcodeInfoByIds(String ids);

    /**
     * 删除二维码信息
     *
     * @param id 二维码主键
     * @return 结果
     */
    public int deleteMesQrcodeInfoById(Long id);

    /**
     * 通过一维码查询气瓶详情
     */
    Map<String, Object> selectDetailsByCode(@Param("code") String code);

    /**
     *  获取最大编号
     */
    String getMaxNum(String codeHeader);
}
