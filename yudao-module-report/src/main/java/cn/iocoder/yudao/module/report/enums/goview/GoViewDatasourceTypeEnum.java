package cn.iocoder.yudao.module.report.enums.goview;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.List;

/**
 * GoView 数据源类型枚举
 *
 * 定义支持的数据库类型及其默认驱动类名、JDBC URL 模板、默认端口
 */
@Getter
@AllArgsConstructor
public enum GoViewDatasourceTypeEnum {

    MYSQL_5_5("mysql_5_5", "MySQL 5.5",
            "com.mysql.jdbc.Driver",
            "jdbc:mysql://{host}:{port}/{database}?useSSL=false&characterEncoding=utf8",
            3306),

    MYSQL_5_7("mysql_5_7", "MySQL 5.7+",
            "com.mysql.cj.jdbc.Driver",
            "jdbc:mysql://{host}:{port}/{database}?useSSL=false&serverTimezone=Asia/Shanghai&characterEncoding=utf8",
            3306),

    TIDB("tidb", "TiDB",
            "com.mysql.cj.jdbc.Driver",
            "jdbc:mysql://{host}:{port}/{database}?useSSL=false",
            4000),

    ORACLE("oracle", "Oracle",
            "oracle.jdbc.OracleDriver",
            "jdbc:oracle:thin:@//{host}:{port}/{database}",
            1521),

    SQLSERVER("sqlserver", "SQL Server",
            "com.microsoft.sqlserver.jdbc.SQLServerDriver",
            "jdbc:sqlserver://{host}:{port};databaseName={database}",
            1433),

    POSTGRESQL("postgresql", "PostgreSQL",
            "org.postgresql.Driver",
            "jdbc:postgresql://{host}:{port}/{database}",
            5432),

    MARIADB("mariadb", "MariaDB",
            "org.mariadb.jdbc.Driver",
            "jdbc:mariadb://{host}:{port}/{database}",
            3306),

    DM("dm", "达梦",
            "dm.jdbc.driver.DmDriver",
            "jdbc:dm://{host}:{port}/{database}",
            5236),

    KINGBASE("kingbase", "人大金仓",
            "com.kingbase8.Driver",
            "jdbc:kingbase8://{host}:{port}/{database}",
            54321),

    SHENTONG("shentong", "神通",
            "com.oscar.Driver",
            "jdbc:oscar://{host}:{port}/{database}",
            2003),

    DB2("db2", "DB2",
            "com.ibm.db2.jcc.DB2Driver",
            "jdbc:db2://{host}:{port}/{database}",
            50000),

    HSQLDB("hsqldb", "HSQLDB",
            "org.hsqldb.jdbcDriver",
            "jdbc:hsqldb:hsql://{host}:{port}/{database}",
            9001),

    DERBY("derby", "Derby",
            "org.apache.derby.jdbc.ClientDriver",
            "jdbc:derby://{host}:{port}/{database}",
            1527),

    H2("h2", "H2",
            "org.h2.Driver",
            "jdbc:h2:tcp://{host}:{port}/{database}",
            9092),

    CLICKHOUSE("clickhouse", "ClickHouse",
            "com.clickhouse.jdbc.ClickHouseDriver",
            "jdbc:clickhouse://{host}:{port}/{database}",
            8123),

    TDENGINE("tdengine", "TDengine",
            "com.taosdata.jdbc.TSDBDriver",
            "jdbc:TAOS://{host}:{port}/{database}",
            6030),

    REDIS("redis", "Redis",
            "",
            "redis://{host}:{port}",
            6379),

    MONGODB("mongodb", "MongoDB",
            "",
            "mongodb://{host}:{port}/{database}",
            27017),

    ELASTICSEARCH("elasticsearch", "Elasticsearch",
            "",
            "http://{host}:{port}",
            9200),

    DORIS("doris", "Doris",
            "com.mysql.cj.jdbc.Driver",
            "jdbc:mysql://{host}:{port}/{database}",
            9030),

    SQLITE("sqlite", "SQLite",
            "org.sqlite.JDBC",
            "jdbc:sqlite:{database}",
            null),

    OTHER("other", "其他数据库",
            "",
            "jdbc:{type}://{host}:{port}/{database}",
            null);

    private final String type;
    private final String displayName;
    private final String driverClass;
    private final String urlTemplate;
    private final Integer defaultPort;

    public String resolveUrl(String host, Integer port, String database) {
        if (urlTemplate == null || urlTemplate.isEmpty()) {
            return "";
        }
        String resolved = urlTemplate;
        if (host != null) {
            resolved = resolved.replace("{host}", host);
        }
        if (port != null) {
            resolved = resolved.replace("{port}", String.valueOf(port));
        }
        if (database != null) {
            resolved = resolved.replace("{database}", database);
        }
        return resolved;
    }

    public static GoViewDatasourceTypeEnum byType(String type) {
        if (type == null) {
            return null;
        }
        if ("mysql".equalsIgnoreCase(type)) {
            return MYSQL_5_7;
        }
        for (GoViewDatasourceTypeEnum e : values()) {
            if (e.type.equalsIgnoreCase(type)) {
                return e;
            }
        }
        return null;
    }

    public static List<GoViewDatasourceTypeEnum> allTypes() {
        return Arrays.asList(values());
    }
}
