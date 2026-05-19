-- CRM 客户动态信息表
-- 用于存储抓取的企业招聘动态、新闻等

CREATE TABLE IF NOT EXISTS crm_customer_news (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_id BIGINT NOT NULL COMMENT '客户ID',
    source_type VARCHAR(20) NOT NULL COMMENT '来源类型：BOSS/LAGOU/ZHILIAN/NEWS',
    news_type VARCHAR(20) NOT NULL COMMENT '动态类型：JOB/NEWS/FINANCE',
    title VARCHAR(200) COMMENT '标题/岗位名',
    content TEXT COMMENT '内容摘要',
    extra_data JSON COMMENT '扩展数据（薪资、城市等JSON）',
    source_url VARCHAR(500) COMMENT '来源链接',
    publish_time DATETIME COMMENT '发布时间',
    fetch_time DATETIME NOT NULL COMMENT '抓取时间',
    is_new BIT DEFAULT 1 COMMENT '是否新发现',
    is_processed BIT DEFAULT 0 COMMENT '是否已处理',
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    tenant_id BIGINT DEFAULT 1 COMMENT '租户ID',
    deleted BIT DEFAULT 0 COMMENT '是否删除',
    INDEX idx_customer_fetch (customer_id, fetch_time),
    INDEX idx_source_type (source_type),
    INDEX idx_tenant_deleted (tenant_id, deleted)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT '客户动态信息表';