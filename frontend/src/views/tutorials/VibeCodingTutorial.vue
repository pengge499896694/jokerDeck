<template>
  <main class="tutorial-page">
    <div class="bg-grid" /><div class="bg-orbs"><div class="orb orb-1" /><div class="orb orb-2" /><div class="orb orb-3" /></div>
    <header class="tutorial-header glass">
      <RouterLink to="/" class="back-link"><svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M19 12H5M12 19l-7-7 7-7"/></svg>返回导航</RouterLink>
      <div class="header-center"><div class="header-icon">🌊</div><div class="header-info"><h1>Vibe Coding 氛围编程</h1><p>用自然语言写代码 — 2025 柯林斯年度词汇</p></div></div>
      <button class="theme-btn" @click="toggleTheme" :title="themeLabel"><svg v-if="themeIcon==='sun'" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="5"/><path d="M12 1v2M12 21v2M4.22 4.22l1.42 1.42M18.36 18.36l1.42 1.42M1 12h2M21 12h2M4.22 19.78l1.42-1.42M18.36 5.64l1.42-1.42"/></svg><svg v-else width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/></svg></button>
    </header>
    <section class="content">
      <div class="hero-section"><p class="section-label">VIBE CODING 完整指南</p><h2 class="section-title">用自然语言编程的时代</h2><p class="section-desc">从概念理解到实战工作流 — 掌握 2025 年最热门的 AI 编程范式</p><div class="quick-stats"><div><strong>2025</strong><span>柯林斯年度词汇</span></div><div><strong>84%</strong><span>开发者已使用 AI</span></div><div><strong>5-10x</strong><span>原型开发提速</span></div></div></div>
      <div class="sections-list">
        <div v-for="sec in sections" :key="sec.id" class="section-card glass glow-card">
          <div class="section-card-header" @click="toggleSection(sec.id)"><span class="section-icon">{{ sec.icon }}</span><div class="section-title-wrap"><strong class="section-title-text">{{ sec.title }}</strong><span class="section-subtitle">{{ sec.subtitle }}</span></div><svg class="section-chevron" :class="{open:openSections.includes(sec.id)}" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M6 9l6 6 6-6"/></svg></div>
          <div class="section-card-body" v-show="openSections.includes(sec.id)">

            <!-- 1. intro -->
            <div v-if="sec.id==='intro'">
              <p class="body-text"><strong>Vibe Coding（氛围编程）</strong>是一种由 AI 驱动的全新软件开发范式。开发者不再逐行手写代码，而是通过<strong>自然语言</strong>向大语言模型描述需求，由 AI 自动生成可运行的程序代码。</p>
              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>提出者</strong>：Andrej Karpathy（OpenAI 联合创始人、前特斯拉 AI 负责人），2025 年 2 月在社交媒体上首次提出</span>
              </div>
              <div class="code-block" style="margin-top:12px;"><code>"There's a new kind of coding I call vibe coding, where you
fully give in to the vibes, embrace exponentials,
and forget that the code even exists."

