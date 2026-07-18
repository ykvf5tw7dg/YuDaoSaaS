package cn.iocoder.yudao.module.report.dal.redis;

/**
 * Report Redis Key 常量类
 *
 * @author 芋道源码
 */
public interface RedisKeyConstants {

    /**
     * 数据源列表的缓存
     * <p>
     * KEY 格式：datasource_list::all
     * VALUE 数据类型：List 数据源列表
     */
    String DATASOURCE_LIST = "datasource_list";

    /**
     * 数据源类型列表的缓存
     * <p>
     * KEY 格式：datasource_type_list::all
     * VALUE 数据类型：List 数据源类型列表
     */
    String DATASOURCE_TYPE_LIST = "datasource_type_list";

}
