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

export type AnnouncementRow = {
  id: number
  title: string
  category: string
  content: string
  status: string
  pinned: boolean
  readVersion: number
  expiresAt: string | null
  createdBy: string
  pushCount?: number
  lastPushAt?: string | null
  lastPushRecipients?: number
  createdAt: string
  updatedAt: string
}

export type WoolTokenPublicRow = {
  id: number
  name: string
  category: string
  groupName: string
  tokenMasked: string
  baseUrl: string
  note: string
  availableModels: string
  modelImage: string | null
  totalQuota: string
  remainingQuota: string
  status: string
  expiresAt: string | null
}

export type KnowledgePublicRow = {
  id: number
  title: string
  category: string
  summary: string
  content: string
  status: string
  sortOrder: number
  createdBy: string
  createdAt: string
  updatedAt: string
}

export type SiteSettingRow = {
  id: number
  introTitle: string
  introContent: string
  updatedAt: string
}

const fallbackHome: TutorialHomeData = {
  tracks: ['基础', '项目', '工作流'],
  courses: [],
  lessons: [],
  benefits: ['完整教程与项目案例', '会员等级成长体系', '兑换码开通与分配', '后台运营数据看板']
}

const fallbackNav: NavHomeData = {
  categories: [],
  tools: [],
  benefits: ['多品类工具分类导航', '会员等级成长体系', '兑换码开通与分配', '后台运营数据看板']
}

export const publicApi = {
  home: () => requestOrMock(http.get('/public/home'), fallbackHome),
  navigation: () => requestOrMock(http.get('/public/navigation'), fallbackNav),
  redeem: (payload: RedeemRequest) => http.post('/membership/redeem', payload),
  announcements: () => requestOrMock(http.get('/public/notify/announcements'), [] as AnnouncementRow[]),
  woolTokens: () => requestOrMock(http.get('/public/notify/wool-tokens'), [] as WoolTokenPublicRow[]),
  woolTokenCcSwitch: (id: number) => http.get<{ data: Record<string, string> }>(`/public/notify/wool-tokens/${id}/ccswitch`),
  knowledge: () => requestOrMock(http.get('/public/knowledge'), [] as KnowledgePublicRow[]),
  knowledgeArticle: (id: number) => http.get<{ data: KnowledgePublicRow }>(`/public/knowledge/${id}`),
  subscriptionStatus: (email: string) => http.get('/public/notify/status', { params: { email } }),
  sendCode: (email: string) => http.post('/public/notify/send-code', { email }),
  subscribe: (email: string, code: string) => http.post('/public/notify/subscribe', { email, code }),
  unsubscribe: (email: string) => http.post('/public/notify/unsubscribe', { email }),
  siteSettings: () => http.get<{ data: SiteSettingRow }>('/public/site-settings')
}