— Andrej Karpathy, 2025 年 2 月</code></div>
              <p class="body-text" style="margin-top:12px;">"Vibe" 意为"氛围"或"感觉"，强调一种凭直觉、重体验、轻细节的开发状态——开发者<strong>沉浸于 AI 生成代码的氛围中</strong>，甚至忘记代码本身的存在。</p>
              <p class="body-text">该术语迅速走红，于 2025 年 3 月被《梅里亚姆-韦伯斯特词典》收录，11 月更被<strong>柯林斯词典评为"2025 年度词汇"</strong>。</p>

              <h4 class="sub-h4" style="margin-top:16px;">核心口诀：见 → 说 → 跑</h4>
              <div class="preset-table">
                <div class="preset-row preset-3col header"><span>步骤</span><span>动作</span><span>说明</span></div>
                <div class="preset-row preset-3col"><span>见 (See)</span><span>观察效果</span><span>看 AI 生成的代码运行结果</span></div>
                <div class="preset-row preset-3col"><span>说 (Say)</span><span>描述需求</span><span>用自然语言告诉 AI 想要什么</span></div>
                <div class="preset-row preset-3col"><span>跑 (Run)</span><span>运行验证</span><span>执行代码，看是否满足预期</span></div>
              </div>

              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>范式跃迁</strong>：Software 1.0（人写代码）→ Software 2.0（神经网络权重，由数据/训练自动学习出的程序）→ Software 3.0（用自然语言/提示词编程 LLM，AI 写代码）</span>
              </div>
            </div>

            <!-- 2. concept -->
            <div v-if="sec.id==='concept'">
              <p class="body-text">Vibe Coding 的本质是<strong>"用自然语言编程"</strong>，开发者角色从"代码作者"转变为"需求策划者 + 效果验证者"。</p>

              <h4 class="sub-h4">四大核心特征</h4>
              <div class="preset-table">
                <div class="preset-row preset-3col header"><span>特征</span><span>含义</span><span>传统开发对比</span></div>
                <div class="preset-row preset-3col"><span>自然语言驱动</span><span>用需求描述代替代码编写</span><span>逐行手写逻辑</span></div>
                <div class="preset-row preset-3col"><span>效果导向</span><span>关注"要什么行为"</span><span>关注"用什么语法"</span></div>
                <div class="preset-row preset-3col"><span>迭代对话</span><span>多轮调试、持续优化</span><span>一次性设计、分阶段实现</span></div>
                <div class="preset-row preset-3col"><span>人机分工</span><span>人主导决策，AI 执行实现</span><span>人完成全部工作</span></div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">典型工作流程</h4>
              <div class="steps-list">
                <div class="step-item"><strong>Step 1</strong> — <strong>提出目标</strong>：用自然语言清晰描述想要的功能（如"做一个登录页面，带邮箱验证"）</div>
                <div class="step-item"><strong>Step 2</strong> — <strong>AI 生成代码</strong>：模型输出可执行的代码片段或完整模块</div>
                <div class="step-item"><strong>Step 3</strong> — <strong>运行测试</strong>：将代码放入环境运行，检查是否符合预期</div>
                <div class="step-item"><strong>Step 4</strong> — <strong>反馈迭代</strong>：根据结果修正提示词，要求 AI 修改或优化</div>
                <div class="step-item"><strong>Step 5</strong> — <strong>部署上线</strong>：满意后直接集成或发布</div>
              </div>

              <div class="error-box" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="15" y1="9" x2="9" y2="15"/><line x1="9" y1="9" x2="15" y2="15"/></svg><span><strong>关键认知</strong>：Vibe Coding ≠ 让 AI 替你写代码然后不管了。真正的 Vibe Coding 是"你当产品经理+架构师，AI 当高级开发工程师"。你负责画地图，AI 负责走路。</span></div>
            </div>

            <!-- 3. compare -->
            <div v-if="sec.id==='compare'">
              <p class="body-text">理解 Vibe Coding 与其他编程方式的区别，才能知道何时该用、何时不该用。</p>

              <h4 class="sub-h4">三种编程范式对比</h4>
              <div class="preset-table">
                <div class="preset-row preset-4col header"><span>维度</span><span>传统编程</span><span>AI 辅助编程</span><span>Vibe Coding</span></div>
                <div class="preset-row preset-4col"><span>编码方式</span><span>手写每一行</span><span>AI 补全，人主导审查</span><span>AI 主动生成，人弱审查</span></div>
                <div class="preset-row preset-4col"><span>控制粒度</span><span>精细控制</span><span>人始终理解并掌控代码</span><span>接受"黑箱"，信任 AI 输出</span></div>
                <div class="preset-row preset-4col"><span>开发心态</span><span>深思熟虑→编码→调试</span><span>提效工具，辅助写代码</span><span>快速试错，"跑起来再说"</span></div>
                <div class="preset-row preset-4col"><span>上手门槛</span><span>高（需掌握语法/架构）</span><span>中（需基础编程能力）</span><span>极低（非程序员可用）</span></div>
              </div>

              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>判断标准</strong>：如果你会仔细审查并理解 AI 生成的每行代码，那只是"AI 辅助编程"；只有当你有意弱化对代码细节的掌控、主要靠效果判断时，才属于真正的 Vibe Coding。</span>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">Vibe Coding vs Spec Coding</h4>
              <p class="body-text">2025 年下半年出现了 <strong>Spec Coding（规格式编程）</strong>，作为 Vibe Coding 的工程化补充：</p>
              <div class="preset-table">
                <div class="preset-row preset-3col header"><span>对比项</span><span>Vibe Coding</span><span>Spec Coding</span></div>
                <div class="preset-row preset-3col"><span>定位</span><span>直觉/氛围/草稿式</span><span>规范/蓝图/工程式</span></div>
                <div class="preset-row preset-3col"><span>输入</span><span>模糊自然语言</span><span>结构化 Spec 文档</span></div>
                <div class="preset-row preset-3col"><span>代码可控性</span><span>低，易失控</span><span>高，严格按约束生成</span></div>
                <div class="preset-row preset-3col"><span>适用场景</span><span>原型、探索、创意</span><span>生产、核心功能、团队协作</span></div>
                <div class="preset-row preset-3col"><span>速度</span><span>极快（先跑起来）</span><span>前期慢、后期稳</span></div>
                <div class="preset-row preset-3col"><span>代表工具</span><span>Cursor、Lovable、Replit</span><span>AWS Kiro、GitHub Spec-kit</span></div>
              </div>
              <p class="body-text" style="margin-top:8px;">实际开发中，两者常结合：先用 Vibe 快速验证想法，再用 Spec 固化与工程化。</p>
            </div>

            <!-- 4. tools -->
            <div v-if="sec.id==='tools'">
              <p class="body-text">Vibe Coding 的实现高度依赖工具。以下是 2025-2026 年主流的 Vibe Coding 工具组合：</p>

              <h4 class="sub-h4">核心 AI 编程工具</h4>
              <div class="preset-table">
                <div class="preset-row preset-4col header"><span>工具</span><span>定位</span><span>适合人群</span><span>价格</span></div>
                <div class="preset-row preset-4col"><span>Cursor</span><span>AI 原生 IDE，基于 VS Code</span><span>习惯 IDE 工作流的开发者</span><span>免费 / $20/月</span></div>
                <div class="preset-row preset-4col"><span>Claude Code</span><span>终端 AI 编程助手</span><span>有一定技术基础的开发者</span><span>$20/月</span></div>
                <div class="preset-row preset-4col"><span>Windsurf</span><span>深度上下文理解的 IDE</span><span>大型项目重构</span><span>$15/月</span></div>
                <div class="preset-row preset-4col"><span>Lovable</span><span>网页端，描述直接生成全栈应用</span><span>非技术创始人/产品经理</span><span>免费 / 付费</span></div>
                <div class="preset-row preset-4col"><span>Replit</span><span>云端 IDE，零配置</span><span>教学、黑客松、快速原型</span><span>免费 / $20/月</span></div>
                <div class="preset-row preset-4col"><span>Google AI Studio</span><span>多模态，支持图片转代码</span><span>快速原型</span><span>免费</span></div>
                <div class="preset-row preset-4col"><span>Trae</span><span>新兴 AI IDE</span><span>全栈开发者</span><span>免费 Beta</span></div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">推荐工具组合</h4>
              <div class="tool-compare">
                <div class="tool-item"><strong>入门组合（零代码用户）</strong><span>Lovable + ChatGPT/Claude.ai — 网页端操作，无需安装，从描述直接生成应用</span></div>
                <div class="tool-item"><strong>进阶组合（有技术背景）</strong><span>Claude Code + GitHub + Cursor — 终端深度操作 + IDE 可视化编辑，适合中大型项目</span></div>
                <div class="tool-item"><strong>企业组合（团队协作）</strong><span>Claude Code + Git Worktrees + CI 自动化 — 多分支并行开发，自动化测试与部署</span></div>
              </div>

              <div class="tip-block" style="margin-top:12px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>工具分层策略</strong>：日常编码用 Cursor/Copilot（75%）→ 复杂功能用 Claude/Gemini（20%）→ 卡壳超 15 分钟用 GPT 深度分析（5%）</span>
              </div>
            </div>

            <!-- 5. workflow -->
            <div v-if="sec.id==='workflow'">
              <p class="body-text">这是 Anthropic 官方 Claude Code 最佳实践文档中推荐的核心工作流，也是目前被验证最有效的 Vibe Coding 流程。</p>

              <h4 class="sub-h4">阶段一：探索（Explore）</h4>
              <p class="body-text">用计划模式让 AI 先读代码、不动文件，建立上下文理解：</p>
              <div class="tip-block" style="margin-top:8px;margin-bottom:8px;">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/></svg>
                <span><strong>Plan Mode 是什么</strong>：这是 Claude Code 的内置功能，在 Claude Code 中按 <strong>Shift+Tab</strong> 即可切换进入——AI 只读代码、制定计划，而不修改任何文件。</span>
              </div>
              <div class="code-block"><code>（进入 Plan Mode）
