import { http, requestOrMock } from './http'

export type CourseRow = {
  track: string
  level: string
  title: string
  description: string
  progress: number
  icon: string
}

export type CourseLessonRow = {
  id: number
  track: string
  title: string
  difficulty: string
  requiredPlan: string
  summary: string
  steps: string[]
}

export type TutorialHomeData = {
  tracks: string[]
  courses: CourseRow[]
  lessons: CourseLessonRow[]
  benefits: string[]
}

export type ToolCategory = {
  id: number
  name: string
  icon: string
  sortOrder: number
}

export type ToolItem = {
  id: number
  categoryName: string
  name: string
  description: string
  icon: string
  route: string
  requiredPlan: string
  color?: string
}

export type NavHomeData = {
  categories: ToolCategory[]
  tools: ToolItem[]
  benefits: string[]
}

export type RedeemRequest = {
  code: string
  username: string
}

const fallbackHome: TutorialHomeData = {
  tracks: ['基础', '项目', '工作流'],
  courses: [
    { track: '基础', level: '入门 Lv.1', title: '提示词与上下文整理', description: '学会给 Codex 清晰目标、约束和验收标准。', progress: 72, icon: 'Reading' },
    { track: '基础', level: '入门 Lv.1', title: '阅读代码与定位问题', description: '快速理解项目结构，判断 bug 的真实来源。', progress: 58, icon: 'Files' },
    { track: '项目', level: '进阶 Lv.3', title: '从需求到页面交付', description: '用 Vue、接口 mock 和组件库完成可运行页面。', progress: 66, icon: 'Tools' },
    { track: '项目', level: '进阶 Lv.3', title: '后台权限与会员系统', description: '串联角色、权限、会员等级和兑换码管理。', progress: 49, icon: 'Ticket' },
    { track: '工作流', level: '大师 Lv.5', title: 'AI 结对开发工作流', description: '设计任务拆解、变更验证和复盘节奏。', progress: 84, icon: 'Cpu' },
    { track: '工作流', level: '大师 Lv.5', title: '上线前质量检查', description: '用构建、浏览器截图和交互检查降低返工。', progress: 63, icon: 'CircleCheck' }
  ],
  lessons: [
    { id: 1, track: '基础', title: '安装 Node、Git 与编辑器', difficulty: '入门', requiredPlan: '普通用户', summary: '准备本地开发环境，确保前端项目可以安装依赖、启动和构建。', steps: ['安装 Node.js 20 LTS，并确认 npm 可用。', '安装 Git，用于查看变更和管理版本。', '打开项目目录，执行 npm install 和 npm run dev。'] },
    { id: 2, track: '基础', title: 'Codex 项目上下文怎么给', difficulty: '入门', requiredPlan: '普通用户', summary: '学习把需求、约束、验收标准一次说清楚。', steps: ['描述目标页面和用户角色。', '补充已有技术栈、接口路径和限制。', '要求 Codex 先读代码再改动，并跑构建验证。'] },
    { id: 3, track: '项目', title: 'Vue 页面拆分与接口联调', difficulty: '进阶', requiredPlan: '体验会员', summary: '把静态页面改为真实数据驱动。', steps: ['把静态数组迁移到 api 层。', '用 requestOrMock 保留降级数据。', '保存成功后刷新列表，并处理失败提示。'] },
    { id: 4, track: '工作流', title: '后台权限与路由守卫', difficulty: '高级', requiredPlan: '月度会员', summary: '让未登录用户只能看前台，超管才能进入后台。', steps: ['登录成功后保存用户身份。', '路由守卫检查 roleName 是否为超级管理员。', '后台退出时清理本地身份并回到前台。'] }
  ],
  benefits: ['完整教程与项目案例', '会员等级成长体系', '兑换码开通与分配', '后台运营数据看板']
}

