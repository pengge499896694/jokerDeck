import { http, requestOrMock } from './http'

export type UserRow = {
  id: number
  username: string
  nickname: string
  roleName: string
  memberPlan: string
  memberExpiresAt: string
  levelName: string
  status: string
}

export type RoleRow = {
  id: number
  code: string
  name: string
  description: string
  permissionCodes: string[]
}

export type PermissionRow = {
  id: number
  code: string
  name: string
  moduleName: string
}

export type MemberPlan = {
  id: number
  code: string
  name: string
  days: number
  description: string
}

export type LevelRow = {
  id: number
  name: string
  minPoints: number
  benefits: string
}

export type RedeemCodeRow = {
  id: number
  code: string
  planName: string
  assignedBy: string
  status: string
  expiresAt: string
}

export type CreateUserRequest = {
  username: string
  nickname: string
  roleName: string
  memberPlan: string
  levelName: string
}

export type UpdateUserRequest = {
  nickname: string
  roleName: string
  memberPlan: string
  levelName: string
  status: string
}

export type CreateRoleRequest = {
  code: string
  name: string
  description: string
  permissionCodes: string[]
}

export type CreateRedeemCodeRequest = {
  code: string
  planName: string
  assignedBy: string
  expiresAt: string
}

export type RedeemRequest = {
  code: string
  username: string
}

export type ToolItemRow = {
  id: number
  categoryName: string
  name: string
  description: string
  icon: string
  route: string
  requiredPlan: string
}

export type IpWhitelistRow = {
  id: number
  ip: string
  note: string
  createdBy: string
  createdAt: string
}

export type AnnouncementRow = {
  id: number
  title: string
  category: string
  content: string
  status: string
  expiresAt: string | null
  createdBy: string
  pushCount: number
  lastPushAt: string | null
  lastPushRecipients: number
  createdAt: string
  updatedAt: string
}

export type SaveAnnouncementRequest = {
  title: string
  category: string
  content: string
  status: string
  expiresAt: string | null
  createdBy: string
}

export type SubscriberRow = {
  id: number
  email: string
  status: string
  createdAt: string
}

export type MailSettingRow = {
  id: number
  enabled: boolean
  host: string
  port: number
  username: string
  password: string
  sslEnable: boolean
  fromName: string
  updatedAt: string
}

export type SaveMailSettingRequest = {
  enabled: boolean
  host: string
  port: number
  username: string
  password: string
  sslEnable: boolean
  fromName: string
}

const ipWhitelistRows: IpWhitelistRow[] = []
const announcementRows: AnnouncementRow[] = []
const subscriberRows: SubscriberRow[] = []

const users: UserRow[] = [
  { id: 1, username: 'admin', nickname: '超级管理员', roleName: '超级管理员', memberPlan: '永久会员', memberExpiresAt: '2099-12-31', levelName: '大师 Lv.5', status: '启用' },
  { id: 2, username: 'manager01', nickname: '课程管理员', roleName: '管理员', memberPlan: '年度会员', memberExpiresAt: '2026-12-31', levelName: '进阶 Lv.3', status: '启用' },
  { id: 3, username: 'student01', nickname: 'AI 小白用户', roleName: '普通用户', memberPlan: '体验会员', memberExpiresAt: '2026-06-10', levelName: '入门 Lv.1', status: '启用' }
]

const roles: RoleRow[] = [
  { id: 1, code: 'SUPER_ADMIN', name: '超级管理员', description: '唯一账号 admin，拥有全部权限', permissionCodes: ['*'] },
  { id: 2, code: 'ADMIN', name: '管理员', description: '管理用户、会员和兑换码', permissionCodes: ['user:read', 'member:write', 'code:write'] },
  { id: 3, code: 'USER', name: '普通用户', description: '学习课程、兑换会员、查看等级', permissionCodes: ['course:read', 'code:redeem'] }
]

