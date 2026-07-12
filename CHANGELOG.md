# 更新日志

## [1.8.0] - 2026-07-12

### 修复（教程内容准确性专项）
基于教程审核报告（`problem.md`），对 22 个教程页面做事实性、内部一致性与小白友好度修复。构建验证通过（`vue-tsc --noEmit` + `vite build`）。

**事实错误 / 张冠李戴**
- AI 短剧：「即梦 Wan2.2」纠正为「通义万相 Wan2.2」（Wan 系阿里模型，非字节即梦）
- AI 搜索：纳米 AI 域名 `nami.com` → `n.cn`
- AI 指南（AIGuideView）：删除「Claude 不支持多模态」的错误表述（Claude 支持图像输入），更新过时模型版本（GPT-4 / Claude 3 / GLM-4）与局限描述（OpenAI 上下文、Grok 多模态）
- OpenCode：组织名 `anomalyco` → `sst`；虚构的 `opencode plan/build` 子命令改为 TUI 内 Tab 切换；配置文件 `config.json` → `opencode.json`
- Docker：废弃镜像 `openjdk:17-slim` → `eclipse-temurin:17-jdk`；Windows 的 `netstat` 改为 Linux 的 `ss`；telnet/ping 在 slim 镜像不可用的说明；`myapp.jar` 占位说明
- Codex：过时的 `--approval suggest/auto-edit` 改为 `--ask-for-approval` + `--sandbox`；统一模型名 `gpt-5-codex`
- 全站 `npm bin -g` → `npm config get prefix`（npm v9+ 已移除该命令）
- VibeCoding：修正 Software 2.0/3.0 定义（2.0=神经网络权重，3.0=自然语言/提示词编程）

**移除虚构工具名（替换为真实开源项目）**
- 清除无法核实的 ComfyUI-Novel-Director、Magnetic One-Click、Dramai / LocalMiniDrama / AIDrama Studio / Jellyfish / OpenDirector
- 替换为 MoneyPrinterTurbo、ShortGPT、Open-Sora、SadTalker、EchoMimic、AnimateDiff-Evolved 等真实项目；Nano Banana 注明为 Google Gemini 图像功能

**内部矛盾 / 一致性**
- 可灵：统一生成耗时（原 18 秒 vs 8–10 分钟矛盾）与免费额度口径（灵感值/次/段），删除残留的「V1.5 模型」，替换杜撰的 3DVAE / HEX / 时序锁定等伪术语，补国内站入口
- ChatGPT：`o1 Pro` → `GPT-5.5 Pro`（与全篇 5.5 时代一致）
- 全站模型版本统一：Claude Opus 4.8 / Sonnet 4.6、GPT-5.5、Gemini 3.1 Pro（Copilot 页原 4.6/4.5/5.2 已改齐）
- Dify：访问端口 3000/8001 更正为 80（`http://localhost`）
- Copilot：快捷键 `Ctrl+Shift+I` → `Ctrl+Alt+I`

**小白友好度补充**
- Docker 补「安装 Docker」步骤与参数说明；Dify 补「配置模型 API Key」必做步骤与 Docker 前置；ComfyUI 补 PyTorch/CUDA + 虚拟环境步骤与模型下载渠道
- ChatGPT / Suno / 可灵补国内访问条件；ClaudeSetup 补 Windows 环境变量写法（set/setx/$env:）；DeepSeek 补「先装 Claude Code」前置与占位符提示

> 涉及 22 个教程页：AIGuideView、AiSearch、AiShortDrama、Ccswitch、ChatGPT、ClaudeSetup、CodexPlusPlus、Codex、Comfyui、Copilot、Cursor、DeepSeek、Dify、DigitalHuman、Docker、Keling、Midjourney、Ollama、OpenCode、Suno、VibeCoding、WpsAi
>
> 说明：站点为刻意设定的 2026-07 虚构时间线，可灵 3.0 / GPT-5.5 / deepseek-v4 / Images 2.0 等内部自洽的未来版本予以保留，仅修内部矛盾与明确错误。

---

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
