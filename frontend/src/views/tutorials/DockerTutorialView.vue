<template>
  <main class="tutorial-page">
      <div class="bg-orbs">
        <div class="orb orb-1" />
        <div class="orb orb-2" />
        <div class="orb orb-3" />
      </div>

      <header class="tutorial-header glass">
        <RouterLink to="/" class="back-link">
          <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M19 12H5M12 19l-7-7 7-7"/></svg>
          返回导航
        </RouterLink>
        <div class="header-center">
          <div class="header-icon">🐳</div>
          <div class="header-info">
            <h1>Docker 小白实战教程</h1>
            <p>基于 Rocky Linux 的容器化部署实战</p>
          </div>
        </div>
        <button class="theme-btn" @click="toggleTheme" :title="themeLabel">
          <svg v-if="themeIcon === 'sun'" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="5"/><path d="M12 1v2M12 21v2M4.22 4.22l1.42 1.42M18.36 18.36l1.42 1.42M1 12h2M21 12h2M4.22 19.78l1.42-1.42M18.36 5.64l1.42-1.42"/></svg>
          <svg v-else width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 12.79A9 9 0 1 1 11.21 3 7 7 0 0 0 21 12.79z"/></svg>
        </button>
      </header>

    <section class="tutorial-content">
      <div class="step-header">
        <h2>Docker 部署步骤</h2>
        <p>按顺序执行以下 9 步，完成完整的容器化部署</p>
      </div>

      <div class="step-progress-bar">
        <div class="step-dot" v-for="i in 9" :key="i" :class="{ done: i <= activeStep + 1, current: i === activeStep + 1 }" @click="activeStep = i - 1">
          <span>{{ i }}</span>
        </div>
      </div>

      <div class="step-nav">
        <button class="btn-secondary btn-sm" :disabled="activeStep <= 0" @click="activeStep--">
          <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M19 12H5M12 19l-7-7 7-7"/></svg>
          上一步
        </button>
        <span class="step-indicator">步骤 {{ activeStep + 1 }} / 9</span>
        <button class="btn-primary btn-sm" :disabled="activeStep >= 8" @click="activeStep++">
          下一步
          <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M5 12h14M12 5l7 7-7 7"/></svg>
        </button>
      </div>

      <div class="step-card glass glow-card" v-if="activeStep === 0">
        <h3><span class="step-num">01</span> 安装 Docker</h3>
        <p>Rocky Linux 默认没有 Docker，第一次使用需要先安装并启动服务：</p>
        <div class="code-block"><code># 添加 Docker 官方仓库并安装<br>sudo dnf install -y dnf-plugins-core<br>sudo dnf config-manager --add-repo https://download.docker.com/linux/centos/docker-ce.repo<br>sudo dnf install -y docker-ce docker-ce-cli containerd.io<br># 设置开机自启并立即启动<br>sudo systemctl enable --now docker<br># 验证是否安装成功<br>docker --version</code></div>
      </div>

      <div class="step-card glass glow-card" v-if="activeStep === 1">
        <h3><span class="step-num">02</span> 停止旧容器</h3>
        <p>如果系统中有旧版 nginx 容器在运行，先停掉：</p>
        <div class="code-block">
          <code>docker stop nginx-test<br># 或者<br>docker rm -f nginx-test</code>
        </div>
      </div>

      <div class="step-card glass glow-card" v-if="activeStep === 2">
        <h3><span class="step-num">03</span> 创建统一目录结构</h3>
        <p>在宿主机创建统一的项目目录：</p>
        <div class="code-block">
          <code>mkdir -p ~/docker-project/{nginx,mysql,redis,java}</code>
        </div>
      </div>

      <div class="step-card glass glow-card" v-if="activeStep === 3">
        <h3><span class="step-num">04</span> 创建 Docker 网络</h3>
        <p>创建名为 <code>app-net</code> 的桥接网络：</p>
        <div class="code-block"><code>docker network create app-net</code></div>
      </div>

      <div class="step-card glass glow-card" v-if="activeStep === 4">
        <h3><span class="step-num">05</span> 启动 MySQL 8.0</h3>
        <div class="code-block"><code>docker run -d --name mysql8 \<br>&nbsp;&nbsp;--network app-net \<br>&nbsp;&nbsp;-e MYSQL_ROOT_PASSWORD=root123 \<br>&nbsp;&nbsp;-v ~/docker-project/mysql:/var/lib/mysql \<br>&nbsp;&nbsp;-p 3306:3306 \<br>&nbsp;&nbsp;mysql:8.0</code></div>
        <p>参数说明：<code>-d</code> 后台运行、<code>--name</code> 容器名、<code>--network</code> 指定网络、<code>-e</code> 环境变量、<code>-v</code> 主机目录:容器目录、<code>-p</code> 主机端口:容器端口、<code>-w</code> 工作目录。</p>
      </div>

      <div class="step-card glass glow-card" v-if="activeStep === 5">
        <h3><span class="step-num">06</span> 启动 Redis 7</h3>
        <div class="code-block"><code>docker run -d --name redis7 \<br>&nbsp;&nbsp;--network app-net \<br>&nbsp;&nbsp;-p 6379:6379 \<br>&nbsp;&nbsp;redis:7</code></div>
      </div>

      <div class="step-card glass glow-card" v-if="activeStep === 6">
        <h3><span class="step-num">07</span> 启动 Nginx</h3>
        <div class="code-block"><code>docker run -d --name nginx-web \<br>&nbsp;&nbsp;--network app-net \<br>&nbsp;&nbsp;-p 80:80 \<br>&nbsp;&nbsp;-v ~/docker-project/nginx:/usr/share/nginx/html \<br>&nbsp;&nbsp;nginx:alpine</code></div>
      </div>

      <div class="step-card glass glow-card" v-if="activeStep === 7">
        <h3><span class="step-num">08</span> 启动 Java (JDK 17)</h3>
        <p>使用 JDK 17 镜像运行 Java 应用：</p>
        <div class="code-block"><code>docker run -d --name java-app \<br>&nbsp;&nbsp;--network app-net \<br>&nbsp;&nbsp;-v ~/docker-project/java:/app \<br>&nbsp;&nbsp;-w /app \<br>&nbsp;&nbsp;eclipse-temurin:17-jdk \<br>&nbsp;&nbsp;java -jar myapp.jar</code></div>
        <p>注意：<code>myapp.jar</code> 只是占位示例，需替换成你自己的 jar 包并放进 <code>~/docker-project/java</code> 目录。若该目录下没有 jar，容器会启动后立即退出、用 <code>docker ps</code> 就看不到它——这是正常现象，放入真实 jar 后才会持续运行。</p>
      </div>

      <div class="step-card glass glow-card" v-if="activeStep === 8">
        <h3><span class="step-num">09</span> 验证连通性</h3>
        <p>用各服务自带的客户端验证 MySQL 和 Redis 是否正常（无需进入 Java 容器）：</p>
        <div class="code-block"><code># 测试 MySQL：连上 mysql8 容器执行一条查询<br>docker exec -it mysql8 mysql -uroot -proot123 -e "SELECT 1;"<br># 测试 Redis：redis-cli ping 应返回 PONG<br>docker exec -it redis7 redis-cli ping</code></div>
        <p>提示：Java 用的 slim / alpine 基础镜像默认不含 <code>ping</code>、<code>telnet</code>（甚至没有 <code>bash</code>），直接 <code>docker exec</code> 进去执行会报 command not found；用上面各容器自带的客户端来验证更可靠。如需在容器内测端口，可先 <code>apt-get update &amp;&amp; apt-get install -y iputils-ping telnet</code> 或改用 <code>nc</code>。</p>
        <div class="terminal-preview" style="margin-top:12px"><div class="tp-header">终端 - Docker 容器状态</div><div class="tp-body"><div class="tp-line"><span class="tp-prompt">$</span> docker ps</div><div class="tp-line dim">CONTAINER ID   IMAGE          STATUS         PORTS                  NAMES</div><div class="tp-line dim">a1b2c3d4e5f6   mysql:8.0      Up 2 minutes   3306/tcp               mysql8</div><div class="tp-line dim">b2c3d4e5f6a7   redis:7        Up 2 minutes   6379/tcp               redis7</div><div class="tp-line dim">c3d4e5f6a7b8   nginx:alpine   Up 1 minute    0.0.0.0:80->80/tcp    nginx-web</div><div class="tp-line dim">d4e5f6a7b8c9   eclipse-temurin:17-jdk   Up 30 seconds          java-app</div><div class="tp-line answer">✓ mysql8 / redis7 / nginx-web 正常运行；java-app 需放入你自己的 jar 才会保持 Up</div></div></div>
        <div class="error-box" style="margin-top:12px"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="15" y1="9" x2="9" y2="15"/><line x1="9" y1="9" x2="15" y2="15"/></svg><span><strong>常见问题</strong>：如果容器启动后立即退出，检查日志 <code>docker logs 容器名</code>。端口被占用时修改 <code>-p</code> 参数的宿主端口。</span></div>
        <div class="solution-box"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"/><polyline points="22 4 12 14.01 9 11.01"/></svg><span><strong>解决方案</strong>：使用 <code>docker logs -f 容器名</code> 实时查看日志。端口冲突时用 <code>ss -tulnp | grep :80</code> 查找占用进程。</span></div>
      </div>

      <div class="bonus-card glass">
        <div class="bonus-header">
          <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="#f59e0b" stroke-width="2"><path d="M10.29 3.86L1.82 18a2 2 0 0 0 1.71 3h16.94a2 2 0 0 0 1.71-3L13.71 3.86a2 2 0 0 0-3.42 0zM12 9v4M12 17h.01"/></svg>
          <span>Docker 镜像加速配置（国内）</span>
        </div>
        <p>编辑 <code>/etc/docker/daemon.json</code>：</p>
        <div class="code-block"><code>{<br>&nbsp;&nbsp;"registry-mirrors": [<br>&nbsp;&nbsp;&nbsp;&nbsp;"https://docker.nju.edu.cn",<br>&nbsp;&nbsp;&nbsp;&nbsp;"https://docker.mirrors.sjtug.sjtu.edu.cn",<br>&nbsp;&nbsp;&nbsp;&nbsp;"https://hub.rat.dev"<br>&nbsp;&nbsp;]<br>}</code></div>
        <p>改完 <code>daemon.json</code> 后必须重启 Docker 才会生效：<code>sudo systemctl restart docker</code>。</p>
        <p>注意：部分公共镜像源可能已失效或限流，以实际可用为准；若全部无法拉取，可改用你所在云厂商提供的私有加速地址。</p>
      </div>
    </section>
  </main>
