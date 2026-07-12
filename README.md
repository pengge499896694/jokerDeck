# JokerDeck

by jokerPeng — AI 模型工坊 · Docker 实战 · OpenCode 教程 · Codex 学习路径

## 技术栈

- **前端**: Vue 3 + TypeScript + Element Plus + Pinia + Vue Router
- **后端**: Spring Boot 3 + Java 17 + MyBatis + MySQL
- **构建**: Vite 6 (前端) / Maven (后端)

## 快速开始

### 后端

```bash
cd backend
mvn spring-boot:run
```

后端默认运行在 `http://localhost:8080`

### 前端

```bash
cd frontend
npm install
npm run dev
```

前端默认运行在 `http://localhost:5173`

## 会员体系

| 等级 | 时长 | 说明 |
|------|------|------|
| 体验会员 | 7 天 | 适合新用户试用 |
| 月度会员 | 31 天 | 解锁全部教程与工具 |
| 年度会员 | 365 天 | 适合团队长期使用 |

## 功能模块

- 工具导航：AI 模型工坊、DevOps 工具、开发教程 分类导航
- 会员系统：兑换码开通、等级成长、权益管理
- 后台管理：用户管理、角色权限、会员配置、兑换码管理
- 教程内容：AI 模型工坊、Docker 实战、OpenCode CLI 教程、Codex 教程

---

## Docker 生产部署

### 前置条件

服务器安装 **Docker** 和 **Docker Compose v2**（阿里云 Ubuntu / Rocky Linux 均可）：

```bash
# 安装 Docker
curl -fsSL https://get.docker.com | bash -s docker
sudo systemctl enable --now docker

# 安装 Compose v2（如已装 Docker 24+ 则自带）
sudo apt install docker-compose-plugin   # Ubuntu
# 或 sudo dnf install docker-compose-plugin  # Rocky
```

### 方式一：一键脚本（推荐）

```bash
# 方式一：一键脚本（推荐）

# 从项目根目录运行
cd D:\ai-project

# Windows PowerShell（需绕过执行策略）
powershell -ExecutionPolicy Bypass -File scripts\deploy.ps1

# 或指定服务器 IP 直接上传
powershell -ExecutionPolicy Bypass -File scripts\deploy.ps1 -Server root@<你的服务器IP>
```

```bash
# Linux / macOS
chmod +x scripts/deploy.sh
./scripts/deploy.sh
./scripts/deploy.sh root@<你的服务器IP>   # 直接上传
```

脚本会自动完成：前端构建 → 后端构建 → 打包 → 提示上传命令。

### 方式二：手动构建

```bash
# 1. 构建前端
cd frontend
npm ci
npx vite build

# 2. 构建后端
cd ../backend
./mvnw clean package -DskipTests -q

# 3. 打包上传
cd ..
tar czf jokerdeck-deploy.tar.gz \
  --exclude='.git' --exclude='node_modules' \
  --exclude='backend/target/*.jar.original' \
  --exclude='frontend/dist' \
  .

scp jokerdeck-deploy.tar.gz root@<你的服务器IP>:/opt/
```

### 4. 服务器启动

```bash
ssh root@<你的服务器IP>

cd /opt
tar xzf jokerdeck-deploy.tar.gz

# 一键启动（首次构建镜像较慢）
docker compose up -d --build

# 查看日志
docker compose logs -f
```

### 5. 访问

| 服务 | 地址 | 说明 |
|------|------|------|
| 前端页面 | `http://<服务器IP>` | JokerDeck 首页 |
| 后端 API | `http://<服务器IP>:8080` | RESTful 接口 |

> 阿里云服务器需在**安全组**中放行 80（前端）和 8080（后端 API）端口。

### 环境变量

创建 `.env` 文件自定义配置：

```bash
# /opt/jokerdeck/.env
MYSQL_PASSWORD=你的密码
MYSQL_DATABASE=codexedu
FRONTEND_PORT=80
BACKEND_PORT=8080
```

### 常用命令

```bash
# 启动所有服务
docker compose up -d

# 重新构建并启动（代码更新后）
docker compose up -d --build

# 查看后端日志
docker compose logs -f backend

# 停止所有
docker compose down

# 清理旧镜像
docker image prune -f
```

---

## AI 编程助手安装教程

### Claude Code CLI

#### 1️⃣ 安装 Node.js（已安装可跳过）

确保 Node.js 版本 ≥ 18.0

```bash
# Ubuntu / Debian
curl -fsSL https://deb.nodesource.com/setup_lts.x | sudo bash -
sudo apt-get install -y nodejs
node --version

# macOS
brew install node
node --version
```

#### 2️⃣ 安装 Claude Code

```bash
npm install -g @anthropic-ai/claude-code
claude --version
```

#### 3️⃣ 开始使用

获取 Auth Token（以 `sk-` 开头），然后在项目目录运行：

```bash
cd your-project-folder
export ANTHROPIC_AUTH_TOKEN=sk-...
export ANTHROPIC_BASE_URL=https://anyrouter.top
claude
```

#### 4️⃣ 配置环境变量（推荐）

```bash
echo -e '\n export ANTHROPIC_AUTH_TOKEN=sk-...' >> ~/.bash_profile
echo -e '\n export ANTHROPIC_BASE_URL=https://anyrouter.top' >> ~/.bash_profile
echo -e '\n export ANTHROPIC_AUTH_TOKEN=sk-...' >> ~/.bashrc
echo -e '\n export ANTHROPIC_BASE_URL=https://anyrouter.top' >> ~/.bashrc
echo -e '\n export ANTHROPIC_AUTH_TOKEN=sk-...' >> ~/.zshrc
echo -e '\n export ANTHROPIC_BASE_URL=https://anyrouter.top' >> ~/.zshrc
```

重启终端后直接使用 `claude` 即可。

### OpenAI Codex CLI

#### 1️⃣ 安装 Node.js（同上）

#### 2️⃣ 安装 Codex

```bash
npm i -g @openai/codex
codex --version
```

#### 3️⃣ 配置并开始使用

创建 `~/.codex/config.toml`：

```toml
model = "gpt-5-codex"
model_provider = "anyrouter"
preferred_auth_method = "apikey"

[model_providers.anyrouter]
name = "Any Router"
base_url = "https://anyrouter.top/v1"
wire_api = "responses"
```

创建 `~/.codex/auth.json`：

```json
{
  "OPENAI_API_KEY":"这里换成你申请的 KEY"
}
```

在项目目录下运行 `codex` 即可。
