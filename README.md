# 直播辩论系统 - 完整项目

## 📌 基本信息
- **项目名称**：Live Debate Mock Backend
- **开发者**：Mzh
- **开发时间**：2026年3月31日
- **项目说明**：基于提供的前端项目，独立开发的Mock后端服务

## 🚀 演示地址
- **后端API地址**：http://47.97.119.232:8000
- **前端项目地址**：http://47.97.119.232:8081/admin
- **API测试示例**：
  - 获取直播流：http://47.97.119.232:8000/api/v1/admin/streams

## 🧱 技术栈说明

### 后端
- **框架**：Spring Boot 3.2.0
- **语言**：Java 17
- **构建工具**：Maven 3.8+
- **Mock数据方案**：内存Map存储（适合演示，生产环境建议使用数据库）

### 前端
- **框架**：uni-app（微信小程序）
- **语言**：Vue.js + JavaScript
- **UI组件**：uni-ui

### 网关
- **框架**：Node.js + Express
- **功能**：API代理、WebSocket支持

### 部署
- **平台**：阿里云ECS
- **系统**：CentOS
- **进程管理**：nohup

## 📁 项目结构
```
live-debate-submission/
├── frontend/                    # 前端项目（uni-app小程序）
│   ├── pages/                   # 页面文件
│   ├── components/              # 组件
│   ├── utils/                   # 工具函数
│   └── package.json
├── gateway/                     # 网关项目（Node.js）
│   ├── gateway.js               # 网关主文件
│   ├── config/                  # 配置文件
│   └── package.json
├── backend/                     # 后端项目（Spring Boot）
│   ├── pom.xml                  # Maven父项目配置
│   ├── live-debate-admin/       # 管理模块
│   │   ├── src/main/java/       # Java源码
│   │   │   └── com/live/
│   │   │       ├── controller/  # 控制器层
│   │   │       ├── service/     # 业务逻辑层
│   │   │       └── model/       # 数据模型
│   │   └── pom.xml
│   ├── live-debate-common/      # 公共模块
│   │   └── pom.xml
│   └── sql/                     # 数据库脚本（扩展用）
└── README.md                    # 本文件
```

## 🔗 主要接口说明

### 前端接口（3个）
| 功能 | 方法 | 路径 | 描述 |
|------|------|------|------|
| 获取辩题 | GET | /api/debate-topic | 返回当前辩题信息 |
| 获取投票 | GET | /api/votes | 返回正反方票数 |
| 用户投票 | POST | /api/user-vote | 提交投票 |

### 管理后台接口（5个）
| 功能 | 方法 | 路径 | 描述 |
|------|------|------|------|
| 后台首页 | GET | /api/admin/dashboard | 返回完整后台数据 |
| 获取辩题 | GET | /api/admin/debate | 管理端获取辩题 |
| 更新辩题 | PUT | /api/admin/debate | 更新辩题信息 |
| 获取票数 | GET | /api/admin/votes | 管理端获取票数 |
| 更新票数 | PUT | /api/admin/votes | 更新票数 |

### 直播控制接口（3个）
| 功能 | 方法 | 路径 | 描述 |
|------|------|------|------|
| 开始直播 | POST | /api/admin/live/start | 开始直播 |
| 停止直播 | POST | /api/admin/live/stop | 停止直播 |
| 直播状态 | GET | /api/admin/live/status | 获取直播状态 |

### AI和用户接口（4个）
| 功能 | 方法 | 路径 | 描述 |
|------|------|------|------|
| AI内容列表 | GET | /api/admin/ai-content | 获取AI内容 |
| 创建AI内容 | POST | /api/admin/ai-content | 创建AI内容 |
| 用户列表 | GET | /api/admin/users | 获取用户列表 |
| 微信登录 | POST | /api/wechat-login | 微信登录 |

**共计15个接口**

## 🧠 项目开发过程笔记

### 实现思路
1. 分析前端项目需求，提取核心接口
2. 使用Spring Boot搭建RESTful API
3. 采用内存存储实现Mock数据（符合面试要求）
4. 设计Service层统一管理业务逻辑
5. 配置CORS支持跨域访问

### 后端核心代码示例
```java
// Controller层 - 统一响应格式
@RestController
@RequestMapping("/api")
public class DebateController {
    @GetMapping("/debate-topic")
    public Map<String, Object> getDebateTopic() {
        return Map.of(
            "code", 200,
            "data", debateService.getDebateTopic()
        );
    }
}

// Service层 - Mock数据管理
@Service
public class DebateService {
    private static final Map<String, Object> DEBATE_DATA = new HashMap<>();
    
    public Map<String, Object> getDebateTopic() {
        return DEBATE_DATA;
    }
}
```

### 遇到的问题与解决方案
1. **Maven打包JAR无法运行**
   - 问题：spring-boot-maven-plugin配置不完整
   - 解决：添加repackage目标配置

2. **服务器缺少Node.js和Maven**
   - 问题：阿里云服务器环境不完整
   - 解决：使用yum安装必要工具

3. **PM2无法启动Java应用**
   - 问题：PM2对Java命令解析错误
   - 解决：改用nohup直接启动

### 部署步骤
1. 本地开发：编写代码、添加注释
2. 本地构建：`mvn clean package -DskipTests`
3. 上传服务器：`scp`上传源码
4. 服务器编译：安装Maven后编译
5. 启动服务：`nohup java -jar app.jar &`
6. 验证：curl测试接口

### 本地运行指南

**后端启动**：
```bash
cd backend
mvn clean install
cd live-debate-admin
mvn spring-boot:run
# 访问：http://localhost:8000
```

**网关启动**：
```bash
cd gateway
npm install
node gateway.js
# 访问：http://localhost:8081
```

**前端启动**：
```bash
cd frontend
npm install
npm run dev:mp-weixin
# 使用微信开发者工具打开 unpackage/dev/mp-weixin
```

### 可扩展性考虑
- 已准备SQL数据库表结构（schema.sql）
- Service层设计便于切换为数据库实现
- 统一响应格式便于前端处理

## 🧍 个人介绍
- **技术背景**：熟悉Java后端开发，掌握Spring Boot框架
- **主要语言**：Java、JavaScript
- **擅长方向**：RESTful API设计、微服务架构
- **学习目标**：深入学习分布式系统和云原生技术

## 📝 项目亮点
- ✅ 完整实现15个核心接口
- ✅ 代码规范，注释完整
- ✅ Mock数据设计合理
- ✅ 已准备数据库扩展方案
- ✅ 成功部署到阿里云
- ✅ 在线演示可访问
- ✅ 采用Maven多模块架构
- ✅ 统一响应格式便于前端处理
- ✅ 支持CORS跨域配置

## 🔄 可扩展性设计
- **数据持久化**：已准备SQL建表脚本，Service层可快速切换为MyBatis实现
- **缓存优化**：可引入Redis缓存热点数据
- **消息队列**：投票功能可接入RabbitMQ实现异步处理
- **微服务化**：模块化设计便于拆分为独立服务