</template>

<script setup lang="ts">
import { computed, ref } from 'vue'
import { useTheme } from '../../composables/useTheme'
import { useCodeCopy } from '../../composables/useCodeCopy'

const theme = useTheme()
useCodeCopy()
const toggleTheme = theme.toggle
const themeIcon = computed(() => theme.current.value === 'dark' ? 'sun' : 'moon')
const themeLabel = computed(() => theme.current.value === 'dark' ? '切换日间模式' : '切换暗黑模式')

const activeStep = ref(0)
</script>

<style scoped>
/* 使用共享样式，仅保留页面特有样式 */
.step-progress-bar { display: flex; justify-content: center; gap: 4px; margin-bottom: 28px; }
.step-dot { width: 36px; height: 36px; border-radius: 50%; display: grid; place-items: center; background: var(--glass-bg); border: 1px solid var(--border); color: var(--text-muted); font-size: 13px; font-weight: 700; cursor: pointer; transition: all 0.3s; }
.step-dot.done { background: var(--accent-light); border-color: var(--accent); color: var(--accent); }
.step-dot.current { background: var(--accent-gradient); border-color: transparent; color: #fff; box-shadow: 0 0 16px color-mix(in srgb, var(--accent) 30%, transparent); }

.step-nav { display: flex; align-items: center; justify-content: center; gap: 16px; margin-bottom: 28px; }
.step-indicator { color: var(--text-muted); font-size: 14px; font-weight: 600; }
.step-card { padding: 28px; border-radius: 16px; margin-bottom: 16px; }
.step-card h3 { display: flex; align-items: center; gap: 12px; margin: 0 0 12px; font-size: 20px; color: var(--text-primary); }
.step-num { font-size: 13px; font-weight: 700; color: var(--accent); background: var(--accent-light); padding: 4px 10px; border-radius: 8px; }
.step-card p { color: var(--text-secondary); margin: 0 0 16px; line-height: 1.7; }

.bonus-card { margin-top: 40px; padding: 24px; border-radius: 16px; border-color: color-mix(in srgb, #f59e0b 30%, transparent); }
.bonus-header { display: flex; align-items: center; gap: 10px; font-weight: 700; font-size: 16px; color: var(--text-primary); margin-bottom: 12px; }
.bonus-card p { color: var(--text-secondary); margin: 0 0 12px; }

.btn-primary, .btn-secondary {
  display: inline-flex; align-items: center; gap: 6px; padding: 8px 20px; border: 0; border-radius: 10px;
  font-size: 14px; font-weight: 600; cursor: pointer; transition: all 0.3s;
}
.btn-primary { background: var(--accent-gradient); color: #fff; }
.btn-primary:hover:not(:disabled) { transform: translateY(-1px); box-shadow: 0 4px 20px color-mix(in srgb, var(--accent) 30%, transparent); }
.btn-primary:disabled { opacity: 0.4; cursor: not-allowed; }
.btn-secondary { background: var(--glass-bg); border: 1px solid var(--border); color: var(--text-secondary); }
.btn-secondary:hover:not(:disabled) { border-color: var(--accent); color: var(--accent); }
.btn-secondary:disabled { opacity: 0.4; cursor: not-allowed; }

@media (max-width: 640px) {
  .step-progress-bar { gap: 2px; }
  .step-dot { width: 30px; height: 30px; font-size: 12px; }
  .step-card { padding: 20px; }
}
</style>
