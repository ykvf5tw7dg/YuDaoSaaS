package cn.iocoder.yudao.framework.common.enums;

import cn.hutool.core.text.StrFormatter;

/**
 * 响应状态码枚举
 *
 * @author 范劲松
 * @date 2022/08/06 13:44
 */
public enum ResultEnum {

    /**
     * 枚举状态对应码
     */
    ILLEGAL_OPERATION(-1, "非法操作"),

    SUCCESS_CODE(200, "操作成功"),
    LOGIN_SUCCESS(201, "登录成功"),
    SIGN_IN_SUCCESS(202, "注册成功"),
    SEND_VALID_CODE(205, "验证码已发送,请耐心等待~"),
    LOGIN_OUT_SUCCESS(207, "退出登录成功"),

    WARNING(300, "操作警告"),

    AOP_PARAM_ERROR(409, "参数绑定异常"),
    SMS_SEND_ERROR(410, "短信发送失败"),
    FILE_SAVE_ERROR(418, "文件保存失败！"),
    FILE_SIZE_LIMIT_ERROR(419, "文件过大"),
    FILE_EXTENSION_NOT_ALLOWED(420, "文件后缀不是允许上传的范围"),
    OUT_DATE_VALIDATE_IMAGE(421, "校验图片已过期"),
    SYSTEM_DATA_ERROR(423, "禁止操作系统创建的数据"),
    LOCKED(424, "请求失败，请稍后重试"),
    INFO_NOT_FOUND(430, "未查询到相关信息"),

    IMPORT_DATA_IS_NULL(432, "导入的数据为空"),
    LOGIN_COUNT_MAX(433, "登录错误次数超过{}次，请{}分钟后再试"),
    CAPTCHA_CHECK_FAIL(444, "验证码错误"),

    NO_TOKEN(1001, "未提供访问令牌"),
    INVALID_TOKEN(1002, "登录信息失效"),
    INVALID_CHECK_TOKEN(1003, "令牌验证失败"),
    NOT_PERMISSION_ERROR(1007, "无访问权限"),
    JWT_VALID_ERROR(1008, "Token校验错误"),
    ERROR_2001(2001, "统计日期纬度错误"),
    NO_HAVE_APP_ERROR(1131, "app不存在, 请先联系管理员申请app"),
    APP_SIGN_ERROR(1132, "签名出错"),

    MAX_DAY_THIRTY(9500, "最多查询30天数据"),
    MAX_DAY_EXPORT(9180, "仅支持导出180天内时间段内车流信息！不执行导出。"),
    EXPORT_IS_NULL(9181, "数据为空"),

    UNKNOWN_ERROR(10000, "未知错误"),
    BUSY_BUSINESS(10001, "业务繁忙"),
    BUSINESS_ERROR(10002, "业务异常"),
    SERVICE_ERROR(10003, "服务异常"),
    DATA_ERROR(10004, "数据异常"),
    SIGN_DISABLE(10005, "暂停访问"),
    FIELD_VALIDATION_ERROR(10006, "数据校验异常"),
    DEFAULT_FAILED_MSG(10008, "短信服务繁忙，请稍后再请求"),
    SENSITIVE_DEFAULT_FAILED(10009, "内容合法性校验服务繁忙"),
    REMOTE_SERVICE_ERROR(10010, "远程服务异常"),
    REPEATED_REQUESTS(10011, "重复请求，请稍后重试"),
    MAX_MESSAGE_SEND_ERROR(10020,"短信发送上限"),
    EMPOWER_SERVICE_ERROR(10010, "第三方授权服务异常"),

    GET_ERROR_VALIDATE_CODE(15000, "验证码获取失败"),
    OUT_DATE_VALIDATE_CODE(15001, "验证码已过期"),
    INVALID_VALIDATE_CODE(15002, "无效的验证码"),

    PROJECT_BUSINESS(16001,"请选择至少一项业务"),
    PROJECT_DEVICE(16002,"视联网未返回导入失败设备数据"),
    PROJECT_EXCEL(16003,"设备导入失败"),
    PROJECT_FAILLIST(16004,"导入失败的设备清单"),
    DEVICE_NOT_EXIST(16005,"设备不存在"),
    DECODE_ERROR(16006,"解密视联网参数发生异常"),