const permissions: PermissionRow[] = [
  { id: 1, code: 'user:read', name: '查看用户', moduleName: '用户管理' },
  { id: 2, code: 'role:write', name: '维护角色', moduleName: '权限管理' },
  { id: 3, code: 'member:write', name: '维护会员', moduleName: '会员管理' },
  { id: 4, code: 'code:write', name: '分配兑换码', moduleName: '兑换码' },
  { id: 5, code: 'code:redeem', name: '兑换会员', moduleName: '前台权益' }
]

const plans: MemberPlan[] = [
  { id: 1, code: 'TRIAL', name: '体验会员', days: 7, description: '适合首次学习 Codex 的新用户' },
  { id: 2, code: 'MONTHLY', name: '月度会员', days: 31, description: '解锁完整教程与实战案例' },
  { id: 3, code: 'YEARLY', name: '年度会员', days: 365, description: '适合团队长期学习和训练' }
]

const levels: LevelRow[] = [
  { id: 1, name: '入门 Lv.1', minPoints: 0, benefits: '基础教程、学习打卡' },
  { id: 2, name: '进阶 Lv.3', minPoints: 800, benefits: '项目案例、提示词模板' },
  { id: 3, name: '大师 Lv.5', minPoints: 3000, benefits: '高级工作流、后台运营工具' }
]

const codes: RedeemCodeRow[] = [
  { id: 1, code: 'CODEX-TRIAL-2026', planName: '体验会员', assignedBy: 'admin', status: '未使用', expiresAt: '2026-12-31' },
  { id: 2, code: 'CODEX-YEAR-MANAGER', planName: '年度会员', assignedBy: 'manager01', status: '已分配', expiresAt: '2026-10-01' }
]

const toolRows: ToolItemRow[] = [
  { id: 1, categoryName: 'AI 工具', name: 'AI 模型工坊', description: 'Gemini / GPT / Claude / Grok / 豆包 / Kimi 模型对比与提示词生成', icon: 'Cpu', route: '/tool/ai-guide', requiredPlan: '体验会员' },
  { id: 2, categoryName: 'AI 工具', name: '万能提示词库', description: '文本创作、图片生成、视频生成、方案规划 四大类提示词模板', icon: 'Edit', route: '/tool/ai-guide', requiredPlan: '体验会员' },
  { id: 3, categoryName: 'DevOps 工具', name: 'Docker 实战教程', description: '从零开始学习 Docker 容器化部署，涵盖 MySQL、Redis、Nginx、Java', icon: 'Tools', route: '/tool/docker', requiredPlan: '体验会员' },
  { id: 4, categoryName: '开发教程', name: 'OpenCode CLI 教程', description: '从 Node.js 安装到 AI 编程助手，学会用 OpenCode 高效开发', icon: 'Reading', route: '/tool/opencode', requiredPlan: '体验会员' },
  { id: 5, categoryName: '开发教程', name: 'Codex 学习路径', description: '提示词、代码理解、项目交付 — 把 AI 编程能力拆成可练习的课程', icon: 'Files', route: '/tool/codex', requiredPlan: '体验会员' },
  { id: 6, categoryName: 'DevOps 工具', name: 'Docker 镜像加速配置', description: '国内 Docker 镜像源配置（daocloud / 163 / 百度）', icon: 'Tools', route: '/tool/docker', requiredPlan: '体验会员' },
  { id: 7, categoryName: '开发教程', name: 'Claude 安装教程', description: 'Claude Desktop + Claude Code CLI 零基础安装使用教程（Windows/macOS）', icon: 'Cpu', route: '/tool/claude-setup', requiredPlan: '体验会员' },
  { id: 8, categoryName: '开发教程', name: 'CC Switch 教程', description: '跨平台 API 提供商切换工具，可视化配置 Claude / Codex / Gemini CLI', icon: 'Switch', route: '/tool/ccswitch', requiredPlan: '体验会员' },
  { id: 9, categoryName: '开发教程', name: 'Codex++ 教程', description: 'Codex 桌面版增强启动器，解锁插件 / 会话管理 / 多供应商', icon: 'Lightning', route: '/tool/codexpp', requiredPlan: '体验会员' },
  { id: 10, categoryName: 'AI 工具', name: 'AI 短剧制作教程', description: '零基础用 AI 创作短剧 — 剧本、角色、视频、配音、剪辑全流程', icon: 'VideoCamera', route: '/tool/ai-short-drama', requiredPlan: '体验会员' }
]