读取 /src/auth 目录，理解我们如何处理用户登录和会话。
同时查看环境变量的配置方式。</code></div>
              <div class="error-box" style="margin-top:8px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="15" y1="9" x2="9" y2="15"/><line x1="9" y1="9" x2="15" y2="15"/></svg><span><strong>跳过这一步是初学者最常犯的错误</strong>。没有上下文，AI 只能凭空猜测，生成的代码往往不符合项目规范。</span></div>

              <h4 class="sub-h4" style="margin-top:16px;">阶段二：规划（Plan）</h4>
              <p class="body-text">让 AI 生成详细的实施计划，明确哪些文件需要改动：</p>
              <div class="code-block"><code>（仍在 Plan Mode）
我想添加 Google OAuth 登录。需要改哪些文件？
会话流程是什么？请生成一个实施计划。</code></div>
              <p class="body-text">对于复杂功能，可以让 AI 主动采访你——这是一个被低估的技巧：</p>
              <div class="code-block"><code>我想构建一个用户仪表盘。
在开始之前，请先问我 5 个问题来明确需求。</code></div>

              <h4 class="sub-h4" style="margin-top:16px;">阶段三：实现（Implement）</h4>
              <p class="body-text"><strong>小步快跑原则</strong>——永远不要试图让 AI 一次性完成整个复杂功能：</p>
              <div class="steps-list">
                <div class="step-item"><strong>任务 1</strong> — 设计数据库 Schema → 验证通过</div>
                <div class="step-item"><strong>任务 2</strong> — 实现用户注册 API → 验证通过</div>
                <div class="step-item"><strong>任务 3</strong> — 编写前端登录页面 → 验证通过</div>
                <div class="step-item"><strong>任务 4</strong> — 联调测试 → 验证通过</div>
              </div>
              <p class="body-text" style="margin-top:8px;">每个任务控制在 100-200 行代码以内，有明确的输入/输出和验收标准。</p>

              <h4 class="sub-h4" style="margin-top:16px;">Edit-Test 短反馈循环</h4>
              <div class="code-block"><code>提出小目标 → AI 实现 → 立即运行测试 → 反馈错误日志
