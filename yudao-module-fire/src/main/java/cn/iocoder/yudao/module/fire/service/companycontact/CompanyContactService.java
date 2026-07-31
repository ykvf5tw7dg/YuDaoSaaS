package cn.iocoder.yudao.module.fire.service.companycontact;

import jakarta.validation.*;
import java.util.List;
import cn.iocoder.yudao.module.fire.controller.admin.companycontact.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.companycontact.CompanyContactDO;

/**
 * 企业联系人 Service 接口
 *
 * @author eli
 */
public interface CompanyContactService {

    /**
     * 创建企业联系人
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCompanyContact(@Valid CompanyContactSaveReqVO createReqVO);

    /**
     * 更新企业联系人
     * <p>
     * 同步刷新所有引用该企业联系人的 fire_device_contact 记录的 name/phone 快照
     *
     * @param updateReqVO 更新信息
     */
    void updateCompanyContact(@Valid CompanyContactSaveReqVO updateReqVO);

    /**
     * 删除企业联系人
     * <p>
     * 校验无设备引用后才能删除
     *
     * @param id 编号
     */
    void deleteCompanyContact(Long id);

    /**
     * 获得企业联系人
     *
     * @param id 编号
     * @return 企业联系人
     */
    CompanyContactDO getCompanyContact(Long id);

    /**
     * 根据设备编号查询企业联系人列表
     * <p>
     * 通过设备编号推导所属企业，再查询该企业的所有联系人
     *
     * @param deviceId 设备编号
     * @return 企业联系人列表
     */
    List<CompanyContactDO> getCompanyContactListByDeviceId(Long deviceId);

}