export const adminApi = {
  users: () => requestOrMock(http.get('/users'), users),
  createUser: (payload: CreateUserRequest) => http.post('/users', payload),
  updateUser: (id: number, payload: UpdateUserRequest) => http.put(`/users/${id}`, payload),
  authorizeUser: (id: number, roleName: string) => http.patch(`/users/${id}/role`, { roleName }),
  updateUserStatus: (id: number, status: string) => http.patch(`/users/${id}/status`, undefined, { params: { status } }),
  roles: () => requestOrMock(http.get('/roles'), roles),
  createRole: (payload: CreateRoleRequest) => http.post('/roles', payload),
  permissions: () => requestOrMock(http.get('/permissions'), permissions),
  plans: () => requestOrMock(http.get('/membership/plans'), plans),
  deletePlan: (id: number) => http.delete(`/membership/plans/${id}`),
  levels: () => requestOrMock(http.get('/levels'), levels),
  codes: () => requestOrMock(http.get('/membership/codes'), codes),
  createCode: (payload: CreateRedeemCodeRequest) => http.post('/membership/codes', payload),
  deleteCode: (id: number) => http.delete(`/membership/codes/${id}`),
  redeemCode: (payload: RedeemRequest) => http.post('/membership/redeem', payload),
  extendMember: (id: number, payload: { amount: number; unit: string; planName: string }) => http.post(`/users/${id}/extend-member`, payload),
  tools: () => requestOrMock(http.get('/admin/tools'), toolRows),
  createTool: (payload: ToolItemRow) => http.post('/admin/tools', payload),
  updateTool: (id: number, payload: ToolItemRow) => http.put(`/admin/tools/${id}`, payload),
  deleteTool: (id: number) => http.delete(`/admin/tools/${id}`),
  whitelistIps: () => requestOrMock(http.get('/admin/ip/whitelist'), ipWhitelistRows),
  addWhitelistIp: (payload: { ip: string; note: string; createdBy: string }) => http.post('/admin/ip/whitelist', payload),
  removeWhitelistIp: (id: number) => http.delete(`/admin/ip/whitelist/${id}`),
  registeredIps: () => http.get('/admin/ip/registered'),
  clearUserIp: (username: string) => http.post('/admin/ip/clear-user-ip', { username }),
  announcements: () => requestOrMock(http.get('/admin/notify/announcements'), announcementRows),
  getAnnouncement: (id: number) => http.get(`/admin/notify/announcements/${id}`),
  createAnnouncement: (payload: SaveAnnouncementRequest) => http.post('/admin/notify/announcements', payload),
  updateAnnouncement: (id: number, payload: SaveAnnouncementRequest) => http.put(`/admin/notify/announcements/${id}`, payload),
  updateAnnouncementStatus: (id: number, status: string) => http.patch(`/admin/notify/announcements/${id}/status`, { status }),
  pushAnnouncement: (id: number, emails?: string[]) => http.post(`/admin/notify/announcements/${id}/push`, emails && emails.length ? { emails } : {}),
  deleteAnnouncement: (id: number) => http.delete(`/admin/notify/announcements/${id}`),
  subscribers: () => requestOrMock(http.get('/admin/notify/subscribers'), subscriberRows),
  addSubscriber: (email: string) => http.post('/admin/notify/subscribers', { email }),
  updateSubscriberStatus: (id: number, status: string) => http.patch(`/admin/notify/subscribers/${id}/status`, { status }),
  deleteSubscriber: (id: number) => http.delete(`/admin/notify/subscribers/${id}`),
  mailSettings: () => http.get('/admin/notify/mail-settings'),
  saveMailSettings: (payload: SaveMailSettingRequest) => http.put('/admin/notify/mail-settings', payload),
  testMail: (email: string) => http.post('/admin/notify/mail-settings/test', { email })
}