→ AI 修复 → 重复直到通过 → 人工审查 → 提交</code></div>
              <p class="body-text">现代 IDE 已支持 MCP 服务，让 AI 能自动运行代码、抓取日志、分析错误并自我修复。</p>

              <h4 class="sub-h4" style="margin-top:16px;">阶段四：提交（Commit）</h4>
              <p class="body-text">满意后进行最终审查，关注功能完整性、安全性和性能，然后提交代码。</p>
            </div>

            <!-- 6. practices -->
            <div v-if="sec.id==='practices'">
              <h4 class="sub-h4">精准备战：成为优秀的"产品经理"</h4>
              <div class="tip-list">
                <div class="tip-item"><span class="tip-num">1</span><div><strong>编写 PRD（产品需求文档）</strong>：不要上来就说"做一个电商应用"。明确：为谁做、解决什么问题、核心流程是什么。哪怕只有一页纸，也是所有 Prompt 的"导航图"。</div></div>
                <div class="tip-item"><span class="tip-num">2</span><div><strong>选择 AI 友好的技术栈</strong>：TypeScript 是必选项（强类型为 AI 提供清晰的信号边界）；统一框架（跨端选 uni-app 等）；Serverless 优先（从运维中解放）。</div></div>
                <div class="tip-item"><span class="tip-num">3</span><div><strong>搭建基础脚手架</strong>：Git 版本控制、清晰的目录结构、完善的 README（含一键启动命令）、Taskfile/Makefile 标准化常用命令。</div></div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">高效提示词技巧</h4>
              <div class="preset-table">
                <div class="preset-row preset-2col header"><span>技巧</span><span>示例</span></div>
                <div class="preset-row preset-2col"><span>明确具体</span><span>"创建一个 React Hook useDebounce，延迟 300ms，包含 TypeScript 类型"</span></div>
                <div class="preset-row preset-2col"><span>给出约束</span><span>"用 async/await 重构，保留错误处理，不要改变函数签名"</span></div>
                <div class="preset-row preset-2col"><span>提供上下文</span><span>"基于现有的 AuthProvider 组件，添加 Google OAuth 登录方式"</span></div>
                <div class="preset-row preset-2col"><span>分步拆解</span><span>"先实现数据模型，再实现 API，最后写前端页面"</span></div>
                <div class="preset-row preset-2col"><span>要求解释</span><span>"实现后请解释关键设计决策和潜在风险"</span></div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">系统化排故</h4>
              <p class="body-text">当 AI 在一个问题上反复失败时：</p>
              <div class="steps-list">
                <div class="step-item"><strong>Step 1</strong> — <strong>生成 Problem Report</strong>：要求 AI 输出结构化的问题报告（当前状态、完整错误、已尝试方案）</div>
                <div class="step-item"><strong>Step 2</strong> — <strong>Context Reset</strong>：开启新对话窗口，粘贴最新状态和问题报告，让 AI"轻装上阵"</div>
                <div class="step-item"><strong>Step 3</strong> — <strong>人工介入</strong>：超过 3 轮迭代仍无法解决，必须人工深度介入</div>
              </div>
            </div>

            <!-- 7. risks -->
            <div v-if="sec.id==='risks'">
              <p class="body-text">Vibe Coding 虽然强大，但也有明显的风险和局限，了解这些才能安全使用。</p>

              <h4 class="sub-h4">主要风险</h4>
              <div class="preset-table">
                <div class="preset-row preset-2col header"><span>风险</span><span>说明</span></div>
                <div class="preset-row preset-2col"><span>代码质量不稳定</span><span>可能冗余、低效、不符合最佳实践</span></div>
                <div class="preset-row preset-2col"><span>调试困难</span><span>开发者不理解 AI 生成的逻辑，出错后难以修复</span></div>
                <div class="preset-row preset-2col"><span>安全风险</span><span>研究显示 AI 生成代码的安全漏洞概率约为手写代码的数倍</span></div>
                <div class="preset-row preset-2col"><span>技术债务</span><span>长期依赖导致维护成本高（"Vibe Coding 宿醉"）</span></div>
                <div class="preset-row preset-2col"><span>能力退化</span><span>程序员基础编码能力可能弱化</span></div>
                <div class="preset-row preset-2col"><span>代码重复</span><span>研究显示 AI 生成代码的重复量约为传统编程的数倍</span></div>
              </div>

              <div class="error-box" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="15" y1="9" x2="9" y2="15"/><line x1="9" y1="9" x2="15" y2="15"/></svg><span><strong>反直觉的研究结论</strong>：据 METR 2025 研究，有经验的开发者在使用 AI 编程工具后，实际生产效率反而慢了约 19%，尽管他们预期会快约 24%。原因是花了大量时间审查和修复 AI 生成的代码。</span></div>

              <h4 class="sub-h4" style="margin-top:16px;">五大禁忌</h4>
              <div class="tip-list">
                <div class="tip-item"><span class="tip-num">1</span><div><strong>完全信任 AI 输出</strong>：AI 会生成看似正确但含有隐藏 bug 的代码。关键功能必须人工审查。</div></div>
                <div class="tip-item"><span class="tip-num">2</span><div><strong>一次性要求太多</strong>：让 AI 一次实现整个系统，必然失控。拆成小任务，逐步验证。</div></div>
                <div class="tip-item"><span class="tip-num">3</span><div><strong>忽略安全审查</strong>：AI 可能引入 SQL 注入、敏感信息泄露等漏洞。生产代码必须做安全审计。</div></div>
                <div class="tip-item"><span class="tip-num">4</span><div><strong>不写文档和测试</strong>：Vibe Coding 生成的代码本身就难理解，不写文档和测试会让维护变成噩梦。</div></div>
                <div class="tip-item"><span class="tip-num">5</span><div><strong>用于不合适的场景</strong>：金融/医疗等高安全性系统、多人协作的大型代码库不适合纯 Vibe Coding。</div></div>
              </div>

              <h4 class="sub-h4" style="margin-top:16px;">适用场景</h4>
              <div class="preset-table">
                <div class="preset-row preset-2col header"><span>适合 Vibe Coding</span><span>不适合</span></div>
                <div class="preset-row preset-2col"><span>快速原型（MVP）验证</span><span>企业级核心系统</span></div>
                <div class="preset-row preset-2col"><span>个人工具/自动化脚本</span><span>高安全性要求场景</span></div>
                <div class="preset-row preset-2col"><span>前端页面和小工具</span><span>多人协作的大型代码库</span></div>
                <div class="preset-row preset-2col"><span>教育/学习编程</span><span>关键业务逻辑</span></div>
                <div class="preset-row preset-2col"><span>CRUD 应用搭建</span><span>性能关键路径</span></div>
                <div class="preset-row preset-2col"><span>代码重构与优化</span><span>核心算法设计</span></div>
              </div>
            </div>

            <!-- 8. faq -->
            <div v-if="sec.id==='faq'">
              <div v-for="faq in faqs" :key="faq.q" class="faq-item"><strong>{{ faq.q }}</strong><p>{{ faq.a }}</p></div>
            </div>

          </div>
        </div>
      </div>
      <footer class="page-footer"><p>基于业界最佳实践整理 · 2026-06</p><div class="cross-links"><span>相关工具：</span><RouterLink to="/tool/cursor">Cursor</RouterLink><RouterLink to="/tool/copilot">GitHub Copilot</RouterLink><RouterLink to="/tool/claude-setup">Claude Code</RouterLink></div></footer>
    </section>
  </main>
