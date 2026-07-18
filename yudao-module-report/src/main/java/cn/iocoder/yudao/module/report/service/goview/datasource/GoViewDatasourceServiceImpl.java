package cn.iocoder.yudao.module.report.service.goview.datasource;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.module.report.controller.admin.goview.datasource.vo.GoViewDatasourceSaveReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.datasource.vo.GoViewDatasourceSchemaRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.datasource.vo.GoViewDatasourceTypeRespVO;
import cn.iocoder.yudao.module.report.convert.goview.datasource.GoViewDatasourceConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.datasource.GoViewDatasourceDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.datasource.GoViewDatasourceMapper;
import cn.iocoder.yudao.module.report.dal.redis.RedisKeyConstants;
import cn.iocoder.yudao.module.report.enums.goview.GoViewDatasourceTypeEnum;
import cn.iocoder.yudao.module.report.service.goview.workspace.GoViewWorkspaceAccessService;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_DATASOURCE_NOT_EXISTS;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_DATASOURCE_NOT_OK;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 数据源 Service 实现类
 *
 * 对标 avue-data blade_visual_db，提供数据源的全生命周期管理与连通性测试
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
@Slf4j
public class GoViewDatasourceServiceImpl implements GoViewDatasourceService {

    private static final int JDBC_LOGIN_TIMEOUT_SECONDS = 10;

    @Resource
    private GoViewDatasourceMapper goViewDatasourceMapper;

    @Resource
    private GoViewWorkspaceAccessService workspaceAccessService;

    @Override
    @CacheEvict(value = RedisKeyConstants.DATASOURCE_LIST, allEntries = true)
    public Long createDatasource(GoViewDatasourceSaveReqVO reqVO) {
        workspaceAccessService.checkWritable(reqVO.getWorkspaceId());
        GoViewDatasourceTypeEnum type = validateDatasourceConfiguration(reqVO);
        GoViewDatasourceDO datasource = GoViewDatasourceConvert.INSTANCE.convert(reqVO);
        datasource.setDbType(type.getType());
        datasource.setDriverClass(type.getDriverClass());
        datasource.setUrl(normalizeJdbcUrl(datasource.getUrl()));
        goViewDatasourceMapper.insert(datasource);
        return datasource.getId();
    }

    @Override
    @CacheEvict(value = RedisKeyConstants.DATASOURCE_LIST, allEntries = true)
    public void updateDatasource(GoViewDatasourceSaveReqVO reqVO) {
        GoViewDatasourceDO oldDatasource = validateDatasourceExists(reqVO.getId(), true);
        GoViewDatasourceTypeEnum type = validateDatasourceConfiguration(reqVO);
        GoViewDatasourceDO updateObj = GoViewDatasourceConvert.INSTANCE.convert(reqVO);
        updateObj.setWorkspaceId(oldDatasource.getWorkspaceId());
        updateObj.setDbType(type.getType());
        updateObj.setDriverClass(type.getDriverClass());
        updateObj.setUrl(normalizeJdbcUrl(updateObj.getUrl()));
        if (StrUtil.isBlank(reqVO.getPassword())) {
            updateObj.setPassword(oldDatasource.getPassword());
        }
        goViewDatasourceMapper.updateById(updateObj);
    }

    @Override
    @CacheEvict(value = RedisKeyConstants.DATASOURCE_LIST, allEntries = true)
    public void deleteDatasource(Long id) {
        validateDatasourceExists(id, true);
        goViewDatasourceMapper.deleteById(id);
    }

    @Override
    public GoViewDatasourceDO getDatasource(Long id) {
        GoViewDatasourceDO datasource = goViewDatasourceMapper.selectById(id);
        if (datasource != null) {
            workspaceAccessService.checkReadable(datasource.getWorkspaceId());
        }
        return datasource;
    }

    @Override
    public List<GoViewDatasourceDO> getDatasourceList(Long workspaceId) {
        List<Long> readableWorkspaceIds;
        if (workspaceId != null) {
            workspaceAccessService.checkReadable(workspaceId);
            readableWorkspaceIds = List.of(workspaceId);
        } else {
            readableWorkspaceIds = workspaceAccessService.getReadableWorkspaceIds();
            if (readableWorkspaceIds.isEmpty()) {
                return List.of();
            }
        }
        return goViewDatasourceMapper.selectList(Wrappers.<GoViewDatasourceDO>lambdaQuery()
                .in(GoViewDatasourceDO::getWorkspaceId, readableWorkspaceIds)
                .orderByAsc(GoViewDatasourceDO::getSort)
                .orderByDesc(GoViewDatasourceDO::getUpdateTime));
    }

