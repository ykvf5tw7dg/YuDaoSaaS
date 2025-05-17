package com.jyc.module.pelegant.dal.typehandler;

import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.jyc.module.pelegant.dal.dataobject.ResumeDO;

public class ResumeEducationArrayTypeHandler extends JacksonTypeHandler {
    public ResumeEducationArrayTypeHandler(Class<?> type) {
        super(ResumeDO.Education[].class);
    }
}
