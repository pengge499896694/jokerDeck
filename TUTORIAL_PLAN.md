# 教程页面配置计划

## 状态说明

**已完成**（已有 .vue 文件 + 路由 + 导航栏入口）：

| # | 教程页面 | 路由 | 导航分类 |
|---|---------|------|---------|
| 1 | AI 模型工坊 / 提示词库 | `/tool/ai-guide` | AI 工具 |
| 2 | Docker 实战教程 / 镜像加速 | `/tool/docker` | DevOps 工具 |
| 3 | OpenCode CLI 教程 | `/tool/opencode` | 开发教程 |
| 4 | Codex 学习路径 | `/tool/codex` | 开发教程 |
| 5 | Claude 安装教程 | `/tool/claude-setup` | 开发教程 |
| 6 | CC Switch 教程 | `/tool/ccswitch` | 开发教程 |
| 7 | Codex++ 教程 | `/tool/codexpp` | 开发教程 |
| 8 | AI 短剧制作教程 | `/tool/ai-short-drama` | AI 工具 |
| 9 | Dify AI 应用搭建 | `/tool/dify` | DevOps 工具 |

**待完成**（已有 .vue 文件，缺少路由 + 导航入口）：

| # | 教程页面 | 路由 | 分类 | 操作 |
|---|---------|------|------|------|
| 1 | Ollama 教程 | `/tool/ollama` | DevOps 工具 | 加路由 + 导航 |
| 2 | Cursor 教程 | `/tool/cursor` | 开发教程 | 加路由 + 导航 |
| 3 | AI 搜索教程 | `/tool/ai-search` | AI 工具 | 加路由 + 导航 |
| 4 | ComfyUI 教程 | `/tool/comfyui` | AI 工具 | 加路由 + 导航 |
| 5 | 数字人教程 | `/tool/digital-human` | AI 工具 | 加路由 + 导航 |
| 6 | Suno AI 教程 | `/tool/suno-ai` | AI 工具 | 加路由 + 导航 |
| 7 | WPS AI 教程 | `/tool/wps-ai` | 开发教程 | 加路由 + 导航 |

## 每步操作

对每个待完成项，依次需要：

1. **`src/router/index.ts`** — 添加 `import` + 路由记录
2. **`src/api/public.ts`** — 在 `fallbackNav.tools` 中添加导航条目
