-- 企业绑定码管理模块 SQL 脚本
-- 执行此脚本创建相关数据库表

-- Enterprise binding code table
-- Stores the current valid binding code for each enterprise
CREATE TABLE IF NOT EXISTS recruit_company_binding_code (
    id INT AUTO_INCREMENT PRIMARY KEY,
    company_id INT NOT NULL COMMENT 'Company ID, foreign key to recruit_company_info.id',
    binding_code CHAR(6) NOT NULL COMMENT 'Current valid 6-digit binding code',
    code_version INT NOT NULL DEFAULT 1 COMMENT 'Optimistic lock version number for concurrent updates',
    status TINYINT DEFAULT 1 COMMENT 'Status: 1-active, 0-inactive',
    expire_time TIMESTAMP NULL COMMENT 'Optional expiration time for the binding code',
    last_used_time TIMESTAMP NULL COMMENT 'Last time the code was successfully used',
    creator VARCHAR(50) DEFAULT 'system',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updater VARCHAR(50),
    update_time TIMESTAMP NULL ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT DEFAULT 0 COMMENT 'Soft delete: 0-not deleted, 1-deleted',
    tenant_id INT DEFAULT 1,
    
    -- Each company can only have one active binding code
    UNIQUE KEY uk_company_binding (company_id, deleted),
    
    -- Index for quick code lookup during binding verification
    INDEX idx_binding_code (binding_code),
    
    -- Index for company lookup
    INDEX idx_company_id (company_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Enterprise binding code table';

-- Binding attempt record table (for brute-force protection)
CREATE TABLE IF NOT EXISTS recruit_binding_attempt (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL COMMENT 'User ID attempting to bind',
    company_id INT NULL COMMENT 'Target company ID (if known)',
    binding_code VARCHAR(10) NOT NULL COMMENT 'Attempted binding code',
    attempt_result TINYINT NOT NULL COMMENT 'Result: 1-success, 0-failed',
    fail_reason VARCHAR(100) NULL COMMENT 'Failure reason code',
    ip_address VARCHAR(50) NULL COMMENT 'Client IP address',
    device_id VARCHAR(100) NULL COMMENT 'Device identifier',
    creator VARCHAR(50) DEFAULT 'system',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    -- Index for querying user's recent attempts
    INDEX idx_user_attempt_time (user_id, create_time),
    
    -- Index for IP-based rate limiting
    INDEX idx_ip_attempt_time (ip_address, create_time),
    
    -- Index for device-based rate limiting
    INDEX idx_device_attempt_time (device_id, create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Binding attempt record table';