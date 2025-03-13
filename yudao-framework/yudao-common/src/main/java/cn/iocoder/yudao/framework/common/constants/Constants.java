package cn.iocoder.yudao.framework.common.constants;

/**
 * 通用常量信息
 *
 * @author 范劲松
 * @date 2022/08/05 16:05
 */
public class Constants {

    /**
     * UTF-8 字符集
     */
    public static final String UTF8 = "UTF-8";

    /**
     * GBK 字符集
     */
    public static final String GBK = "GBK";

    /**
     * www主域
     */
    public static final String WWW = "www.";

    /**
     * RMI 远程方法调用
     */
    public static final String LOOKUP_RMI = "rmi:";

    /**
     * LDAP 远程方法调用
     */
    public static final String LOOKUP_LDAP = "ldap:";

    /**
     * LDAPS 远程方法调用
     */
    public static final String LOOKUP_LDAPS = "ldaps:";

    /**
     * http请求
     */
    public static final String HTTP = "http://";

    /**
     * https请求
     */
    public static final String HTTPS = "https://";

    /**
     * 成功标记
     */
    public static final Integer SUCCESS = 200;

    /**
     * 失败标记
     */
    public static final Integer FAIL = 500;

    /**
     * 登录成功状态
     */
    public static final String LOGIN_SUCCESS_STATUS = "0";

    /**
     * 登录失败状态
     */
    public static final String LOGIN_FAIL_STATUS = "1";

    /**
     * 登录成功
     */
    public static final String LOGIN_SUCCESS = "LoginSuccess";

    /**
     * 注销
     */
    public static final String LOGOUT = "Logout";

    /**
     * 注册
     */
    public static final String REGISTER = "Register";

    /**
     * 登录失败
     */
    public static final String LOGIN_FAIL = "Error";

    /**
     * 当前记录起始索引
     */
    public static final String PAGE_NUM = "pageNum";

    /**
     * 每页显示记录数
     */
    public static final String PAGE_SIZE = "pageSize";

    /**
     * 排序列
     */
    public static final String ORDER_BY_COLUMN = "orderByColumn";

    /**
     * 排序的方向 "desc" 或者 "asc".
     */
    public static final String IS_ASC = "isAsc";

    /**
     * 验证码 redis key
     */
    public static final String CAPTCHA_CODE_KEY = "captcha_code:";

    /**
     * 验证码有效期（分钟）
     */
    public static final long CAPTCHA_EXPIRATION = 2;

    /**
     * 资源映射路径 前缀
     */
    public static final String RESOURCE_PREFIX = "/profile";

    /**
     * 字典翻译文本后缀
     * */
    public static final String DICT_TEXT_SUFFIX = "_dictText";


    //*********数据库类型****************************************

    /**MYSQL数据库*/
    public static final String DB_TYPE_MYSQL = "MYSQL";

    /** ORACLE*/
    public static final String DB_TYPE_ORACLE = "ORACLE";

    /**达梦数据库*/
    public static final String DB_TYPE_DM = "DM";

    /**postgreSQL达梦数据库*/
    public static final String DB_TYPE_POSTGRESQL = "POSTGRESQL";

    /**sqlserver数据库*/
    public static final String DB_TYPE_SQLSERVER = "SQLSERVER";

    /**mariadb 数据库*/
    public static final String DB_TYPE_MARIADB = "MARIADB";

    /**DB2 数据库*/
    public static final String DB_TYPE_DB2 = "DB2";

    /**HSQL 数据库*/
    public static final String DB_TYPE_HSQL = "HSQL";

    /**
     * gateway通过header传递根路径 basePath
     */
    public static String X_GATEWAY_BASE_PATH = "X_GATEWAY_BASE_PATH";



    /**
     * 符号：点
     */
    public static final String SPOT = ".";

    /**
     * 符号：双斜杠
     */
    public static final String DOUBLE_BACKSLASH = "\\";

    /**
     * 符号：冒号
     */
    public static final String COLON = ":";

    /**
     * 符号：逗号
     */
    public static final String COMMA = ",";

    /**
     * 符号：左花括号 }
     */
    public static final String LEFT_CURLY_BRACKET = "{";

    /**
     * 符号：右花括号 }
     */
    public static final String RIGHT_CURLY_BRACKET = "}";

    /**
     * 符号：左圆括号 (
     */
    public static final String LEFT_PARENTHESES = "(";

    /**
     * 符号：右圆括号 )
     */
    public static final String RIGHT_PARENTHESES = ")";

    /**
     * 符号：井号 #
     */
    public static final String WELL_NUMBER = "#";

    /**
     * 符号：单斜杠
     */
    public static final String SINGLE_SLASH = "/";

    /**
     * 符号：双斜杠
     */
    public static final String DOUBLE_SLASH = "//";

    /**
     * 符号：感叹号
     */
    public static final String EXCLAMATORY_MARK = "!";

    /**
     * 符号：下划线
     */
    public static final String UNDERLINE = "_";

    /**
     * 符号：单引号
     */
    public static final String SINGLE_QUOTATION_MARK = "'";

    /**
     * 符号：星号
     */
    public static final String ASTERISK = "*";

    /**
     * 符号：百分号
     */
    public static final String PERCENT_SIGN = "%";

    /**
     * 符号：美元 $
     */
    public static final String DOLLAR = "$";

    /**
     * 符号：和 &
     */
    public static final String AND = "&";

    /**
     * 符号：../
     */
    public static final String SPOT_SINGLE_SLASH = "../";

    /**
     * 符号：..\\
     */
    public static final String SPOT_DOUBLE_BACKSLASH = "..\\";

    /**
     * 系统变量前缀 #{
     */
    public static final String SYS_VAR_PREFIX = "#{";

    /**
     * 符号 {{
     */
    public static final String DOUBLE_LEFT_CURLY_BRACKET = "{{";

    /**
     * 符号：[
     */
    public static final String SQUARE_BRACKETS_LEFT = "[";

    /**
     * 符号：]
     */
    public static final String SQUARE_BRACKETS_RIGHT = "]";

    /**
     * 数字：1
     */
    public static final String ONE_STR = "1";

    /**
     * 数字：0
     */
    public static final String ZERO_STR = "0";

    /**
     * 符号：=
     */
    public static final String EQUALS_SIGN = "=";

    /**
     * 成功 数字：1
     */
    public static final int TRUE_INT = 1;

    /**
     * 失败 数字：0
     */
    public static final int FALSE_INT = 0;

}
