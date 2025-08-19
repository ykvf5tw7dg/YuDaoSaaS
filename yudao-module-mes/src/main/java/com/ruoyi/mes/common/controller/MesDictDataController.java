package com.ruoyi.mes.common.controller;

import java.util.List;
import java.util.Map;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.framework.web.service.DictService;
import com.ruoyi.mes.common.domain.SelectData;
import com.ruoyi.mes.common.service.MesDictDataService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import com.ruoyi.common.utils.StringUtils;

/**
 * 通用请求处理
 *
 * @author ruoyi
 */
@Controller
public class MesDictDataController extends BaseController
{
    private static final Logger log = LoggerFactory.getLogger(MesDictDataController.class);

    @Autowired
    private MesDictDataService mesDictDataService;
    @Autowired
    private DictService dictService;
    /**
     * 本地资源通用下载
     */
    @GetMapping("/common/selectDict4Type")
    public String selectDict4Type() {
        return "common/selectDict4Type";
    }
    /**
     * 本地资源通用下载
     */
    @PostMapping("/common/dict/getDictData")
    @ResponseBody
    public TableDataInfo getDictData(@RequestBody SelectData selectData) {
        String type = selectData.getDictType();
        String where = selectData.getWhere();
        if(StringUtils.isNotEmpty(type)){
            TableDataInfo rspData = new TableDataInfo();
            if (StringUtils.isEmpty(where)){
                rspData.setRows(dictService.getType(type));
            }else {
                rspData.setRows(dictService.getType(type,where));
            }
            rspData.setTotal(0);
            rspData.setCode(0);
            return rspData;
        }else{
            String[] arrFields=selectData.getFields().split(",");
            String fields="";
            for(String field:arrFields){
                fields+=","+field + " as \"" +field+"\"";
            }
            if(selectData.getLimit()>0) {
                startPage();
            }
            Object[] objects=new Object[4];
            objects[0]=fields.substring(1);
            objects[1]=selectData.getTableName();
            objects[2]="";
            objects[3]="";
            if(StringUtils.isNotEmpty(where)) {
                objects[2] = " where " + where;
            }
            if(StringUtils.isNotEmpty(selectData.getOrderBy())){
                objects[3] = " order by "+selectData.getOrderBy();
            }
            List<Map<String,Object>> list = mesDictDataService.selectDictDataList(String.format("select %s from %s %s %s",objects));
            return getDataTable(list);
        }
    }
}
