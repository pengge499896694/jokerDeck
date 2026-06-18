CREATE TABLE IF NOT EXISTS users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(64) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL DEFAULT '',
  nickname VARCHAR(64) NOT NULL,
  email VARCHAR(255) NOT NULL DEFAULT '',
  registered_ip VARCHAR(64) NOT NULL DEFAULT '',
  role_name VARCHAR(64) NOT NULL,
  member_plan VARCHAR(64) NOT NULL,
  member_expires_at DATE NULL,
  level_name VARCHAR(64) NOT NULL,
  status VARCHAR(16) NOT NULL,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Migration: rename password_hash → password if old column exists
SET @stmt = NULL;
SELECT IF(
  EXISTS(SELECT * FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='users' AND COLUMN_NAME='password_hash'),
  'ALTER TABLE users CHANGE password_hash password VARCHAR(255) NOT NULL DEFAULT \'\'',
  'SELECT 1'
) INTO @stmt;
PREPARE stmt FROM @stmt;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- Migration: add missing password column
SET @stmt = NULL;
SELECT IF(
  NOT EXISTS(SELECT * FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='users' AND COLUMN_NAME='password'),
  'ALTER TABLE users ADD COLUMN password VARCHAR(255) NOT NULL DEFAULT \'\' AFTER username',
  'SELECT 1'
) INTO @stmt;
PREPARE stmt FROM @stmt;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- Migration: add missing member_expires_at column
SET @stmt = NULL;
SELECT IF(
  NOT EXISTS(SELECT * FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='users' AND COLUMN_NAME='member_expires_at'),
  'ALTER TABLE users ADD COLUMN member_expires_at DATE NULL AFTER member_plan',
  'SELECT 1'
) INTO @stmt;
PREPARE stmt FROM @stmt;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- Migration: add email column
SET @stmt = NULL;
SELECT IF(
  NOT EXISTS(SELECT * FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='users' AND COLUMN_NAME='email'),
  'ALTER TABLE users ADD COLUMN email VARCHAR(255) NOT NULL DEFAULT \'\' AFTER nickname',
  'SELECT 1'
) INTO @stmt;
PREPARE stmt FROM @stmt;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- Migration: add registered_ip column
SET @stmt = NULL;
SELECT IF(
  NOT EXISTS(SELECT * FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='users' AND COLUMN_NAME='registered_ip'),
  'ALTER TABLE users ADD COLUMN registered_ip VARCHAR(64) NOT NULL DEFAULT \'\' AFTER email',
  'SELECT 1'
) INTO @stmt;
PREPARE stmt FROM @stmt;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- Migration: add created_at column
SET @stmt = NULL;
SELECT IF(
  NOT EXISTS(SELECT * FROM information_schema.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='users' AND COLUMN_NAME='created_at'),
  'ALTER TABLE users ADD COLUMN created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP AFTER status',
  'SELECT 1'
) INTO @stmt;
PREPARE stmt FROM @stmt;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- Migration: deduplicate users and add UNIQUE index on username
SET @stmt = NULL;
SELECT IF(
  NOT EXISTS(SELECT * FROM information_schema.STATISTICS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='users' AND INDEX_NAME='username'),
  'DELETE t1 FROM users t1 INNER JOIN users t2 WHERE t1.id > t2.id AND t1.username = t2.username',
  'SELECT 1'
) INTO @stmt;
PREPARE stmt FROM @stmt;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;
SET @stmt = NULL;
SELECT IF(
  NOT EXISTS(SELECT * FROM information_schema.STATISTICS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='users' AND INDEX_NAME='username'),
  'ALTER TABLE users ADD UNIQUE INDEX username (username)',
  'SELECT 1'
) INTO @stmt;
PREPARE stmt FROM @stmt;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

