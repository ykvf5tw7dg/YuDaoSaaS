package cn.iocoder.yudao.module.report.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

/**
 * Report 错误码枚举类
 *
 * report 系统，使用 1-003-000-000 段
 */
public interface ErrorCodeConstants {

    // ========== GoView 模块 1-003-000-000 ==========
    ErrorCode GO_VIEW_PROJECT_NOT_EXISTS = new ErrorCode(1_003_000_000, "GoView 项目不存在");
    ErrorCode GO_VIEW_DATASOURCE_NOT_EXISTS = new ErrorCode(1_003_000_023, "GoView 数据源不存在");
    ErrorCode GO_VIEW_RECORD_NOT_EXISTS = new ErrorCode(1_003_000_001, "GoView 数据集不存在");
    ErrorCode GO_VIEW_GLOBAL_NOT_EXISTS = new ErrorCode(1_003_000_002, "GoView 全局变量不存在");
    ErrorCode GO_VIEW_CATEGORY_NOT_EXISTS = new ErrorCode(1_003_000_003, "GoView 分类不存在");
    ErrorCode GO_VIEW_VERSION_NOT_EXISTS = new ErrorCode(1_003_000_004, "GoView 版本历史不存在");
    ErrorCode GO_VIEW_TEMPLATE_NOT_EXISTS = new ErrorCode(1_003_000_005, "GoView 模板不存在");
    ErrorCode GO_VIEW_TEMPLATE_DATA_NOT_EXISTS = new ErrorCode(1_003_000_006, "GoView 模板数据不存在");
    ErrorCode GO_VIEW_MAP_NOT_EXISTS = new ErrorCode(1_003_000_007, "GoView 地图不存在");
    ErrorCode GO_VIEW_NAV_NOT_EXISTS = new ErrorCode(1_003_000_008, "GoView 导航不存在");
    ErrorCode GO_VIEW_COMPONENT_NOT_EXISTS = new ErrorCode(1_003_000_009, "GoView 自定义组件不存在");
    ErrorCode GO_VIEW_FLOW_NOT_EXISTS = new ErrorCode(1_003_000_010, "GoView 流程图不存在");
    ErrorCode GO_VIEW_FUN_NOT_EXISTS = new ErrorCode(1_003_000_011, "GoView 函数不存在");
    ErrorCode GO_VIEW_LLM_NOT_EXISTS = new ErrorCode(1_003_000_012, "GoView 大模型配置不存在");
    ErrorCode GO_VIEW_AI_PROMPT_NOT_EXISTS = new ErrorCode(1_003_000_013, "GoView AI提示词不存在");
    ErrorCode GO_VIEW_PUSH_CHANNEL_NOT_EXISTS = new ErrorCode(1_003_000_014, "GoView 推送渠道不存在");
    ErrorCode GO_VIEW_PUSH_TEMPLATE_NOT_EXISTS = new ErrorCode(1_003_000_015, "GoView 推送模板不存在");
    ErrorCode GO_VIEW_ASSETS_NOT_EXISTS = new ErrorCode(1_003_000_016, "GoView 资源不存在");
    ErrorCode GO_VIEW_BANNER_NOT_EXISTS = new ErrorCode(1_003_000_017, "GoView 轮播不存在");
    ErrorCode GO_VIEW_REPORT_NOT_EXISTS = new ErrorCode(1_003_000_018, "GoView 报表不存在");
    ErrorCode GO_VIEW_SCADA_NOT_EXISTS = new ErrorCode(1_003_000_019, "GoView 组态设备不存在");
    ErrorCode GO_VIEW_3D_NOT_EXISTS = new ErrorCode(1_003_000_020, "GoView 3D大屏不存在");
    ErrorCode GO_VIEW_3D_CONFIG_NOT_EXISTS = new ErrorCode(1_003_000_021, "GoView 3D配置不存在");
    ErrorCode GO_VIEW_3D_VERSION_NOT_EXISTS = new ErrorCode(1_003_000_022, "GoView 3D版本不存在");
    ErrorCode GO_VIEW_DATASOURCE_NOT_OK = new ErrorCode(1_003_000_024, "GoView 数据源连接异常：{}");
    ErrorCode GO_VIEW_SQL_ONLY_SELECT = new ErrorCode(1_003_000_025, "仅允许 SELECT 查询语句");

