🍈 Melonday — 瓜类百科

Melonday（瓜田小园）是一个瓜类品种百科全平台，提供冬瓜、南瓜、甜瓜、西瓜、黄瓜五大类共 84 个品种的详细信息与图片展示，支持多端访问。

技术栈

| 层级 | 技术 |
|------|------|
| 后端框架 | Spring Boot 3.2.0 / Java 17 |
| ORM | MyBatis-Plus 3.5.5 |
| 安全认证 | Spring Security + JWT（jjwt 0.12.5） |
| 数据库 | MySQL |
| API 文档 | Knife4j 4.4.0（OpenAPI 3） |
| 工具库 | Hutool 5.8.25、Lombok |
| 前端框架 | Vue 3 + TypeScript |
| 构建工具 | Vite |
| UI 组件库 | Element Plus |

功能特性

- 瓜类品种浏览：覆盖冬瓜、南瓜、甜瓜、西瓜、黄瓜五大类，共 84 个品种
- 品种详情查看：每个品种包含高清图片、甜度评分等详细属性
- 后台管理：支持管理员登录，对品种数据进行增删改查
- 用户认证：基于 JWT 的注册 / 登录鉴权体系
- 多端支持：提供 Windows 桌面端、Android 移动端及 Web 网页版

 访问地址

| 端 | 地址 |
|----|------|
| Web 网页版 | [http://121.43.81.57/](http://121.43.81.57/) |
| 下载中心（Windows / Android） | [http://121.43.81.57/melon-download/melon-download.html](http://121.43.81.57/melon-download/melon-download.html) |

 项目结构

```
melonday/
├── src/main/java/com/example/melony/melonday/
│   ├── MelondayApplication.java           应用入口
│   ├── common/                             通用组件（全局异常处理、统一返回）
│   ├── config/                             配置类（CORS、Security、MyBatis-Plus、WebMVC）
│   ├── controller/                         控制器层
│   │   ├── AdminController.java            管理后台接口
│   │   ├── AuthController.java             注册 / 登录
│   │   ├── CategoryController.java         分类接口
│   │   ├── FileUploadController.java       文件上传
│   │   └── MelonController.java            瓜类品种接口
│   ├── dto/                                数据传输对象
│   ├── entity/                             实体类（User、Melon、Category）
│   ├── mapper/                             MyBatis-Plus Mapper
│   ├── security/                           JWT 过滤器与工具类
│   ├── service/                            业务逻辑层
│   └── vo/                                 视图对象
├── src/main/resources/
│   ├── melonday.sql                        数据库初始化脚本
│   └── UI/                                 前端源码（Vue 3 + Vite）
│       ├── src/
│       │   ├── pages/                      页面组件
│       │   │   ├── Home.vue                首页
│       │   │   ├── MelonList.vue           品种列表
│       │   │   ├── MelonDetail.vue         品种详情
│       │   │   ├── Login.vue               登录页
│       │   │   ├── Admin.vue               管理后台
│       │   │   ├── Privacy.vue             隐私政策
│       │   │   └── Terms.vue               用户协议
│       │   └── components/                 公共组件
│       └── dist/                           前端构建产物
├── melon-download.html                     下载中心页面
└── pom.xml                                 Maven 配置
```

 快速开始

 环境要求

- JDK 17+
- Maven 3.6+
- MySQL 8.0+
- Node.js 18+（前端开发）
  后端启动

1. 创建数据库并导入初始化脚本：

```bash
mysql -u root -p < src/main/resources/melonday.sql
```

2. 修改 `src/main/resources/application.yml`（或 `.properties`）中的数据库连接信息。

3. 启动后端服务：

```bash
mvnw spring-boot:run
```

应用默认启动后可访问 [http://localhost:8080](http://localhost:8080)。

 前端开发

```bash
cd src/main/resources/UI
npm install
npm run dev
```

构建产物：

```bash
npm run build
```

 数据概览

| 分类 | 品种数量 |
|------|----------|
| 冬瓜 | 8 |
| 南瓜 | 14 |
| 甜瓜 | 18 |
| 西瓜 | 26 |
| 黄瓜 | 18 |
| 合计 | 84 |