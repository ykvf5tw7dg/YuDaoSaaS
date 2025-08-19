package com.ruoyi.mes.QRcode.mapper;



import com.ruoyi.mes.QRcode.domain.MesQrcode;

import java.util.List;

/**
 * 二维码Mapper接口
 *
 * @author ruoyi
 * @date 2024-12-05
 */
public interface MesQrcodeMapper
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
//    public MesQrcode selectMesQrcodeInfoByProductId(MesQrcode mesQrcode);

    /**
     * 修改二维码
     *
     * @param mesQrcode 二维码
     * @return 结果
     */
    public int updateMesQrcode(MesQrcode mesQrcode);

    /**
     * 删除二维码
     *
     * @param id 二维码主键
     * @return 结果
     */
    public int deleteMesQrcodeById(Long id);

    /**
     * 批量删除二维码
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMesQrcodeByIds(String[] ids);
}

