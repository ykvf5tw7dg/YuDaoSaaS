package com.ruoyi.mes.QRcode.service;


import java.util.List;

import com.ruoyi.mes.QRcode.domain.MesQrcode;

/**
 * 二维码Service接口
 *
 * @author ruoyi
 * @date 2024-12-05
 */
public interface IMesQrcodeService
{
    /**
     * 查询二维码
     *
     * @param id 二维码主键
     * @return 二维码
     */
    public MesQrcode selectMesQrcodeById(Long id);
    public List<MesQrcode> selectMesQrcodeByCode(String code);

    /**
     * 查询二维码列表
     *
     * @param mesQrcode 二维码
     * @return 二维码集合
     */
    public List<MesQrcode> selectMesQrcodeList(MesQrcode mesQrcode);

    /**
     * 新增二维码
     *
     * @param mesQrcode 二维码
     * @return 结果
     */
    public int insertMesQrcode(MesQrcode mesQrcode);

    int exportPdf(Long id);

    /**
     * 修改二维码
     *
     * @param mesQrcode 二维码
     * @return 结果
     */
    public int updateMesQrcode(MesQrcode mesQrcode);

    /**
     * 批量删除二维码
     *
     * @param ids 需要删除的二维码主键集合
     * @return 结果
     */
    public int deleteMesQrcodeByIds(String ids);

    /**
     * 删除二维码信息
     *
     * @param id 二维码主键
     * @return 结果
     */
    public int deleteMesQrcodeById(Long id);
}
