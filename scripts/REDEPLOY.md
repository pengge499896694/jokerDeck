# JokerDeck 一键热部署指南

## 前置条件（只需做一次）

### 1. 配置 SSH 免密码登录

```powershell
# 本地生成密钥（如果有 ~/.ssh/id_rsa 则跳过）
ssh-keygen -t rsa -b 4096 -f "$env:USERPROFILE\.ssh\id_rsa" -N ""

# 复制公钥到服务器（会提示一次密码）
ssh-copy-id root@123.56.108.167
```

之后 `scp` 和 `ssh` 就不用再输密码了。

### 2. 安装 sshpass（可选，用于密码模式）

```powershell
# 用 winget 安装
winget install esnet.sshpass
```

---

## 一键热部署

代码改完后，在项目根目录运行：

### 免密模式（推荐）

```powershell
cd D:\ai-project
powershell -ExecutionPolicy Bypass -File scripts\deploy.ps1 -Server root@123.56.108.167 -Auto
```

### 密码模式

```powershell
powershell -ExecutionPolicy Bypass -File scripts\deploy.ps1 -Server root@123.56.108.167 -Auto -Password 你的服务器密码
```

它会自动完成：

```
[自动] 构建前端
[自动] 打包
[自动] 上传到服务器
[自动] SSH 登录服务器
[自动] 解压 tar.gz
[自动] docker compose up -d --build
[完成] 部署成功！
```

---

## 手动热部署

如果不想配 SSH 免密，也可以分开操作：

```powershell
# 1. 构建并打包
powershell -ExecutionPolicy Bypass -File scripts\deploy.ps1 -Server root@123.56.108.167

# 2. SSH 登录执行
ssh root@123.56.108.167
cd /opt/jokerdeck
tar xzf jokerdeck-deploy.tar.gz
docker compose up -d --build
```

---

## 只构建不部署

```powershell
powershell -ExecutionPolicy Bypass -File scripts\deploy.ps1
```

只生成 `jokerdeck-deploy.tar.gz`，不上传不部署。
