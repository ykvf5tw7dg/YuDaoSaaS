package cn.iocoder.yudao.module.erp.controller.admin.classannotation;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.module.erp.service.purchase.ErpSupplierService;
import cn.iocoder.yudao.module.system.dal.dataobject.dict.DictDataDO;
import cn.iocoder.yudao.module.system.service.dict.DictDataService;
import jakarta.annotation.Resource;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 是否在枚举中验证器
 */
public class InEnumValidator implements ConstraintValidator<QrInEnum,String> {
    @Resource
    private DictDataService dictDataService;
    private List<Integer> allowedLengths;
    private List<String> headNameLengths;
    List<DictDataDO> dictDataList;
    private List<String> list;

    /**
     * 初始化
     * @param inEnum
     */
    @Override
    public void initialize(QrInEnum inEnum) {
    	// 这种功能方式也可以，不用依赖接口，获取到的是枚举常量的名称
        // Object[] enumConstants1 = inEnum.value().getEnumConstants();
        // if (enumConstants1 != null) {
        //     list = Arrays.asList(enumConstants1).stream().map(constant -> constant.toString()).collect(Collectors.toList());
        // }

        // 以下的需要接口获取数据，但是可以定义需要判断的是枚举中的那个字段值
        //获取到注解value属性值
        Class<? extends EnumValid> value = (Class<? extends EnumValid>) inEnum.value();
        //获取该枚举类中的所有枚举常量
        EnumValid[] enumConstants = value.getEnumConstants();
        if(enumConstants != null){
            //获取到用于验证的数据源
            list = enumConstants[0].validValues();
        }

        dictDataList = dictDataService.getDictDataList
                (CommonStatusEnum.ENABLE.getStatus(), DictdateEnum.QRMATCH.getCode());
        if (!dictDataList.isEmpty()) {
            for (DictDataDO dictDataDO : dictDataList) {
                //长度
                if (dictDataDO.getValue() != null && dictDataDO.getValue().equals(DictdateEnum.LONG.getCode())) {
                    String Qrsize = dictDataDO.getLabel();//
                    if (Qrsize != null && !Qrsize.isEmpty()) {
                        allowedLengths = Arrays.stream(Qrsize.split(","))
                                .map(Integer::parseInt)
                                .collect(Collectors.toList());
                    }
                }
                //前缀
                if (dictDataDO.getValue() != null && dictDataDO.getValue().equals(DictdateEnum.HEAD.getCode())) {
                    String QRhead = dictDataDO.getLabel();//CINO-R,CINO-IC
                    if (QRhead != null && !QRhead.isEmpty()) {
                        headNameLengths = Arrays.stream(QRhead.split(","))
                                .collect(Collectors.toList());
                    }
                }

            }

        }


    }

    /**
     * 验证
     * @param value
     * @param context
     * @return
     */
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null ) {
            return false;
        }
        if (!dictDataList.isEmpty()){
            int length = value.length();
            if (allowedLengths == null || !allowedLengths.contains(length)) {
                return false;
            }
            if (headNameLengths !=null ){
                return headNameLengths.stream()
                        .anyMatch(value::contains);

            }else {
                return false;
            }

        }else {//防止字典删除导致bug
            return true;
        }
    }
}