    @Override
    public boolean testConnection(GoViewDatasourceSaveReqVO reqVO) {
        if (reqVO.getId() != null) {
            validateDatasourceExists(reqVO.getId(), true);
        } else {
            workspaceAccessService.checkWritable(reqVO.getWorkspaceId());
        }
        GoViewDatasourceTypeEnum type = validateDatasourceConfiguration(reqVO);
        String url = normalizeJdbcUrl(reqVO.getUrl());
        try {
            Class.forName(type.getDriverClass());
            DriverManager.setLoginTimeout(JDBC_LOGIN_TIMEOUT_SECONDS);
        } catch (ClassNotFoundException e) {
            throw exception(GO_VIEW_DATASOURCE_NOT_OK, "驱动类未找到: " + type.getDriverClass());
        }
        try (Connection conn = DriverManager.getConnection(url,
                reqVO.getUsername(), reqVO.getPassword())) {
            return conn.isValid(5);
        } catch (Exception e) {
            log.error("数据源连接测试失败, url={}, error={}", url, e.getMessage());
            throw exception(GO_VIEW_DATASOURCE_NOT_OK, "连接失败，请检查数据源配置");
        }
    }

    @Override
    @CacheEvict(value = RedisKeyConstants.DATASOURCE_LIST, allEntries = true)
    public GoViewDatasourceSchemaRespVO syncSchema(Long id) {
        GoViewDatasourceDO datasource = validateDatasourceExists(id, true);
        loadDriver(datasource.getDriverClass());
        String url = normalizeJdbcUrl(datasource.getUrl());
        DriverManager.setLoginTimeout(JDBC_LOGIN_TIMEOUT_SECONDS);
        try (Connection conn = DriverManager.getConnection(url,
                datasource.getUsername(), datasource.getPassword())) {
            GoViewDatasourceSchemaRespVO schema = readSchema(conn, datasource);
            return schema;
        } catch (Exception e) {
            log.error("同步数据源结构失败, id={}, url={}, error={}", id, url, e.getMessage(), e);
            throw exception(GO_VIEW_DATASOURCE_NOT_OK, "同步失败，请检查数据源配置");
        }
    }

    private String normalizeJdbcUrl(String url) {
        if (StrUtil.isBlank(url)) {
            return url;
        }
        return url.replaceAll("(?i)&amp;", "&")
                .replace("&#38;", "&")
                .trim();
    }

    private GoViewDatasourceDO validateDatasourceExists(Long id, boolean writable) {
        GoViewDatasourceDO datasource = goViewDatasourceMapper.selectById(id);
        if (datasource == null) {
            throw exception(GO_VIEW_DATASOURCE_NOT_EXISTS);
        }
        if (writable) {
            workspaceAccessService.checkWritable(datasource.getWorkspaceId());
        } else {
            workspaceAccessService.checkReadable(datasource.getWorkspaceId());
        }
        return datasource;
    }

    private GoViewDatasourceTypeEnum validateDatasourceConfiguration(GoViewDatasourceSaveReqVO reqVO) {
        GoViewDatasourceTypeEnum type = GoViewDatasourceTypeEnum.byType(reqVO.getDbType());
        if (type == null || StrUtil.isBlank(type.getDriverClass()) || StrUtil.isBlank(reqVO.getUrl())
                || !reqVO.getUrl().startsWith("jdbc:")) {
            throw exception(GO_VIEW_DATASOURCE_NOT_OK, "仅支持服务端已配置的 JDBC 数据源类型");
        }
        if (StrUtil.isNotBlank(reqVO.getDriverClass()) && !type.getDriverClass().equals(reqVO.getDriverClass())) {
            throw exception(GO_VIEW_DATASOURCE_NOT_OK, "驱动类与数据源类型不匹配");
        }
        return type;
    }

