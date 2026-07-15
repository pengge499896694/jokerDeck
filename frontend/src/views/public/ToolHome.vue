<template>
  <main class="home">
    <canvas ref="canvasRef" class="particle-canvas" />

    <header class="hero">
      <div class="hero-bg">
        <div class="hero-grid" />
        <div class="hero-glow" />
      </div>
      <nav class="topnav">
        <div class="topnav-left">
          <button class="sidebar-mobile-toggle" :class="{ active: sidebarOpen }" @click="sidebarOpen = !sidebarOpen" title="功能目录">
            <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><line x1="3" y1="6" x2="21" y2="6"/><line x1="3" y1="12" x2="21" y2="12"/><line x1="3" y1="18" x2="21" y2="18"/></svg>
          </button>
          <span class="logo">
            <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><polygon points="12 2 22 7 22 17 12 22 2 17 2 7 12 2"/><line x1="12" y1="22" x2="12" y2="12"/><line x1="22" y1="7" x2="12" y2="12"/><line x1="2" y1="7" x2="12" y2="12"/></svg>
            JokerDeck
          </span>
        </div>
        <div class="topnav-right">
          <div class="notice-center" ref="noticeCenterRef">
            <button class="notice-bell" :class="{ active: noticeListOpen }" title="公告提醒" @click="noticeListOpen = !noticeListOpen">
              <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M18 8a6 6 0 0 0-12 0c0 7-3 9-3 9h18s-3-2-3-9"/><path d="M13.73 21a2 2 0 0 1-3.46 0"/></svg>
              <span v-if="unreadCount" class="notice-count">{{ unreadCount > 99 ? '99+' : unreadCount }}</span>
            </button>
            <div v-if="noticeListOpen" class="notice-panel">
              <div class="notice-panel-head">
                <strong>公告提醒</strong>
                <button v-if="unreadCount" @click="markAllRead">全部已读</button>
              </div>
              <button v-for="notice in announcements" :key="notice.id" class="notice-item" :class="{ unread: !isAnnouncementRead(notice) }" @click="openAnnouncement(notice)">
                <span class="notice-dot" />
                <span class="notice-copy">
                  <strong>{{ notice.title }}</strong>
                  <small>{{ notice.pinned ? '置顶 · ' : '' }}{{ notice.category }} · {{ notice.createdAt }}</small>
                </span>
              </button>
              <div v-if="!announcements.length" class="notice-empty">暂无公告</div>
            </div>
          </div>
          <button class="theme-btn" @click="toggleTheme" :title="themeLabel">
            <svg v-if="themeIcon==='sun'" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="5"/><path d="M12 1v2M12 21v2M4.22 4.22l1.42 1.42M18.36 18.36l1.42 1.42M1 12h2M21 12h2M4.22 19.78l1.42-1.42M18.36 5.64l1.42-1.42"/></svg>
            <svg v-else width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/></svg>
          </button>
          <RouterLink v-if="!user" to="/login" class="nav-link">登录</RouterLink>
          <RouterLink v-if="!user" to="/admin/login" class="nav-link">后台登录</RouterLink>
          <RouterLink v-if="showAdmin" to="/admin" class="nav-link">管理</RouterLink>
          <div v-if="user" class="user-badge">
            <span class="badge-name">{{ user.nickname }}</span>
            <span class="badge-plan">{{ user.memberPlan }}</span>
            <span v-if="isUnlimited" class="badge-expiry">无限</span>
            <span v-else-if="expiryDays !== null" :class="['badge-expiry', { expired: expiryDays <= 0 }]">
              {{ expiryDays > 0 ? `剩余 ${expiryDays} 天` : '已过期' }}
            </span>
          </div>
          <button v-if="user" class="nav-btn" @click="redeemDialogVisible = true">兑换会员</button>
          <button v-if="user" class="logout-btn" @click="logout">退出</button>
        </div>
      </nav>
      <!-- Persistent sidebar -->
      <div class="sidebar-backdrop" :class="{ open: sidebarOpen }" @click="sidebarOpen = false" />
      <aside class="sidebar" :class="{ open: sidebarOpen }">
        <div class="sidebar-header">
          <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="11" cy="11" r="8"/><path d="M21 21l-4.35-4.35"/></svg>
          <input v-model="sidebarSearch" class="sidebar-search" placeholder="搜索功能名称、描述..." autocomplete="off" />
          <button v-if="sidebarSearch" class="sidebar-clear" @click="sidebarSearch = ''">&times;</button>
        </div>
        <div class="sidebar-body">
          <div v-for="cat in categories" :key="cat.id" class="sidebar-cat">
            <div class="sidebar-cat-name">{{ cat.name }}</div>
            <div
              v-for="t in filteredSidebarTools.filter(t => t.categoryName === cat.name)"
              :key="t.id"
              class="sidebar-item"
              @click="handleSidebarClick(t)"
            >
              <span class="sidebar-item-name">{{ t.name }}</span>
              <span class="sidebar-item-plan" :class="planClass(t.requiredPlan)">{{ t.requiredPlan }}</span>
            </div>
          </div>
          <div v-if="!filteredSidebarTools.length" class="sidebar-empty">未找到匹配功能</div>
        </div>
      </aside>

      <!-- Hero 左右分栏：左侧品牌介绍，右侧羊毛/Token（进站同屏可见） -->
      <div class="hero-split" :class="{ 'no-perks': !(announcements.length || woolTokens.length) }">
        <!-- 左：品牌介绍 -->
        <div class="hero-content">
          <div class="hero-badge"><span class="badge-dot" /> AI 工具箱 · by jokerPeng</div>
          <h1 class="hero-title">
            <span class="title-line"><span class="gradient-text">Joker</span>Deck</span>
            <span class="title-line sub-line">你的一站式 <span class="gradient-text">AI 工具</span> 与教程平台</span>
          </h1>
          <p class="hero-desc">{{ typedText }}<span class="cursor-blink">|</span></p>
          <div class="hero-actions">
            <button class="btn-primary" @click="scrollToTools">
              浏览全部工具 →
              <span class="btn-glow" />
            </button>
            <button class="btn-ghost" @click="openSubscribe">🔔 订阅羊毛福利</button>
          </div>
          <div class="hero-stats">
            <div v-for="s in stats" :key="s.label" class="stat-item">
              <span class="stat-num">{{ s.value }}</span>
              <span class="stat-label">{{ s.label }}</span>
            </div>
          </div>
        </div>

        <!-- 右：羊毛福利 + 可用 Token -->
        <div v-if="announcements.length || woolTokens.length" class="hero-perks">
          <!-- 羊毛福利 · 公告 -->
          <div v-if="announcements.length" class="showcase-col">
            <div class="showcase-head">
              <span class="showcase-tag wool">🐑 羊毛福利</span>
              <a class="showcase-more" @click="allAnnounceVisible = true">全部 →</a>
            </div>
            <div class="showcase-scroll">
              <button
                v-for="a in announcements"
                :key="a.id"
                class="showcase-item"
                :class="{ expired: a.status !== '有效' }"
                @click="openAnnouncement(a)"
              >
                <span class="showcase-item-status" :class="a.status === '有效' ? 'ok' : 'gone'">
                  {{ a.status === '有效' ? '● 有效' : '● 失效' }}
                </span>
                <span class="showcase-item-title">{{ a.title }}</span>
                <span class="showcase-item-cat">{{ a.category }}</span>
              </button>
            </div>
          </div>

          <!-- 可用 Token -->
          <div v-if="woolTokens.length" class="showcase-col">
            <div class="showcase-head">
              <span class="showcase-tag token">🔑 可用 Token</span>
              <a v-if="woolTokens.length > 3" class="showcase-more" @click="allTokenVisible = true">全部 →</a>
            </div>
            <div class="showcase-scroll">
              <div
                v-for="token in woolTokens"
                :key="token.id"
                class="showcase-item token-item"
              >
                <div class="token-item-main">
                  <span class="showcase-item-status ok">● {{ token.status }}</span>
                  <span class="showcase-item-title">{{ token.name }}</span>
                  <span class="token-group-tag">{{ token.groupName }}</span>
                  <code class="showcase-item-token">{{ token.tokenMasked }}</code>
                </div>
                <div v-if="token.baseUrl" class="token-item-meta">
                  <span class="token-meta-label">API</span>
                  <code class="token-item-url">{{ token.baseUrl }}</code>
                </div>
                <div v-if="token.totalQuota || token.remainingQuota" class="token-item-meta">
                  <span v-if="token.totalQuota" class="token-quota">总额度 {{ token.totalQuota }}</span>
                  <span v-if="token.remainingQuota" class="token-quota remain">剩余 {{ token.remainingQuota }}</span>
                </div>
                <div v-if="tokenModelList(token).length" class="token-models">
                  <span v-for="model in tokenModelList(token)" :key="model" class="token-model-chip">{{ model }}</span>
                </div>
                <img v-if="token.modelImage" :src="token.modelImage" class="token-model-image" alt="可用模型" />
                <div class="token-import-row">
                  <button
                    class="token-import-btn"
                    :disabled="importingTokenId === token.id"
                    @click="importToCcSwitch(token)"
                  >
                    {{ importingTokenId === token.id ? '导入中…' : '⚡ 一键导入 CC Switch' }}
                  </button>
                  <button class="token-import-btn ghost" @click="openCodexpp(token)">导入 Codex++</button>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 右：无羊毛数据时的兜底预览框 -->
        <div v-else class="hero-preview">
          <div class="preview-window">
            <div class="preview-bar">
              <span class="dot r" /><span class="dot y" /><span class="dot g" />
              <span class="preview-url">jokerdeck.app</span>
            </div>
            <div class="preview-body">
              <div v-for="(t, i) in previewTools" :key="i" class="preview-chip" :style="{ '--c': t.color }">
                <span class="preview-chip-dot" :style="{ background: t.color }" />
                {{ t.name }}
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- Logo 滚动带 -->
      <div class="marquee">
        <div class="marquee-track">
          <span v-for="(name, i) in marqueeNames" :key="i" class="marquee-item">{{ name }}</span>
          <span v-for="(name, i) in marqueeNames" :key="'b' + i" class="marquee-item">{{ name }}</span>
        </div>
      </div>

      <button class="scroll-cue" @click="scrollToTools">
        <span class="scroll-cue-arrow">
          <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M6 9l6 6 6-6"/></svg>
        </span>
      </button>
    </header>

    <!-- 核心亮点 Bento -->
    <section ref="highlightsSection" class="bento-section reveal">
      <div class="section-header">
        <span class="section-tag">/why</span>
        <h2>为什么选 JokerDeck</h2>
        <p>把散落各处的 AI 工具、教程和福利，收进一个干净好用的入口</p>
      </div>
      <div class="bento-grid">
        <article
          v-for="(h, i) in highlights"
          :key="i"
          class="bento-card"
          :class="h.span"
          :style="{ '--c': h.color }"
        >
          <div class="bento-glow" />
          <div class="bento-icon" v-html="h.icon" />
          <h3 class="bento-title">{{ h.title }}</h3>
          <p class="bento-desc">{{ h.desc }}</p>
        </article>
      </div>
    </section>

    <!-- 3 步开始（提前做新手引导：先讲价值，再讲怎么用） -->
    <section class="steps-section reveal">
      <div class="section-header">
        <span class="section-tag">/start</span>
        <h2>三步开始使用</h2>
        <p>零门槛上手，看完教程即可实战</p>
      </div>
      <div class="steps-grid">
        <div v-for="(s, i) in steps" :key="i" class="step-card">
          <div class="step-num">{{ i + 1 }}</div>
          <div class="step-icon" v-html="s.icon" />
          <h3 class="step-title">{{ s.title }}</h3>
          <p class="step-desc">{{ s.desc }}</p>
          <div v-if="i < steps.length - 1" class="step-connector" />
        </div>
      </div>
    </section>

    <!-- 分类展示 -->
    <section class="cats-section reveal">
      <div class="section-header">
        <span class="section-tag">/categories</span>
        <h2>按分类快速直达</h2>
        <p>{{ categories.length }} 大分类，覆盖编程、图像、视频、对话、办公全场景</p>
      </div>
      <div class="cats-grid">
        <button
          v-for="group in groupedTools"
          :key="group.category"
          class="cat-card"
          :style="{ '--c': group.color }"
          @click="scrollToGroup(group.category)"
        >
          <span class="cat-dot" :style="{ background: group.color }" />
          <span class="cat-name">{{ group.category }}</span>
          <span class="cat-count">{{ group.tools.length }} 个工具</span>
        </button>
      </div>
    </section>

    <section ref="toolsSection" class="tools-section">
      <div class="section-header">
        <span class="section-tag">/tools</span>
        <h2>工具集</h2>
        <p>全部工具即开即用</p>
      </div>

      <div v-if="filteredTools.length" class="tools-groups" ref="cardGrid">
        <div v-for="group in groupedTools" :key="group.category" class="tool-group" :data-cat="group.category">
          <div class="group-header">
            <span class="group-dot" :style="{ background: group.color }" />
            <h3 class="group-title">{{ group.category }}</h3>
            <span class="group-count">{{ group.tools.length }} 个工具</span>
            <div class="group-line" :style="{ background: `linear-gradient(90deg, ${group.color}40, transparent)` }" />
          </div>
          <div class="card-grid">
            <article
              v-for="tool in group.tools"
              :key="tool.id"
              :ref="el => { if (el) cardRefs[tool._idx] = el as HTMLElement }"
              class="tool-card"
              :style="{ '--idx': tool._idx, '--accent-c': tool.color || group.color }"
              @mouseenter="onCardEnter($event, tool._idx)"
              @mouseleave="onCardLeave(tool._idx)"
              @mousemove="onCardMove($event, tool._idx)"
              @click="handleToolClick(tool)"
            >
              <div class="card-glow" ref="glowRefs" />
              <div class="card-bg-pattern" />
              <div class="card-top">
                <div class="card-icon" :style="{ background: (tool.color || group.color) + '18' }">
                  <svg v-if="tool.name.includes('AI')" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5"><path d="M12 2L2 7l10 5 10-5-10-5zM2 17l10 5 10-5M2 12l10 5 10-5"/></svg>
                  <svg v-else-if="tool.name.includes('Docker')" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5"><path d="M22 12h-8M2 12h2M6 12h2M10 12h2M14 12h2M4 8h2M8 8h2M4 16h2M8 16h2M3 20h18a1 1 0 001-1V5a1 1 0 00-1-1H3a1 1 0 00-1 1v14a1 1 0 001 1z"/></svg>
                  <svg v-else-if="tool.name.includes('Codex')" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5"><polyline points="16 18 22 12 16 6"/><polyline points="8 6 2 12 8 18"/></svg>
                  <svg v-else-if="tool.name.includes('OpenCode')" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5"><polyline points="4 17 10 11 4 5"/><line x1="12" y1="19" x2="20" y2="19"/></svg>
                  <svg v-else width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5"><circle cx="12" cy="12" r="10"/><path d="M2 12h20M12 2a15.3 15.3 0 014 10 15.3 15.3 0 01-4 10 15.3 15.3 0 01-4-10 15.3 15.3 0 014-10z"/></svg>
                </div>
                <div class="card-plan-badge" :class="planClass(tool.requiredPlan)">{{ tool.requiredPlan }}</div>
              </div>
              <h3 class="card-title">{{ tool.name }}</h3>
              <p class="card-desc">{{ tool.description }}</p>
              <div class="card-footer">
                <span class="card-cta">进入 <svg width="12" height="12" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M5 12h14M12 5l7 7-7 7"/></svg></span>
              </div>
            </article>
          </div>
        </div>
      </div>
      <div v-else class="empty-filter">
        <p>当前会员等级暂无可用工具，<RouterLink to="/login">升级会员</RouterLink> 解锁更多功能</p>
      </div>
    </section>

    <!-- 知识教学：名词科普 -->
    <section v-if="knowledge.length" class="knowledge-section reveal">
      <div class="section-header">
        <span class="section-tag">/learn</span>
        <h2>知识教学</h2>
        <p>AI 名词科普与入门知识，点开即读</p>
      </div>
      <div class="knowledge-grid">
        <button
          v-for="k in knowledge"
          :key="k.id"
          class="knowledge-card"
          @click="openKnowledge(k)"
        >
          <span class="knowledge-cat">{{ k.category }}</span>
          <h3 class="knowledge-title">{{ k.title }}</h3>
          <p class="knowledge-summary">{{ k.summary || plainText(k.content) }}</p>
          <span class="knowledge-cta">阅读 →</span>
        </button>
      </div>
    </section>

    <!-- Upgrade Dialog -->
    <div v-if="showUpgradeDialog" class="modal-overlay" @click.self="showUpgradeDialog = false">
      <div class="modal-box">
        <button class="modal-close" @click="showUpgradeDialog = false">&times;</button>
        <div class="modal-icon">
          <svg width="40" height="40" viewBox="0 0 24 24" fill="none" stroke="var(--accent)" stroke-width="1.5"><path d="M12 2L2 7l10 5 10-5-10-5zM2 17l10 5 10-5M2 12l10 5 10-5"/></svg>
        </div>
        <h3 class="modal-title">需要升级会员</h3>
        <p class="modal-desc">该工具需要 <strong>{{ upgradeTargetPlan }}</strong> 及以上权限，当前会员等级不足。</p>
        <div class="modal-actions">
          <button class="btn-secondary" @click="showUpgradeDialog = false">暂不升级</button>
          <button class="btn-primary" @click="showUpgradeDialog = false; redeemDialogVisible = true">去兑换会员</button>
          <button v-if="!user" class="btn-primary" @click="showUpgradeDialog = false; $router.push('/login')">去登录</button>
        </div>
      </div>
    </div>

    <!-- Redeem Dialog -->
    <div v-if="redeemDialogVisible" class="modal-overlay" @click.self="redeemDialogVisible = false">
      <div class="modal-box">
        <button class="modal-close" @click="redeemDialogVisible = false">&times;</button>
        <div class="modal-icon">
          <svg width="40" height="40" viewBox="0 0 24 24" fill="none" stroke="var(--accent)" stroke-width="1.5"><rect x="2" y="7" width="20" height="14" rx="2"/><path d="M16 21V5a2 2 0 00-2-2h-4a2 2 0 00-2 2v16"/></svg>
        </div>
        <h3 class="modal-title">兑换会员</h3>
        <p class="modal-desc">输入兑换码升级会员，解锁更多工具。</p>
        <div class="modal-form">
          <input v-model="redeemForm.username" class="modal-input" placeholder="用户名（如 student01）" autocomplete="off" />
          <input v-model="redeemForm.code" class="modal-input" placeholder="兑换码" autocomplete="off" @keyup.enter="submitRedeem" />
        </div>
        <div class="modal-actions">
          <button class="btn-secondary" @click="redeemDialogVisible = false">取消</button>
          <button class="btn-primary" :disabled="redeemLoading" @click="submitRedeem">{{ redeemLoading ? '兑换中...' : '确认兑换' }}</button>
        </div>
        <p v-if="redeemError" class="modal-error">{{ redeemError }}</p>
        <p v-if="redeemOk" class="modal-success">{{ redeemOk }}</p>
      </div>
    </div>

    <!-- 网站介绍弹框（首次进入自动弹一次） -->
    <div v-if="siteIntroVisible" class="modal-overlay" @click.self="closeSiteIntro">
      <div class="modal-box announce-modal">
        <button class="modal-close" @click="closeSiteIntro">&times;</button>
        <h3 class="modal-title" style="text-align:left">{{ siteIntro.introTitle || '网站介绍' }}</h3>
        <div class="announce-detail-body has-zoom-img" v-html="siteIntro.introContent" @dblclick="onRichBodyDblclick" />
        <div class="announce-modal-actions">
          <button class="btn-secondary" @click="closeSiteIntro">知道了</button>
        </div>
      </div>
    </div>

    <!-- Announcement Detail Dialog -->
    <div v-if="activeAnnouncement" class="modal-overlay" @click.self="closeAnnouncement">
      <div class="modal-box announce-modal announce-modal-lg">
        <button class="modal-close" @click="closeAnnouncement">&times;</button>
        <div class="announce-top">
          <span class="announce-cat">{{ activeAnnouncement.category }}</span>
          <span class="announce-status" :class="activeAnnouncement.status === '有效' ? 'ok' : 'gone'">
            {{ activeAnnouncement.status === '有效' ? '● 有效' : '● 已失效' }}
          </span>
        </div>
        <h3 class="modal-title" style="text-align:left">{{ activeAnnouncement.title }}</h3>
        <p class="announce-img-hint">💡 内容含图片时，双击图片可放大查看清晰大图</p>
        <div class="announce-detail-body has-zoom-img" v-html="activeAnnouncement.content" @dblclick="onRichBodyDblclick" />
        <div class="announce-foot">
          <span>发布：{{ activeAnnouncement.createdAt }}</span>
          <span v-if="activeAnnouncement.expiresAt">失效：{{ activeAnnouncement.expiresAt }}</span>
        </div>
        <div class="announce-modal-actions">
          <button class="btn-secondary" @click="closeAnnouncement">关闭</button>
          <button v-if="hasNextAnnouncement" class="btn-primary compact" @click="openNextAnnouncement">下一条</button>
        </div>
      </div>
    </div>

    <!-- 图片放大查看层（双击公告正文里的图片触发） -->
    <div v-if="zoomImageSrc" class="img-zoom-overlay" @click="zoomImageSrc = ''">
      <button class="img-zoom-close" @click.stop="zoomImageSrc = ''">&times;</button>
      <img :src="zoomImageSrc" class="img-zoom-target" @click.stop alt="放大查看" />
      <span class="img-zoom-tip">点击空白处关闭</span>
    </div>

    <!-- Subscribe Dialog -->
    <div v-if="subscribeVisible" class="modal-overlay" @click.self="subscribeVisible = false">
      <div class="modal-box">
        <button class="modal-close" @click="subscribeVisible = false">&times;</button>
        <div class="modal-icon">
          <svg width="40" height="40" viewBox="0 0 24 24" fill="none" stroke="var(--accent)" stroke-width="1.5"><path d="M18 8A6 6 0 0 0 6 8c0 7-3 9-3 9h18s-3-2-3-9"/><path d="M13.73 21a2 2 0 0 1-3.46 0"/></svg>
        </div>
        <h3 class="modal-title">{{ alreadySubscribed ? '你已订阅' : '订阅推送' }}</h3>
        <p class="modal-desc">
          {{ alreadySubscribed
            ? '该邮箱已在订阅列表中，无需重复订阅。如不想再收到推送，可点下方退订。'
            : '订阅后，羊毛福利与配置文档更新会第一时间推送到你的邮箱。支持 126 / 163 / QQ / Gmail 等邮箱。' }}
        </p>

        <!-- 已订阅：显示退订 -->
        <template v-if="alreadySubscribed">
          <div class="modal-form">
            <input v-model="subscribeForm.email" class="modal-input" disabled />
          </div>
          <div class="modal-actions">
            <button class="btn-secondary" @click="subscribeVisible = false">关闭</button>
            <button class="btn-danger" :disabled="unsubscribing" @click="doUnsubscribe">
              {{ unsubscribing ? '退订中...' : '退订推送' }}
            </button>
          </div>
        </template>

        <!-- 未订阅：正常订阅流程 -->
        <template v-else>
          <div class="modal-form">
            <div class="code-row">
              <input v-model="subscribeForm.email" class="modal-input" placeholder="邮箱地址" autocomplete="off" :disabled="codeSent" />
              <button class="code-btn" :disabled="codeCountdown > 0 || sendingCode" @click="sendCode">
                {{ codeCountdown > 0 ? `${codeCountdown}s` : (sendingCode ? '检查中' : '获取验证码') }}
              </button>
            </div>
            <input v-model="subscribeForm.code" class="modal-input" placeholder="邮箱验证码" autocomplete="off" @keyup.enter="submitSubscribe" />
          </div>
          <div class="modal-actions">
            <button class="btn-secondary" @click="subscribeVisible = false">取消</button>
            <button class="btn-primary" :disabled="subscribeLoading" @click="submitSubscribe">
              {{ subscribeLoading ? '订阅中...' : '确认订阅' }}
            </button>
          </div>
        </template>

        <p v-if="subscribeError" class="modal-error">{{ subscribeError }}</p>
        <p v-if="subscribeOk" class="modal-success">{{ subscribeOk }}</p>
      </div>
    </div>

    <!-- CC Switch 选择目标应用 -->
    <div v-if="ccSwitchAppVisible" class="modal-overlay" @click.self="ccSwitchAppVisible = false">
      <div class="modal-box">
        <button class="modal-close" @click="ccSwitchAppVisible = false">&times;</button>
        <div class="modal-icon">
          <svg width="40" height="40" viewBox="0 0 24 24" fill="none" stroke="var(--accent)" stroke-width="1.5"><polyline points="16 18 22 12 16 6"/><polyline points="8 6 2 12 8 18"/></svg>
        </div>
        <h3 class="modal-title">导入到哪个应用？</h3>
        <p class="modal-desc">
          选择要把「<strong>{{ ccSwitchToken?.name }}</strong>」配置进哪个 AI 客户端，CC Switch 会把它作为对应应用的供应商导入。
        </p>
        <div class="ccswitch-app-grid">
          <button
            v-for="app in ccSwitchApps"
            :key="app.value"
            class="ccswitch-app-btn"
            @click="confirmCcSwitchApp(app.value)"
          >
            {{ app.label }}
          </button>
        </div>
      </div>
    </div>

    <!-- Codex++ 配置：展示 Base URL / API Key 供手动粘贴 -->
    <div v-if="codexppVisible" class="modal-overlay" @click.self="codexppVisible = false">
      <div class="modal-box">
        <button class="modal-close" @click="codexppVisible = false">&times;</button>
        <div class="modal-icon">
          <svg width="40" height="40" viewBox="0 0 24 24" fill="none" stroke="var(--accent)" stroke-width="1.5"><polyline points="16 18 22 12 16 6"/><polyline points="8 6 2 12 8 18"/></svg>
        </div>
        <h3 class="modal-title">导入到 Codex++</h3>
        <p class="modal-desc">
          Codex++ 是外部启动器，需在它自己的界面手动填配置。打开 Codex++ Launcher → 配置 API 提供商，把下面两项分别粘贴进去即可。
        </p>
        <div v-if="codexppLoading" class="codexpp-loading">获取配置中…</div>
        <template v-else-if="codexppData">
          <div class="codexpp-field">
            <span class="codexpp-label">Base URL</span>
            <div class="codexpp-value">
              <code>{{ codexppData.baseUrl || '（该 token 未填 API 地址，请咨询来源）' }}</code>
              <button class="codexpp-copy" :disabled="!codexppData.baseUrl" @click="copyCodexppField(codexppData.baseUrl, 'Base URL')">复制</button>
            </div>
          </div>
          <div class="codexpp-field">
            <span class="codexpp-label">API Key</span>
            <div class="codexpp-value">
              <code>{{ codexppData.apiKey }}</code>
              <button class="codexpp-copy" @click="copyCodexppField(codexppData.apiKey, 'API Key')">复制</button>
            </div>
          </div>
          <p v-if="codexppCopyMsg" class="modal-success">{{ codexppCopyMsg }}</p>
        </template>
        <div class="modal-actions">
          <button class="btn-secondary" @click="codexppVisible = false">关闭</button>
          <RouterLink to="/tool/codexpp" class="btn-primary compact" style="text-decoration:none">查看 Codex++ 教程</RouterLink>
        </div>
      </div>
    </div>

    <!-- CC Switch 未安装提示 -->
    <div v-if="ccSwitchDialogVisible" class="modal-overlay" @click.self="ccSwitchDialogVisible = false">
      <div class="modal-box">
        <button class="modal-close" @click="ccSwitchDialogVisible = false">&times;</button>
        <div class="modal-icon">
          <svg width="40" height="40" viewBox="0 0 24 24" fill="none" stroke="var(--accent)" stroke-width="1.5"><polyline points="16 18 22 12 16 6"/><polyline points="8 6 2 12 8 18"/></svg>
        </div>
        <h3 class="modal-title">没有检测到 CC Switch？</h3>
        <p class="modal-desc">
          一键导入需要先安装 <strong>CC Switch</strong> 桌面客户端。若刚才没有自动弹出导入窗口，说明本机可能未安装。
          安装后点「我已安装，重试导入」即可把这个 token 直接配置进去。
        </p>
        <div class="modal-actions">
          <button class="btn-secondary" @click="retryCcSwitchDeepLink">我已安装，重试导入</button>
          <button class="btn-primary" @click="openCcSwitchOfficial">前往下载 CC Switch →</button>
        </div>
        <p class="modal-desc" style="margin-top:14px; font-size:12px;">
          不想装客户端？可复制配置内容，手动粘贴到 CC Switch 导入。
        </p>
        <div class="modal-actions">
          <button class="btn-secondary" @click="copyCcSwitchPayload">复制配置内容</button>
        </div>
        <p v-if="ccSwitchCopyOk" class="modal-success">{{ ccSwitchCopyOk }}</p>
      </div>
    </div>

    <!-- 全部羊毛福利 列表 -->
    <div v-if="allAnnounceVisible" class="modal-overlay" @click.self="allAnnounceVisible = false">
      <div class="modal-box list-modal">
        <button class="modal-close" @click="allAnnounceVisible = false">&times;</button>
        <h3 class="modal-title" style="text-align:left">🐑 全部羊毛福利</h3>
        <p class="modal-desc" style="text-align:left">共 {{ announcements.length }} 条，点任意一条查看详情。</p>
        <div class="list-modal-body">
          <button
            v-for="a in announcements"
            :key="a.id"
            class="list-row"
            :class="{ expired: a.status !== '有效' }"
            @click="allAnnounceVisible = false; openAnnouncement(a)"
          >
            <span class="list-row-status" :class="a.status === '有效' ? 'ok' : 'gone'">
              {{ a.status === '有效' ? '● 有效' : '● 失效' }}
            </span>
            <span class="list-row-main">
              <span class="list-row-title">{{ a.title }}</span>
              <span class="list-row-sub">{{ a.category }} · {{ a.createdAt }}<template v-if="a.expiresAt"> · 失效 {{ a.expiresAt }}</template></span>
            </span>
            <span class="list-row-arrow">→</span>
          </button>
          <div v-if="!announcements.length" class="list-modal-empty">暂无羊毛福利公告</div>
        </div>
      </div>
    </div>

    <!-- 全部可用 Token 列表 -->
    <div v-if="allTokenVisible" class="modal-overlay" @click.self="allTokenVisible = false">
      <div class="modal-box list-modal">
        <button class="modal-close" @click="allTokenVisible = false">&times;</button>
        <h3 class="modal-title" style="text-align:left">🔑 全部可用 Token</h3>
        <p class="modal-desc" style="text-align:left">共 {{ woolTokens.length }} 个，按分组归类；点「一键导入」可直接配置进 CC Switch。</p>
        <div class="list-modal-body">
          <template v-for="grp in groupedTokens" :key="grp.name">
            <div class="token-group-head">{{ grp.name }} <span class="token-group-count">{{ grp.tokens.length }}</span></div>
            <div v-for="token in grp.tokens" :key="token.id" class="list-row token-row">
              <span class="list-row-status ok">● {{ token.status }}</span>
              <span class="list-row-main">
                <span class="list-row-title">{{ token.name }}</span>
                <span class="list-row-sub"><code>{{ token.tokenMasked }}</code><template v-if="token.baseUrl"> · {{ token.baseUrl }}</template></span>
                <span v-if="token.totalQuota || token.remainingQuota" class="list-row-quota">
                  <template v-if="token.remainingQuota">剩余 {{ token.remainingQuota }}</template>
                  <template v-if="token.totalQuota"> / 总额 {{ token.totalQuota }}</template>
                </span>
                <span v-if="tokenModelList(token).length" class="list-row-models">
                  <span v-for="model in tokenModelList(token)" :key="model" class="token-model-chip compact">{{ model }}</span>
                </span>
                <img v-if="token.modelImage" :src="token.modelImage" class="list-row-model-image" alt="可用模型" />
              </span>
              <div class="list-row-actions">
                <button
                  class="token-import-btn compact"
                  :disabled="importingTokenId === token.id"
                  @click="importToCcSwitch(token)"
                >
                  {{ importingTokenId === token.id ? '导入中…' : '⚡ 导入' }}
                </button>
                <button class="token-import-btn compact ghost" @click="openCodexpp(token)">Codex++</button>
              </div>
            </div>
          </template>
          <div v-if="!woolTokens.length" class="list-modal-empty">暂无可用 Token</div>
        </div>
      </div>
    </div>

    <!-- 订阅号召大区块 -->
    <section class="cta-section reveal">
      <div class="cta-inner">
        <div class="cta-bg-glow" />
        <div class="cta-text">
          <h2>订阅推送，第一时间收到羊毛福利</h2>
          <p>新的免费额度、镜像站、配置文档一有更新就发到你邮箱。支持 126 / 163 / QQ / Gmail。</p>
        </div>
        <div class="cta-form">
          <input v-model="ctaEmail" class="cta-input" placeholder="输入邮箱地址" @keyup.enter="ctaSubscribe" />
          <button class="btn-primary cta-btn" @click="ctaSubscribe">
            订阅 →<span class="btn-glow" />
          </button>
        </div>
      </div>
    </section>

    <footer ref="footerRef" class="footer">
      <div class="footer-glow" />
      <div class="footer-cols">
        <div class="footer-brand">
          <span class="logo">
            <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><polygon points="12 2 22 7 22 17 12 22 2 17 2 7 12 2"/><line x1="12" y1="22" x2="12" y2="12"/><line x1="22" y1="7" x2="12" y2="12"/><line x1="2" y1="7" x2="12" y2="12"/></svg>
            JokerDeck
          </span>
          <p class="footer-slogan">一站式 AI 工具与教程平台，全部免费开放。</p>
        </div>
        <div class="footer-col">
          <h4>工具分类</h4>
          <a v-for="group in groupedTools.slice(0, 5)" :key="group.category" @click="scrollToGroup(group.category)">{{ group.category }}</a>
        </div>
        <div class="footer-col">
          <h4>快速链接</h4>
          <a @click="scrollToTools">全部工具</a>
          <a v-if="announcements.length" @click="noticeListOpen = true">羊毛福利</a>
          <a @click="openSubscribe">订阅推送</a>
          <RouterLink to="/login">登录 / 注册</RouterLink>
        </div>
        <div class="footer-col">
          <h4>关于</h4>
          <a @click="scrollToTop">回到顶部</a>
          <span class="footer-static">by jokerPeng</span>
        </div>
      </div>
      <div class="footer-bottom">
        <span>© {{ new Date().getFullYear() }} JokerDeck · 全部工具免费开放</span>
      </div>
    </footer>
  </main>