    // ========== GoView 工作空间 & 文件夹 1-003-000-026 ~ 1-003-000-030 ==========
    ErrorCode GO_VIEW_WORKSPACE_NOT_EXISTS = new ErrorCode(1_003_000_026, "GoView 工作空间不存在");
    ErrorCode GO_VIEW_WORKSPACE_MEMBER_NOT_EXISTS = new ErrorCode(1_003_000_027, "GoView 工作空间成员不存在");
    ErrorCode GO_VIEW_WORKSPACE_MEMBER_EXISTS = new ErrorCode(1_003_000_028, "GoView 工作空间成员已存在");
    ErrorCode GO_VIEW_FOLDER_NOT_EXISTS = new ErrorCode(1_003_000_029, "GoView 文件夹不存在");
    ErrorCode GO_VIEW_FOLDER_NAME_DUPLICATE = new ErrorCode(1_003_000_030, "GoView 文件夹名称已存在");

    // ========== GoView 发布 & 部署 1-003-000-031 ~ 1-003-000-035 ==========
    ErrorCode GO_VIEW_PUBLISH_NOT_EXISTS = new ErrorCode(1_003_000_031, "GoView 发布记录不存在");
    ErrorCode GO_VIEW_PUBLISH_CODE_EXISTS = new ErrorCode(1_003_000_032, "GoView 发布短码已存在");
    ErrorCode GO_VIEW_PUBLISH_PASSWORD_ERROR = new ErrorCode(1_003_000_033, "GoView 预览密码错误");
    ErrorCode GO_VIEW_DEPLOY_PACKAGE_NOT_EXISTS = new ErrorCode(1_003_000_034, "GoView 部署包不存在");
    ErrorCode GO_VIEW_PROJECT_CODE_EXISTS = new ErrorCode(1_003_000_035, "GoView 项目短码已存在");

    // ========== GoView AI & 回收 1-003-000-036 ~ 1-003-000-040 ==========
    ErrorCode GO_VIEW_AI_SESSION_NOT_EXISTS = new ErrorCode(1_003_000_036, "GoView AI 会话不存在");
    ErrorCode GO_VIEW_AI_GENERATE_FAILED = new ErrorCode(1_003_000_037, "GoView AI 生成失败：{}");
    ErrorCode GO_VIEW_RECYCLE_BIN_EMPTY = new ErrorCode(1_003_000_038, "GoView 回收站数据不存在");
    ErrorCode GO_VIEW_WORKSPACE_DELETE_DENIED = new ErrorCode(1_003_000_039, "仅空间拥有者可删除空间");
    ErrorCode GO_VIEW_WORKSPACE_ACCESS_DENIED = new ErrorCode(1_003_000_040, "无该工作空间访问权限");

    // ========== GoView 数据填报 & 数据运行 1-003-000-041 ~ 1-003-000-049 ==========
    ErrorCode GO_VIEW_FILL_NOT_EXISTS = new ErrorCode(1_003_000_041, "GoView 数据填报不存在");
    ErrorCode GO_VIEW_FILL_DATA_NOT_EXISTS = new ErrorCode(1_003_000_042, "GoView 填报数据不存在");
    ErrorCode GO_VIEW_FILL_DISABLED = new ErrorCode(1_003_000_043, "GoView 数据填报已停用");
    ErrorCode GO_VIEW_RECORD_EXECUTE_FAILED = new ErrorCode(1_003_000_044, "GoView 数据集执行失败：{}");
    ErrorCode GO_VIEW_RECORD_TYPE_NOT_SUPPORTED = new ErrorCode(1_003_000_045, "GoView 数据集类型暂不支持：{}");
    ErrorCode GO_VIEW_FLOW_CONFIG_INVALID = new ErrorCode(1_003_000_046, "GoView 工作流配置无效：{}");
    ErrorCode GO_VIEW_FLOW_EXECUTE_FAILED = new ErrorCode(1_003_000_047, "GoView 工作流执行失败：{}");
    ErrorCode GO_VIEW_PUSH_SEND_FAILED = new ErrorCode(1_003_000_048, "GoView 消息发送失败：{}");

    // ========== GoView 项目协作 1-003-000-050 ~ 1-003-000-054 ==========
    ErrorCode GO_VIEW_PROJECT_MEMBER_NOT_EXISTS = new ErrorCode(1_003_000_050, "GoView 项目协作者不存在");
    ErrorCode GO_VIEW_PROJECT_MEMBER_EXISTS = new ErrorCode(1_003_000_051, "GoView 项目协作者已存在");
    ErrorCode GO_VIEW_PROJECT_ACCESS_DENIED = new ErrorCode(1_003_000_052, "无该 GoView 项目访问权限");
    ErrorCode GO_VIEW_PROJECT_PERMISSION_INVALID = new ErrorCode(1_003_000_053, "GoView 项目协作权限无效");
    ErrorCode GO_VIEW_PROJECT_MEMBER_NOT_IN_WORKSPACE = new ErrorCode(1_003_000_054, "项目协作者必须先加入共享空间");

}
