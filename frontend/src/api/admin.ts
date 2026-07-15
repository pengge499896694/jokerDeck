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
  pinned: boolean
  readVersion: number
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
  pinned?: boolean
  expiresAt: string | null
  createdBy: string
  pushEmail?: boolean
}

export type DocumentRow = {
  id: number
  title: string
  category: string
  content: string
  status: string
  pushCount: number
  lastPushAt: string | null
  lastPushRecipients: number
  createdBy: string
  createdAt: string
  updatedAt: string
}

export type SaveDocumentRequest = {
  title: string
  category: string
  content: string
  status: string
  createdBy: string
}

export type SubscriberRow = {
  id: number
  email: string
  remark?: string
  status: string
  createdAt: string
}

export type SubscriberGroupRow = {
  id: number
  name: string
  sortOrder: number
  memberCount: number
  memberIds: number[]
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

export type WoolTokenRow = {
  id: number
  name: string
  category: string
  groupName: string
  tokenValue: string
  baseUrl: string
  note: string
  availableModels: string
  modelImage: string | null
  totalQuota: string
  remainingQuota: string
  status: string
  expiresAt: string | null
  sortOrder: number
  createdAt: string
  updatedAt: string
}

export type SaveWoolTokenRequest = {
  name: string
  category: string
  groupName: string
  tokenValue: string
  baseUrl: string
  note: string
  availableModels: string
  modelImage: string | null
  totalQuota: string
  remainingQuota: string
  status: string
  expiresAt: string | null | ''
  sortOrder: number
}

export type KnowledgeRow = {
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

export type SaveKnowledgeRequest = {
  title: string
  category: string
  summary: string
  content: string
  status: string
  sortOrder: number
  createdBy: string
}

const ipWhitelistRows: IpWhitelistRow[] = []
const announcementRows: AnnouncementRow[] = []
const documentRows: DocumentRow[] = []
const subscriberRows: SubscriberRow[] = []
const groupRows: SubscriberGroupRow[] = []
const woolTokenRows: WoolTokenRow[] = []
const knowledgeRows: KnowledgeRow[] = []

const users: UserRow[] = []
const roles: RoleRow[] = []
const permissions: PermissionRow[] = []
const plans: MemberPlan[] = []
const levels: LevelRow[] = []
const codes: RedeemCodeRow[] = []
const toolRows: ToolItemRow[] = []

function buildPushBody(opts?: { emails?: string[]; groupIds?: number[] }) {
  return {
    emails: opts?.emails?.length ? opts.emails : undefined,
    groupIds: opts?.groupIds?.length ? opts.groupIds : undefined
  }
}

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
  createAnnouncementsBatch: (payload: SaveAnnouncementRequest[]) => http.post('/admin/notify/announcements/batch', payload),
  updateAnnouncement: (id: number, payload: SaveAnnouncementRequest) => http.put(`/admin/notify/announcements/${id}`, payload),
  updateAnnouncementStatus: (id: number, status: string) => http.patch(`/admin/notify/announcements/${id}/status`, { status }),
  updateAnnouncementPinned: (id: number, pinned: boolean) => http.patch(`/admin/notify/announcements/${id}/pinned`, { pinned }),
  pushAnnouncement: (id: number, opts?: { emails?: string[]; groupIds?: number[] }) => http.post(`/admin/notify/announcements/${id}/push`, buildPushBody(opts)),
  deleteAnnouncement: (id: number) => http.delete(`/admin/notify/announcements/${id}`),
  batchDeleteAnnouncements: (ids: number[]) => http.post('/admin/notify/announcements/batch-delete', { ids }),
  batchPushAnnouncements: (ids: number[], opts?: { emails?: string[]; groupIds?: number[] }) =>
    http.post('/admin/notify/announcements/batch-push', { ids, ...buildPushBody(opts) }),
  documents: () => requestOrMock(http.get('/admin/documents'), documentRows),
  getDocument: (id: number) => http.get(`/admin/documents/${id}`),
  createDocument: (payload: SaveDocumentRequest) => http.post('/admin/documents', payload),
  createDocumentsBatch: (payload: SaveDocumentRequest[]) => http.post('/admin/documents/batch', payload),
  updateDocument: (id: number, payload: SaveDocumentRequest) => http.put(`/admin/documents/${id}`, payload),
  updateDocumentStatus: (id: number, status: string) => http.patch(`/admin/documents/${id}/status`, { status }),
  pushDocument: (id: number, opts?: { emails?: string[]; groupIds?: number[] }) => http.post(`/admin/documents/${id}/push`, buildPushBody(opts)),
  deleteDocument: (id: number) => http.delete(`/admin/documents/${id}`),
  subscribers: () => requestOrMock(http.get('/admin/notify/subscribers'), subscriberRows),
  addSubscriber: (email: string) => http.post('/admin/notify/subscribers', { email }),
  updateSubscriberStatus: (id: number, status: string) => http.patch(`/admin/notify/subscribers/${id}/status`, { status }),
  updateSubscriberRemark: (id: number, remark: string) => http.patch(`/admin/notify/subscribers/${id}/remark`, { remark }),
  deleteSubscriber: (id: number) => http.delete(`/admin/notify/subscribers/${id}`),
  groups: () => requestOrMock(http.get('/admin/notify/groups'), groupRows),
  createGroup: (name: string) => http.post('/admin/notify/groups', { name }),
  renameGroup: (id: number, name: string) => http.put(`/admin/notify/groups/${id}`, { name }),
  deleteGroup: (id: number) => http.delete(`/admin/notify/groups/${id}`),
  setGroupMembers: (id: number, subscriberIds: number[]) => http.put(`/admin/notify/groups/${id}/members`, { subscriberIds }),
  mailSettings: () => http.get('/admin/notify/mail-settings'),
  saveMailSettings: (payload: SaveMailSettingRequest) => http.put('/admin/notify/mail-settings', payload),
  testMail: (email: string) => http.post('/admin/notify/mail-settings/test', { email }),
  siteSettings: () => http.get('/admin/site-settings'),
  saveSiteSettings: (payload: { introTitle: string; introContent: string }) => http.put('/admin/site-settings', payload),
  woolTokens: () => requestOrMock(http.get('/admin/wool-tokens'), woolTokenRows),
  getWoolToken: (id: number) => http.get(`/admin/wool-tokens/${id}`),
  createWoolToken: (payload: SaveWoolTokenRequest) => http.post('/admin/wool-tokens', payload),
  updateWoolToken: (id: number, payload: SaveWoolTokenRequest) => http.put(`/admin/wool-tokens/${id}`, payload),
  updateWoolTokenStatus: (id: number, status: string) => http.patch(`/admin/wool-tokens/${id}/status`, { status }),
  importWoolTokensFromCcSwitch: (payload: string) => http.post('/admin/wool-tokens/import/ccswitch', { payload }),
  pushWoolToken: (id: number, opts?: { emails?: string[]; groupIds?: number[] }) => http.post(`/admin/wool-tokens/${id}/push`, buildPushBody(opts)),
  deleteWoolToken: (id: number) => http.delete(`/admin/wool-tokens/${id}`),
  knowledge: () => requestOrMock(http.get('/admin/knowledge'), knowledgeRows),
  getKnowledge: (id: number) => http.get(`/admin/knowledge/${id}`),
  createKnowledge: (payload: SaveKnowledgeRequest) => http.post('/admin/knowledge', payload),
  updateKnowledge: (id: number, payload: SaveKnowledgeRequest) => http.put(`/admin/knowledge/${id}`, payload),
  updateKnowledgeStatus: (id: number, status: string) => http.patch(`/admin/knowledge/${id}/status`, { status }),
  deleteKnowledge: (id: number) => http.delete(`/admin/knowledge/${id}`)
}
