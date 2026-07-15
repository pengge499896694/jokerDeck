-- JokerDeck database schema
-- 注意：不要在此写 CREATE DATABASE / USE，数据库由数据源连接串指定（默认 codexedu）。
-- 若在这里 USE 到别的库，建表和种子数据会写进错误的库，导致应用读不到新表/新列。

CREATE TABLE IF NOT EXISTS tools (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  category_name VARCHAR(64) NOT NULL,
  name VARCHAR(128) NOT NULL UNIQUE,
  description TEXT NOT NULL,
  icon VARCHAR(64) NOT NULL DEFAULT 'Tool',
  route VARCHAR(255) NOT NULL DEFAULT '',
  required_plan VARCHAR(64) NOT NULL DEFAULT '体验会员',
  sort_order INT NOT NULL DEFAULT 0,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(64) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  nickname VARCHAR(64) NOT NULL DEFAULT '',
  email VARCHAR(255) NOT NULL DEFAULT '',
  registered_ip VARCHAR(64) NOT NULL DEFAULT '',
  role_name VARCHAR(64) NOT NULL DEFAULT '普通用户',
  member_plan VARCHAR(64) NOT NULL DEFAULT '体验会员',
  member_expires_at DATETIME NULL,
  level_name VARCHAR(64) NOT NULL DEFAULT '入门 Lv.1',
  status VARCHAR(16) NOT NULL DEFAULT '启用',
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS roles (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  code VARCHAR(64) NOT NULL UNIQUE,
  name VARCHAR(64) NOT NULL,
  description TEXT NOT NULL,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS permissions (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  code VARCHAR(64) NOT NULL UNIQUE,
  name VARCHAR(64) NOT NULL,
  module_name VARCHAR(64) NOT NULL,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS role_permissions (
  role_id BIGINT NOT NULL,
  permission_code VARCHAR(64) NOT NULL,
  PRIMARY KEY (role_id, permission_code)
);

CREATE TABLE IF NOT EXISTS redeem_codes (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  code VARCHAR(128) NOT NULL UNIQUE,
  plan_name VARCHAR(64) NOT NULL,
  assigned_by VARCHAR(64) NOT NULL DEFAULT '',
  assigned_to VARCHAR(64) NOT NULL DEFAULT '',
  status VARCHAR(32) NOT NULL DEFAULT '未使用',
  expires_at DATETIME NULL,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS member_plans (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  code VARCHAR(64) NOT NULL UNIQUE,
  name VARCHAR(64) NOT NULL,
  days INT NOT NULL DEFAULT 30,
  description TEXT NOT NULL,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS levels (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(64) NOT NULL UNIQUE,
  min_points INT NOT NULL DEFAULT 0,
  benefits TEXT NOT NULL,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS documents (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(255) NOT NULL,
  category VARCHAR(64) NOT NULL DEFAULT '配置文档',
  content LONGTEXT NOT NULL,
  status VARCHAR(16) NOT NULL DEFAULT '有效',
  created_by VARCHAR(64) NOT NULL DEFAULT '',
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 知识教学：名词科普 / 入门讲解（如「K12 是什么」），后台可维护，前台免费查看
CREATE TABLE IF NOT EXISTS knowledge_articles (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(255) NOT NULL,
  category VARCHAR(64) NOT NULL DEFAULT '名词科普',
  summary VARCHAR(500) NOT NULL DEFAULT '',
  content LONGTEXT NOT NULL,
  status VARCHAR(16) NOT NULL DEFAULT '有效',
  sort_order INT NOT NULL DEFAULT 0,
  created_by VARCHAR(64) NOT NULL DEFAULT '',
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS announcements (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(255) NOT NULL,
  category VARCHAR(32) NOT NULL DEFAULT '公告',
  content LONGTEXT NOT NULL,
  status VARCHAR(16) NOT NULL DEFAULT '有效',
  pinned TINYINT(1) NOT NULL DEFAULT 0,
  read_version INT NOT NULL DEFAULT 1,
  expires_at DATETIME NULL,
  push_count INT NOT NULL DEFAULT 0,
  last_push_at DATETIME NULL,
  last_push_recipients INT NOT NULL DEFAULT 0,
  created_by VARCHAR(64) NOT NULL DEFAULT '',
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

SET @stmt = NULL;
SELECT IF(
  NOT EXISTS(SELECT 1 FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='announcements' AND COLUMN_NAME='pinned'),
  'ALTER TABLE announcements ADD COLUMN pinned TINYINT(1) NOT NULL DEFAULT 0 AFTER status',
  'SELECT 1'
) INTO @stmt;
PREPARE stmt FROM @stmt;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

SET @stmt = NULL;
SELECT IF(
  NOT EXISTS(SELECT 1 FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='announcements' AND COLUMN_NAME='read_version'),
  'ALTER TABLE announcements ADD COLUMN read_version INT NOT NULL DEFAULT 1 AFTER pinned',
  'SELECT 1'
) INTO @stmt;
PREPARE stmt FROM @stmt;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

CREATE TABLE IF NOT EXISTS wool_tokens (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(128) NOT NULL,
  category VARCHAR(32) NOT NULL DEFAULT '其他',
  group_name VARCHAR(32) NOT NULL DEFAULT 'Claude Code',
  token_value VARCHAR(1024) NOT NULL DEFAULT '',
  base_url VARCHAR(255) NOT NULL DEFAULT '',
  note VARCHAR(500) NOT NULL DEFAULT '',
  available_models VARCHAR(1000) NOT NULL DEFAULT '',
  model_image LONGTEXT NULL,
  total_quota VARCHAR(64) NOT NULL DEFAULT '',
  remaining_quota VARCHAR(64) NOT NULL DEFAULT '',
  status VARCHAR(16) NOT NULL DEFAULT '可用',
  expires_at DATETIME NULL,
  sort_order INT NOT NULL DEFAULT 0,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 迁移：老库的 wool_tokens 补 group_name / total_quota / remaining_quota 列
SET @stmt = NULL;
SELECT IF(
  NOT EXISTS(SELECT 1 FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='wool_tokens' AND COLUMN_NAME='group_name'),
  'ALTER TABLE wool_tokens ADD COLUMN group_name VARCHAR(32) NOT NULL DEFAULT ''Claude Code'' AFTER category',
  'SELECT 1'
) INTO @stmt;
PREPARE stmt FROM @stmt;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

SET @stmt = NULL;
SELECT IF(
  NOT EXISTS(SELECT 1 FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='wool_tokens' AND COLUMN_NAME='available_models'),
  'ALTER TABLE wool_tokens ADD COLUMN available_models VARCHAR(1000) NOT NULL DEFAULT '''' AFTER note',
  'SELECT 1'
) INTO @stmt;
PREPARE stmt FROM @stmt;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

SET @stmt = NULL;
SELECT IF(
  NOT EXISTS(SELECT 1 FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='wool_tokens' AND COLUMN_NAME='model_image'),
  'ALTER TABLE wool_tokens ADD COLUMN model_image LONGTEXT NULL AFTER available_models',
  'SELECT 1'
) INTO @stmt;
PREPARE stmt FROM @stmt;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

SET @stmt = NULL;
SELECT IF(
  NOT EXISTS(SELECT 1 FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='wool_tokens' AND COLUMN_NAME='total_quota'),
  'ALTER TABLE wool_tokens ADD COLUMN total_quota VARCHAR(64) NOT NULL DEFAULT '''' AFTER model_image',
  'SELECT 1'
) INTO @stmt;
PREPARE stmt FROM @stmt;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

SET @stmt = NULL;
SELECT IF(
  NOT EXISTS(SELECT 1 FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='wool_tokens' AND COLUMN_NAME='remaining_quota'),
  'ALTER TABLE wool_tokens ADD COLUMN remaining_quota VARCHAR(64) NOT NULL DEFAULT '''' AFTER total_quota',
  'SELECT 1'
) INTO @stmt;
PREPARE stmt FROM @stmt;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

CREATE TABLE IF NOT EXISTS mail_settings (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  enabled TINYINT(1) NOT NULL DEFAULT 0,
  host VARCHAR(128) NOT NULL DEFAULT '',
  port INT NOT NULL DEFAULT 465,
  username VARCHAR(128) NOT NULL DEFAULT '',
  password VARCHAR(255) NOT NULL DEFAULT '',
  ssl_enable TINYINT(1) NOT NULL DEFAULT 1,
  from_name VARCHAR(128) NOT NULL DEFAULT 'JokerDeck',
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 站点介绍：单行配置(id=1)，前台「网站介绍」弹框展示的富文本内容
CREATE TABLE IF NOT EXISTS site_settings (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  intro_title VARCHAR(128) NOT NULL DEFAULT '网站介绍',
  intro_content MEDIUMTEXT,
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
INSERT INTO site_settings (id, intro_title, intro_content)
SELECT 1, '网站介绍', ''
WHERE NOT EXISTS (SELECT 1 FROM site_settings WHERE id = 1);

CREATE TABLE IF NOT EXISTS subscribers (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  email VARCHAR(255) NOT NULL UNIQUE,
  status VARCHAR(32) NOT NULL DEFAULT '已订阅',
  remark VARCHAR(128) NOT NULL DEFAULT '',
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 迁移：老库的 subscribers 可能没有 remark 列，补上，否则 findAll 查询 remark 会报错、列表整体查不出来
SET @stmt = NULL;
SELECT IF(
  NOT EXISTS(SELECT 1 FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='subscribers' AND COLUMN_NAME='remark'),
  'ALTER TABLE subscribers ADD COLUMN remark VARCHAR(128) NOT NULL DEFAULT '''' AFTER status',
  'SELECT 1'
) INTO @stmt;
PREPARE stmt FROM @stmt;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- 迁移：老库的 subscribers 可能没有 updated_at 列，补上
SET @stmt = NULL;
SELECT IF(
  NOT EXISTS(SELECT 1 FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='subscribers' AND COLUMN_NAME='updated_at'),
  'ALTER TABLE subscribers ADD COLUMN updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP',
  'SELECT 1'
) INTO @stmt;
PREPARE stmt FROM @stmt;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

CREATE TABLE IF NOT EXISTS subscriber_groups (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(64) NOT NULL UNIQUE,
  sort_order INT NOT NULL DEFAULT 0,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS subscriber_group_members (
  group_id BIGINT NOT NULL,
  subscriber_id BIGINT NOT NULL,
  PRIMARY KEY (group_id, subscriber_id)
);

CREATE TABLE IF NOT EXISTS email_verify_codes (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  email VARCHAR(255) NOT NULL,
  code VARCHAR(32) NOT NULL,
  expired_at DATETIME NOT NULL,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_verify_email (email)
);

CREATE TABLE IF NOT EXISTS ip_whitelist (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  ip VARCHAR(64) NOT NULL,
  note VARCHAR(255) NOT NULL DEFAULT '',
  created_by VARCHAR(64) NOT NULL DEFAULT '',
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('AI 工具', 'AI 模型工坊', 'Gemini / GPT / Claude / Grok / 豆包 / Kimi 模型对比与提示词生成', 'Cpu', '/tool/ai-guide', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('AI 工具', '万能提示词库', '文本创作、图片生成、视频生成、方案规划 四大类提示词模板', 'Edit', '/tool/ai-guide', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('DevOps 工具', 'Docker 实战教程', '从零开始学习 Docker 容器化部署，涵盖 MySQL、Redis、Nginx、Java', 'Tools', '/tool/docker', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('开发教程', 'OpenCode CLI 教程', '从 Node.js 安装到 AI 编程助手，学会用 OpenCode 高效开发', 'Reading', '/tool/opencode', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('开发教程', 'Codex 学习路径', '提示词、代码理解、项目交付 — 把 AI 编程能力拆成可练习的课程', 'Files', '/tool/codex', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('DevOps 工具', 'Docker 镜像加速配置', '国内 Docker 镜像源配置（daocloud / 163 / 百度）', 'Tools', '/tool/docker', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('开发教程', 'Claude 安装教程', 'Claude Desktop + Claude Code CLI 零基础安装使用教程（Windows/macOS）', 'Cpu', '/tool/claude-setup', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('开发教程', 'CC Switch 教程', '跨平台 API 提供商切换工具，可视化配置 Claude / Codex / Gemini CLI', 'Switch', '/tool/ccswitch', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('开发教程', 'Codex++ 教程', 'Codex 桌面版增强启动器，解锁插件 / 会话管理 / 多供应商', 'Lightning', '/tool/codex-plus-plus', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('AI 工具', 'AI 短剧制作教程', '从脚本到成片的短剧生成工作流，降低视频创作门槛', 'VideoCamera', '/tool/ai-short-drama', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('AI 工具', 'Dify AI 应用搭建', '零代码搭建 AI 助手、工作流和知识库，快速落地业务场景', 'Monitor', '/tool/dify', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('开发教程', 'Ollama 本地模型部署', '在本地机器一键部署开源大模型，保护数据隐私', 'Cpu', '/tool/ollama', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('AI 编程', 'Cursor AI 编辑器', 'AI 原生代码编辑器，内置补全、Chat、Agent 和自动化重构', 'Edit', '/tool/cursor', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('AI 工具', 'AI 搜索工具', '快速检索 AI 工具、教程和实用站点，提升信息收集效率', 'Search', '/tool/ai-search', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('AI 工具', 'ComfyUI 工作流教程', '可视化工作流搭建 Stable Diffusion 工作流，支持图片/视频生成', 'Picture', '/tool/comfyui', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('AI 工具', 'AI 数字人制作教程', '数字人直播、播报和分身方案，适合短视频和直播场景', 'User', '/tool/digital-human', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('AI 工具', 'Suno AI 音乐生成', '文字/歌词生成音乐，快速制作播客、短视频配乐和背景音乐', 'Headset', '/tool/suno', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('办公效率', 'WPS AI 办公教程', 'WPS 里使用 AI 生成 PPT、文档、表格和智能摘要', 'Document', '/tool/wps-ai', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('AI 工具', 'DeepSeek 小白教程', 'DeepSeek 模型使用、提示词技巧和联网搜索入门', 'MagicStick', '/tool/deepseek', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('AI 编程', 'GitHub Copilot 教程', 'Copilot 安装、提示词技巧和团队最佳实践', 'Share', '/tool/copilot', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('AI 工具', 'Midjourney 教程', 'Midjourney 提示词、参数、风格和商业使用注意事项', 'PictureFilled', '/tool/midjourney', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('AI 工具', 'ChatGPT 使用教程', 'ChatGPT 账号、插件、GPTs 和日常提效用法', 'ChatDotSquare', '/tool/chatgpt', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('AI 工具', '可灵 AI 视频生成', '文生视频、图生视频和口型同步入门教程', 'VideoPlay', '/tool/keling', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('AI 编程', 'Vibe Coding 氛围编程', '用音乐、灯光和 AI 辅助提升编码状态与创造力', 'Light', '/tool/vibe-coding', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('开发教程', 'MCP 工具开发教程', '为 AI 工具扩展自定义能力，学习 Model Context Protocol', 'Connection', '/tool/mcp', '体验会员');

INSERT IGNORE INTO users (username, password, nickname, email, registered_ip, role_name, member_plan, member_expires_at, level_name, status) VALUES ('admin', 'admin123', '超级管理员', '', '', '超级管理员', '永久会员', '2099-12-31', '大师 Lv.5', '启用') ON DUPLICATE KEY UPDATE password=VALUES(password), nickname=VALUES(nickname), email=VALUES(email), registered_ip=VALUES(registered_ip), role_name=VALUES(role_name), member_plan=VALUES(member_plan), member_expires_at=VALUES(member_expires_at), level_name=VALUES(level_name), status=VALUES(status);
INSERT IGNORE INTO users (username, password, nickname, email, registered_ip, role_name, member_plan, member_expires_at, level_name, status) VALUES ('manager01', 'manager123', '课程管理员', '', '', '管理员', '年度会员', '2026-12-31', '进阶 Lv.3', '启用') ON DUPLICATE KEY UPDATE password=VALUES(password), nickname=VALUES(nickname), email=VALUES(email), registered_ip=VALUES(registered_ip), role_name=VALUES(role_name), member_plan=VALUES(member_plan), member_expires_at=VALUES(member_expires_at), level_name=VALUES(level_name), status=VALUES(status);
INSERT IGNORE INTO users (username, password, nickname, email, registered_ip, role_name, member_plan, member_expires_at, level_name, status) VALUES ('student01', 'student123', 'AI 小白用户', 'student@test.com', '', '普通用户', '体验会员', '2026-06-10', '入门 Lv.1', '启用') ON DUPLICATE KEY UPDATE password=VALUES(password), nickname=VALUES(nickname), email=VALUES(email), registered_ip=VALUES(registered_ip), role_name=VALUES(role_name), member_plan=VALUES(member_plan), member_expires_at=VALUES(member_expires_at), level_name=VALUES(level_name), status=VALUES(status);

INSERT IGNORE INTO roles (code, name, description) VALUES ('SUPER_ADMIN', '超级管理员', '唯一账号 admin，拥有全部权限');
INSERT IGNORE INTO roles (code, name, description) VALUES ('ADMIN', '管理员', '管理用户、会员和兑换码');
INSERT IGNORE INTO roles (code, name, description) VALUES ('USER', '普通用户', '学习课程、兑换会员、查看等级');

INSERT IGNORE INTO permissions (code, name, module_name) VALUES ('user:read', '查看用户', '用户管理');
INSERT IGNORE INTO permissions (code, name, module_name) VALUES ('role:write', '维护角色', '权限管理');
INSERT IGNORE INTO permissions (code, name, module_name) VALUES ('member:write', '维护会员', '会员管理');
INSERT IGNORE INTO permissions (code, name, module_name) VALUES ('code:write', '分配兑换码', '兑换码');
INSERT IGNORE INTO permissions (code, name, module_name) VALUES ('code:redeem', '兑换会员', '前台权益');

INSERT IGNORE INTO role_permissions (role_id, permission_code) VALUES (1, 'user:read');
INSERT IGNORE INTO role_permissions (role_id, permission_code) VALUES (1, 'role:write');
INSERT IGNORE INTO role_permissions (role_id, permission_code) VALUES (1, 'member:write');
INSERT IGNORE INTO role_permissions (role_id, permission_code) VALUES (1, 'code:write');
INSERT IGNORE INTO role_permissions (role_id, permission_code) VALUES (1, 'code:redeem');
INSERT IGNORE INTO role_permissions (role_id, permission_code) VALUES (2, 'user:read');
INSERT IGNORE INTO role_permissions (role_id, permission_code) VALUES (2, 'member:write');
INSERT IGNORE INTO role_permissions (role_id, permission_code) VALUES (2, 'code:write');
INSERT IGNORE INTO role_permissions (role_id, permission_code) VALUES (3, 'code:redeem');

INSERT IGNORE INTO redeem_codes (code, plan_name, assigned_by, status, expires_at) VALUES ('CODEX-TRIAL-2026', '体验会员', 'admin', '未使用', '2026-12-31');
INSERT IGNORE INTO redeem_codes (code, plan_name, assigned_by, status, expires_at) VALUES ('CODEX-YEAR-MANAGER', '年度会员', 'admin', '已分配', '2026-10-01');

INSERT IGNORE INTO member_plans (code, name, days, description) VALUES ('TRIAL', '体验会员', 7, '适合首次学习 Codex 的新用户');
INSERT IGNORE INTO member_plans (code, name, days, description) VALUES ('MONTHLY', '月度会员', 31, '解锁完整教程与实战案例');
INSERT IGNORE INTO member_plans (code, name, days, description) VALUES ('YEARLY', '年度会员', 365, '适合团队长期学习和训练');

INSERT IGNORE INTO levels (name, min_points, benefits) VALUES ('入门 Lv.1', 0, '基础教程、学习打卡');
INSERT IGNORE INTO levels (name, min_points, benefits) VALUES ('进阶 Lv.3', 800, '项目案例、提示词模板');
INSERT IGNORE INTO levels (name, min_points, benefits) VALUES ('大师 Lv.5', 3000, '高级工作流、后台运营工具');

-- 邮件设置固定单行(id=1)：不存在才插入，避免每次启动覆盖已保存的授权码；也确保 UPDATE ... WHERE id=1 一定命中
INSERT INTO mail_settings (id, enabled, host, port, username, password, ssl_enable, from_name)
SELECT 1, 0, '', 465, '', '', 1, 'JokerDeck'
WHERE NOT EXISTS (SELECT 1 FROM mail_settings WHERE id = 1);

-- 不再自动写入测试订阅者：以往这里种子的 student@test.com 会让"订阅者"列表凭空多出一个不明邮箱
