package cn.iocoder.yudao.module.haoka.service.address;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.lang.Assert;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.haoka.dal.dataobject.address.*;
import cn.iocoder.yudao.module.haoka.dal.mysql.address.*;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.haoka.controller.admin.address.vo.*;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import java.util.*;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.haoka.enums.ErrorCodeConstants.*;

/**
 * 区县 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HaokaAddressServiceImpl implements HaoKaAddressService {

    @Resource
    private AddressAreaMapper addressAreaMapper;

    @Resource
    private AddressCityMapper addressCityMapper;

    @Resource
    private AddressProvinceMapper addressProvinceMapper;

    @Resource
    private AddressStreetMapper addressStreetMapper;

    @Resource
    private AddressVillageMapper addressVillageMapper;


    @Override
    public List<AddressVo> getSubAddressList(String code, AddressVo.Level level) {
        List<AddressVo> addressVos = new ArrayList<>();

        if (level.equals(AddressVo.Level.National)) {
            List<AddressProvinceDO> addressProvinceDOS = addressProvinceMapper.selectList(
                    new LambdaQueryWrapperX<AddressProvinceDO>()
                            .orderByAsc(AddressProvinceDO::getCode)
            );
            addressVos = BeanUtils.toBean(addressProvinceDOS, AddressVo.class);
            addressVos.forEach(o -> o.setLevel(AddressVo.Level.Province));
        }
        if (level.equals(AddressVo.Level.Province)) {
            List<AddressCityDO> addressList = addressCityMapper.selectList(
                    new LambdaQueryWrapperX<AddressCityDO>()
                            .eqIfPresent(AddressCityDO::getProvinceCode, code)
                            .orderByAsc(AddressCityDO::getCode)
            );
            addressVos = BeanUtils.toBean(addressList, AddressVo.class);
            addressVos.forEach(o -> o.setLevel(AddressVo.Level.City));
        }

        if (level.equals(AddressVo.Level.City)) {
            List<AddressAreaDO> addressList = addressAreaMapper.selectList(
                    new LambdaQueryWrapperX<AddressAreaDO>()
                            .eqIfPresent(AddressAreaDO::getCityCode, code)
                            .orderByAsc(AddressAreaDO::getCode)
            );
            addressVos = BeanUtils.toBean(addressList, AddressVo.class);
            addressVos.forEach(o -> o.setLevel(AddressVo.Level.Area));
        }


        if (level.equals(AddressVo.Level.Area)) {
            List<AddressStreetDO> addressList = addressStreetMapper.selectList(
                    new LambdaQueryWrapperX<AddressStreetDO>()
                            .eqIfPresent(AddressStreetDO::getAreaCode, code)
                            .orderByAsc(AddressStreetDO::getCode)
            );
            addressVos = BeanUtils.toBean(addressList, AddressVo.class);
            addressVos.forEach(o -> o.setLevel(AddressVo.Level.Street));
        }

        if (level.equals(AddressVo.Level.Street)) {
            List<AddressVillageDO> addressList = addressVillageMapper.selectList(
                    new LambdaQueryWrapperX<AddressVillageDO>()
                            .eqIfPresent(AddressVillageDO::getStreetCode, code)
                            .orderByAsc(AddressVillageDO::getCode)
            );
            addressVos = BeanUtils.toBean(addressList, AddressVo.class);
            addressVos.forEach(o -> o.setLevel(AddressVo.Level.Village));
        }
        return addressVos;
    }

    @Override
    public List<AddressVo> getAllAddress() {
        // 获取省、市、县的数据
        List<AddressProvinceDO> addressProvinceDOS = addressProvinceMapper.selectList(new LambdaQueryWrapperX<AddressProvinceDO>()
                .orderByAsc(AddressProvinceDO::getCode));

        List<AddressCityDO> addressCityDOS = addressCityMapper.selectList(
                new LambdaQueryWrapperX<AddressCityDO>()
                        .orderByAsc(AddressCityDO::getCode)
        );


        List<AddressAreaDO> addressAreaDOS = addressAreaMapper.selectList(
                new LambdaQueryWrapperX<AddressAreaDO>()
                        .orderByAsc(AddressAreaDO::getCode)
        );

        // 县到市区里面
        Map<String, List<AddressAreaDO>> areacMap = addressAreaDOS.stream()
                .collect(Collectors.groupingBy(AddressAreaDO::getCityCode));


        Map<String, List<AddressCityDO>> provCtysMap = addressCityDOS.stream().collect(Collectors.groupingBy(AddressCityDO::getProvinceCode));


        // 是到 省
        List<AddressVo> provinceList = new ArrayList<>();
        addressProvinceDOS.forEach(p -> {

            AddressVo newP = BeanUtils.toBean(p, AddressVo.class);
            newP.setLevel(AddressVo.Level.Province);

            List<AddressCityDO> subCts = provCtysMap.get(p.getCode());
            if (CollectionUtil.isNotEmpty(subCts)) {

                List<AddressVo> cities = new ArrayList<>();
                subCts.forEach(one -> {
                    AddressVo areaVo = BeanUtils.toBean(one, AddressVo.class);
                    areaVo.setLevel(AddressVo.Level.City);
                    List<AddressAreaDO> subArea = areacMap.get(one.getCode());
                    if (CollectionUtil.isNotEmpty(subArea)) {
                        List<AddressVo> collect = subArea.stream().map(o -> {
                            AddressVo bean = BeanUtils.toBean(o, AddressVo.class);
                            bean.setLevel(AddressVo.Level.Area);
                            return bean;
                        }).collect(Collectors.toList());
                        areaVo.setAddressList(collect);
                    }
                    cities.add(areaVo);
                });

                newP.setAddressList(cities);
            }


            provinceList.add(newP);
        });


        return provinceList;
    }

    @Override
    public AddressVo getAddress(String code) {
        Assert.notNull(code);
        AddressVo addressVo = new AddressVo();
        if (code.length() == 2) {
            AddressProvinceDO addressProvinceDOS = addressProvinceMapper.selectOne(
                    new LambdaQueryWrapperX<AddressProvinceDO>()
                            .eqIfPresent(AddressProvinceDO::getCode,code)
                            .orderByAsc(AddressProvinceDO::getCode)
            );
            addressVo = BeanUtils.toBean(addressProvinceDOS, AddressVo.class);
        } else if (code.length() == 4) {
            AddressCityDO addressList = addressCityMapper.selectOne(
                    new LambdaQueryWrapperX<AddressCityDO>()
                            .eqIfPresent(AddressCityDO::getCode, code)
                            .orderByAsc(AddressCityDO::getCode)
            );
            addressVo = BeanUtils.toBean(addressList, AddressVo.class);
        } else if (code.length() == 6) {
            AddressAreaDO address = addressAreaMapper.selectOne(
                    new LambdaQueryWrapperX<AddressAreaDO>()
                            .eqIfPresent(AddressAreaDO::getCode, code)
                            .orderByAsc(AddressAreaDO::getCode)
            );
            addressVo = BeanUtils.toBean(address, AddressVo.class);
        } else if (code.length() == 8) {
            AddressStreetDO address = addressStreetMapper.selectOne(
                    new LambdaQueryWrapperX<AddressStreetDO>()
                            .eqIfPresent(AddressStreetDO::getCode, code)
                            .orderByAsc(AddressStreetDO::getCode)
            );
            addressVo = BeanUtils.toBean(address, AddressVo.class);
        } else {
            AddressVillageDO address = addressVillageMapper.selectOne(
                    new LambdaQueryWrapperX<AddressVillageDO>()
                            .eqIfPresent(AddressVillageDO::getCode, code)
                            .orderByAsc(AddressVillageDO::getCode)
            );
            addressVo = BeanUtils.toBean(address, AddressVo.class);

        }
        return addressVo;
    }
}
