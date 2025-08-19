package com.ruoyi.mes.collect;

import com.ruoyi.mes.common.rest.TaskExecutor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

@Component
public class DelCollectUtil {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public DelCollectUtil(){}
    public static DelCollectUtil delCollectUtil;

    @PostConstruct
    public void init(){
        delCollectUtil = this;
    }

    public static void delCollect() {
        boolean flag = true;
        while (flag){
            if (delCollectUtil.delete() > 0) {
                flag = true;
            } else {
                flag = false;
            }
        }
    }


    public int delete(){
        return jdbcTemplate.update("delete from mes_collect_other where update_time < DATE_SUB(NOW(), INTERVAL 40 DAY) limit 2000 ");
    }


}
