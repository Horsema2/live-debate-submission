#!/bin/bash

# 部署Live项目到阿里云服务器
# 使用方法: ./deploy-to-server.sh

echo "=========================================="
echo "🚀 开始部署Live直播辩论项目"
echo "=========================================="

# 服务器配置
SERVER_HOST="47.97.119.232"
SERVER_USER="root"
SERVER_PORT="22"
HTTP_PORT="8080"
DEPLOY_PATH="/opt/live-debate"

echo "📦 步骤1: 打包项目文件..."

# 创建部署包
tar --exclude='node_modules' \
    --exclude='.git' \
    --exclude='.claude' \
    --exclude='unpackage' \
    --exclude='data.backup.disabled' \
    --exclude='logs' \
    --exclude='*.log' \
    -czf live-deploy.tar.gz \
    server.js \
    package.json \
    package-lock.json \
    config/ \
    admin/ \
    data/ \
    static/ \
    pages/ \
    components/ \
    utils/ \
    App.vue \
    main.js \
    pages.json \
    manifest.json \
    uni.scss

echo "✅ 打包完成: live-deploy.tar.gz"
echo ""
echo "📤 步骤2: 上传到服务器..."
echo "请输入服务器密码:"

scp -P ${SERVER_PORT} live-deploy.tar.gz ${SERVER_USER}@${SERVER_HOST}:/tmp/

if [ $? -ne 0 ]; then
    echo "❌ 上传失败，请检查网络和密码"
    exit 1
fi

echo "✅ 上传成功"
echo ""
echo "🔧 步骤3: 在服务器上部署..."
echo "请再次输入服务器密码:"

ssh -p ${SERVER_PORT} ${SERVER_USER}@${SERVER_HOST} << 'ENDSSH'
echo "创建部署目录..."
mkdir -p /opt/live-debate
cd /opt/live-debate

echo "解压文件..."
tar -xzf /tmp/live-deploy.tar.gz

echo "检查Node.js..."
if ! command -v node &> /dev/null; then
    echo "❌ Node.js未安装，请先安装Node.js"
    exit 1
fi

echo "安装依赖..."
npm install --production

echo "检查PM2..."
if ! command -v pm2 &> /dev/null; then
    echo "安装PM2..."
    npm install -g pm2
fi

echo "停止旧服务..."
pm2 stop live-debate 2>/dev/null || true
pm2 delete live-debate 2>/dev/null || true

echo "启动服务..."
pm2 start server.js --name live-debate

echo "保存PM2配置..."
pm2 save
pm2 startup

echo "✅ 部署完成！"
ENDSSH

echo ""
echo "=========================================="
echo "✅ 部署成功！"
echo "=========================================="
echo "访问地址: http://47.97.119.232:8080"
echo ""
echo "常用命令（SSH登录后执行）:"
echo "  查看服务状态: pm2 list"
echo "  查看日志: pm2 logs live-debate"
echo "  重启服务: pm2 restart live-debate"
echo "=========================================="
