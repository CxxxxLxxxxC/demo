# 汽车租赁系统 Car Rental System

基于 Vue 3 + Spring Boot + MySQL 的前后端分离汽车租赁网站。

## 技术栈

- **前端**: Vue 3 + Vite + Element Plus + Pinia + Vue Router + Axios
- **后端**: Spring Boot 3 + Spring Security + JWT + MyBatis-Plus + MySQL

## 项目结构

```
demo/
├── car-rental-backend/     # 后端 Spring Boot
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/carrental/
│   │   │   │   ├── config/      # 配置
│   │   │   │   ├── controller/  # 控制器
│   │   │   │   ├── dto/         # 数据传输对象
│   │   │   │   ├── entity/      # 实体类
│   │   │   │   ├── mapper/      # MyBatis Mapper
│   │   │   │   ├── service/     # 业务逻辑
│   │   │   │   ├── security/    # 安全配置
│   │   │   │   └── util/        # 工具类
│   │   │   └── resources/
│   │   │       ├── application.yml
│   │   │       └── db/schema.sql
│   │   └── pom.xml
│
└── car-rental-frontend/    # 前端 Vue 3
    ├── src/
    │   ├── api/            # API 接口
    │   ├── layouts/        # 布局组件
    │   ├── router/         # 路由
    │   ├── stores/         # Pinia 状态
    │   └── views/          # 页面
    ├── package.json
    └── vite.config.js
```

## 启动步骤

### 第一步：环境准备

确保已安装：

- **JDK 17+**
- **Node.js 18+**
- **MySQL 8+**
- **Maven**（用于启动后端）

### 第二步：创建数据库并导入表结构

**方式一（推荐）**：用 Navicat、MySQL Workbench 等工具  
1. 打开 `car-rental-backend\src\main\resources\db\schema.sql`  
2. 复制全部 SQL，在 MySQL 中执行  

**方式二**：命令行（需先进入项目目录）

```bash
# 进入项目目录（根据你的实际路径调整）
cd C:\Users\Administrator\Desktop\demo

# 执行建表脚本（输入 MySQL 密码后回车）
mysql -u root -p < car-rental-backend\src\main\resources\db\schema.sql
```

> Windows 下若提示「系统找不到指定的路径」，请改用方式一，或确认当前目录为 `demo` 文件夹。

> 脚本会创建数据库 `car_rental` 及所有表。

### 第三步：配置数据库连接

用记事本或其他编辑器打开：

```
car-rental-backend/src/main/resources/application.yml
```

找到 `spring.datasource` 部分，修改为你的 MySQL 配置：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/car_rental?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true
    username: root
    password: 你的MySQL密码
```

### 第四步：启动后端

在终端中执行（**务必先进入 demo 目录**）：

```bash
cd C:\Users\Administrator\Desktop\demo
cd car-rental-backend
mvn spring-boot:run
```

看到 `Started CarRentalApplication` 即表示启动成功。

- 后端地址：http://localhost:8080
- 健康检查：http://localhost:8080/api/health（浏览器访问可验证是否启动成功）
- 登录接口：http://localhost:8080/api/auth/login（需 POST 请求）
- 首次启动会自动创建管理员：**用户名 admin，密码 admin123**

### 第五步：启动前端

新开一个终端，执行：

```bash
cd C:\Users\Administrator\Desktop\demo
cd car-rental-frontend
npm install
npm run dev
```

看到本地地址后，在浏览器访问（一般为 http://localhost:5173）。

前端已配置代理，会将 `/api` 请求转发到后端。

### 第六步：访问系统

- **用户端**：http://localhost:5173
- **管理后台**：登录 admin 账号后，点击导航栏「管理后台」进入

## 功能说明

### 用户端

- 浏览车辆、筛选搜索
- 注册/登录
- 在线预订（选择取还车时间、门店）
- 订单管理（支付、取消）
- 个人中心（资料、收藏、订单历史）

### 管理员端

- 车辆管理（增删改查）
- 订单管理（查看、更新状态）
- 用户管理（查询、禁用/启用）
- 门店管理
- 促销管理（折扣、满减）
- 公告管理
- 数据统计

## API 接口概览

| 模块 | 方法 | 路径 | 说明 |
|------|------|------|------|
| 认证 | POST | /api/auth/login | 登录 |
| 认证 | POST | /api/auth/register | 注册 |
| 车辆 | GET | /api/cars | 分页列表 |
| 车辆 | GET | /api/cars/:id | 详情 |
| 门店 | GET | /api/stores | 列表 |
| 订单 | POST | /api/orders | 创建订单 |
| 订单 | GET | /api/orders/my | 我的订单 |
| 订单 | POST | /api/orders/:id/pay | 模拟支付 |
| 用户 | GET | /api/users/me | 当前用户 |
| 收藏 | GET/POST/DELETE | /api/favorites | 收藏操作 |
| 管理 | * | /api/admin/* | 需 ADMIN 角色 |

## 开发说明

- 后端采用 RESTful 风格，统一返回 `{ code, message, data }`
- 前端请求拦截器自动附加 JWT Token
- 401 时自动跳转登录页
- 管理员路由需 `ROLE_ADMIN` 权限
