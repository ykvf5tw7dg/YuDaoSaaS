package cn.iocoder.yudao.module.iot.mcp.support;

/**
 * MCP 工具公共方法：分页参数规范化等，供各 Tool 复用。
 */
public final class McpToolUtils {

    private McpToolUtils() {
    }

    /** 默认页码 */
    public static final int DEFAULT_PAGE_NO = 1;
    /** 默认每页条数，最大 100 */
    public static final int DEFAULT_PAGE_SIZE = 10;
    public static final int MAX_PAGE_SIZE = 100;

    /**
     * 规范化页码，null 或 <=0 时为 {@link #DEFAULT_PAGE_NO}
     */
    public static int defaultPageNo(Integer pageNo) {
        return pageNo != null && pageNo > 0 ? pageNo : DEFAULT_PAGE_NO;
    }

    /**
     * 规范化每页条数，null 或 <=0 或 >100 时为 {@link #DEFAULT_PAGE_SIZE}，上限 {@link #MAX_PAGE_SIZE}
     */
    public static int defaultPageSize(Integer pageSize) {
        return pageSize != null && pageSize > 0 && pageSize <= MAX_PAGE_SIZE ? pageSize : DEFAULT_PAGE_SIZE;
    }
}