</template>

<script setup lang="ts">
import { computed, onMounted, onUnmounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import { getAuthUser, clearAuthUser, type AuthUser } from '../../api/auth'
import { publicApi, type ToolItem, type AnnouncementRow, type WoolTokenPublicRow, type KnowledgePublicRow, type SiteSettingRow } from '../../api/public'
import { useTheme } from '../../composables/useTheme'
import { copyToClipboard } from '../../utils/clipboard'

const theme = useTheme()
const toggleTheme = theme.toggle
const themeIcon = computed(() => theme.current.value === 'dark' ? 'sun' : 'moon')
const themeLabel = computed(() => theme.current.value === 'dark' ? '切换日间模式' : '切换暗黑模式')

const router = useRouter()
const user = ref<AuthUser | null>(getAuthUser())
const showAdmin = computed(() => ['超级管理员', '管理员'].includes(user.value?.roleName || ''))

const categories = ref<{ id: number; name: string; icon?: string; sortOrder?: number }[]>([])
const tools = ref<ToolItem[]>([])
const sidebarOpen = ref(false)
const sidebarSearch = ref('')
const cardRefs = ref<HTMLElement[]>([])
const glowRefs = ref<HTMLElement[]>([])
const canvasRef = ref<HTMLCanvasElement>()
const toolsSection = ref<HTMLElement>()
const footerRef = ref<HTMLElement>()
const cardGrid = ref<HTMLElement>()

const filteredTools = computed(() => tools.value)

const groupedTools = computed(() => {
  const groups: { category: string; icon: string; color: string; tools: (ToolItem & { _idx: number })[] }[] = []
  let globalIdx = 0
  for (const cat of categories.value) {
    const catTools = filteredTools.value.filter(t => t.categoryName === cat.name)
    if (catTools.length) {
      const colorMap: Record<string, string> = {
        'AI 编程': '#8b5cf6',
        'AI 图像': '#ec4899',
        'AI 视频': '#f59e0b',
        'AI 对话': '#3b82f6',
        'AI 平台': '#10b981',
        '办公效率': '#06b6d4',
        'DevOps': '#6366f1',
        '提示词与模型': '#f97316',
      }
      groups.push({
        category: cat.name,
        icon: cat.icon || 'Box',
        color: colorMap[cat.name] || '#3b82f6',
        tools: catTools.map(t => ({ ...t, _idx: globalIdx++ }))
      })
    }
  }
  return groups
})

const filteredSidebarTools = computed(() => {
  if (!sidebarSearch.value.trim()) return tools.value
  const q = sidebarSearch.value.trim().toLowerCase()
  return tools.value.filter(t =>
    t.name.toLowerCase().includes(q) ||
    t.description.toLowerCase().includes(q) ||
    t.categoryName.toLowerCase().includes(q)
  )
})

const showUpgradeDialog = ref(false)
const upgradeTargetPlan = ref('')

const redeemDialogVisible = ref(false)
const redeemLoading = ref(false)
const redeemError = ref('')
const redeemOk = ref('')
const redeemForm = ref({ username: '', code: '' })

// ----- Announcements & Subscribe -----
const announcements = ref<AnnouncementRow[]>([])
const woolTokens = ref<WoolTokenPublicRow[]>([])
const activeAnnouncement = ref<AnnouncementRow | null>(null)
const noticeListOpen = ref(false)
const noticeCenterRef = ref<HTMLElement>()
const allAnnounceVisible = ref(false)
const allTokenVisible = ref(false)
const knowledge = ref<KnowledgePublicRow[]>([])
const knowledgeDetailVisible = ref(false)
const activeKnowledge = ref<KnowledgePublicRow | null>(null)
// 网站介绍（后台可配置，首次进入自动弹一次）
const siteIntro = ref<SiteSettingRow>({ id: 1, introTitle: '网站介绍', introContent: '', updatedAt: '' })
const siteIntroVisible = ref(false)
const siteIntroSeenKey = 'jokerdeck_site_intro_seen'
function closeSiteIntro() {
  siteIntroVisible.value = false
  localStorage.setItem(siteIntroSeenKey, '1')
}
// 公告/介绍正文里的图片：双击放大到全屏查看层
const zoomImageSrc = ref('')
function onRichBodyDblclick(e: MouseEvent) {
  const target = e.target as HTMLElement
  if (target && target.tagName === 'IMG') {
    zoomImageSrc.value = (target as HTMLImageElement).src
  }
}
function closeImageZoom() {
  zoomImageSrc.value = ''
}
// 可用 token 按分组聚合，供「全部 Token」弹框分组展示
const groupedTokens = computed(() => {
  const order = ['Claude Code', 'Codex', 'GPT', 'Opus', 'Grok', '国产模型', '其他']
  const map = new Map<string, WoolTokenPublicRow[]>()
  for (const t of woolTokens.value) {
    const g = t.groupName || '其他'
    if (!map.has(g)) map.set(g, [])
    map.get(g)!.push(t)
  }
  return [...map.entries()]
    .map(([name, tokens]) => ({ name, tokens }))
    .sort((a, b) => {
      const ia = order.indexOf(a.name), ib = order.indexOf(b.name)
      return (ia < 0 ? 999 : ia) - (ib < 0 ? 999 : ib)
    })
})

function tokenModelList(token: WoolTokenPublicRow) {
  return (token.availableModels || '')
    .split(/[\n,，、;；]+/)
    .map((item) => item.trim())
    .filter(Boolean)
    .slice(0, 12)
}

const readAnnouncementKeys = ref<string[]>([])
const announcementReadKey = 'jokerdeck_read_announcements'
const unreadCount = computed(() => announcements.value.filter((item) => !isAnnouncementRead(item)).length)
const hasNextAnnouncement = computed(() => {
  if (!activeAnnouncement.value) return false
  const index = announcements.value.findIndex((item) => item.id === activeAnnouncement.value?.id)
  return index >= 0 && index < announcements.value.length - 1
})
const subscribeVisible = ref(false)
const subscribeLoading = ref(false)
const subscribeError = ref('')
const subscribeOk = ref('')
const subscribeForm = ref({ email: '', code: '' })
const sendingCode = ref(false)
const codeSent = ref(false)
const codeCountdown = ref(0)
const alreadySubscribed = ref(false)
const unsubscribing = ref(false)
let countdownTimer: number | undefined

function openAnnouncement(a: AnnouncementRow) {
  activeAnnouncement.value = a
  noticeListOpen.value = false
  markAnnouncementRead(a)
}

function closeAnnouncement() {
  activeAnnouncement.value = null
}

async function openKnowledge(k: KnowledgePublicRow) {
  // 列表不含正文大字段，点开时按 id 拉取完整内容
  activeKnowledge.value = k
  knowledgeDetailVisible.value = true
  try {
    const res = await publicApi.knowledgeArticle(k.id)
    if (res.data?.data) activeKnowledge.value = res.data.data
  } catch { /* 拉取失败则用列表里的摘要占位 */ }
}

function closeKnowledge() {
  knowledgeDetailVisible.value = false
  activeKnowledge.value = null
}

function onGlobalKeydown(e: KeyboardEvent) {
  if (e.key !== 'Escape') return
  if (zoomImageSrc.value) closeImageZoom()
  else if (siteIntroVisible.value) closeSiteIntro()
  else if (activeAnnouncement.value) closeAnnouncement()
  else if (allAnnounceVisible.value) allAnnounceVisible.value = false
  else if (allTokenVisible.value) allTokenVisible.value = false
  else if (codexppVisible.value) codexppVisible.value = false
  else if (ccSwitchAppVisible.value) ccSwitchAppVisible.value = false
  else if (ccSwitchDialogVisible.value) ccSwitchDialogVisible.value = false
  else if (subscribeVisible.value) subscribeVisible.value = false
  else if (redeemDialogVisible.value) redeemDialogVisible.value = false
  else if (showUpgradeDialog.value) showUpgradeDialog.value = false
  else if (noticeListOpen.value) noticeListOpen.value = false
}

// 点击铃铛面板外的空白处，自动收起公告下拉
function onGlobalClick(e: MouseEvent) {
  if (!noticeListOpen.value) return
  const el = noticeCenterRef.value
  if (el && !el.contains(e.target as Node)) noticeListOpen.value = false
}

function openNextAnnouncement() {
  if (!activeAnnouncement.value) return
  const index = announcements.value.findIndex((item) => item.id === activeAnnouncement.value?.id)
  const next = announcements.value[index + 1]
  if (next) openAnnouncement(next)
}

function announcementReadToken(item: AnnouncementRow) {
  return `${item.id}:${item.readVersion || 1}:${item.pinned ? 1 : 0}`
}

function isAnnouncementRead(item: AnnouncementRow) {
  const token = announcementReadToken(item)
  return readAnnouncementKeys.value.includes(token) || readAnnouncementKeys.value.includes(String(item.id))
}

function persistReadAnnouncements() {
  localStorage.setItem(announcementReadKey, JSON.stringify(readAnnouncementKeys.value))
}

function markAnnouncementRead(item: AnnouncementRow) {
  const token = announcementReadToken(item)
  if (readAnnouncementKeys.value.includes(token)) return
  readAnnouncementKeys.value = [
    ...readAnnouncementKeys.value.filter((key) => !key.startsWith(`${item.id}:`) && key !== String(item.id)),
    token
  ]
  persistReadAnnouncements()
}

function markAllRead() {
  readAnnouncementKeys.value = announcements.value.map((item) => announcementReadToken(item))
  persistReadAnnouncements()
}

// 卡片预览：把富文本 HTML 转成纯文本摘要
function plainText(html: string) {
  if (!html) return ''
  const tmp = document.createElement('div')
  tmp.innerHTML = html
  return (tmp.textContent || tmp.innerText || '').replace(/\s+/g, ' ').trim()
}

function openSubscribe() {
  subscribeError.value = ''
  subscribeOk.value = ''
  subscribeForm.value = { email: '', code: '' }
  codeSent.value = false
  alreadySubscribed.value = false
  subscribeVisible.value = true
}

async function sendCode() {
  subscribeError.value = ''
  subscribeOk.value = ''
  const email = subscribeForm.value.email.trim()
  if (!email) {
    subscribeError.value = '请先填写邮箱地址'
    return
  }
  sendingCode.value = true
  try {
    // 发码前先校验订阅状态
    const res = await publicApi.subscriptionStatus(email)
    const status = res.data?.data?.status
    if (status === '已订阅') {
      alreadySubscribed.value = true
      sendingCode.value = false
      return
    }
    if (status === '已拉黑') {
      subscribeError.value = '该邮箱已被管理员限制，无法订阅'
      sendingCode.value = false
      return
    }
    await publicApi.sendCode(email)
    codeSent.value = true
    subscribeOk.value = '验证码已发送，请查收邮箱（10 分钟内有效）'
    codeCountdown.value = 60
    countdownTimer = window.setInterval(() => {
      codeCountdown.value--
      if (codeCountdown.value <= 0 && countdownTimer) {
        clearInterval(countdownTimer)
        countdownTimer = undefined
      }
    }, 1000)
  } catch (e: any) {
    subscribeError.value = e?.response?.data?.message || '验证码发送失败'
  } finally {
    sendingCode.value = false
  }
}

async function doUnsubscribe() {
  subscribeError.value = ''
  subscribeOk.value = ''
  unsubscribing.value = true
  try {
    await publicApi.unsubscribe(subscribeForm.value.email.trim())
    subscribeOk.value = '已退订，你将不再收到推送。'
    setTimeout(() => { subscribeVisible.value = false }, 1600)
  } catch (e: any) {
    subscribeError.value = e?.response?.data?.message || '退订失败'
  } finally {
    unsubscribing.value = false
  }
}

async function submitSubscribe() {
  subscribeError.value = ''
  subscribeOk.value = ''
  const email = subscribeForm.value.email.trim()
  const code = subscribeForm.value.code.trim()
  if (!email || !code) {
    subscribeError.value = '请填写邮箱和验证码'
    return
  }
  subscribeLoading.value = true
  try {
    await publicApi.subscribe(email, code)
    subscribeOk.value = '订阅成功！有新动态会推送到你的邮箱。'
    setTimeout(() => { subscribeVisible.value = false }, 1800)
  } catch (e: any) {
    subscribeError.value = e?.response?.data?.message || '订阅失败'
  } finally {
    subscribeLoading.value = false
  }
}

const isUnlimited = computed(() => {
  const exp = user.value?.memberExpiresAt
  return exp === '无限' || exp === '9999-12-31' || user.value?.memberPlan === '永久会员'
})
const expiryDays = computed(() => {
  const exp = user.value?.memberExpiresAt
  if (!exp || exp === '-' || isUnlimited.value) return null
  const t = new Date(exp).getTime()
  if (isNaN(t)) return null
  return Math.ceil((t - Date.now()) / 86400000)
})

const stats = computed(() => [
  { label: '精选工具', value: `${tools.value.length || 24}+` },
  { label: '工具分类', value: `${categories.value.length || 8}` },
  { label: '全部免费', value: '✓' },
])

// Hero 产品预览框里的工具 chips
const previewTools = computed(() =>
  tools.value.slice(0, 8).map(t => ({ name: t.name, color: t.color || '#3b82f6' }))
)

// 滚动带工具名
const marqueeNames = computed(() => {
  const names = tools.value.map(t => t.name)
  return names.length ? names : ['AI 模型工坊', 'Cursor', 'ComfyUI', 'Docker', 'Suno AI', 'Dify', 'Ollama']
})

// 核心亮点 Bento
const highlights = [
  {
    title: '全部免费开放', desc: '精选 AI 工具与完整教程，无需付费即可查看使用，降低你的上手门槛。',
    color: '#10b981', span: 'span-2',
    icon: '<svg width="26" height="26" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6"><path d="M20 12v10H4V12"/><rect x="2" y="7" width="20" height="5"/><path d="M12 22V7M12 7H7.5a2.5 2.5 0 0 1 0-5C11 2 12 7 12 7zM12 7h4.5a2.5 2.5 0 0 0 0-5C13 2 12 7 12 7z"/></svg>'
  },
  {
    title: '实时羊毛福利', desc: '免费额度、镜像站实时更新，哪个能用哪个失效一目了然。',
    color: '#f59e0b', span: '',
    icon: '<svg width="26" height="26" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6"><path d="M13 2L3 14h9l-1 8 10-12h-9l1-8z"/></svg>'
  },
  {
    title: '订阅邮件推送', desc: '订阅后新动态第一时间到邮箱，不错过任何福利。',
    color: '#3b82f6', span: '',
    icon: '<svg width="26" height="26" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6"><path d="M18 8A6 6 0 0 0 6 8c0 7-3 9-3 9h18s-3-2-3-9"/><path d="M13.73 21a2 2 0 0 1-3.46 0"/></svg>'
  },
  {
    title: '教程齐全', desc: '从安装到实战的图文教程，Claude、Codex、Docker、ComfyUI 全覆盖。',
    color: '#8b5cf6', span: 'span-2',
    icon: '<svg width="26" height="26" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6"><path d="M2 3h6a4 4 0 0 1 4 4v14a3 3 0 0 0-3-3H2z"/><path d="M22 3h-6a4 4 0 0 0-4 4v14a3 3 0 0 1 3-3h7z"/></svg>'
  },
]

// 三步开始
const steps = [
  {
    title: '挑选工具', desc: '在分类里找到需要的 AI 工具，或用侧边栏搜索。',
    icon: '<svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6"><circle cx="11" cy="11" r="8"/><path d="M21 21l-4.35-4.35"/></svg>'
  },
  {
    title: '看教程上手', desc: '打开配套图文教程，跟着一步步操作即可。',
    icon: '<svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6"><path d="M2 3h6a4 4 0 0 1 4 4v14a3 3 0 0 0-3-3H2z"/><path d="M22 3h-6a4 4 0 0 0-4 4v14a3 3 0 0 1 3-3h7z"/></svg>'
  },
  {
    title: '订阅追更新', desc: '订阅推送，工具失效或有新福利第一时间知道。',
    icon: '<svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6"><path d="M18 8A6 6 0 0 0 6 8c0 7-3 9-3 9h18s-3-2-3-9"/><path d="M13.73 21a2 2 0 0 1-3.46 0"/></svg>'
  },
]

const highlightsSection = ref<HTMLElement>()
const ctaEmail = ref('')

function ctaSubscribe() {
  openSubscribe()
  if (ctaEmail.value.trim()) subscribeForm.value.email = ctaEmail.value.trim()
}

function scrollToGroup(category: string) {
  const el = document.querySelector(`[data-cat="${CSS.escape(category)}"]`)
  el?.scrollIntoView({ behavior: 'smooth', block: 'start' })
}

function scrollToTop() {
  window.scrollTo({ top: 0, behavior: 'smooth' })
}

// ----- Typing effect -----
const typedText = ref('')
const fullText = 'AI 模型工坊 · Docker 实战 · OpenCode 教程 · Cursor AI · ComfyUI 工作流 · Suno AI 音乐 — 18+ 工具全部即开即用。'
let typeIdx = 0
let typeTimer: number | undefined

function startTyping() {
  typedText.value = ''
  typeIdx = 0
  const tick = () => {
    if (typeIdx < fullText.length) {
      typedText.value += fullText[typeIdx]
      typeIdx++
      typeTimer = window.setTimeout(tick, 40)
    }
  }
  tick()
}

// ----- 3D tilt cards -----
function onCardEnter(e: MouseEvent, i: number) {
  const card = cardRefs.value[i]
  if (!card) return
  card.style.transition = 'transform 0.1s'
}

function onCardLeave(i: number) {
  const card = cardRefs.value[i]
  if (!card) return
  card.style.transition = 'transform 0.5s ease'
  card.style.transform = 'perspective(800px) rotateX(0deg) rotateY(0deg)'
  const glow = (card.querySelector('.card-glow') as HTMLElement)
  if (glow) glow.style.opacity = '0'
}

function onCardMove(e: MouseEvent, i: number) {
  const card = cardRefs.value[i]
  if (!card) return
  const rect = card.getBoundingClientRect()
  const x = e.clientX - rect.left
  const y = e.clientY - rect.top
  const centerX = rect.width / 2
  const centerY = rect.height / 2
  const rotateX = ((y - centerY) / centerY) * -8
  const rotateY = ((x - centerX) / centerX) * 8
  card.style.transform = `perspective(800px) rotateX(${rotateX}deg) rotateY(${rotateY}deg)`

  const glow = (card.querySelector('.card-glow') as HTMLElement)
  if (glow) {
    glow.style.opacity = '1'
    glow.style.background = `radial-gradient(circle at ${x / rect.width * 100}% ${y / rect.height * 100}%, color-mix(in srgb, var(--accent-c, #3b82f6) 20%, transparent) 0%, transparent 60%)`
  }
}

function planRank(planName: string) {
  const ranks: Record<string, number> = {
    未开通: -1,
    普通用户: 0,
    体验会员: 1,
    月度会员: 2,
    年度会员: 3,
    永久会员: 4
  }
  return ranks[planName] ?? -1
}

function planClass(plan: string) {
  if (plan === '普通用户') return 'plan-basic'
  if (plan === '体验会员') return 'plan-trial'
  if (plan === '月度会员') return 'plan-monthly'
  if (plan === '年度会员') return 'plan-yearly'
  return ''
}

function handleToolClick(tool: ToolItem) {
  if (tool.route === '/tool/claude-setup') {
    router.push(tool.route)
    return
  }
  const userRank = user.value ? planRank(user.value.memberPlan || '未开通') : planRank('普通用户')
  if (userRank < planRank(tool.requiredPlan)) {
    upgradeTargetPlan.value = tool.requiredPlan
    showUpgradeDialog.value = true
    return
  }
  if (tool.route) router.push(tool.route)
}

function navigateToTool(tool: ToolItem) {
  if (tool.route) router.push(tool.route)
}

function handleSidebarClick(tool: ToolItem) {
  sidebarOpen.value = false
  handleToolClick(tool)
}

async function submitRedeem() {
  redeemError.value = ''
  redeemOk.value = ''
  if (!redeemForm.value.username.trim() || !redeemForm.value.code.trim()) {
    redeemError.value = '请填写用户名和兑换码'
    return
  }
  redeemLoading.value = true
  try {
    const response = await publicApi.redeem({
      username: redeemForm.value.username.trim(),
      code: redeemForm.value.code.trim()
    })
    redeemOk.value = response.data?.message || '兑换成功！'
    if (user.value && user.value.username === redeemForm.value.username.trim()) {
      user.value.memberPlan = response.data?.planName || user.value.memberPlan
      user.value.memberExpiresAt = response.data?.expiresAt || user.value.memberExpiresAt
    }
    setTimeout(() => { redeemDialogVisible.value = false }, 2000)
  } catch (e: any) {
    redeemError.value = e?.response?.data?.message || e?.message || '兑换失败'
  } finally {
    redeemLoading.value = false
  }
}

function logout() {
  clearAuthUser()
  user.value = null
  router.push('/')
}

function scrollToTools() {
  toolsSection.value?.scrollIntoView({ behavior: 'smooth', block: 'start' })
}

// ----- CC Switch 一键导入（V1 协议） -----
// 官方深链格式：ccswitch://v1/import?resource=provider&app=<claude|codex|gemini|opencode>&name=&endpoint=&apiKey=
const importingTokenId = ref<number | null>(null)
const ccSwitchDialogVisible = ref(false)      // 未安装提示框
const ccSwitchAppVisible = ref(false)         // 选择目标应用框
const ccSwitchCopyOk = ref('')
const ccSwitchOfficialUrl = 'https://github.com/farion1231/cc-switch/releases'
const ccSwitchApps = [
  { value: 'claude', label: 'Claude Code' },
  { value: 'codex', label: 'Codex' },
  { value: 'gemini', label: 'Gemini CLI' },
  { value: 'opencode', label: 'OpenCode' }
]

// 点击导入的 token，等用户选完目标应用再取真实 key
const ccSwitchToken = ref<WoolTokenPublicRow | null>(null)
// 记录最近一次拼好的 deep link / 明文配置，供未安装时重试或手动复制
let lastCcSwitchDeepLink = ''
let lastCcSwitchPayload = ''

// 第一步：点卡片上的「一键导入」→ 弹出目标应用选择
function importToCcSwitch(token: WoolTokenPublicRow) {
  ccSwitchToken.value = token
  ccSwitchCopyOk.value = ''
  ccSwitchAppVisible.value = true
}

// 第二步：选定 app → 按需取真实 key → 拼 V1 深链并唤起
async function confirmCcSwitchApp(app: string) {
  const token = ccSwitchToken.value
  if (!token || importingTokenId.value != null) return
  ccSwitchAppVisible.value = false
  importingTokenId.value = token.id
  try {
    const res = await publicApi.woolTokenCcSwitch(token.id)
    const data = res.data?.data
    if (!data || !data.apiKey) throw new Error('未获取到导入数据')

    const params = new URLSearchParams()
    params.set('resource', 'provider')
    params.set('app', app)
    params.set('name', data.name || 'JokerDeck 导入')
    if (data.baseUrl) params.set('endpoint', data.baseUrl)
    params.set('apiKey', data.apiKey)
    if (data.note) params.set('notes', data.note)
    lastCcSwitchDeepLink = `ccswitch://v1/import?${params.toString()}`
    lastCcSwitchPayload = lastCcSwitchDeepLink
    triggerCcSwitchDeepLink()
  } catch (e: any) {
    alert(e?.response?.data?.message || e?.message || '导入失败，请稍后再试')
  } finally {
    importingTokenId.value = null
  }
}

// ----- Codex++ 导入（方案 A：弹框展示 Base URL / API Key 供手动粘贴） -----
const codexppVisible = ref(false)
const codexppLoading = ref(false)
const codexppData = ref<{ name: string; baseUrl: string; apiKey: string; note: string } | null>(null)
const codexppCopyMsg = ref('')

// 点「导入 Codex++」→ 按需取真实 key → 弹框展示
async function openCodexpp(token: WoolTokenPublicRow) {
  if (importingTokenId.value != null) return
  codexppData.value = null
  codexppCopyMsg.value = ''
  codexppVisible.value = true
  codexppLoading.value = true
  importingTokenId.value = token.id
  try {
    const res = await publicApi.woolTokenCcSwitch(token.id)
    const data = res.data?.data
    if (!data || !data.apiKey) throw new Error('未获取到导入数据')
    codexppData.value = {
      name: data.name || token.name,
      baseUrl: data.baseUrl || '',
      apiKey: data.apiKey,
      note: data.note || ''
    }
  } catch (e: any) {
    codexppVisible.value = false
    alert(e?.response?.data?.message || e?.message || '获取配置失败，请稍后再试')
  } finally {
    codexppLoading.value = false
    importingTokenId.value = null
  }
}

async function copyCodexppField(value: string, label: string) {
  if (!value) return
  codexppCopyMsg.value = (await copyToClipboard(value)) ? `${label} 已复制` : '复制失败，请手动选中复制'
}

async function copyCcSwitchPayload() {
  if (!lastCcSwitchPayload) return
  const ok = await copyToClipboard(lastCcSwitchPayload)
  ccSwitchCopyOk.value = ok
    ? '深链已复制，可在浏览器地址栏或 CC Switch 里打开'
    : '复制失败，请手动选中下方内容复制'
}

// 唤起 ccswitch:// 协议；若未安装，浏览器不会跳转，短暂延时后弹出安装提示
function triggerCcSwitchDeepLink() {
  if (!lastCcSwitchDeepLink) return
  let switched = false
  const onBlur = () => { switched = true }
  window.addEventListener('blur', onBlur, { once: true })
  window.location.href = lastCcSwitchDeepLink
  window.setTimeout(() => {
    window.removeEventListener('blur', onBlur)
    // 未切走窗口 = 大概率没装 CC Switch，提示安装
    if (!switched && document.visibilityState === 'visible') {
      ccSwitchDialogVisible.value = true
    }
  }, 1200)
}

function retryCcSwitchDeepLink() {
  ccSwitchDialogVisible.value = false
  triggerCcSwitchDeepLink()
}

function openCcSwitchOfficial() {
  window.open(ccSwitchOfficialUrl, '_blank', 'noopener')
}

// ----- Particle canvas -----
let animId = 0
interface Particle {
  x: number; y: number; vx: number; vy: number; r: number; alpha: number
}

function initParticles() {
  const canvas = canvasRef.value
  if (!canvas) return
  const ctx = canvas.getContext('2d')
  if (!ctx) return

  let w = canvas.width = window.innerWidth
  let h = canvas.height = window.innerHeight

  const particles: Particle[] = []
  const count = Math.min(Math.floor(w * h / 12000), 80)

  for (let i = 0; i < count; i++) {
    particles.push({
      x: Math.random() * w, y: Math.random() * h,
      vx: (Math.random() - 0.5) * 0.4,
      vy: (Math.random() - 0.5) * 0.4,
      r: Math.random() * 1.5 + 0.5,
      alpha: Math.random() * 0.5 + 0.2,
    })
  }

  function draw() {
    if (!ctx) return

    ctx.clearRect(0, 0, w, h)

    for (const p of particles) {
      p.x += p.vx
      p.y += p.vy
      if (p.x < 0 || p.x > w) p.vx *= -1
      if (p.y < 0 || p.y > h) p.vy *= -1
      ctx.beginPath()
      ctx.arc(p.x, p.y, p.r, 0, Math.PI * 2)
      ctx.fillStyle = `rgba(59, 130, 246, ${p.alpha})`
      ctx.fill()
    }

    for (let i = 0; i < particles.length; i++) {
      for (let j = i + 1; j < particles.length; j++) {
        const dx = particles[i].x - particles[j].x
        const dy = particles[i].y - particles[j].y
        const dist = Math.sqrt(dx * dx + dy * dy)
        if (dist < 150) {
          ctx.beginPath()
          ctx.moveTo(particles[i].x, particles[i].y)
          ctx.lineTo(particles[j].x, particles[j].y)
          ctx.strokeStyle = `rgba(59, 130, 246, ${0.08 * (1 - dist / 150)})`
          ctx.lineWidth = 0.5
          ctx.stroke()
        }
      }
    }

    animId = requestAnimationFrame(draw)
  }

  const onResize = () => {
    w = canvas.width = window.innerWidth
    h = canvas.height = window.innerHeight
  }
  window.addEventListener('resize', onResize)

  draw()

  return () => {
    cancelAnimationFrame(animId)
    window.removeEventListener('resize', onResize)
  }
}

onMounted(async () => {
  try {
    const stored = JSON.parse(localStorage.getItem(announcementReadKey) || '[]')
    readAnnouncementKeys.value = Array.isArray(stored) ? stored.map(String).filter(Boolean) : []
  } catch {
    readAnnouncementKeys.value = []
  }

  try {
    const data = await publicApi.navigation()
    categories.value = data.categories
    tools.value = data.tools.map(t => {
      const colors: Record<string, string> = {
        'AI 编程': '#8b5cf6',
        'AI 图像': '#ec4899',
        'AI 视频': '#f59e0b',
        'AI 对话': '#3b82f6',
        'AI 平台': '#10b981',
        '办公效率': '#06b6d4',
        'DevOps': '#6366f1',
        '提示词与模型': '#f97316',
      }
      return { ...t, color: colors[t.categoryName] || '#3b82f6' }
    })
  } catch { /* fallback handled in api layer */ }

  try {
    announcements.value = await publicApi.announcements()
    const pinnedUnread = announcements.value.find((item) => item.pinned && !isAnnouncementRead(item))
    if (pinnedUnread) {
      window.setTimeout(() => openAnnouncement(pinnedUnread), 500)
    }
  } catch { /* fallback handled in api layer */ }

  try {
    woolTokens.value = await publicApi.woolTokens()
  } catch { /* fallback handled in api layer */ }

  try {
    knowledge.value = await publicApi.knowledge()
  } catch { /* fallback handled in api layer */ }

  try {
    const res = await publicApi.siteSettings()
    if (res.data?.data) siteIntro.value = res.data.data
    // 首次进入自动弹网站介绍：有内容 + 本机没弹过才弹，之后用 localStorage 记住不再打扰
    if (siteIntro.value.introContent && !localStorage.getItem(siteIntroSeenKey) && !activeAnnouncement.value) {
      window.setTimeout(() => { siteIntroVisible.value = true }, 400)
    }
  } catch { /* 拉取失败则不弹网站介绍 */ }

  const cleanup = initParticles()
  startTyping()
  window.addEventListener('keydown', onGlobalKeydown)
  document.addEventListener('click', onGlobalClick)

  // 滚动渐入
  const observer = new IntersectionObserver((entries) => {
    for (const entry of entries) {
      if (entry.isIntersecting) {
        entry.target.classList.add('in-view')
        observer.unobserve(entry.target)
      }
    }
  }, { threshold: 0.12 })
  requestAnimationFrame(() => {
    document.querySelectorAll('.reveal').forEach(el => observer.observe(el))
  })

  onUnmounted(() => {
    cleanup?.()
    observer.disconnect()
    if (countdownTimer) clearInterval(countdownTimer)
    window.removeEventListener('keydown', onGlobalKeydown)
    document.removeEventListener('click', onGlobalClick)
  })
})
</script>

<style scoped>
:global(html) { scrollbar-width: thin; scrollbar-color: color-mix(in srgb, var(--accent) 42%, transparent) transparent; }
:global(::-webkit-scrollbar) { width: 10px; height: 10px; }
:global(::-webkit-scrollbar-track) { background: transparent; }
:global(::-webkit-scrollbar-thumb) { border: 3px solid transparent; border-radius: 999px; background: color-mix(in srgb, var(--accent) 38%, transparent); background-clip: content-box; }
:global(::-webkit-scrollbar-thumb:hover) { background: color-mix(in srgb, var(--accent) 62%, transparent); background-clip: content-box; }
.home { position: relative; min-height: 100vh; background: var(--bg-primary); overflow-x: hidden; }

/* ===== Particle Canvas ===== */
.particle-canvas { position: fixed; inset: 0; z-index: 0; pointer-events: none; }

/* ===== Hero ===== */
.hero { position: relative; z-index: 1; min-height: 88vh; display: flex; flex-direction: column; padding: 0 24px 40px; overflow: hidden; }
.hero-bg { position: absolute; inset: 0; pointer-events: none; }
.hero-grid {
  position: absolute; inset: 0;
  background-image: linear-gradient(var(--grid-color) 1px, transparent 1px), linear-gradient(90deg, var(--grid-color) 1px, transparent 1px);
  background-size: 50px 50px;
  mask-image: radial-gradient(ellipse 80% 60% at 50% 45%, black 20%, transparent 60%);
  -webkit-mask-image: radial-gradient(ellipse 80% 60% at 50% 45%, black 20%, transparent 60%);
}
.hero-glow {
  position: absolute; inset: 0;
  background: radial-gradient(ellipse 60% 45% at 50% 40%, color-mix(in srgb, var(--accent) 8%, transparent) 0%, transparent 60%);
}

.topnav { display: flex; align-items: center; justify-content: space-between; padding: 18px 24px; position: relative; z-index: 2; }
.topnav-left { display: flex; align-items: center; gap: 10px; }
.logo { display: flex; align-items: center; gap: 8px; font-weight: 700; font-size: 16px; color: var(--text-primary); }

/* ===== Slide-in Sidebar ===== */
.sidebar {
  position: fixed; top: 0; left: 0; bottom: 0; width: 280px; z-index: 150;
  background: var(--glass-bg);
  backdrop-filter: blur(24px) saturate(180%);
  -webkit-backdrop-filter: blur(24px) saturate(180%);
  border-right: 1px solid var(--glass-border);
  display: flex; flex-direction: column;
  box-shadow: 4px 0 32px rgba(0, 0, 0, 0.12);
  transform: translateX(-100%);
  transition: transform 0.35s cubic-bezier(0.4, 0, 0.2, 1);
}

.sidebar.open { transform: translateX(0); }

.sidebar::before {
  content: '';
  position: absolute; top: 0; left: 0; right: 0; height: 2px;
  background: linear-gradient(90deg, var(--accent), #a78bfa, var(--accent));
  background-size: 200% 100%;
  animation: sidebarTopGlow 3s linear infinite;
  opacity: 0.6;
}

@keyframes sidebarTopGlow {
  0% { background-position: 200% 0; }
  100% { background-position: -200% 0; }
}

.sidebar-header {
  display: flex; align-items: center; gap: 10px; padding: 16px 18px;
  border-bottom: 1px solid var(--border); color: var(--text-muted);
  position: relative;
}

.sidebar-header::after {
  content: '';
  position: absolute; bottom: -1px; left: 20px; right: 20px; height: 1px;
  background: linear-gradient(90deg, transparent, color-mix(in srgb, var(--accent) 40%, transparent), transparent);
}

.sidebar-search {
  flex: 1; border: none; background: none; outline: none;
  color: var(--text-primary); font-size: 14px;
}
.sidebar-search::placeholder { color: var(--text-muted); }
.sidebar-clear {
  width: 22px; height: 22px; border-radius: 50%; border: none;
  background: var(--bg-secondary); color: var(--text-muted); cursor: pointer;
  font-size: 14px; display: grid; place-items: center;
}
.sidebar-clear:hover { background: var(--border); color: var(--text-primary); }

.sidebar-body { flex: 1; overflow-y: auto; padding: 12px 0; }
.sidebar-body::-webkit-scrollbar { width: 4px; }
.sidebar-body::-webkit-scrollbar-track { background: transparent; }
.sidebar-body::-webkit-scrollbar-thumb { background: color-mix(in srgb, var(--accent) 30%, transparent); border-radius: 2px; }
.sidebar-body::-webkit-scrollbar-thumb:hover { background: var(--accent); }

.sidebar-cat { padding: 4px 0; }
.sidebar-cat-name {
  font-size: 10px; font-weight: 700; text-transform: uppercase; letter-spacing: 1.5px;
  color: var(--accent); padding: 14px 18px 6px;
  text-shadow: 0 0 12px color-mix(in srgb, var(--accent) 30%, transparent);
}

.sidebar-item {
  display: flex; align-items: center; justify-content: space-between;
  padding: 9px 18px; cursor: pointer; transition: all 0.2s;
  border-left: 2px solid transparent;
  position: relative;
}

.sidebar-item::before {
  content: '';
  position: absolute; left: 0; top: 0; bottom: 0; width: 0;
  background: linear-gradient(90deg, color-mix(in srgb, var(--accent) 15%, transparent), transparent);
  transition: width 0.3s;
}

.sidebar-item:hover {
  background: color-mix(in srgb, var(--accent) 6%, transparent);
  border-left-color: var(--accent);
  padding-left: 22px;
}

.sidebar-item:hover::before { width: 100%; }

.sidebar-item-name {
  font-size: 14px; color: var(--text-primary); font-weight: 500;
  position: relative; z-index: 1;
  transition: color 0.2s;
}

.sidebar-item:hover .sidebar-item-name {
  color: var(--accent);
  text-shadow: 0 0 8px color-mix(in srgb, var(--accent) 40%, transparent);
}

.sidebar-item-plan { font-size: 10px; font-weight: 700; padding: 2px 8px; border-radius: 100px; flex-shrink: 0; position: relative; z-index: 1; }
.sidebar-empty { text-align: center; padding: 32px 16px; color: var(--text-muted); font-size: 14px; }

.topnav-right { display: flex; align-items: center; gap: 14px; }
.notice-center { position: relative; }
.notice-bell {
  position: relative; display: grid; place-items: center; width: 36px; height: 36px;
  border: 1px solid var(--border); border-radius: 10px; background: var(--glass-bg); color: var(--text-secondary);
  cursor: pointer; transition: border-color .2s, color .2s, background .2s;
}
.notice-bell:hover, .notice-bell.active { border-color: var(--accent); color: var(--accent); background: var(--accent-light); }
.notice-count {
  position: absolute; top: -6px; right: -7px; min-width: 18px; height: 18px; padding: 0 5px;
  display: grid; place-items: center; border: 2px solid var(--bg-primary); border-radius: 999px;
  background: #ef4444; color: #fff; font-size: 10px; font-weight: 800;
}
.notice-panel {
  position: absolute; top: 46px; right: 0; z-index: 220; width: min(360px, calc(100vw - 32px)); max-height: 430px; overflow-y: auto;
  border: 1px solid var(--border); border-radius: 8px; background: var(--bg-primary); box-shadow: 0 20px 60px rgba(0,0,0,.2); padding: 8px;
}
.notice-panel-head { display: flex; align-items: center; justify-content: space-between; padding: 8px 10px 10px; border-bottom: 1px solid var(--border); }
.notice-panel-head button { border: 0; background: none; color: var(--accent); cursor: pointer; font-size: 12px; }
.notice-item { width: 100%; display: flex; align-items: flex-start; gap: 10px; padding: 12px 10px; border: 0; border-bottom: 1px solid var(--border); background: transparent; color: inherit; text-align: left; cursor: pointer; }
.notice-item:hover { background: var(--bg-secondary); }
.notice-dot { width: 7px; height: 7px; margin-top: 6px; border-radius: 50%; background: var(--border); flex: none; }
.notice-item.unread .notice-dot { background: #ef4444; box-shadow: 0 0 0 4px rgba(239,68,68,.12); }
.notice-copy { min-width: 0; display: grid; gap: 4px; }
.notice-copy strong { overflow: hidden; text-overflow: ellipsis; white-space: nowrap; font-size: 13px; }
.notice-copy small { color: var(--text-muted); font-size: 11px; }
.notice-empty { padding: 28px 12px; text-align: center; color: var(--text-muted); font-size: 13px; }
.theme-btn {
  display: grid; place-items: center; width: 34px; height: 34px; border-radius: 10px;
  border: 1px solid var(--border); background: var(--glass-bg); color: var(--text-secondary);
  cursor: pointer; transition: all 0.2s;
}
.theme-btn:hover { border-color: var(--accent); color: var(--accent); }
.nav-link { color: var(--text-secondary); font-size: 14px; font-weight: 600; text-decoration: none; transition: color 0.2s; }
.nav-link:hover { color: var(--accent); }
.user-badge {
  display: flex; align-items: center; gap: 6px; padding: 3px 12px; border-radius: 100px;
  background: var(--accent-light); color: var(--accent); font-size: 12px; font-weight: 600;
}
.badge-name { font-weight: 700; }
.badge-plan { opacity: 0.7; }
.badge-expiry { font-size: 11px; padding: 1px 6px; border-radius: 100px; background: rgba(255,255,255,0.3); color: var(--accent); font-weight: 700; }
.badge-expiry.expired { background: rgba(239,68,68,0.15); color: #ef4444; }
.logout-btn {
  padding: 4px 12px; border-radius: 100px; border: 1px solid var(--border);
  background: transparent; color: var(--text-secondary); font-size: 12px; font-weight: 600;
  cursor: pointer; transition: all 0.2s; white-space: nowrap;
}
.logout-btn:hover { border-color: #ef4444; color: #ef4444; }
.nav-btn {
  padding: 4px 14px; border-radius: 100px; border: 1px solid var(--accent);
  background: var(--accent-light); color: var(--accent); font-size: 12px; font-weight: 700;
  cursor: pointer; transition: all 0.2s; white-space: nowrap;
}
.nav-btn:hover { background: var(--accent); color: #fff; }

/* ===== Hero 左右分栏 ===== */
.hero-split {
  flex: 1; position: relative; z-index: 1; width: 100%; max-width: 1180px; margin: 0 auto;
  display: grid; grid-template-columns: 1.05fr 0.95fr; gap: 48px; align-items: center; padding: 40px 0;
}
.hero-split.no-perks { grid-template-columns: 1fr; max-width: 900px; text-align: center; }
.hero-split.no-perks .hero-content { align-items: center; }
.hero-split.no-perks .hero-badge, .hero-split.no-perks .hero-desc { margin-left: auto; margin-right: auto; }
@media (max-width: 900px) {
  .hero-split { grid-template-columns: 1fr; gap: 28px; padding: 24px 0; }
}
.hero-content { display: flex; flex-direction: column; justify-content: center; width: 100%; position: relative; z-index: 1; }

/* 右侧羊毛/Token 栏 */
.hero-perks { display: flex; flex-direction: column; gap: 14px; min-width: 0; }
.hero-perks .showcase-col {
  display: flex; flex-direction: column; gap: 10px;
  padding: 16px; border-radius: 16px;
  background: var(--glass-bg); backdrop-filter: blur(12px); -webkit-backdrop-filter: blur(12px);
  border: 1px solid var(--glass-border);
}
.hero-badge {
  display: inline-flex; width: fit-content; padding: 4px 14px; border-radius: 100px;
  border: 1px solid color-mix(in srgb, var(--accent) 20%, transparent);
  background: var(--accent-light); color: var(--accent); font-size: 12px; font-weight: 700;
  letter-spacing: 0.5px; text-transform: uppercase; margin-bottom: 20px;
}
.hero-title { margin: 0 0 16px; }
.title-line { display: block; font-size: clamp(36px, 8vw, 64px); font-weight: 800; line-height: 1.05; letter-spacing: -1.5px; color: var(--text-primary); }
.gradient-text {
  background: var(--accent-gradient);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}
.type-line { color: var(--text-muted); font-size: clamp(20px, 4vw, 36px); font-weight: 600; }
.type-cursor { animation: blink 1s steps(2) infinite; color: var(--accent); }
@keyframes blink { 50% { opacity: 0; } }

.hero-desc { font-size: 16px; line-height: 1.7; color: var(--text-secondary); max-width: 560px; margin: 0 0 32px; min-height: 1.7em; }
.cursor-blink { animation: blink 0.8s steps(2) infinite; color: var(--accent); font-weight: 700; }

.hero-actions { display: flex; gap: 12px; flex-wrap: wrap; margin-bottom: 48px; }
.btn-primary {
  position: relative; display: inline-flex; align-items: center; gap: 8px; overflow: hidden;
  padding: 12px 28px; border: 0; border-radius: 12px;
  background: var(--accent-gradient); color: #fff; font-size: 15px; font-weight: 700; cursor: pointer;
  transition: transform 0.2s, box-shadow 0.2s;
}
.btn-primary:hover { transform: translateY(-2px); box-shadow: 0 8px 30px color-mix(in srgb, var(--accent) 35%, transparent); }
.btn-glow { position: absolute; inset: 0; background: linear-gradient(90deg, transparent, rgba(255,255,255,0.15), transparent); transform: translateX(-100%); transition: transform 0.6s; pointer-events: none; }
.btn-primary:hover .btn-glow { transform: translateX(100%); }

.btn-ghost { padding: 12px 24px; border: 1px solid var(--border); border-radius: 12px; background: transparent; color: var(--text-secondary); font-size: 15px; font-weight: 600; cursor: pointer; transition: all 0.2s; }
.btn-ghost:hover { border-color: var(--accent); color: var(--accent); }

.hero-stats { display: flex; gap: 40px; }
.stat-item { display: grid; gap: 2px; }
.stat-num { font-size: 28px; font-weight: 800; color: var(--text-primary); }
.stat-label { font-size: 13px; color: var(--text-muted); }

/* ===== Scroll cue ===== */
.scroll-cue {
  position: relative; z-index: 1; align-self: center; margin-top: 8px;
  display: inline-flex; flex-direction: column; align-items: center; gap: 6px;
  background: none; border: 0; cursor: pointer; color: var(--text-muted);
  transition: color 0.2s; padding: 8px 16px;
}
.scroll-cue:hover { color: var(--accent); }
.scroll-cue-text { font-size: 13px; font-weight: 600; letter-spacing: 0.5px; }
.scroll-cue-arrow {
  display: grid; place-items: center; width: 32px; height: 32px; border-radius: 50%;
  border: 1px solid var(--border); animation: bounceDown 1.8s ease-in-out infinite;
}
.scroll-cue:hover .scroll-cue-arrow { border-color: var(--accent); }
@keyframes bounceDown {
  0%, 100% { transform: translateY(0); }
  50% { transform: translateY(6px); }
}
.scroll-cue { flex-direction: row; margin-top: 4px; }

/* ===== Hero badge dot + subtitle ===== */
.badge-dot { width: 6px; height: 6px; border-radius: 50%; background: var(--accent); box-shadow: 0 0 8px var(--accent); animation: blink 1.6s ease-in-out infinite; }
.hero-badge { display: inline-flex; align-items: center; gap: 8px; }
.sub-line { font-size: clamp(18px, 3.4vw, 30px); font-weight: 700; color: var(--text-secondary); letter-spacing: -0.5px; }

/* ===== Hero 左右分栏：左品牌介绍 + 右羊毛/Token ===== */
.hero-split {
  flex: 1; display: grid; grid-template-columns: minmax(0, 1.05fr) minmax(0, 0.95fr);
  align-items: center; gap: 48px;
  max-width: 1180px; margin: 0 auto; width: 100%;
  position: relative; z-index: 1; padding: 32px 0;
}
.hero-split.no-perks { grid-template-columns: minmax(0, 1fr) minmax(0, 0.8fr); }
@media (max-width: 900px) {
  .hero-split { grid-template-columns: 1fr; gap: 28px; padding: 20px 0; }
}

/* 右侧羊毛/Token 容器：两块竖排 */
.hero-perks {
  display: flex; flex-direction: column; gap: 16px;
  position: relative; z-index: 1; width: 100%;
}
.showcase-col {
  display: flex; flex-direction: column; gap: 10px;
  padding: 16px; border-radius: 16px;
  background: var(--glass-bg); backdrop-filter: blur(12px); -webkit-backdrop-filter: blur(12px);
  border: 1px solid var(--glass-border);
}
.showcase-head { display: flex; align-items: center; justify-content: space-between; margin-bottom: 2px; }
.showcase-tag { font-size: 13px; font-weight: 800; }
.showcase-tag.wool { color: #f59e0b; }
.showcase-tag.token { color: #10b981; }
.showcase-more { font-size: 12px; color: var(--text-muted); cursor: pointer; }
.showcase-more:hover { color: var(--accent); }
.showcase-scroll {
  display: flex; flex-direction: column; gap: 10px;
  max-height: min(34vh, 320px); overflow-y: auto; overscroll-behavior: contain;
  padding-right: 6px;
  scrollbar-width: thin;
  scrollbar-color: color-mix(in srgb, var(--accent) 42%, transparent) transparent;
}
.showcase-scroll::-webkit-scrollbar { width: 8px; }
.showcase-scroll::-webkit-scrollbar-track { background: transparent; }
.showcase-scroll::-webkit-scrollbar-thumb {
  border: 2px solid transparent;
  border-radius: 999px;
  background: color-mix(in srgb, var(--accent) 42%, transparent);
  background-clip: content-box;
}
.showcase-scroll::-webkit-scrollbar-thumb:hover { background: color-mix(in srgb, var(--accent) 72%, transparent); background-clip: content-box; }
.showcase-scroll::-webkit-scrollbar-corner { background: transparent; }
.showcase-item {
  display: grid; grid-template-columns: auto 1fr auto; align-items: center; gap: 10px;
  padding: 10px 12px; border-radius: 10px; text-align: left; width: 100%;
  background: color-mix(in srgb, var(--text-primary) 3%, transparent);
  border: 1px solid transparent; cursor: pointer; transition: all 0.18s;
}
.showcase-item:hover { border-color: color-mix(in srgb, var(--accent) 35%, transparent); transform: translateX(2px); }
.showcase-item.expired { opacity: 0.55; }
.showcase-item.token-item { cursor: default; grid-template-columns: 1fr; gap: 8px; }
.showcase-item.token-item:hover { transform: none; }
.token-item-main { display: grid; grid-template-columns: auto 1fr; align-items: center; gap: 10px; }
.token-import-btn {
  width: 100%; padding: 7px 10px; border-radius: 8px; border: 1px solid color-mix(in srgb, var(--accent) 40%, transparent);
  background: var(--accent-light); color: var(--accent); font-size: 12px; font-weight: 700; cursor: pointer;
  transition: background 0.18s, color 0.18s;
}
.token-import-btn:hover:not(:disabled) { background: var(--accent); color: #fff; }
.token-import-btn:disabled { opacity: 0.6; cursor: default; }
.token-import-btn.ghost { background: transparent; border-color: var(--border); color: var(--text-secondary); }
.token-import-btn.ghost:hover:not(:disabled) { background: transparent; border-color: var(--accent); color: var(--accent); }
.token-models, .list-row-models { display: flex; flex-wrap: wrap; gap: 6px; min-width: 0; }
.token-model-chip {
  max-width: 100%; padding: 3px 7px; border-radius: 6px;
  background: color-mix(in srgb, var(--accent) 10%, transparent);
  color: var(--accent); border: 1px solid color-mix(in srgb, var(--accent) 18%, transparent);
  font-size: 11px; font-weight: 700; line-height: 1.35; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;
}
.token-model-chip.compact { font-size: 10px; padding: 2px 6px; }
.token-model-image, .list-row-model-image {
  width: 100%; max-height: 150px; object-fit: contain; border-radius: 8px;
  border: 1px solid var(--border); background: var(--bg-secondary);
}
.list-row-model-image { max-height: 180px; margin-top: 4px; }
.codexpp-loading { padding: 24px 0; text-align: center; color: var(--text-muted); font-size: 14px; }
.codexpp-field { margin-bottom: 14px; text-align: left; }
.codexpp-label { display: block; font-size: 12px; font-weight: 700; color: var(--text-muted); margin-bottom: 6px; }
.codexpp-value { display: flex; align-items: center; gap: 8px; padding: 8px 12px; border-radius: 8px; background: var(--bg-secondary); border: 1px solid var(--border); }
.codexpp-value code { flex: 1; min-width: 0; font-family: monospace; font-size: 13px; color: var(--text-primary); overflow-wrap: anywhere; }
.codexpp-copy { flex-shrink: 0; padding: 4px 12px; border-radius: 6px; border: 1px solid var(--accent); background: var(--accent-light); color: var(--accent); font-size: 12px; font-weight: 700; cursor: pointer; }
.codexpp-copy:hover:not(:disabled) { background: var(--accent); color: #fff; }
.codexpp-copy:disabled { opacity: 0.5; cursor: default; }
.showcase-item-status { font-size: 11px; font-weight: 700; white-space: nowrap; }
.showcase-item-status.ok { color: #10b981; }
.showcase-item-status.gone { color: var(--text-muted); }
.showcase-item-title { font-size: 13px; font-weight: 600; color: var(--text-primary); overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
.showcase-item-cat { font-size: 11px; color: var(--text-muted); white-space: nowrap; }
.showcase-item-token { grid-column: 1 / -1; font-size: 12px; color: var(--text-secondary); font-family: monospace; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }

/* ===== Hero preview window ===== */
.hero-preview { position: relative; z-index: 1; width: 100%; margin: 0; perspective: 1200px; }
.preview-window {
  border-radius: 14px; overflow: hidden; border: 1px solid var(--glass-border);
  background: var(--glass-bg); backdrop-filter: blur(16px); -webkit-backdrop-filter: blur(16px);
  box-shadow: 0 30px 80px rgba(0,0,0,0.18); transform: rotateX(6deg); transform-origin: center top;
}
.preview-bar { display: flex; align-items: center; gap: 6px; padding: 10px 14px; border-bottom: 1px solid var(--glass-border); background: color-mix(in srgb, var(--text-primary) 4%, transparent); }
.preview-bar .dot { width: 10px; height: 10px; border-radius: 50%; }
.preview-bar .dot.r { background: #ff5f57; }
.preview-bar .dot.y { background: #febc2e; }
.preview-bar .dot.g { background: #28c840; }
.preview-url { margin-left: 12px; font-size: 12px; color: var(--text-muted); }
.preview-body { display: flex; flex-wrap: wrap; gap: 10px; padding: 22px; }
.preview-chip {
  display: inline-flex; align-items: center; gap: 8px; padding: 8px 14px; border-radius: 100px;
  font-size: 13px; font-weight: 600; color: var(--text-primary);
  border: 1px solid color-mix(in srgb, var(--c) 30%, transparent);
  background: color-mix(in srgb, var(--c) 8%, transparent);
}
.preview-chip-dot { width: 7px; height: 7px; border-radius: 50%; }

/* ===== Marquee ===== */
.marquee { position: relative; z-index: 1; margin-top: 28px; overflow: hidden; -webkit-mask-image: linear-gradient(90deg, transparent, #000 12%, #000 88%, transparent); mask-image: linear-gradient(90deg, transparent, #000 12%, #000 88%, transparent); }
.marquee-track { display: flex; gap: 40px; width: max-content; animation: marqueeScroll 40s linear infinite; }
.marquee-item { font-size: 14px; font-weight: 600; color: var(--text-muted); white-space: nowrap; }
@keyframes marqueeScroll { from { transform: translateX(0); } to { transform: translateX(-50%); } }

/* ===== Reveal on scroll ===== */
.reveal { opacity: 0; transform: translateY(36px); transition: opacity 0.7s ease, transform 0.7s cubic-bezier(0.16,1,0.3,1); }
.reveal.in-view { opacity: 1; transform: translateY(0); }

/* ===== Bento highlights ===== */
.bento-section { position: relative; z-index: 1; padding: 80px 24px 20px; max-width: 1200px; margin: 0 auto; }
.bento-grid { display: grid; grid-template-columns: repeat(3, 1fr); gap: 16px; }
.bento-card {
  position: relative; grid-column: span 1; border-radius: 18px; padding: 28px;
  background: var(--glass-bg); backdrop-filter: blur(12px); -webkit-backdrop-filter: blur(12px);
  border: 1px solid var(--glass-border); overflow: hidden; transition: transform 0.3s, border-color 0.3s, box-shadow 0.3s;
}
.bento-card.span-2 { grid-column: span 2; }
.bento-card:hover { transform: translateY(-4px); border-color: color-mix(in srgb, var(--c) 40%, transparent); box-shadow: 0 20px 50px rgba(0,0,0,0.1); }
.bento-glow { position: absolute; top: -40%; right: -20%; width: 240px; height: 240px; border-radius: 50%; background: radial-gradient(circle, color-mix(in srgb, var(--c) 22%, transparent), transparent 70%); pointer-events: none; }
.bento-icon { display: inline-grid; place-items: center; width: 52px; height: 52px; border-radius: 14px; margin-bottom: 16px; color: var(--c); background: color-mix(in srgb, var(--c) 12%, transparent); position: relative; z-index: 1; }
.bento-title { margin: 0 0 8px; font-size: 18px; font-weight: 700; color: var(--text-primary); position: relative; z-index: 1; }
.bento-desc { margin: 0; font-size: 14px; line-height: 1.7; color: var(--text-secondary); position: relative; z-index: 1; }

/* ===== Categories ===== */
.cats-section { position: relative; z-index: 1; padding: 60px 24px 20px; max-width: 1200px; margin: 0 auto; }
.cats-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(200px, 1fr)); gap: 14px; }
.cat-card {
  display: flex; flex-direction: column; gap: 6px; align-items: flex-start; text-align: left;
  padding: 18px 20px; border-radius: 14px; cursor: pointer;
  background: var(--glass-bg); border: 1px solid var(--glass-border);
  transition: transform 0.25s, border-color 0.25s, box-shadow 0.25s;
}
.cat-card:hover { transform: translateY(-3px); border-color: color-mix(in srgb, var(--c) 45%, transparent); box-shadow: 0 12px 30px rgba(0,0,0,0.08); }
.cat-dot { width: 10px; height: 10px; border-radius: 50%; box-shadow: 0 0 10px currentColor; }
.cat-name { font-size: 15px; font-weight: 700; color: var(--text-primary); }
.cat-count { font-size: 12px; color: var(--text-muted); }

/* ===== Steps ===== */
.steps-section { position: relative; z-index: 1; padding: 60px 24px 20px; max-width: 1000px; margin: 0 auto; }
.steps-grid { display: grid; grid-template-columns: repeat(3, 1fr); gap: 20px; }
.step-card {
  position: relative; text-align: center; padding: 32px 24px; border-radius: 16px;
  background: var(--glass-bg); border: 1px solid var(--glass-border);
}
.step-num { position: absolute; top: 14px; right: 18px; font-size: 40px; font-weight: 800; color: color-mix(in srgb, var(--accent) 14%, transparent); line-height: 1; }
.step-icon { display: inline-grid; place-items: center; width: 56px; height: 56px; border-radius: 50%; margin-bottom: 14px; color: var(--accent); background: var(--accent-light); }
.step-title { margin: 0 0 8px; font-size: 17px; font-weight: 700; color: var(--text-primary); }
.step-desc { margin: 0; font-size: 13px; line-height: 1.65; color: var(--text-secondary); }
.step-connector { position: absolute; top: 60px; right: -12px; width: 24px; height: 2px; background: linear-gradient(90deg, color-mix(in srgb, var(--accent) 40%, transparent), transparent); }

/* ===== CTA ===== */
.cta-section { position: relative; z-index: 1; padding: 70px 24px 20px; max-width: 1200px; margin: 0 auto; }
.cta-inner {
  position: relative; overflow: hidden; border-radius: 24px; padding: 48px 40px;
  background: linear-gradient(135deg, color-mix(in srgb, var(--accent) 16%, var(--glass-bg)), var(--glass-bg));
  border: 1px solid color-mix(in srgb, var(--accent) 25%, transparent);
  display: flex; align-items: center; justify-content: space-between; gap: 32px; flex-wrap: wrap;
}
.cta-bg-glow { position: absolute; top: -60%; left: 20%; width: 400px; height: 400px; border-radius: 50%; background: radial-gradient(circle, color-mix(in srgb, var(--accent) 25%, transparent), transparent 70%); pointer-events: none; }
.cta-text { position: relative; z-index: 1; flex: 1; min-width: 280px; }
.cta-text h2 { margin: 0 0 10px; font-size: 26px; font-weight: 800; color: var(--text-primary); }
.cta-text p { margin: 0; font-size: 14px; line-height: 1.7; color: var(--text-secondary); }
.cta-form { position: relative; z-index: 1; display: flex; gap: 10px; flex-wrap: wrap; }
.cta-input {
  padding: 12px 18px; border-radius: 12px; border: 1px solid var(--border);
  background: var(--bg-primary); color: var(--text-primary); font-size: 14px; outline: none; min-width: 220px;
  transition: border-color 0.2s;
}
.cta-input:focus { border-color: var(--accent); }
.cta-btn { white-space: nowrap; }

/* ===== Footer columns ===== */
.footer-cols { position: relative; z-index: 1; display: grid; grid-template-columns: 1.6fr 1fr 1fr 1fr; gap: 32px; max-width: 1200px; margin: 0 auto; text-align: left; padding-bottom: 32px; }
.footer-brand .logo { color: var(--text-primary); }
.footer-slogan { margin: 12px 0 0; font-size: 13px; line-height: 1.7; color: var(--text-muted); max-width: 280px; }
.footer-col h4 { margin: 0 0 14px; font-size: 13px; font-weight: 700; color: var(--text-primary); }
.footer-col a, .footer-static { display: block; font-size: 13px; color: var(--text-muted); margin-bottom: 10px; cursor: pointer; text-decoration: none; transition: color 0.2s; }
.footer-col a:hover { color: var(--accent); }
.footer-static { cursor: default; }
.footer-bottom { position: relative; z-index: 1; border-top: 1px solid var(--border); padding-top: 20px; font-size: 12px; color: var(--text-muted); max-width: 1200px; margin: 0 auto; }

/* ===== Tools Section ===== */
.tools-section { position: relative; z-index: 1; padding: 80px 24px 60px; max-width: 1200px; margin: 0 auto; }
.section-header { text-align: center; margin-bottom: 32px; }
.section-tag { display: inline-block; font-size: 12px; font-weight: 700; letter-spacing: 2px; color: var(--accent); text-transform: uppercase; margin-bottom: 8px; }
.section-header h2 { margin: 0 0 8px; font-size: 32px; font-weight: 800; color: var(--text-primary); }
.section-header p { margin: 0; color: var(--text-secondary); font-size: 15px; }

.filter-bar { display: flex; justify-content: center; gap: 6px; flex-wrap: wrap; margin-bottom: 32px; }

.tools-groups { display: flex; flex-direction: column; gap: 40px; }
.tool-group { }
.group-header { display: flex; align-items: center; gap: 10px; margin-bottom: 16px; }
.group-dot { width: 8px; height: 8px; border-radius: 50%; flex-shrink: 0; box-shadow: 0 0 12px currentColor; }
.group-title { margin: 0; font-size: 18px; font-weight: 700; color: var(--text-primary); }
.group-count { font-size: 12px; color: var(--text-muted); background: var(--glass-bg); padding: 2px 8px; border-radius: 6px; border: 1px solid var(--glass-border); }
.group-line { flex: 1; height: 1px; }

.card-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(280px, 1fr)); gap: 16px; }

.tool-card {
  position: relative; border-radius: 16px; padding: 24px;
  background: var(--glass-bg); backdrop-filter: blur(12px); -webkit-backdrop-filter: blur(12px);
  border: 1px solid var(--glass-border);
  cursor: pointer; overflow: hidden;
  transform: perspective(800px) rotateX(0) rotateY(0);
  transition: transform 0.3s ease, box-shadow 0.3s, border-color 0.3s;
  animation: cardIn 0.6s ease backwards;
  animation-delay: calc(var(--idx) * 0.08s);
}
@keyframes cardIn {
  from { opacity: 0; transform: translateY(30px) scale(0.96); }
  to { opacity: 1; transform: translateY(0) scale(1); }
}
.tool-card:hover { border-color: color-mix(in srgb, var(--accent-c, #3b82f6) 35%, transparent); box-shadow: 0 20px 60px rgba(0,0,0,0.08); }

.card-glow { position: absolute; inset: 0; border-radius: 16px; opacity: 0; transition: opacity 0.3s; pointer-events: none; z-index: 0; }
.card-bg-pattern {
  position: absolute; inset: 0; opacity: 0.03;
  background-image: radial-gradient(circle at 1px 1px, var(--text-primary) 1px, transparent 0);
  background-size: 16px 16px; pointer-events: none;
}
.card-top { display: flex; align-items: flex-start; justify-content: space-between; margin-bottom: 14px; position: relative; z-index: 1; }
.card-icon { width: 40px; height: 40px; border-radius: 10px; display: grid; place-items: center; color: var(--accent-c, var(--accent)); }
.card-plan-badge { font-size: 11px; font-weight: 700; padding: 3px 10px; border-radius: 100px; }
.plan-basic { background: var(--glass-bg); color: var(--text-secondary); border: 1px solid var(--border); }
.plan-trial { background: var(--green-bg); color: var(--green); }
.plan-monthly { background: var(--amber-bg); color: var(--amber); }
.plan-yearly { background: var(--purple-bg); color: var(--purple); }

.card-title { margin: 0 0 8px; font-size: 17px; font-weight: 700; color: var(--text-primary); position: relative; z-index: 1; }
.card-desc { margin: 0 0 16px; font-size: 13px; line-height: 1.6; color: var(--text-secondary); position: relative; z-index: 1; display: -webkit-box; -webkit-line-clamp: 2; -webkit-box-orient: vertical; overflow: hidden; }
.card-footer { position: relative; z-index: 1; }
.card-cta { display: inline-flex; align-items: center; gap: 4px; font-size: 13px; font-weight: 600; color: var(--accent-c, var(--accent)); transition: gap 0.2s; }
.tool-card:hover .card-cta { gap: 8px; }

.empty-filter { text-align: center; padding: 48px 16px; color: var(--text-secondary); font-size: 14px; }
.empty-filter a { color: var(--accent); font-weight: 600; }

/* ===== Modal ===== */
.modal-overlay {
  position: fixed; inset: 0; z-index: 1000;
  background: rgba(0,0,0,0.5); backdrop-filter: blur(4px);
  display: flex; align-items: center; justify-content: center;
  animation: fadeIn 0.2s ease;
}
@keyframes fadeIn { from { opacity: 0 } to { opacity: 1 } }
.modal-box {
  background: var(--bg-primary); border: 1px solid var(--border);
  border-radius: 20px; padding: 32px; max-width: 400px; width: 90%;
  position: relative; animation: modalIn 0.25s ease;
}
@keyframes modalIn { from { transform: scale(0.92) translateY(10px); opacity: 0 } to { transform: scale(1) translateY(0); opacity: 1 } }
.modal-close {
  position: absolute; top: 12px; right: 16px; font-size: 24px; line-height: 1;
  background: none; border: none; color: var(--text-muted); cursor: pointer;
}
.modal-close:hover { color: var(--text-primary); }
.modal-icon { display: flex; justify-content: center; margin-bottom: 16px; }
.modal-title { margin: 0 0 8px; font-size: 20px; font-weight: 800; text-align: center; color: var(--text-primary); }
.modal-desc { margin: 0 0 20px; font-size: 14px; text-align: center; color: var(--text-secondary); line-height: 1.6; }
.modal-desc strong { color: var(--accent); }
.modal-form { display: flex; flex-direction: column; gap: 10px; margin-bottom: 16px; }
.modal-input {
  padding: 10px 14px; border-radius: 10px; border: 1px solid var(--border);
  background: var(--bg-secondary); color: var(--text-primary); font-size: 14px;
  outline: none; transition: border-color 0.2s;
}
.modal-input:focus { border-color: var(--accent); }
.modal-actions { display: flex; gap: 6px; justify-content: center; flex-wrap: nowrap; }
.modal-actions .btn-primary,
.modal-actions .btn-secondary { padding: 8px 14px; font-size: 13px; white-space: nowrap; }
.btn-secondary {
  padding: 10px 20px; border-radius: 10px; border: 1px solid var(--border);
  background: transparent; color: var(--text-secondary); font-size: 14px; font-weight: 600;
  cursor: pointer; transition: all 0.2s;
}
.btn-secondary:hover { border-color: var(--accent); color: var(--accent); }
.btn-danger {
  padding: 10px 20px; border-radius: 10px; border: 1px solid #ef4444;
  background: rgba(239,68,68,0.1); color: #ef4444; font-size: 14px; font-weight: 600;
  cursor: pointer; transition: all 0.2s;
}
.btn-danger:hover:not(:disabled) { background: #ef4444; color: #fff; }
.btn-danger:disabled { opacity: 0.6; cursor: not-allowed; }
.modal-error { margin: 12px 0 0; font-size: 13px; color: #ef4444; text-align: center; }
.modal-success { margin: 12px 0 0; font-size: 13px; color: var(--green, #10b981); text-align: center; }

/* ===== CC Switch 选择应用 ===== */
.ccswitch-app-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 10px; margin-top: 6px; }
.ccswitch-app-btn {
  padding: 14px 12px; border-radius: 12px; border: 1px solid var(--border);
  background: var(--bg-secondary); color: var(--text-primary); font-size: 14px; font-weight: 700;
  cursor: pointer; transition: all 0.18s;
}
.ccswitch-app-btn:hover { border-color: var(--accent); color: var(--accent); background: var(--accent-light); transform: translateY(-1px); }

/* ===== 列表弹框（全部羊毛 / 全部 Token） ===== */
.list-modal { width: min(720px, 94vw); }
.list-modal-body { display: flex; flex-direction: column; gap: 8px; max-height: 62vh; overflow-y: auto; margin-top: 4px; }
.list-row {
  display: grid; grid-template-columns: auto 1fr auto; align-items: center; gap: 12px;
  padding: 12px 14px; border-radius: 12px; text-align: left; width: 100%; box-sizing: border-box;
  background: var(--bg-secondary); border: 1px solid transparent; cursor: pointer; transition: all 0.18s;
}
.list-row:hover { border-color: color-mix(in srgb, var(--accent) 35%, transparent); }
.list-row.token-row { cursor: default; }
.list-row.token-row:hover { border-color: var(--border); }
.list-row.expired { opacity: 0.55; }
.list-row-status { font-size: 12px; font-weight: 700; white-space: nowrap; }
.list-row-status.ok { color: #10b981; }
.list-row-status.gone { color: var(--text-muted); }
.list-row-main { min-width: 0; display: grid; gap: 4px; }
.list-row-title { font-size: 14px; font-weight: 700; color: var(--text-primary); overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
.list-row-sub { font-size: 12px; color: var(--text-muted); overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
.list-row-sub code { font-family: monospace; }
.list-row-arrow { color: var(--accent); font-weight: 700; }
.token-import-btn.compact { width: auto; white-space: nowrap; padding: 7px 14px; }
.list-modal-empty { padding: 32px 12px; text-align: center; color: var(--text-muted); font-size: 14px; }

/* ===== Announcements ===== */
.announce-section { position: relative; z-index: 1; padding: 60px 24px 0; max-width: 1200px; margin: 0 auto; }
.wool-section { position: relative; z-index: 1; padding: 52px 24px 0; max-width: 1200px; margin: 0 auto; }
.wool-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(260px, 1fr)); gap: 14px; }
.wool-card { padding: 18px; border: 1px solid var(--border); border-radius: 8px; background: var(--bg-secondary); }
.wool-card-head { display: flex; justify-content: space-between; gap: 12px; align-items: center; }
.wool-category { padding: 3px 8px; border-radius: 6px; background: var(--accent-light); color: var(--accent); font-size: 11px; font-weight: 700; }
.wool-status { color: #10b981; font-size: 12px; font-weight: 700; }
.wool-card h3 { margin: 14px 0 10px; font-size: 16px; color: var(--text-primary); }
.wool-card code { display: block; padding: 10px 12px; border-radius: 6px; background: var(--bg-primary); color: var(--text-secondary); overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
.wool-card p { margin: 12px 0 0; color: var(--text-secondary); font-size: 13px; line-height: 1.6; }
.wool-card-foot { display: grid; gap: 5px; margin-top: 14px; color: var(--text-muted); font-size: 11px; word-break: break-all; }
.announce-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(300px, 1fr)); gap: 16px; }
.announce-card {
  position: relative; border-radius: 16px; padding: 20px;
  background: var(--glass-bg); backdrop-filter: blur(12px); -webkit-backdrop-filter: blur(12px);
  border: 1px solid var(--glass-border);
  cursor: pointer; transition: transform 0.2s, border-color 0.2s, box-shadow 0.2s;
}
.announce-card:hover { transform: translateY(-3px); border-color: color-mix(in srgb, var(--accent) 35%, transparent); box-shadow: 0 16px 40px rgba(0,0,0,0.08); }
.announce-card.expired { opacity: 0.62; }
.announce-top { display: flex; align-items: center; justify-content: space-between; margin-bottom: 12px; }
.announce-cat { font-size: 11px; font-weight: 700; padding: 3px 10px; border-radius: 100px; background: var(--accent-light); color: var(--accent); }
.announce-status { font-size: 12px; font-weight: 700; }
.announce-status.ok { color: var(--green, #10b981); }
.announce-status.gone { color: var(--text-muted); }
.announce-title { margin: 0 0 8px; font-size: 16px; font-weight: 700; color: var(--text-primary); }
.announce-body { margin: 0 0 14px; font-size: 13px; line-height: 1.6; color: var(--text-secondary); display: -webkit-box; -webkit-line-clamp: 3; -webkit-box-orient: vertical; overflow: hidden; white-space: pre-wrap; }
.announce-foot { display: flex; justify-content: space-between; gap: 8px; font-size: 11px; color: var(--text-muted); }
.announce-modal { max-width: 560px; }
/* 公告详情弹框加大，正文和图片看得更舒服 */
.announce-modal.announce-modal-lg { max-width: 820px; width: min(820px, calc(100vw - 32px)); }
.announce-modal-actions { display: flex; justify-content: flex-end; gap: 10px; margin-top: 18px; }
.btn-primary.compact { padding: 10px 16px; }
.announce-img-hint { margin: 6px 0 0; font-size: 12px; color: var(--text-muted); }
.announce-detail-body { margin: 12px 0 16px; font-size: 15px; line-height: 1.85; color: var(--text-secondary); max-height: 64vh; overflow-y: auto; word-break: break-word; }
.announce-modal-lg .announce-detail-body { font-size: 15.5px; }
.announce-detail-body :deep(img) { max-width: 100%; border-radius: 8px; margin: 8px 0; }
/* 支持双击放大的正文，图片给出可点提示 */
.announce-detail-body.has-zoom-img :deep(img) { cursor: zoom-in; transition: filter 0.15s; }
.announce-detail-body.has-zoom-img :deep(img):hover { filter: brightness(1.04); }

/* ===== 图片放大查看层 ===== */
.img-zoom-overlay {
  position: fixed; inset: 0; z-index: 3000; display: grid; place-items: center;
  background: rgba(0, 0, 0, 0.9); cursor: zoom-out; padding: 24px;
}
.img-zoom-target { max-width: 95vw; max-height: 90vh; border-radius: 8px; box-shadow: 0 24px 80px rgba(0,0,0,0.5); cursor: default; }
.img-zoom-close {
  position: absolute; top: 20px; right: 24px; width: 40px; height: 40px; border-radius: 50%;
  border: 0; background: rgba(255,255,255,0.14); color: #fff; font-size: 26px; line-height: 1; cursor: pointer;
  transition: background 0.2s;
}
.img-zoom-close:hover { background: rgba(255,255,255,0.28); }
.img-zoom-tip { position: absolute; bottom: 24px; left: 0; right: 0; text-align: center; color: rgba(255,255,255,0.7); font-size: 13px; }
.announce-detail-body :deep(h3) { font-size: 16px; color: var(--text-primary); margin: 14px 0 8px; }
.announce-detail-body :deep(a) { color: var(--accent); text-decoration: underline; }
.announce-detail-body :deep(blockquote) { margin: 10px 0; padding: 8px 14px; border-left: 3px solid var(--accent); background: var(--bg-secondary); border-radius: 4px; }
.announce-detail-body :deep(ul), .announce-detail-body :deep(ol) { padding-left: 22px; margin: 8px 0; }
.announce-detail-body :deep(p) { margin: 6px 0; }
.announce-detail-body :deep(pre) { margin: 12px 0; padding: 12px 14px; border-radius: 8px; background: #111827; color: #e5e7eb; overflow-x: auto; line-height: 1.65; }
.announce-detail-body :deep(code) { font-family: 'Consolas', 'Monaco', monospace; }
.announce-detail-body :deep(table) { width: 100%; border-collapse: collapse; margin: 12px 0; table-layout: fixed; }
.announce-detail-body :deep(th), .announce-detail-body :deep(td) { border: 1px solid var(--border); padding: 8px 10px; vertical-align: top; word-break: break-word; }
.announce-detail-body :deep(th) { background: var(--bg-secondary); color: var(--text-primary); font-weight: 700; }

/* ===== Subscribe ===== */
.subscribe-btn { border-color: var(--accent); }
.code-row { display: flex; gap: 8px; }
.code-row .modal-input { flex: 1; }
.code-btn {
  flex-shrink: 0; padding: 0 14px; border-radius: 10px; border: 1px solid var(--accent);
  background: var(--accent-light); color: var(--accent); font-size: 13px; font-weight: 700;
  cursor: pointer; white-space: nowrap; transition: all 0.2s;
}
.code-btn:hover:not(:disabled) { background: var(--accent); color: #fff; }
.code-btn:disabled { opacity: 0.5; cursor: not-allowed; }

/* ===== Footer ===== */
.footer { position: relative; z-index: 1; padding: 56px 24px 32px; color: var(--text-muted); font-size: 13px; margin-top: 40px; border-top: 1px solid var(--border); }
.footer-glow { position: absolute; top: 0; left: 50%; width: 500px; height: 1px; transform: translateX(-50%); background: radial-gradient(ellipse, color-mix(in srgb, var(--accent) 20%, transparent) 0%, transparent 70%); }

@media (max-width: 860px) {
  .bento-grid { grid-template-columns: repeat(2, 1fr); }
  .bento-card.span-2 { grid-column: span 2; }
  .steps-grid { grid-template-columns: 1fr; }
  .step-connector { display: none; }
  .footer-cols { grid-template-columns: 1fr 1fr; gap: 24px; }
}

@media (max-width: 640px) {
  .hero-stats { gap: 24px; }
  .card-grid { grid-template-columns: 1fr; }
  .hero-content { padding: 20px 0; }
  .topnav-right { gap: 8px; }
  .notice-panel { position: fixed; top: 70px; right: 12px; left: 12px; width: auto; }
  .hero-announcement { grid-template-columns: auto minmax(0, 1fr); }
  .hero-announcement-action { display: none; }
  .bento-grid { grid-template-columns: 1fr; }
  .bento-card.span-2 { grid-column: span 1; }
  .cta-inner { padding: 32px 24px; }
  .cta-text h2 { font-size: 22px; }
  .cta-form { width: 100%; }
  .cta-input { flex: 1; min-width: 0; }
  .footer-cols { grid-template-columns: 1fr; }
  .preview-window { transform: none; }
}

@media (max-width: 1024px) {
  .sidebar { width: 260px; }
  .topnav { padding: 18px 24px; }
  .hero { padding: 0 24px; }
  .tools-section { padding: 80px 24px 60px; }
  .footer { padding: 40px 24px 32px; }
}

.sidebar-mobile-toggle {
  display: grid;
  place-items: center; width: 36px; height: 36px; border-radius: 10px;
  border: 1px solid var(--border); background: var(--glass-bg); color: var(--text-secondary);
  cursor: pointer; transition: all 0.2s;
}
.sidebar-mobile-toggle:hover { border-color: var(--accent); color: var(--accent); box-shadow: 0 0 12px color-mix(in srgb, var(--accent) 30%, transparent); }
.sidebar-mobile-toggle.active { border-color: var(--accent); color: var(--accent); background: color-mix(in srgb, var(--accent) 8%, transparent); }

.sidebar-backdrop {
  display: none;
  position: fixed; inset: 0; z-index: 140; background: rgba(0,0,0,0.4);
  backdrop-filter: blur(4px);
}

.sidebar-backdrop.open { display: block; }

/* ===== 首页 Token URL / 额度 ===== */
.showcase-item-url { grid-column: 1 / -1; font-size: 11px; color: var(--text-muted); overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
.showcase-item-quota { grid-column: 1 / -1; font-size: 11px; color: #10b981; font-weight: 600; }

/* ===== 全部 Token 弹框：分组标题 / 额度 ===== */
.token-group-head { display: flex; align-items: center; gap: 8px; margin: 12px 0 4px; font-size: 13px; font-weight: 800; color: var(--text-primary); }
.token-group-head:first-child { margin-top: 0; }
.token-group-count { font-size: 11px; font-weight: 700; color: var(--accent); background: var(--accent-light); padding: 1px 8px; border-radius: 100px; }
.list-row-quota { font-size: 12px; color: #10b981; font-weight: 600; }

/* ===== 知识教学 ===== */
.knowledge-section { position: relative; z-index: 1; padding: 60px 24px 20px; max-width: 1200px; margin: 0 auto; }
.knowledge-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(280px, 1fr)); gap: 16px; }
.knowledge-card {
  text-align: left; padding: 20px; border-radius: 14px; border: 1px solid var(--border);
  background: var(--glass-bg); cursor: pointer; transition: all 0.2s; display: flex; flex-direction: column; gap: 8px;
}
.knowledge-card:hover { border-color: var(--accent); transform: translateY(-3px); box-shadow: 0 12px 30px color-mix(in srgb, var(--accent) 15%, transparent); }
.knowledge-cat { font-size: 11px; font-weight: 700; color: var(--accent); background: var(--accent-light); padding: 2px 10px; border-radius: 100px; width: fit-content; }
.knowledge-title { font-size: 16px; font-weight: 700; color: var(--text-primary); margin: 2px 0 0; }
.knowledge-summary { font-size: 13px; color: var(--text-secondary); line-height: 1.6; display: -webkit-box; -webkit-line-clamp: 3; -webkit-box-orient: vertical; overflow: hidden; }
.knowledge-more { font-size: 12px; color: var(--accent); font-weight: 700; margin-top: 2px; }
.knowledge-detail-body { margin: 12px 0 16px; font-size: 14px; line-height: 1.8; color: var(--text-secondary); max-height: 55vh; overflow-y: auto; word-break: break-word; }
.knowledge-detail-body :deep(img) { max-width: 100%; border-radius: 8px; margin: 8px 0; }
.knowledge-detail-body :deep(h3) { font-size: 16px; color: var(--text-primary); margin: 14px 0 8px; }
.knowledge-detail-body :deep(a) { color: var(--accent); text-decoration: underline; }
.knowledge-detail-body :deep(ul), .knowledge-detail-body :deep(ol) { padding-left: 22px; margin: 8px 0; }

</style>
