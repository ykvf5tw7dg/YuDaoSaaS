package com.ruoyi.mes.common.rest;

import com.ruoyi.system.domain.SysNotice;
import com.ruoyi.system.service.ISysNoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/rest/app/notice")
public class NoticeRest {

    @Autowired
    private ISysNoticeService sysNoticeService;


    @RequestMapping("/getNoticeList")
    public List<SysNotice> getNoticeList(){
        List<SysNotice> list = sysNoticeService.selectNoticeList(null);
        return list;
    }



    @RequestMapping("/doGetNoParam")
    public String doGetNoParam(){
        return "doGetNoParam...";
    }

}