    private void loadDriver(String driverClass) {
        if (StrUtil.isBlank(driverClass)) {
            return;
        }
        try {
            Class.forName(driverClass);
        } catch (ClassNotFoundException e) {
            throw exception(GO_VIEW_DATASOURCE_NOT_OK, "驱动类未找到: " + driverClass);
        }
    }

    private GoViewDatasourceSchemaRespVO readSchema(Connection conn, GoViewDatasourceDO datasource) throws SQLException {
        DatabaseMetaData metaData = conn.getMetaData();
        String catalog = conn.getCatalog();
        String schemaPattern = getSchemaPattern(conn, datasource);
        List<GoViewDatasourceSchemaRespVO.TableSchema> tables = new ArrayList<>();
        try (ResultSet rs = metaData.getTables(catalog, schemaPattern, "%", new String[]{"TABLE"})) {
            while (rs.next()) {
                String tableName = rs.getString("TABLE_NAME");
                if (StrUtil.isBlank(tableName) || shouldSkipTable(tableName)) {
                    continue;
                }
                GoViewDatasourceSchemaRespVO.TableSchema table = new GoViewDatasourceSchemaRespVO.TableSchema();
                table.setName(tableName);
                table.setAlias(tableName);
                table.setComment(StrUtil.blankToDefault(rs.getString("REMARKS"), ""));
                table.setFields(readColumns(metaData, catalog, schemaPattern, tableName));
                tables.add(table);
            }
        }
        GoViewDatasourceSchemaRespVO schema = new GoViewDatasourceSchemaRespVO();
        schema.setTables(tables);
        return schema;
    }

    private String getSchemaPattern(Connection conn, GoViewDatasourceDO datasource) {
        try {
            if (StrUtil.containsIgnoreCase(datasource.getDbType(), "postgres")) {
                return conn.getSchema();
            }
            if (StrUtil.containsIgnoreCase(datasource.getDbType(), "oracle")) {
                return StrUtil.isBlank(datasource.getUsername()) ? null : datasource.getUsername().toUpperCase();
            }
        } catch (SQLException ignored) {
            // 部分驱动不支持 getSchema，退回 null 即可
        }
        return null;
    }

    private List<GoViewDatasourceSchemaRespVO.FieldSchema> readColumns(DatabaseMetaData metaData, String catalog,
                                                                       String schemaPattern, String tableName)
            throws SQLException {
        Set<String> primaryKeys = readPrimaryKeys(metaData, catalog, schemaPattern, tableName);
        List<GoViewDatasourceSchemaRespVO.FieldSchema> fields = new ArrayList<>();
        try (ResultSet rs = metaData.getColumns(catalog, schemaPattern, tableName, "%")) {
            while (rs.next()) {
                String columnName = rs.getString("COLUMN_NAME");
                GoViewDatasourceSchemaRespVO.FieldSchema field = new GoViewDatasourceSchemaRespVO.FieldSchema();
                field.setName(columnName);
                field.setLabel(columnName);
                field.setType(StrUtil.blankToDefault(rs.getString("TYPE_NAME"), ""));
                field.setComment(StrUtil.blankToDefault(rs.getString("REMARKS"), ""));
                field.setPrimaryKey(primaryKeys.contains(columnName));
                field.setNullable("YES".equalsIgnoreCase(rs.getString("IS_NULLABLE")));
                fields.add(field);
            }
        }
        return fields;
    }

    private Set<String> readPrimaryKeys(DatabaseMetaData metaData, String catalog, String schemaPattern, String tableName)
            throws SQLException {
        Set<String> primaryKeys = new HashSet<>();
        try (ResultSet rs = metaData.getPrimaryKeys(catalog, schemaPattern, tableName)) {
            while (rs.next()) {
                primaryKeys.add(rs.getString("COLUMN_NAME"));
            }
        }
        return primaryKeys;
    }

    private boolean shouldSkipTable(String tableName) {
        return tableName.startsWith("qrtz_") || tableName.startsWith("act_") || tableName.startsWith("flw_");
    }

    @Override
    @Cacheable(value = RedisKeyConstants.DATASOURCE_TYPE_LIST, key = "'all'")
    public List<GoViewDatasourceTypeRespVO> getDatasourceTypeList() {
        return GoViewDatasourceConvert.INSTANCE.convertTypeList(GoViewDatasourceTypeEnum.allTypes());
    }
}
