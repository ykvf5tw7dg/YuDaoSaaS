package cn.iocoder.yudao.module.fire.service.device.pointcode;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.fire.controller.admin.device.pointcode.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.device.pointcode.PointCodeDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.fire.dal.mysql.device.pointcode.PointCodeMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.fire.enums.ErrorCodeConstants.*;

/**
 * 点码表 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class PointCodeServiceImpl implements PointCodeService {

    @Resource
    private PointCodeMapper pointCodeMapper;

    @Override
    public Long createPointCode(PointCodeSaveReqVO createReqVO) {
        // 插入
        PointCodeDO pointCode = BeanUtils.toBean(createReqVO, PointCodeDO.class);
        pointCodeMapper.insert(pointCode);

        // 返回
        return pointCode.getId();
    }

    @Override
    public void updatePointCode(PointCodeSaveReqVO updateReqVO) {
        // 校验存在
        validatePointCodeExists(updateReqVO.getId());
        // 更新
        PointCodeDO updateObj = BeanUtils.toBean(updateReqVO, PointCodeDO.class);
        pointCodeMapper.updateById(updateObj);
    }

    @Override
    public void deletePointCode(Long id) {
        // 校验存在
        validatePointCodeExists(id);
        // 删除
        pointCodeMapper.deleteById(id);
    }

    @Override
    public void deletePointCodeListByIds(List<Long> ids) {
        // 删除
        pointCodeMapper.deleteByIds(ids);
    }

    private void validatePointCodeExists(Long id) {
        if (pointCodeMapper.selectById(id) == null) {
            throw exception(POINTCODE_NOT_EXISTS);
        }
    }

    @Override
    public PointCodeDO getPointCode(Long id) {
        return pointCodeMapper.selectById(id);
    }

    @Override
    public PageResult<PointCodeDO> getPointCodePage(PointCodePageReqVO pageReqVO) {
        return pointCodeMapper.selectPage(pageReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String importPointCodeList(List<PointCodeImportVO> importList, Boolean updateSupport) {
        if (CollUtil.isEmpty(importList)) {
            throw exception(POINTCODE_NOT_EXISTS);
        }
        // 转换为 DO 并批量插入
        List<PointCodeDO> list = BeanUtils.toBean(importList, PointCodeDO.class);
        pointCodeMapper.insertBatch(list);
        return "导入成功";
    }

}
