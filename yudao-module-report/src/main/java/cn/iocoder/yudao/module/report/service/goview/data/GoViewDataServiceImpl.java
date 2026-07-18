package cn.iocoder.yudao.module.report.service.goview.data;

import cn.iocoder.yudao.module.report.controller.admin.goview.data.vo.GoViewDataRespVO;
import cn.iocoder.yudao.module.report.service.goview.workspace.GoViewWorkspaceAccessService;
import com.google.common.collect.Maps;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.LinkedList;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.datasource.GoViewDatasourceDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.datasource.GoViewDatasourceMapper;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Locale;
import java.util.regex.Pattern;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.*;


/**
 * GoView 数据 Service 实现类
 *
 * 补充说明：
 * 1. 目前默认使用 jdbcTemplate 查询项目配置的数据源。如果你想查询其它数据源，可以新建对应数据源的 jdbcTemplate 来实现。
 * 2. 默认数据源是 MySQL 关系数据源，可能数据量比较大的情况下，会比较慢，可以考虑后续使用 Click House 等等。
 *
 * @author 芋道源码
 */
@Service
@Validated
@Slf4j
public class GoViewDataServiceImpl implements GoViewDataService {

    private static final int DEFAULT_MAX_ROWS = 1000;
    private static final int ABSOLUTE_MAX_ROWS = 10000;
    private static final int QUERY_TIMEOUT_SECONDS = 30;
    private static final int JDBC_LOGIN_TIMEOUT_SECONDS = 10;
    private static final long MAX_RESPONSE_CHARS = 5_000_000L;
    private static final Pattern FORBIDDEN_SQL = Pattern.compile(
            "(?is)\\b(insert|update|delete|drop|alter|truncate|create|grant|revoke|call|execute|merge|copy|vacuum|attach|detach)\\b"
                    + "|\\binto\\s+(outfile|dumpfile)\\b|\\bfor\\s+update\\b|\\block\\s+in\\s+share\\s+mode\\b"
                    + "|\\b(sleep|benchmark|pg_sleep|load_file|dblink|lo_import|lo_export|sys_eval|sys_exec|xp_cmdshell|openrowset|opendatasource)\\s*\\(");

    @Resource
    private JdbcTemplate jdbcTemplate;

    @Resource
    private GoViewDatasourceMapper datasourceMapper;

    @Resource
    private GoViewWorkspaceAccessService workspaceAccessService;

    @Override
    public GoViewDataRespVO getDataBySQL(String sql) {
        return executeDefaultDatasource(sql, DEFAULT_MAX_ROWS);
    }

    private GoViewDataRespVO executeDefaultDatasource(String sql, int rowLimit) {
        validateReadOnlySql(sql);
        return jdbcTemplate.query(connection -> {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setMaxRows(rowLimit);
            statement.setQueryTimeout(QUERY_TIMEOUT_SECONDS);
            return statement;
        }, this::toResponse);
    }

    @Override
    public GoViewDataRespVO getDataBySQL(Long datasourceId, String sql, Integer maxRows) {
        validateReadOnlySql(sql);
        if (datasourceId == null) {
            return executeDefaultDatasource(sql, clampRows(maxRows));
        }
        GoViewDatasourceDO datasource = datasourceMapper.selectById(datasourceId);
        if (datasource == null) throw exception(GO_VIEW_DATASOURCE_NOT_EXISTS);
        workspaceAccessService.checkReadable(datasource.getWorkspaceId());
        int rowLimit = clampRows(maxRows);
        try {
            if (datasource.getDriverClass() != null) Class.forName(datasource.getDriverClass());
            DriverManager.setLoginTimeout(JDBC_LOGIN_TIMEOUT_SECONDS);
            try (Connection connection = DriverManager.getConnection(datasource.getUrl(), datasource.getUsername(), datasource.getPassword())) {
                connection.setReadOnly(true);
                connection.setAutoCommit(false);
                try (Statement statement = connection.createStatement()) {
                    statement.setMaxRows(rowLimit);
                    statement.setQueryTimeout(QUERY_TIMEOUT_SECONDS);
                    try (ResultSet rs = statement.executeQuery(sql)) {
                        GoViewDataRespVO response = toResponse(rs);
                        connection.rollback();
                        return response;
                    }
                }
            }
        } catch (Exception e) {
            log.error("GoView 数据源 SQL 查询失败, datasourceId={}", datasourceId, e);
            throw exception(GO_VIEW_DATASOURCE_NOT_OK, "SQL 查询失败");
        }
    }