const fallbackNav: NavHomeData = {
  categories: [
    { id: 1, name: 'AI 编程', icon: 'Code', sortOrder: 1 },
    { id: 2, name: 'AI 图像', icon: 'Image', sortOrder: 2 },
    { id: 3, name: 'AI 视频', icon: 'Video', sortOrder: 3 },
    { id: 4, name: 'AI 对话', icon: 'MessageCircle', sortOrder: 4 },
    { id: 5, name: 'AI 平台', icon: 'Layers', sortOrder: 5 },
    { id: 6, name: '办公效率', icon: 'FileText', sortOrder: 6 },
    { id: 7, name: 'DevOps', icon: 'Container', sortOrder: 7 },
    { id: 8, name: '提示词与模型', icon: 'Sparkles', sortOrder: 8 }
  ],
  tools: [
    { id: 1, categoryName: '提示词与模型', name: 'AI 模型工坊', description: 'Gemini / GPT / Claude / Grok / 豆包 / Kimi 模型对比与提示词生成', icon: 'Cpu', route: '/tool/ai-guide', requiredPlan: '普通用户' },
    { id: 2, categoryName: '提示词与模型', name: '万能提示词库', description: '文本创作、图片生成、视频生成、方案规划 四大类提示词模板', icon: 'Edit', route: '/tool/ai-guide', requiredPlan: '普通用户' },
    { id: 3, categoryName: 'DevOps', name: 'Docker 实战教程', description: '从零开始学习 Docker 容器化部署，涵盖 MySQL、Redis、Nginx、Java', icon: 'Tools', route: '/tool/docker', requiredPlan: '普通用户' },
    { id: 4, categoryName: 'AI 编程', name: 'OpenCode CLI 教程', description: '从 Node.js 安装到 AI 编程助手，学会用 OpenCode 高效开发', icon: 'Reading', route: '/tool/opencode', requiredPlan: '普通用户' },
    { id: 5, categoryName: 'AI 编程', name: 'Codex 学习路径', description: '提示词、代码理解、项目交付 — 把 AI 编程能力拆成可练习的课程', icon: 'Files', route: '/tool/codex', requiredPlan: '普通用户' },
    { id: 6, categoryName: 'DevOps', name: 'Docker 镜像加速配置', description: '国内 Docker 镜像源配置（daocloud / 163 / 百度）', icon: 'Tools', route: '/tool/docker', requiredPlan: '普通用户' },
    { id: 7, categoryName: 'AI 编程', name: 'Claude 安装教程', description: 'Claude Desktop + Claude Code CLI 零基础安装使用教程（Windows/macOS）', icon: 'Cpu', route: '/tool/claude-setup', requiredPlan: '体验会员' },
    { id: 8, categoryName: 'AI 编程', name: 'CC Switch 教程', description: '跨平台 API 提供商切换工具，可视化配置 Claude / Codex / Gemini CLI', icon: 'Switch', route: '/tool/ccswitch', requiredPlan: '体验会员' },
    { id: 9, categoryName: 'AI 编程', name: 'Codex++ 教程', description: 'Codex 桌面版增强启动器，解锁插件 / 会话管理 / 多供应商', icon: 'Lightning', route: '/tool/codexpp', requiredPlan: '体验会员' },
    { id: 10, categoryName: 'AI 视频', name: 'AI 短剧制作教程', description: '零基础用 AI 创作短剧 — 剧本、角色、视频、配音、剪辑全流程', icon: 'VideoCamera', route: '/tool/ai-short-drama', requiredPlan: '普通用户' },
    { id: 11, categoryName: 'AI 平台', name: 'Dify AI 应用搭建', description: '开源 LLM 应用开发平台 — 拖拽搭建聊天机器人、Agent、RAG 工作流', icon: 'Tools', route: '/tool/dify', requiredPlan: '普通用户' },
    { id: 12, categoryName: 'AI 平台', name: 'Ollama 本地模型部署', description: '本地运行开源大语言模型 — 支持 DeepSeek / Llama / Qwen 等，零成本、数据私有', icon: 'Tools', route: '/tool/ollama', requiredPlan: '普通用户' },
    { id: 13, categoryName: 'AI 编程', name: 'Cursor AI 编辑器', description: 'AI 原生代码编辑器 — 智能补全、对话编程、多模型切换，提升开发效率', icon: 'Reading', route: '/tool/cursor', requiredPlan: '普通用户' },
    { id: 14, categoryName: 'AI 对话', name: 'AI 搜索工具', description: 'AI 搜索引擎汇总 — Perplexity / 天工 / 秘塔 / 360AI 等对比与使用技巧', icon: 'Cpu', route: '/tool/ai-search', requiredPlan: '普通用户' },
    { id: 15, categoryName: 'AI 图像', name: 'ComfyUI 工作流教程', description: '节点式 AI 图像生成工具 — SDXL / Flux / 视频生成，可视化搭建图片工作流', icon: 'Cpu', route: '/tool/comfyui', requiredPlan: '普通用户' },
    { id: 16, categoryName: 'AI 视频', name: 'AI 数字人制作教程', description: 'AI 数字人生成 — 虚拟主播、数字人客服、视频播报，从形象克隆到驱动', icon: 'Cpu', route: '/tool/digital-human', requiredPlan: '普通用户' },
    { id: 17, categoryName: 'AI 视频', name: 'Suno AI 音乐生成', description: 'AI 音乐创作工具 — 文生曲、词曲同步、风格定制，零基础制作专属音乐', icon: 'Cpu', route: '/tool/suno-ai', requiredPlan: '普通用户' },
    { id: 18, categoryName: '办公效率', name: 'WPS AI 办公教程', description: 'WPS AI 智能办公 — AI 写作、PPT 生成、数据分析、文档处理，提升办公效率', icon: 'Reading', route: '/tool/wps-ai', requiredPlan: '普通用户' },
    { id: 19, categoryName: '提示词与模型', name: 'DeepSeek 小白教程', description: '国产最强 AI 模型 — 极低价格、原生思考模式、兼容 Claude Code / Copilot / OpenCode', icon: 'Cpu', route: '/tool/deepseek', requiredPlan: '普通用户' },
    { id: 20, categoryName: 'AI 编程', name: 'GitHub Copilot 教程', description: '最主流 AI 编程助手，支持 IDE 集成与 CLI，免费版每月 2000 次补全', icon: 'Git', route: '/tool/copilot', requiredPlan: '普通用户' },
    { id: 21, categoryName: 'AI 图像', name: 'Midjourney 教程', description: 'AI 绘画标杆，支持文生图、图生图与风格迁移，V7 模型已发布', icon: 'Image', route: '/tool/midjourney', requiredPlan: '普通用户' },
    { id: 22, categoryName: 'AI 对话', name: 'ChatGPT 使用教程', description: 'GPT-5 模型使用指南，含 Plus/Pro 会员功能与 Agent 模式', icon: 'MessageCircle', route: '/tool/chatgpt', requiredPlan: '普通用户' },
    { id: 23, categoryName: 'AI 视频', name: '可灵 AI 视频生成', description: '快手 AI 视频工具，3.0 模型支持最长 3 分钟视频、1080p/4K、智能分镜', icon: 'Video', route: '/tool/keling', requiredPlan: '普通用户' },
    { id: 24, categoryName: 'AI 编程', name: 'Vibe Coding 氛围编程', description: '2025 柯林斯年度词汇 — 用自然语言编程的完整指南，含工作流与最佳实践', icon: 'Code', route: '/tool/vibe-coding', requiredPlan: '普通用户' }
  ],
  benefits: ['多品类工具分类导航', '会员等级成长体系', '兑换码开通与分配', '后台运营数据看板']
}

export type AnnouncementRow = {
  id: number
  title: string
  category: string
  content: string
  status: string
  expiresAt: string | null
  createdBy: string
  createdAt: string
  updatedAt: string
}

export const publicApi = {
  home: () => requestOrMock(http.get('/public/home'), fallbackHome),
  navigation: () => requestOrMock(http.get('/public/navigation'), fallbackNav),
  redeem: (payload: RedeemRequest) => http.post('/membership/redeem', payload),
  announcements: () => requestOrMock(http.get('/public/notify/announcements'), [] as AnnouncementRow[]),
  subscriptionStatus: (email: string) => http.get('/public/notify/status', { params: { email } }),
  sendCode: (email: string) => http.post('/public/notify/send-code', { email }),
  subscribe: (email: string, code: string) => http.post('/public/notify/subscribe', { email, code }),
  unsubscribe: (email: string) => http.post('/public/notify/unsubscribe', { email })
}
