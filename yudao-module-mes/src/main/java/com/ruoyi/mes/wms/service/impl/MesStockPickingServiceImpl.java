package com.ruoyi.mes.wms.service.impl;

import com.alibaba.fastjson.JSON;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.wms.domain.MesStockOutMaterial;
import com.ruoyi.mes.wms.domain.MesStockPicking;
import com.ruoyi.mes.wms.domain.MesStockPickingMaterial;
import com.ruoyi.mes.wms.mapper.MesStockPickingMapper;
import com.ruoyi.mes.wms.mapper.MesStockPickingMaterialMapper;
import com.ruoyi.mes.wms.service.IMesStockPickingMaterialService;
import com.ruoyi.mes.wms.service.IMesStockPickingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 设备台账表(MesStockPicking)表服务实现类
 *
 * @author 薛光泽
 * @since 2022-09-27 10:47:45
 */
@Service
public class MesStockPickingServiceImpl implements IMesStockPickingService {
    @Autowired
    private MesStockPickingMapper mesStockPickingMapper;

    @Autowired
    private MesStockPickingMaterialMapper mesStockPickingMaterialMapper;

    @Autowired
    private IMesStockPickingMaterialService mesStockPickingMaterialService;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public MesStockPicking selectById(Long id) {
        return mesStockPickingMapper.selectById(id);
    }

    @Override
    public MesStockPicking selectByStockOutId(Long id) {
        return mesStockPickingMapper.selectByStockOutId(id);
    }

    /**
     * 查询列表
     *
     * @param mesStockPicking 筛选条件
     * @return 查询结果
     */
    @Override
    public List<MesStockPicking> selectList(MesStockPicking mesStockPicking) {
        return mesStockPickingMapper.selectList(mesStockPicking);
    }

    /**
     * 新增数据
     *
     * @param mesStockPicking 实例对象
     * @return 影响行数
     */
    @Override
    public int insert(MesStockPicking mesStockPicking) {
        mesStockPicking.setCreateTime(DateUtils.getNowDate());
        return mesStockPickingMapper.insert(mesStockPicking);
    }

    /**
     * 修改数据
     *
     * @param mesStockPicking 实例对象
     * @return 影响行数
     */
    @Override
    public int update(MesStockPicking mesStockPicking) {
        mesStockPicking.setUpdateTime(DateUtils.getNowDate());
        //自动计算编号
        String datetime = DateUtils.dateTime();
        String maxNo = mesStockPickingMaterialMapper.getMaxNo(datetime);
        Integer newNo;
        if(maxNo!=null & !"".equals(maxNo)){
            newNo = Integer.parseInt(maxNo)+1;
        }else{
            newNo = 1;
        }
        String no = getCodeOfSix(datetime,newNo);

        //处理物料明细
        List<MesStockPickingMaterial> list = JSON.parseArray(mesStockPicking.getMaterialList(),MesStockPickingMaterial.class);
        if(list!=null){
            for (int i = 0; i < list.size(); i++) {
                MesStockPickingMaterial mesStockPickingMaterial = list.get(i);
                if(mesStockPickingMaterial.getId()!=null){
                    if(mesStockPickingMaterial.getUserName()==null ||"".equals(mesStockPickingMaterial.getUserName())){
                        mesStockPickingMaterial.setUserName(mesStockPicking.getUserName());
                        mesStockPickingMaterial.setUserNameCode(mesStockPicking.getUserNameCode());
                    }
                    //生成拣货任务号
                    if(mesStockPickingMaterial.getStockPickingTaskNo()==null || "".equals(mesStockPickingMaterial.getStockPickingTaskNo())){
                        mesStockPickingMaterial.setStockPickingTaskNo(no);
                        newNo++;
                        no = getCodeOfSix(datetime,newNo);
                    }
                    //更新
                    mesStockPickingMaterialService.update(mesStockPickingMaterial);
                }
            }
        }
        if("0".equals(mesStockPicking.getStockPickingStatus()) && !"".equals(mesStockPicking.getUserName())){
            mesStockPicking.setStockPickingStatus("1");
        }
        return mesStockPickingMapper.update(mesStockPicking);
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    @Override
    public int deleteById(Long id) {
        return mesStockPickingMapper.deleteById(id);
    }
    
     /**
     * 通过主键删除数据
     *
     * @param ids 主键
     * @return 影响行数
     */
    @Override
    public int deleteByIds(String ids) {
        return mesStockPickingMapper.deleteByIds(Convert.toStrArray(ids));
    }
    
    @Override
    public String importData(List<MesStockPicking> list, Boolean isUpdateSupport, String operName)
    {
        return "";
    }

    @Override
    public String getMaxNo(String datetime) {
        return mesStockPickingMapper.getMaxNo(datetime);
    }

    /**
     * 将数值拼接成对应的位数
     * @param prefix  前缀："LSH"+yyyyMMdd
     * @param nowNum  当前要生成的数字
     * @return 拼接好的流水号
     */
    public static String getCodeOfSix(String prefix,int nowNum ) {
        //需要返回的code
        StringBuilder codeSb = new StringBuilder();
        //需要拼接的数字
        StringBuilder numSb = new StringBuilder();
        //封装的数字对象，里面 value 加了 volatile关键字，保证了线程安全
        AtomicInteger count = new AtomicInteger(nowNum);

        //将数值补足为3位字符串
        if (count.get() < 10) {
            numSb.append("00").append(count.get());
        } else if(count.get() < 100){
            numSb.append("0").append(count.get());
        }else if (count.get() >= 100) {
            numSb.append(count.get());
        }

        //先拼接前缀
        codeSb.append(prefix);
        //再拼接数字
        codeSb.append(numSb);
        return codeSb.toString();
    }
}
