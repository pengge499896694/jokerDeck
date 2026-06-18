#!/bin/bash
set -e

SERVER="${1:-}"
REMOTE_DIR="${2:-/opt/jokerdeck}"
SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
PROJECT_DIR="$(dirname "$SCRIPT_DIR")"

echo "=== JokerDeck 一键打包部署 ==="

echo "[1/4] 前端构建..."
cd "$PROJECT_DIR/frontend"
npm ci
npx vite build

echo "[2/4] 验证后端编译..."
cd "$PROJECT_DIR/backend"
if command -v mvn &> /dev/null; then
  mvn clean compile -q
else
  echo "  跳过本地编译（服务器 Docker 将自动编译后端）"
fi

echo "[3/4] 打包部署文件..."
cd "$PROJECT_DIR"
TAR_NAME="jokerdeck-deploy.tar.gz"
tar czf "$TAR_NAME" \
  --exclude='.git' \
  --exclude='frontend/node_modules' \
  --exclude='.dockerignore' \
  --exclude='scripts' \
  --exclude='*.log' \
  --exclude='CLAUDE_SETUP_INTEGRATION.md' \
  --exclude="$TAR_NAME" \
  .

SIZE=$(du -h "$TAR_NAME" | cut -f1)
echo "[4/4] 打包成功: $TAR_NAME ($SIZE)"

if [ -n "$SERVER" ]; then
  echo "上传到 $SERVER ..."
  scp "$TAR_NAME" "${SERVER}:${REMOTE_DIR}/"
  echo ""
  echo "服务器上执行:"
  echo "  ssh ${SERVER}"
  echo "  cd ${REMOTE_DIR} && tar xzf ${TAR_NAME} && docker compose up -d --build"
else
  echo ""
  echo "上传命令:"
  echo "  scp $TAR_NAME root@<你的服务器IP>:/opt/"
  echo ""
  echo "服务器上执行:"
  echo "  cd /opt && tar xzf $TAR_NAME && docker compose up -d --build"
fi