    USER_LOGIN_FAILED(20000, "登录失败"),
    USER_NOT_FOUND(20001, "账号密码错误"),  // 原用户不存在
    TELEPHONE_NOT_SIGN_IN(20002, "该手机号尚未注册"),
    TELEPHONE_ALREADY_EXIST(20003, "手机号码已经存在"),
    ACCOUNT_OR_PWD_ERROR(20004, "用户名或密码错误"),
    NOT_BIND_PHONE(20005, "未绑定手机号"),
    USER_STATUS_IS_DISABLED(20006, "账号已停用"),
    USER_IS_FOUND(20007, "用户已存在"),
    USER_ADD_FAILED(20008, "用户新增失败"),
    USER_EDIT_FAILED(20009, "用户编辑失败"),
    USER_THIS_DONT_DELETE(20010, "当前用户不能删除"),
    ACCOUNT_ALREADY_EXIST(20011, "账号已经存在"),
    PWD_OLR_NEW_NOT_EQUALS(20012, "新旧密码不能相同"),
    OLD_PWD_VALID_FAILED(20013, "旧密码验证错误"),
    USER_EDIT_FAILED_IS_SYSTEM(20014, "系统用户禁止操作"),
    USER_LOGIN_FAILED_NO_ORG(20015, "用户登录失败: 无可用组织"),
    USER_PASSWORD_CHANGE_FAILED(20016, "用户密码更改失败"),
    PROHIBIT_UNBINDING_CURRENTLY_USER(20017, "禁止解绑当前登录用户"),
    ACCOUNT_NOT_BIND_CURRENTLY_USER(20018, "当前账号为绑定该用户"),
    ACCOUNT_HAS_NOT_UNBIND_USER(20019, "账号下仍有未解绑的用户"),
    ORIGINAL_PHONE_OR_PASSWORD_ERROR(20020, "原手机号或密码错误！"),
    ACCOUNT_IS_ACTIVATION(20021, "账号已被激活，无需此方式修改密码！"),
    FORBIDDEN_EDIT_SELF(20022, "用户编辑失败：禁止编辑自己"),
    ORG_IS_NOT_FOUND(20030, "组织不存在"),
    ORG_IS_FOUND(20031, "组织已存在"),
    ORG_DONT_DELETE(20032, "禁止删除！请将人员移出组织后重试~"),
    ORG_DONT_DELETE_HAS_CHILDREN(20033, "禁止删除！请将人员移出组织后重试~"),
    ENOUGH_ORG_ERROR(20033, "不可以添加更多的组织架构了"),
    ORG_STATUS_FALSE_ERROR(20034, "您的组织已被停用"),
    ORG_BIND_FAILED(20035, "关联组织失败"),
    ROLE_IS_NOT_FOUND(20050, "角色不存在"),
    ROLE_IS_FOUND(20051, "角色已存在"),
    ROLE_ADD_FAILED(20052, "角色新增失败"),
    ROLE_EDIT_FAILED(20053, "角色编辑失败"),
    ROLE_DONT_DELETE(20054, "禁止删除！当前角色已分配"),
    ROLE_IS_FIND_IN_DEPT(20055, "角色名已在部门存在"),
    PROJECT_CLOSED(20056, "项目已被关闭"),

    REGION_IS_NOT_FOUND(20070, "行政区划不存在"),
    ENOUGH_REGION_ERROR(20071, "不可以添加更多的行政区划了"),

    USER_NO_USERNAME_INCOMING(20153, "未传入用户姓名"),
    USER_NO_TELEPHONE_INCOMING(20154, "未传入用户电话号码"),
    TELEPHONE_CHECK_FAILED(20155, "手机号不是原手机号"),
    USER_NO_GENDER_INCOMING(20156, "未传入用户性别"),
    USER_NO_ACCOUNT_INCOMING(20157, "未传入用户用户名"),
    SECURITY_EVENT_CANT_HANDLE_AGAIN(20158, "该告警事件已处理，不得二次处理"),
    DEVICE_CANT_ADD_AGING(20159, "当前监控页已添加该设备"),
    DEVICE_MAX_NUM_NINE(20160, "监控页最多绑定9个设备"),
    SEND_VOICE_LIMIT(20161, "两次语音过于频繁，请间隔6s以上。"),
    NO_BIND_AI_APPLY(20162, "未绑定AI应用"),

    MAKE_BUCKET_FAILED(31001, "创建桶失败"),
    REDIS_LOCK_FAILED(31002, "获取锁失败"),

    SOCKET_BUSINESS_NOT_FOUND(32001, "未找到业务实现"),

    CHECK_FAILURE(4000, "签名校验失败"),
    PARAMETER_MISSING(4001, "鉴权参数缺失"),
    SIGN_CANNOT_BE_REUSED(4005, "Sign不可重复使用"),

    ;

    /**
     * 响应状态码
     */
    private final Integer code;
    /**
     * 响应信息内容
     */
    private String msg;

    ResultEnum(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public Integer getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }

    public Boolean equals(ResultEnum en) {
        return this.getCode().equals(en.getCode());
    }

    public ResultEnum format(Object... str) {
        this.msg = StrFormatter.format(this.msg, str);
        return this;
    }

}
