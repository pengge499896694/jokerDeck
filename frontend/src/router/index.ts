import { createRouter, createWebHistory } from 'vue-router'
import ToolHome from '../views/public/ToolHome.vue'
import AdminShell from '../views/admin/AdminShell.vue'
import AdminDashboard from '../views/admin/AdminDashboard.vue'
import UserManage from '../views/admin/UserManage.vue'
import RolePermissionManage from '../views/admin/RolePermissionManage.vue'
import MemberManage from '../views/admin/MemberManage.vue'
import IpManage from '../views/admin/IpManage.vue'
import AnnouncementManage from '../views/admin/AnnouncementManage.vue'
import DocumentManage from '../views/admin/DocumentManage.vue'
import WoolTokenManage from '../views/admin/WoolTokenManage.vue'
import KnowledgeManage from '../views/admin/KnowledgeManage.vue'
import SiteSettingManage from '../views/admin/SiteSettingManage.vue'
import LoginView from '../views/public/LoginView.vue'
import AdminLoginView from '../views/admin/AdminLoginView.vue'
import AIGuideView from '../views/tutorials/AIGuideView.vue'
import DockerTutorialView from '../views/tutorials/DockerTutorialView.vue'
import OpenCodeTutorialView from '../views/tutorials/OpenCodeTutorialView.vue'
import CodexTutorialView from '../views/tutorials/CodexTutorialView.vue'
import ClaudeSetupView from '../views/tutorials/ClaudeSetupView.vue'
import CcswitchGuide from '../views/tutorials/CcswitchGuide.vue'
import CodexPlusPlusGuide from '../views/tutorials/CodexPlusPlusGuide.vue'
import AiShortDramaTutorial from '../views/tutorials/AiShortDramaTutorial.vue'
import DifyTutorial from '../views/tutorials/DifyTutorial.vue'
import OllamaTutorial from '../views/tutorials/OllamaTutorial.vue'
import CursorTutorial from '../views/tutorials/CursorTutorial.vue'
import AiSearchTutorial from '../views/tutorials/AiSearchTutorial.vue'
import ComfyuiTutorial from '../views/tutorials/ComfyuiTutorial.vue'
import DigitalHumanTutorial from '../views/tutorials/DigitalHumanTutorial.vue'
import SunoAiTutorial from '../views/tutorials/SunoAiTutorial.vue'
import WpsAiTutorial from '../views/tutorials/WpsAiTutorial.vue'
import DeepSeekTutorial from '../views/tutorials/DeepSeekTutorial.vue'
import CopilotTutorial from '../views/tutorials/CopilotTutorial.vue'
import MidjourneyTutorial from '../views/tutorials/MidjourneyTutorial.vue'
import ChatgptTutorial from '../views/tutorials/ChatgptTutorial.vue'
import KelingTutorial from '../views/tutorials/KelingTutorial.vue'
import VibeCodingTutorial from '../views/tutorials/VibeCodingTutorial.vue'
import { canAccessAdmin, getAuthUser } from '../api/auth'

function planRank(planName: string | null) {
  const ranks: Record<string, number> = {
    '未开通': -1,
    '普通用户': 0,
    '体验会员': 1,
    '月度会员': 2,
    '年度会员': 3,
    '永久会员': 4
  }
  return ranks[planName ?? '未开通'] ?? -1
}

const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', name: 'home', component: ToolHome },
    { path: '/login', name: 'login', component: LoginView },
    { path: '/admin/login', name: 'admin-login', component: AdminLoginView },
    { path: '/tool/ai-guide', name: 'ai-guide', component: AIGuideView },
    { path: '/tool/docker', name: 'docker', component: DockerTutorialView },
    { path: '/tool/opencode', name: 'opencode', component: OpenCodeTutorialView },
    { path: '/tool/codex', name: 'codex', component: CodexTutorialView },
    { path: '/tool/claude-setup', name: 'claude-setup', component: ClaudeSetupView, meta: { requiredPlan: '体验会员' } },
    { path: '/tool/ccswitch', name: 'ccswitch', component: CcswitchGuide, meta: { requiredPlan: '体验会员' } },
    { path: '/tool/codexpp', name: 'codexpp', component: CodexPlusPlusGuide, meta: { requiredPlan: '体验会员' } },
    { path: '/tool/ai-short-drama', name: 'ai-short-drama', component: AiShortDramaTutorial },
    { path: '/tool/dify', name: 'dify', component: DifyTutorial },
    { path: '/tool/ollama', name: 'ollama', component: OllamaTutorial },
    { path: '/tool/cursor', name: 'cursor', component: CursorTutorial },
    { path: '/tool/ai-search', name: 'ai-search', component: AiSearchTutorial },
    { path: '/tool/comfyui', name: 'comfyui', component: ComfyuiTutorial },
    { path: '/tool/digital-human', name: 'digital-human', component: DigitalHumanTutorial },
    { path: '/tool/suno-ai', name: 'suno-ai', component: SunoAiTutorial },
    { path: '/tool/wps-ai', name: 'wps-ai', component: WpsAiTutorial },
    { path: '/tool/deepseek', name: 'deepseek', component: DeepSeekTutorial },
    { path: '/tool/copilot', name: 'copilot', component: CopilotTutorial },
    { path: '/tool/midjourney', name: 'midjourney', component: MidjourneyTutorial },
    { path: '/tool/chatgpt', name: 'chatgpt', component: ChatgptTutorial },
    { path: '/tool/keling', name: 'keling', component: KelingTutorial },
    { path: '/tool/vibe-coding', name: 'vibe-coding', component: VibeCodingTutorial },
    {
      path: '/admin',
      component: AdminShell,
      meta: { requiresSuperAdmin: true },
      children: [
        { path: '', name: 'admin-dashboard', component: AdminDashboard },
        { path: 'users', name: 'admin-users', component: UserManage },
        { path: 'rbac', name: 'admin-rbac', component: RolePermissionManage },
        { path: 'members', name: 'admin-members', component: MemberManage },
        { path: 'ip', name: 'admin-ip', component: IpManage },
        { path: 'announcements', name: 'admin-announcements', component: AnnouncementManage },
        { path: 'documents', name: 'admin-documents', component: DocumentManage },
        { path: 'wool-tokens', name: 'admin-wool-tokens', component: WoolTokenManage },
        { path: 'knowledge', name: 'admin-knowledge', component: KnowledgeManage },
        { path: 'site-settings', name: 'admin-site-settings', component: SiteSettingManage }
      ]
    }
  ],
  scrollBehavior: () => ({ top: 0 })
})

router.beforeEach((to) => {
  if (to.matched.some((route) => route.meta.requiresSuperAdmin) && !canAccessAdmin()) {
    return { path: '/admin/login', query: { redirect: to.fullPath } }
  }
  const requiredPlan = to.meta.requiredPlan as string | undefined
  if (requiredPlan) {
    const user = getAuthUser()
    const userPlan = user?.memberPlan ?? '未开通'
    if (planRank(userPlan) < planRank(requiredPlan)) {
      return { path: '/' }
    }
  }
})

export default router