    @Override
    public GoViewDataRespVO previewTable(Long datasourceId, String tableName, Integer maxRows) {
        GoViewDatasourceDO datasource = datasourceMapper.selectById(datasourceId);
        if (datasource == null) {
            throw exception(GO_VIEW_DATASOURCE_NOT_EXISTS);
        }
        workspaceAccessService.checkReadable(datasource.getWorkspaceId());
        int rowLimit = clampRows(maxRows);
        try {
            Class.forName(datasource.getDriverClass());
            DriverManager.setLoginTimeout(JDBC_LOGIN_TIMEOUT_SECONDS);
            try (Connection connection = DriverManager.getConnection(
                    datasource.getUrl(), datasource.getUsername(), datasource.getPassword())) {
                connection.setReadOnly(true);
                connection.setAutoCommit(false);
                String qualifiedTable = resolveQualifiedTable(connection, tableName);
                try (Statement statement = connection.createStatement()) {
                    statement.setMaxRows(rowLimit);
                    statement.setQueryTimeout(QUERY_TIMEOUT_SECONDS);
                    try (ResultSet rs = statement.executeQuery("SELECT * FROM " + qualifiedTable)) {
                        GoViewDataRespVO response = toResponse(rs);
                        connection.rollback();
                        return response;
                    }
                }
            }
        } catch (Exception e) {
            log.error("GoView 数据表预览失败, datasourceId={}, tableName={}", datasourceId, tableName, e);
            throw exception(GO_VIEW_DATASOURCE_NOT_OK, "数据表预览失败");
        }
    }

    private GoViewDataRespVO toResponse(ResultSet rs) throws SQLException {
        ResultSetMetaData metaData = rs.getMetaData();
        int count = metaData.getColumnCount();
        GoViewDataRespVO response = new GoViewDataRespVO();
        response.setDimensions(new LinkedList<>());
        for (int i = 1; i <= count; i++) response.getDimensions().add(metaData.getColumnLabel(i));
        response.setSource(new LinkedList<>());
        long responseChars = 0;
        while (rs.next()) {
            Map<String, Object> row = Maps.newLinkedHashMapWithExpectedSize(count);
            for (int i = 1; i <= count; i++) {
                Object value = rs.getObject(i);
                responseChars += value == null ? 4 : String.valueOf(value).length();
                if (responseChars > MAX_RESPONSE_CHARS) {
                    throw new SQLException("查询结果超过允许的响应大小");
                }
                row.put(metaData.getColumnLabel(i), value);
            }
            response.getSource().add(row);
        }
        return response;
    }

    private void validateReadOnlySql(String sql) {
        if (sql == null) throw exception(GO_VIEW_SQL_ONLY_SELECT);
        String normalized = sql.replaceAll("(?s)/\\*.*?\\*/", " ")
                .replaceAll("(?m)--.*$", " ").trim().toLowerCase(Locale.ROOT);
        if (!(normalized.startsWith("select ") || normalized.startsWith("with "))
                || normalized.substring(0, Math.max(0, normalized.length() - 1)).contains(";")
                || FORBIDDEN_SQL.matcher(normalized).find()) {
            throw exception(GO_VIEW_SQL_ONLY_SELECT);
        }
    }

    private int clampRows(Integer maxRows) {
        return Math.max(1, Math.min(maxRows == null ? DEFAULT_MAX_ROWS : maxRows, ABSOLUTE_MAX_ROWS));
    }

    private String resolveQualifiedTable(Connection connection, String requestedTable) throws SQLException {
        DatabaseMetaData metaData = connection.getMetaData();
        String quote = metaData.getIdentifierQuoteString();
        quote = quote == null ? "" : quote.trim();
        try (ResultSet tables = metaData.getTables(connection.getCatalog(), null, null, new String[]{"TABLE", "VIEW"})) {
            while (tables.next()) {
                String tableName = tables.getString("TABLE_NAME");
                if (!requestedTable.equals(tableName)) {
                    continue;
                }
                String schema = tables.getString("TABLE_SCHEM");
                String quotedTable = quoteIdentifier(tableName, quote);
                return schema == null || schema.isBlank()
                        ? quotedTable : quoteIdentifier(schema, quote) + "." + quotedTable;
            }
        }
        throw new SQLException("数据表不存在");
    }

    private String quoteIdentifier(String identifier, String quote) {
        if (quote.isEmpty()) {
            if (!identifier.matches("[A-Za-z0-9_$]+")) {
                throw new IllegalArgumentException("数据库不支持安全引用该表名");
            }
            return identifier;
        }
        return quote + identifier.replace(quote, quote + quote) + quote;
    }

}
