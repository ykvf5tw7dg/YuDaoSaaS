package cn.iocoder.yudao.server.config;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Profile;
import org.springframework.context.event.EventListener;
import org.springframework.core.io.Resource;
import org.springframework.jdbc.datasource.init.ScriptUtils;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * H2 数据库 Schema 初始化器
 * 仅在 local 环境下执行（使用 H2 内存数据库）
 */
@Component
@Profile("local")  // 只在 local profile 下激活
public class H2SchemaInitializer {

    private final Resource schemaScript;
    private final DataSource dataSource;
    private boolean initialized = false;

    public H2SchemaInitializer(
        @org.springframework.beans.factory.annotation.Value("classpath:schema.sql") Resource schemaScript,
        DataSource dataSource) {
        this.schemaScript = schemaScript;
        this.dataSource = dataSource;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void initSchema() {
        if (initialized) {
            return;
        }
        
        System.out.println("=== Initializing H2 database schema (post-Flowable)... ===");
        try (Connection conn = dataSource.getConnection()) {
            boolean autoCommit = conn.getAutoCommit();
            conn.setAutoCommit(true);
            
            ScriptUtils.executeSqlScript(conn, schemaScript);
            
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SHOW TABLES")) {
                int tableCount = 0;
                while (rs.next()) {
                    tableCount++;
                }
                System.out.println("=== H2 database schema initialized successfully. Total tables: " + tableCount + " ===");
            }
            
            conn.setAutoCommit(autoCommit);
            initialized = true;
        } catch (Exception e) {
            System.err.println("=== Failed to initialize H2 schema: " + e.getMessage() + " ===");
            e.printStackTrace();
        }
    }
}
