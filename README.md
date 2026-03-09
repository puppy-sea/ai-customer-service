# AI智能客服管理系统

基于 Spring Boot + Vue3 + AI 的智能客服管理系统，提供从知识库维护、会话管理到数据看板的完整客服后台能力，适用于电商客服场景 Demo 与中小项目快速落地。

## 项目简介

本项目由前后端两个子工程组成：

- `backend`：Spring Boot 3 后端服务，提供认证、知识库、会话、聊天、统计等 REST API
- `frontend`：Vue3 管理端，提供登录、控制台、知识库管理、对话记录、AI设置等页面

系统内置基于知识库关键词匹配的 AI 自动回复逻辑：命中知识库时自动回答，未命中时返回转人工提示。

## 功能列表

- 用户登录与 JWT 鉴权
- 控制台布局（侧边菜单 + 顶部用户栏 + 内容区）
- Dashboard 数据看板
- 今日对话数、AI回复数、人工回复数、满意度统计卡片
- 近7天对话趋势折线图（ECharts）
- AI回复/人工回复占比饼图（ECharts）
- 知识库管理
- 问答列表展示
- 关键词搜索
- 新增、编辑、删除（CRUD）
- 对话记录管理
- 会话列表查看
- 会话详情查看（聊天气泡区分 visitor/ai/human）
- AI设置（本地存储）
- 自动回复开关
- 回复风格设置（专业/友好/简洁）
- 欢迎语配置
- 全局异常处理与统一返回结构 `Result<T>`
- 初始化数据库脚本与演示数据脚本

## 技术栈

### 后端

- Java 17
- Spring Boot 3.2.x
- MyBatis Plus
- MySQL 8
- Lombok
- JWT（jjwt）
- Maven

### 前端

- Vue 3
- Vite
- Vue Router
- Axios
- Element Plus
- ECharts
- JavaScript（非 TypeScript）

## 项目截图

> 以下为占位符，后续可替换为真实截图。

### 登录页
![登录页截图占位](./docs/images/login-placeholder.png)

### 控制台
![控制台截图占位](./docs/images/dashboard-placeholder.png)

### 知识库管理
![知识库截图占位](./docs/images/knowledge-placeholder.png)

### 对话记录
![对话记录截图占位](./docs/images/conversations-placeholder.png)

### AI设置
![AI设置截图占位](./docs/images/settings-placeholder.png)

## 快速开始

### 1. 环境要求

- JDK 17+
- Maven 3.8+
- Node.js 18+（建议 18/20 LTS）
- MySQL 8+

### 2. 启动数据库

创建数据库：

```bash
mysql -u root -ppassword -e "CREATE DATABASE IF NOT EXISTS ai_cs DEFAULT CHARSET utf8mb4"
```

导入表结构与测试数据：

```bash
cd backend
mysql --default-character-set=utf8mb4 -u root -ppassword ai_cs < src/main/resources/schema.sql
mysql --default-character-set=utf8mb4 -u root -ppassword ai_cs < src/main/resources/data.sql
```

### 3. 启动后端

```bash
cd backend
mvn spring-boot:run
```

默认后端地址：

- `http://localhost:8080`

> 当前示例配置位于 `backend/src/main/resources/application.yml`，默认数据库连接为 `localhost:13306`、`root/password`，如你的环境不同请先修改配置。

### 4. 启动前端

```bash
cd frontend
npm install
npm run dev
```

默认前端地址：

- `http://localhost:5173`

前端已配置代理：

- `/api -> http://localhost:8080`

### 5. 默认测试账号

- 用户名：`admin`
- 密码：`admin123`

## 项目结构

```text
ai-customer-service/
├─ backend/
│  ├─ src/main/java/com/aics/backend/
│  │  ├─ common/              # 统一返回结构
│  │  ├─ config/              # 拦截器与Web配置
│  │  ├─ controller/          # REST接口层
│  │  ├─ dto/                 # 请求/响应DTO
│  │  ├─ entity/              # 实体类
│  │  ├─ exception/           # 全局异常处理
│  │  ├─ mapper/              # MyBatis Plus Mapper
│  │  ├─ service/             # 业务接口与实现
│  │  ├─ util/                # 工具类（JWT等）
│  │  └─ vo/                  # 视图对象
│  ├─ src/main/resources/
│  │  ├─ application.yml      # 应用配置
│  │  ├─ schema.sql           # 建表脚本
│  │  └─ data.sql             # 演示数据
│  └─ pom.xml
├─ frontend/
│  ├─ src/
│  │  ├─ api/                 # Axios接口封装
│  │  ├─ components/          # 公共组件与布局组件
│  │  ├─ router/              # 路由配置
│  │  ├─ styles/              # 全局样式
│  │  ├─ utils/               # 鉴权/文本工具
│  │  ├─ views/               # 页面视图
│  │  ├─ App.vue
│  │  └─ main.js
│  ├─ vite.config.js
│  └─ package.json
└─ README.md
```

## License

仅用于学习与演示，可按需补充正式 License（如 MIT）。
