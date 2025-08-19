package com.ruoyi.mes.dbdetail.service.Impl;

import com.ruoyi.mes.dbdetail.domain.DbDetail;
import com.ruoyi.mes.dbdetail.mapper.DbDetailMapper;
import com.ruoyi.mes.dbdetail.service.IDbDetailService;
import com.ruoyi.mes.sales.mapper.SalesMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class DbDetailServiceImpl implements IDbDetailService {

    @Autowired
    private DbDetailMapper dbDetailMapper;


    @Override
    public List<DbDetail> selectDbDetailList(DbDetail dbDetail)
    {
        return dbDetailMapper.selectDbDetailList(dbDetail);
    }


}
