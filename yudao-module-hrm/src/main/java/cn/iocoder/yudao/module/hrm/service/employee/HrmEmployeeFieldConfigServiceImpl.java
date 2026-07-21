package cn.iocoder.yudao.module.hrm.service.employee;

import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.config.HrmEmployeeArchiveFieldConfigSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.config.HrmEmployeeCreateFieldConfigSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.config.HrmEmployeeFieldConfigRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.config.HrmEmployeeFieldConfigSaveReqVO;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeArchiveFieldEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeCreateFieldEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum;
import cn.iocoder.yudao.module.hrm.service.config.HrmConfigService;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_FIELD_CONFIG_INVALID;
import static cn.iocoder.yudao.module.hrm.enums.config.HrmConfigConstants.CONFIG_TYPE_EMPLOYEE_ARCHIVE_FIELD;
import static cn.iocoder.yudao.module.hrm.enums.config.HrmConfigConstants.CONFIG_TYPE_EMPLOYEE_CREATE_ACTIVE_FIELD;
import static cn.iocoder.yudao.module.hrm.enums.config.HrmConfigConstants.CONFIG_TYPE_EMPLOYEE_CREATE_PENDING_FIELD;

/**
 * HRM 员工字段配置 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmEmployeeFieldConfigServiceImpl implements HrmEmployeeFieldConfigService {

    @Resource
    private HrmConfigService configService;

    @Override
    public List<HrmEmployeeFieldConfigRespVO> getCreateFieldConfigList(Integer entryStatus) {
        // TODO @AI：getCreateFieldConfigType(entryStatus) 变成䘝变量；
        Map<String, FieldConfigValue> configMap = getFieldConfigMap(getCreateFieldConfigType(entryStatus));
        // TODO @AI：convertList
        return Arrays.stream(HrmEmployeeCreateFieldEnum.values()).map(field -> {
            FieldConfigValue config = configMap.get(field.getFieldName());
            boolean visible = (Boolean.TRUE.equals(field.getVisibleLocked()) || config == null)
                    ? field.getDefaultVisible() : Boolean.TRUE.equals(config.getVisible());
            // TODO @AI：链式表用；
            HrmEmployeeFieldConfigRespVO respVO = buildFieldConfigRespVO(field.getFieldName(), field.getName(),
                    field.getGroup(), field.getGroupName(), visible);
            respVO.setVisibleLocked(field.getVisibleLocked());
            return respVO;
        }).collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveCreateFieldConfig(HrmEmployeeCreateFieldConfigSaveReqVO reqVO) {
        // 1. 校验字段配置
        Integer configType = getCreateFieldConfigType(reqVO.getEntryStatus());
        Map<String, HrmEmployeeFieldConfigSaveReqVO> fieldConfigMap = validateFieldConfigList(reqVO.getFields());
        for (String fieldName : fieldConfigMap.keySet()) {
            if (HrmEmployeeCreateFieldEnum.valueOfFieldName(fieldName) == null) {
                throw exception(EMPLOYEE_FIELD_CONFIG_INVALID);
            }
        }

        // 2. 保存字段配置
        // TODO @AI：convertList？
        List<String> configValues = new ArrayList<>(HrmEmployeeCreateFieldEnum.values().length);
        for (HrmEmployeeCreateFieldEnum field : HrmEmployeeCreateFieldEnum.values()) {
            HrmEmployeeFieldConfigSaveReqVO fieldConfig = fieldConfigMap.get(field.getFieldName());
            boolean visible = (Boolean.TRUE.equals(field.getVisibleLocked()) || fieldConfig == null)
                    ? field.getDefaultVisible() : Boolean.TRUE.equals(fieldConfig.getVisible());
            configValues.add(JsonUtils.toJsonString(new FieldConfigValue(field.getFieldName(), visible, null)));
        }
        configService.replaceConfigValueList(configType, configValues);
    }

    @Override
    public List<HrmEmployeeFieldConfigRespVO> getArchiveFieldConfigList() {
        Map<String, FieldConfigValue> configMap = getFieldConfigMap(CONFIG_TYPE_EMPLOYEE_ARCHIVE_FIELD);
        // TODO @AI：convertList？
        return Arrays.stream(HrmEmployeeArchiveFieldEnum.values()).map(field -> {
            FieldConfigValue config = configMap.get(field.getFieldName());
            boolean visible = config == null ? field.getDefaultVisible() : Boolean.TRUE.equals(config.getVisible());
            boolean editable = config == null ? field.getDefaultEditable() : Boolean.TRUE.equals(config.getEditable());
            // TODO @AI：Boolean isFalse ？尽量减少取反哈。
            if (!visible || Boolean.TRUE.equals(field.getEditableLocked())) {
                editable = false;
            }
            // TODO @AI：链式表用；
            HrmEmployeeFieldConfigRespVO respVO = buildFieldConfigRespVO(field.getFieldName(), field.getName(),
                    field.getGroup(), field.getGroupName(), visible);
            respVO.setEditable(editable);
            respVO.setEditableLocked(field.getEditableLocked());
            return respVO;
        }).collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveArchiveFieldConfig(HrmEmployeeArchiveFieldConfigSaveReqVO reqVO) {
        // 1. 校验字段配置
        Map<String, HrmEmployeeFieldConfigSaveReqVO> fieldConfigMap = validateFieldConfigList(reqVO.getFields());
        for (String fieldName : fieldConfigMap.keySet()) {
            if (HrmEmployeeArchiveFieldEnum.valueOfFieldName(fieldName) == null) {
                throw exception(EMPLOYEE_FIELD_CONFIG_INVALID);
            }
        }

        // 2. 保存字段配置
        List<String> configValues = new ArrayList<>(HrmEmployeeArchiveFieldEnum.values().length);
        for (HrmEmployeeArchiveFieldEnum field : HrmEmployeeArchiveFieldEnum.values()) {
            HrmEmployeeFieldConfigSaveReqVO fieldConfig = fieldConfigMap.get(field.getFieldName());
            boolean visible = fieldConfig == null ? field.getDefaultVisible()
                    : Boolean.TRUE.equals(fieldConfig.getVisible());
            boolean editable = fieldConfig == null ? field.getDefaultEditable()
                    : Boolean.TRUE.equals(fieldConfig.getEditable());
            // TODO @AI：Boolean isFalse ？尽量减少取反哈。
            if (!visible || Boolean.TRUE.equals(field.getEditableLocked())) {
                editable = false;
            }
            configValues.add(JsonUtils.toJsonString(new FieldConfigValue(field.getFieldName(), visible, editable)));
        }
        configService.replaceConfigValueList(CONFIG_TYPE_EMPLOYEE_ARCHIVE_FIELD, configValues);
    }

    @Override
    public Set<String> getEditableArchiveFieldNames() {
        // TODO @AI：convertSet？
        return getArchiveFieldConfigList().stream()
                .filter(field -> Boolean.TRUE.equals(field.getEditable()))
                .map(HrmEmployeeFieldConfigRespVO::getFieldName)
                .collect(Collectors.toSet());
    }

    private Integer getCreateFieldConfigType(Integer entryStatus) {
        if (HrmEmployeeEntryStatusEnum.ACTIVE.getStatus().equals(entryStatus)) {
            return CONFIG_TYPE_EMPLOYEE_CREATE_ACTIVE_FIELD;
        }
        if (HrmEmployeeEntryStatusEnum.PENDING_ENTRY.getStatus().equals(entryStatus)) {
            return CONFIG_TYPE_EMPLOYEE_CREATE_PENDING_FIELD;
        }
        throw exception(EMPLOYEE_FIELD_CONFIG_INVALID);
    }

    private Map<String, HrmEmployeeFieldConfigSaveReqVO> validateFieldConfigList(
            List<HrmEmployeeFieldConfigSaveReqVO> fieldConfigs) {
        Map<String, HrmEmployeeFieldConfigSaveReqVO> fieldConfigMap = new LinkedHashMap<>();
        for (HrmEmployeeFieldConfigSaveReqVO fieldConfig : fieldConfigs) {
            // TODO @AI：具体的字段，最好说下。
            if (fieldConfigMap.put(fieldConfig.getFieldName(), fieldConfig) != null) {
                throw exception(EMPLOYEE_FIELD_CONFIG_INVALID);
            }
        }
        return fieldConfigMap;
    }

    private Map<String, FieldConfigValue> getFieldConfigMap(Integer configType) {
        Map<String, FieldConfigValue> configMap = new HashMap<>();
        for (String configValue : configService.getConfigValueList(configType)) {
            FieldConfigValue value = JsonUtils.parseObject(configValue, FieldConfigValue.class);
            if (value != null && value.getFieldName() != null) {
                configMap.put(value.getFieldName(), value);
            }
        }
        return configMap;
    }

    private HrmEmployeeFieldConfigRespVO buildFieldConfigRespVO(String fieldName, String name,
                                                                 Integer group, String groupName,
                                                                 Boolean visible) {
        // TODO @AI：直接 return？
        HrmEmployeeFieldConfigRespVO respVO = new HrmEmployeeFieldConfigRespVO();
        respVO.setFieldName(fieldName).setName(name).setGroup(group).setGroupName(groupName)
                .setVisible(visible).setVisibleLocked(false).setEditableLocked(false);
        return respVO;
    }

    // TODO @AI：要不搞到 VO 那；这里简化下；
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    private static class FieldConfigValue {

        private String fieldName;
        private Boolean visible;
        private Boolean editable;

    }

}
