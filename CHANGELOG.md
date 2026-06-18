# 更新日志

## [1.7.0] - 2026-06-16

### 新增
- 新增 `useCodeCopy` composable — 全局代码块悬停显示复制按钮，点击复制后 `ElMessage.success` 弹框提示；`MutationObserver` 自动监听动态内容；自动为教程页面代码块添加终端风格（暗底+macOS 三色点）
- 新增 `useScrollReveal` composable — 滚动到视口时元素淡入上移动画
- 四个教程页面（OpenCode / Codex / AI Guide / Docker）统一注入复制+终端风格

### 重构
- 全面重写 ToolHome 导航首页：
  - 粒子网络 Canvas 背景（80 粒子 + 连线动画）
  - 3D 透视倾斜卡片（鼠标跟随旋转 + 光晕追踪）
  - 渐入动画（卡片按 index 交错出现）
  - 打字机效果 hero 文案
  - 科技网格背景 + 径向光晕
  - 按钮光扫动效

### 调整
- Docker 实战教程、Docker 镜像加速配置 → 会员等级从"月度会员"降为"体验会员"（安装配置类基础内容）

### 移除
- 移除 `CodeBlock.vue` 组件（改为 composable 方式更高效）

## [1.6.0] - 2026-06-15

### 新增
- 新增 CodexTutorialView.vue — 8 模块 32 课的引导式企业教程（侧边栏导航+进度条+上/下一模块+完成弹窗）
- 新增路由 `/tool/codex`，导航卡片 "Codex 学习路径" 指向新页面

### 修复
- 修复所有教程页面主题图标类型错误（TS2367）— `themeIcon` computed 改为返回 `'sun' | 'moon'`
- 修复 OpenCode 教程中 render 函数改为模板语法后标签切换状态丢失问题

### 重写
- 全面重写 OpenCodeTutorialView.vue 为 11 个板块的折叠教程，基于官方 MIT 文档原创编写
- 彻底重写 AI 指南提示词生成器：9 个模型各有 3 套独立提示词模板（文本/图片/方案），共 27 套专属模板
- 新增：对比表（聊天式 AI / Copilot / OpenCode）
- 新增：多方式安装标签页（macOS/Linux / Windows / npm / Docker）
- 新增：提供商配置标签页（Zen / Claude / OpenAI / Gemini / DeepSeek）
- 新增：基本使用（提问、修改、Plan/Build、Undo/Redo）
- 新增：TUI 终端界面功能介绍
- 新增：个性化设置（主题/快捷键/自定义命令/格式化）
- 新增：进阶配置（MCP / LSP / Rules / Skills）
- 新增：实战场景（6 个最佳实践场景）
- 新增：FAQ 板块（7 个常见问题）

### 新增
- AI 指南新增 4 个模型：Anthropic Claude、DeepSeek、Zhipu GLM
- 模型更名为 OpenAI（原 OpenAI GPT-4）
- 提示词生成器添加**模型适配选择器**，可根据目标模型自动添加适配建议
- 每个模型有专属的提示词技巧提示

### 修复
- **OpenCode 教程 macOS/Linux 标签切换无效**：重构为模板渲染方式，使用组件级 `reactive` 状态替代 render 函数中的 `ref`，标签切换状态持久化

---

## [1.4.0] - 2026-06-15

### 重构
- **AI 指南页面重写**：移除 iframe 嵌入，改为原生 Vue 组件
- 页面风格与主页完全统一（CSS 变量 + 玻璃拟态 + 动画光晕背景）
- 5 大 AI 模型卡片支持点击展开详情（特点/技巧/局限性）
- 万能提示词生成器：文本创作、图片生成、方案规划三类
- 标签选择式图片提示词生成（比例、人物、场景、风格）
- 一键复制生成的提示词

---

## [1.3.0] - 2026-06-15

### 新增
- 暗黑/日间主题切换系统（`useTheme` composable）
- 全局 CSS 变量体系（`--bg-primary`, `--text-primary`, `--accent` 等 20+ 变量）
- 导航栏主题切换按钮（日间/暗黑图标）

### 修复
- **兑换弹框纯白问题**：暗黑模式下 `el-dialog` 背景改为 `#111827`，input/button/label 全部适配
- Element Plus 组件（Table、Tag、Segmented、Progress）暗黑模式样式覆盖

### 优化
- 日间模式背景明亮清爽（浅灰底色 + 半透明蓝紫光晕）
- 暗黑模式背景深邃科技感（深色底色 + 蓝紫光晕）
- `DockerTutorialView` 重新设计：步骤圆点进度条 + 玻璃卡片 + 代码块暗色主题
- `OpenCodeTutorialView` 重写为折叠面板 + 标签切换 + 命令列表布局
- `AIGuideView` 添加科技风 sticky header 和主题切换

---

## [1.2.0] - 2026-06-15

### 新增
- 3 个 HTML 教程集成到 Vue SPA：
  - `AIGuideView.vue` — AI 专家速成指南（iframe 嵌入 `ai-guide.html`）
  - `DockerTutorialView.vue` — Docker 实战教程（步骤向导 + 代码块，Element Plus）
  - `OpenCodeTutorialView.vue` — OpenCode CLI 教程（折叠面板 + 标签切换）
- 前端路由：`/tool/ai-guide`、`/tool/docker`、`/tool/opencode`
- 原 HTML 文件移至 `frontend/public/tutorials/` 作为静态资源

### 优化
- 首页从 Codex 学习中心改为**工具导航平台**（`ToolHome.vue`）
- 全站品牌名统一：Codex Edu → 工具导航平台
- 钻石会员体系保持不变

---

## [1.1.0] - 2026-06-15

### 新增
- **后端导航 API**：`GET /api/public/navigation` 返回工具分类和工具列表
- `ToolCategory`、`ToolItem`、`NavHomeData` 实体类
- `NavigationController` 控制器
- `AdminDataService` 内置 3 大分类（AI 工具 / DevOps 工具 / 开发教程）和 6 个工具项

### 优化
- 首页重构为**导航仪表盘**（分类切换 + 工具卡片网格 + 会员权益区）
- 工具卡片点击时检查会员等级权限
- 全站品牌名更新

---

## [1.0.0] - 2026-06-?? (初始版本)

### 初始功能
- Spring Boot 3 + Vue 3 前后端分离架构
- 会员体系：体验/月度/年度会员 + 兑换码
- 后台管理：用户管理、角色权限、会员配置、兑换码管理
- AdminDataService 内置 mock 数据
- Codex 学习教程内容
