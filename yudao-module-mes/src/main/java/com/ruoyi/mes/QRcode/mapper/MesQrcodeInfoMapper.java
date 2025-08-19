package com.ruoyi.mes.QRcode.mapper;


import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import com.ruoyi.mes.QRcode.domain.MesQrcode;
import com.ruoyi.mes.QRcode.domain.MesQrcodeInfo;
import org.apache.ibatis.annotations.Param;

/**
 * 二维码Mapper接口
 *
 * @author ruoyi
 * @date 2024-12-06
 */
public interface MesQrcodeInfoMapper
{
    /**
     * 查询二维码
     *
     * @param id 二维码主键
     * @return 二维码
     */
    public MesQrcodeInfo selectMesQrcodeInfoById(Long id);
    public MesQrcodeInfo selectMesQrcodeInfoByProductId(String productId);
    public List<MesQrcodeInfo> selectMesQrcodeInfoByQrcode(String qrcode);
    public List<MesQrcodeInfo> selectMesQrcodeInfoByCode(String code);

    MesQrcodeInfo getMesQrcodeInfoMax(@Param("code") String code);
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

    void batchMesQrCodeInfo(List<MesQrcodeInfo> mesQrcodeInfos);

    /**
     * 修改二维码
     *
     * @param mesQrcodeInfo 二维码
     * @return 结果
     */
    public int updateMesQrcodeInfo(MesQrcodeInfo mesQrcodeInfo);

    List<MesQrcodeInfo> listInfoByQrId(@Param("qrId") Long qrId);
    /**
     * 删除二维码
     *
     * @param id 二维码主键
     * @return 结果
     */
    public int deleteMesQrcodeInfoById(Long id);

    /**
     * 批量删除二维码
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMesQrcodeInfoByIds(String[] ids);

    /**
     * 通过一维码查询气瓶相关信息参数
     */
    Map<String, Object> selectDetailsByCode(@Param("code") String code);
}