CREATE TABLE IF NOT EXISTS roles (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  code VARCHAR(64) NOT NULL UNIQUE,
  name VARCHAR(64) NOT NULL,
  description VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS permissions (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  code VARCHAR(64) NOT NULL UNIQUE,
  name VARCHAR(64) NOT NULL,
  module_name VARCHAR(64) NOT NULL
);

CREATE TABLE IF NOT EXISTS role_permissions (
  role_id BIGINT NOT NULL,
  permission_code VARCHAR(64) NOT NULL,
  PRIMARY KEY (role_id, permission_code)
);

CREATE TABLE IF NOT EXISTS member_plans (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  code VARCHAR(64) NOT NULL UNIQUE,
  name VARCHAR(64) NOT NULL,
  days INT NOT NULL,
  description VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS user_levels (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(64) NOT NULL UNIQUE,
  min_points INT NOT NULL,
  benefits VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS redeem_codes (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  code VARCHAR(64) NOT NULL UNIQUE,
  plan_name VARCHAR(64) NOT NULL,
  assigned_by VARCHAR(64) NOT NULL,
  status VARCHAR(16) NOT NULL,
  expires_at DATE NOT NULL
);

CREATE TABLE IF NOT EXISTS course_lessons (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  track VARCHAR(64) NOT NULL,
  title VARCHAR(128) NOT NULL,
  difficulty VARCHAR(32) NOT NULL,
  required_plan VARCHAR(64) NOT NULL,
  summary VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS course_lesson_steps (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  lesson_id BIGINT NOT NULL,
  sort_order INT NOT NULL,
  content VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS tool_categories (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(64) NOT NULL UNIQUE,
  icon VARCHAR(32),
  sort_order INT NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS tools (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  category_name VARCHAR(64) NOT NULL,
  name VARCHAR(128) NOT NULL UNIQUE,
  description VARCHAR(500),
  icon VARCHAR(32),
  route VARCHAR(200),
  required_plan VARCHAR(64) NOT NULL DEFAULT '普通用户'
);

CREATE TABLE IF NOT EXISTS ip_whitelist (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  ip VARCHAR(64) NOT NULL,
  note VARCHAR(255) DEFAULT '',
  created_by VARCHAR(64) NOT NULL DEFAULT '',
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Migration: deduplicate tools and add UNIQUE index if missing
SET @stmt = NULL;
SELECT IF(
  NOT EXISTS(SELECT * FROM information_schema.STATISTICS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='tools' AND INDEX_NAME='name'),
  'DELETE t1 FROM tools t1 INNER JOIN tools t2 WHERE t1.id > t2.id AND t1.name = t2.name',
  'SELECT 1'
) INTO @stmt;
PREPARE stmt FROM @stmt;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;
SET @stmt = NULL;
SELECT IF(
  NOT EXISTS(SELECT * FROM information_schema.STATISTICS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='tools' AND INDEX_NAME='name'),
  'ALTER TABLE tools ADD UNIQUE INDEX name (name)',
  'SELECT 1'
) INTO @stmt;
PREPARE stmt FROM @stmt;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- Migration: deduplicate tool_categories and add UNIQUE index
SET @stmt = NULL;
SELECT IF(
  NOT EXISTS(SELECT * FROM information_schema.STATISTICS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='tool_categories' AND INDEX_NAME='name'),
  'DELETE t1 FROM tool_categories t1 INNER JOIN tool_categories t2 WHERE t1.id > t2.id AND t1.name = t2.name',
  'SELECT 1'
) INTO @stmt;
PREPARE stmt FROM @stmt;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;
SET @stmt = NULL;
SELECT IF(
  NOT EXISTS(SELECT * FROM information_schema.STATISTICS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='tool_categories' AND INDEX_NAME='name'),
  'ALTER TABLE tool_categories ADD UNIQUE INDEX name (name)',
  'SELECT 1'
) INTO @stmt;
PREPARE stmt FROM @stmt;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- Migration: deduplicate user_levels and add UNIQUE index
SET @stmt = NULL;
SELECT IF(
  NOT EXISTS(SELECT * FROM information_schema.STATISTICS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='user_levels' AND INDEX_NAME='name'),
  'DELETE t1 FROM user_levels t1 INNER JOIN user_levels t2 WHERE t1.id > t2.id AND t1.name = t2.name',
  'SELECT 1'
) INTO @stmt;
PREPARE stmt FROM @stmt;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;
SET @stmt = NULL;
SELECT IF(
  NOT EXISTS(SELECT * FROM information_schema.STATISTICS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='user_levels' AND INDEX_NAME='name'),
  'ALTER TABLE user_levels ADD UNIQUE INDEX name (name)',
  'SELECT 1'
) INTO @stmt;
PREPARE stmt FROM @stmt;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- ==================== Seed Data ====================

-- Clean up any garbled rows from previous encoding issues
DELETE FROM tools WHERE name NOT IN ('AI 模型工坊','万能提示词库','Docker 实战教程','OpenCode CLI 教程','Codex 学习路径','Docker 镜像加速配置','Claude 安装教程','CC Switch 教程','Codex++ 教程','AI 短剧制作教程','Dify AI 应用搭建','Ollama 本地模型部署','Cursor AI 编辑器','AI 搜索工具','ComfyUI 工作流教程','AI 数字人制作教程','Suno AI 音乐生成','WPS AI 办公教程');
DELETE FROM tool_categories WHERE name NOT IN ('AI 工具','DevOps 工具','开发教程');

INSERT IGNORE INTO roles (code, name, description) VALUES ('SUPER_ADMIN', '超级管理员', '拥有全部权限');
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

INSERT IGNORE INTO member_plans (code, name, days, description) VALUES ('BASIC', '普通用户', 0, '注册前即可浏览基础工具与教程');
INSERT IGNORE INTO member_plans (code, name, days, description) VALUES ('TRIAL', '体验会员', 7, '注册即送，解锁进阶工具与体验课程');
INSERT IGNORE INTO member_plans (code, name, days, description) VALUES ('MONTHLY', '月度会员', 31, '解锁完整教程与实战案例');
INSERT IGNORE INTO member_plans (code, name, days, description) VALUES ('YEARLY', '年度会员', 365, '适合团队长期学习和训练');

INSERT IGNORE INTO user_levels (name, min_points, benefits) VALUES ('入门 Lv.1', 0, '基础教程、学习打卡');
INSERT IGNORE INTO user_levels (name, min_points, benefits) VALUES ('进阶 Lv.3', 800, '项目案例、提示词模板');
INSERT IGNORE INTO user_levels (name, min_points, benefits) VALUES ('大师 Lv.5', 3000, '高级工作流、后台运营工具');

INSERT IGNORE INTO tool_categories (name, icon, sort_order) VALUES ('AI 工具', 'Cpu', 1);
INSERT IGNORE INTO tool_categories (name, icon, sort_order) VALUES ('DevOps 工具', 'Tools', 2);
INSERT IGNORE INTO tool_categories (name, icon, sort_order) VALUES ('开发教程', 'Reading', 3);

INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('AI 工具', 'AI 模型工坊', 'Gemini / GPT / Claude / Grok / 豆包 / Kimi 模型对比与提示词生成', 'Cpu', '/tool/ai-guide', '普通用户');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('AI 工具', '万能提示词库', '文本创作、图片生成、视频生成、方案规划 四大类提示词模板', 'Edit', '/tool/ai-guide', '普通用户');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('DevOps 工具', 'Docker 实战教程', '从零开始学习 Docker 容器化部署，涵盖 MySQL、Redis、Nginx、Java', 'Tools', '/tool/docker', '普通用户');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('开发教程', 'OpenCode CLI 教程', '从 Node.js 安装到 AI 编程助手，学会用 OpenCode 高效开发', 'Reading', '/tool/opencode', '普通用户');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('开发教程', 'Codex 学习路径', '提示词、代码理解、项目交付 — 把 AI 编程能力拆成可练习的课程', 'Files', '/tool/codex', '普通用户');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('DevOps 工具', 'Docker 镜像加速配置', '国内 Docker 镜像源配置（daocloud / 163 / 百度）', 'Tools', '/tool/docker', '普通用户');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('开发教程', 'Claude 安装教程', 'Claude Desktop + Claude Code CLI 零基础安装使用教程（Windows/macOS）', 'Cpu', '/tool/claude-setup', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('开发教程', 'CC Switch 教程', '跨平台 API 提供商切换工具，可视化配置 Claude / Codex / Gemini CLI', 'Switch', '/tool/ccswitch', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('开发教程', 'Codex++ 教程', 'Codex 桌面版增强启动器，解锁插件 / 会话管理 / 多供应商', 'Lightning', '/tool/codexpp', '体验会员');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('AI 工具', 'AI 短剧制作教程', '零基础用 AI 创作短剧 — 剧本、角色、视频、配音、剪辑全流程', 'VideoCamera', '/tool/ai-short-drama', '普通用户');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('DevOps 工具', 'Dify AI 应用搭建', '开源 LLM 应用开发平台 — 拖拽搭建聊天机器人、Agent、RAG 工作流', 'Tools', '/tool/dify', '普通用户');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('DevOps 工具', 'Ollama 本地模型部署', '本地运行开源大语言模型 — 支持 DeepSeek / Llama / Qwen 等，零成本、数据私有', 'Tools', '/tool/ollama', '普通用户');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('开发教程', 'Cursor AI 编辑器', 'AI 原生代码编辑器 — 智能补全、对话编程、多模型切换，提升开发效率', 'Reading', '/tool/cursor', '普通用户');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('AI 工具', 'AI 搜索工具', 'AI 搜索引擎汇总 — Perplexity / 天工 / 秘塔 / 360AI 等对比与使用技巧', 'Cpu', '/tool/ai-search', '普通用户');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('AI 工具', 'ComfyUI 工作流教程', '节点式 AI 图像生成工具 — SDXL / Flux / 视频生成，可视化搭建图片工作流', 'Cpu', '/tool/comfyui', '普通用户');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('AI 工具', 'AI 数字人制作教程', 'AI 数字人生成 — 虚拟主播、数字人客服、视频播报，从形象克隆到驱动', 'Cpu', '/tool/digital-human', '普通用户');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('AI 工具', 'Suno AI 音乐生成', 'AI 音乐创作工具 — 文生曲、词曲同步、风格定制，零基础制作专属音乐', 'Cpu', '/tool/suno-ai', '普通用户');
INSERT IGNORE INTO tools (category_name, name, description, icon, route, required_plan) VALUES ('开发教程', 'WPS AI 办公教程', 'WPS AI 智能办公 — AI 写作、PPT 生成、数据分析、文档处理，提升办公效率', 'Reading', '/tool/wps-ai', '普通用户');

INSERT INTO users (username, password, nickname, email, registered_ip, role_name, member_plan, member_expires_at, level_name, status) VALUES ('admin', 'admin123', '超级管理员', '', '', '超级管理员', '永久会员', '2099-12-31', '大师 Lv.5', '启用') ON DUPLICATE KEY UPDATE password=VALUES(password), nickname=VALUES(nickname), email=VALUES(email), registered_ip=VALUES(registered_ip), role_name=VALUES(role_name), member_plan=VALUES(member_plan), member_expires_at=VALUES(member_expires_at), level_name=VALUES(level_name), status=VALUES(status);
INSERT INTO users (username, password, nickname, email, registered_ip, role_name, member_plan, member_expires_at, level_name, status) VALUES ('manager01', 'manager123', '课程管理员', '', '', '管理员', '年度会员', '2026-12-31', '进阶 Lv.3', '启用') ON DUPLICATE KEY UPDATE password=VALUES(password), nickname=VALUES(nickname), email=VALUES(email), registered_ip=VALUES(registered_ip), role_name=VALUES(role_name), member_plan=VALUES(member_plan), member_expires_at=VALUES(member_expires_at), level_name=VALUES(level_name), status=VALUES(status);
INSERT INTO users (username, password, nickname, email, registered_ip, role_name, member_plan, member_expires_at, level_name, status) VALUES ('student01', 'student123', 'AI 小白用户', 'student@test.com', '', '普通用户', '体验会员', '2026-06-10', '入门 Lv.1', '启用') ON DUPLICATE KEY UPDATE password=VALUES(password), nickname=VALUES(nickname), email=VALUES(email), registered_ip=VALUES(registered_ip), role_name=VALUES(role_name), member_plan=VALUES(member_plan), member_expires_at=VALUES(member_expires_at), level_name=VALUES(level_name), status=VALUES(status);
