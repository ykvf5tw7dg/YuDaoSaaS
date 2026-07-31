package cn.iocoder.yudao.module.fire.dal.mysql.companycontact;

import java.util.List;

import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.fire.dal.dataobject.companycontact.CompanyContactDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 企业联系人 Mapper
 *
 * @author eli
 */
@Mapper
public interface CompanyContactMapper extends BaseMapperX<CompanyContactDO> {

    /**
     * 根据企业编号查询联系人列表
     */
    default List<CompanyContactDO> selectListByEnterpriseId(Long enterpriseId) {
        return selectList(new LambdaQueryWrapperX<CompanyContactDO>()
                .eqIfPresent(CompanyContactDO::getEnterpriseId, enterpriseId)
                .orderByDesc(CompanyContactDO::getId));
    }

    /**
     * 根据企业编号和电话号码查询联系人（用于去重校验）
     */
    default CompanyContactDO selectByEnterpriseIdAndPhone(Long enterpriseId, String phone) {
        return selectOne(new LambdaQueryWrapperX<CompanyContactDO>()
                .eqIfPresent(CompanyContactDO::getEnterpriseId, enterpriseId)
                .eqIfPresent(CompanyContactDO::getPhone, phone));
    }

    /**
     * 根据编号列表批量查询
     */
    default List<CompanyContactDO> selectByIds(List<Long> ids) {
        return selectList(new LambdaQueryWrapperX<CompanyContactDO>()
                .inIfPresent(CompanyContactDO::getId, ids));
    }

}
