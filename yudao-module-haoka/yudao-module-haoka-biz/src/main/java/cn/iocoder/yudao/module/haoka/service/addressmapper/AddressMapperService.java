package cn.iocoder.yudao.module.haoka.service.addressmapper;

import java.util.*;

import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.validation.*;
import cn.iocoder.yudao.module.haoka.controller.admin.addressmapper.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.addressmapper.AddressMapperDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 打卡记录 Service 接口
 *
 * @author 超级管理员
 */
public interface AddressMapperService extends IService<AddressMapperDO> {

    /**
     * 创建打卡记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createAddressMapper(@Valid AddressMapperSaveReqVO createReqVO);

    /**
     * 更新打卡记录
     *
     * @param updateReqVO 更新信息
     */
    void updateAddressMapper(@Valid AddressMapperSaveReqVO updateReqVO);

    /**
     * 删除打卡记录
     *
     * @param id 编号
     */
    void deleteAddressMapper(Long id);

    /**
     * 获得打卡记录
     *
     * @param id 编号
     * @return 打卡记录
     */
    AddressMapperDO getAddressMapper(Long id);

    /**
     * 获得打卡记录分页
     *
     * @param pageReqVO 分页查询
     * @return 打卡记录分页
     */
    PageResult<AddressMapperDO> getAddressMapperPage(AddressMapperPageReqVO pageReqVO);

}
