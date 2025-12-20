-- 为labor_employee表添加企业微信UserID字段
ALTER TABLE labor_employee 
ADD COLUMN wechat_user_id VARCHAR(64) COMMENT '企业微信UserID',
ADD UNIQUE INDEX idx_wechat_user_id (wechat_user_id);