</template>
<script setup lang="ts">
import { computed, ref } from 'vue'
import { useTheme } from '../../composables/useTheme'
import { useCodeCopy } from '../../composables/useCodeCopy'
import { useScrollReveal } from '../../composables/useScrollReveal'
const theme = useTheme()
useCodeCopy()
useScrollReveal('.section-card, .sub-section, .faq-item, .code-block')
const toggleTheme = theme.toggle
const themeIcon = computed(() => theme.current.value === 'dark' ? 'sun' : 'moon')
const themeLabel = computed(() => theme.current.value === 'dark' ? '切换日间模式' : '切换暗黑模式')
const openSections = ref(['intro'])
function toggleSection(id: string) { const i = openSections.value.indexOf(id); if (i >= 0) openSections.value.splice(i, 1); else openSections.value.push(id) }
const sections = [
  { id: 'intro', icon: '🌊', title: '什么是 Vibe Coding', subtitle: '起源 · 核心理念 · 范式跃迁' },
  { id: 'concept', icon: '💡', title: '核心概念与流程', subtitle: '四大特征 · 工作流程 · 人机分工' },
  { id: 'compare', icon: '⚖️', title: '与其他编程方式对比', subtitle: '传统 · AI辅助 · Spec Coding' },
  { id: 'tools', icon: '🛠️', title: '主流工具全览', subtitle: 'Cursor · Claude Code · Lovable · Windsurf' },
  { id: 'workflow', icon: '🔄', title: '完整工作流', subtitle: '探索 → 规划 → 实现 → 提交' },
  { id: 'practices', icon: '🎯', title: '最佳实践', subtitle: '精准备战 · 提示词技巧 · 排故' },
  { id: 'risks', icon: '⚠️', title: '风险与局限', subtitle: '安全 · 质量 · 禁忌 · 适用场景' },
  { id: 'faq', icon: '❓', title: '常见问题', subtitle: '概念 · 工具 · 效率 · 未来' },
]
const faqs = [
  { q: '❓ Vibe Coding 和让 AI 帮写代码有什么区别？', a: '如果你会仔细审查并理解 AI 生成的每行代码，那只是"AI 辅助编程"。Vibe Coding 的核心特征是：你有意弱化对代码细节的掌控，主要靠运行效果来判断好坏，甚至不深入理解每行代码的含义。' },
  { q: '❓ Vibe Coding 适合生产环境吗？', a: '纯 Vibe Coding 不适合生产环境核心系统。但可以"Vibe + Spec"结合：先用 Vibe 快速验证原型，再用 Spec Coding 固化规范、补充测试后上线。关键功能必须人工审查。' },
  { q: '❓ 非程序员真的能用 Vibe Coding 开发应用吗？', a: '可以。Lovable、Replit 等工具专为非技术用户设计，用自然语言描述就能生成全栈应用。但复杂功能仍需一定技术理解，建议从简单项目开始。' },
  { q: '❓ Vibe Coding 会让程序员失业吗？', a: '不会，但会改变程序员的角色。从"代码编写者"转变为"需求策划者 + 架构师 + 质量审核者"。核心能力从"记住语法"转向"系统设计 + 问题分解 + AI 协作"。' },
  { q: '❓ AI 生成代码的安全风险有多大？', a: '研究显示 AI 生成代码的安全漏洞概率约为手写代码的数倍。常见问题包括 SQL 注入、敏感信息泄露、不安全的依赖。生产代码必须做安全审计，不能盲目信任 AI 输出。' },
  { q: '❓ 为什么有经验的开发者用 AI 反而变慢了？', a: '据 METR 2025 研究，有经验开发者使用 AI 编程工具后实际效率反而慢了约 19%，尽管预期会快约 24%。原因是大量时间花在审查和修复 AI 生成的代码上。对于熟悉的技术栈，直接写可能更快。' },
  { q: '❓ 初学者应该从哪个工具开始？', a: '零代码基础推荐 Lovable + ChatGPT；有编程基础推荐 Cursor（基于 VS Code，迁移成本低）；喜欢终端操作推荐 Claude Code。关键是选一个深入使用，不要频繁切换。' },
  { q: '❓ Vibe Coding 的未来会怎样？', a: '趋势是 Vibe Coding 与 Spec Coding 融合：创意阶段用 Vibe 快速探索，工程化阶段用 Spec 确保质量。AI 能力持续提升，但人类在需求定义、架构决策和质量把控上的角色不可替代。' },
]
</script>
<style scoped>
/* 使用共享样式 */
</style>
