# 校园共享经济平台 - 后端系统

> 基于 Spring Boot 3 的校园共享经济平台后端API系统

## 🚀 快速开始

### 环境要求
- JDK 17+
- Maven 3.6+
- MySQL 8.0+

### 启动步骤

1. **创建数据库**
```sql
CREATE DATABASE campus_share CHARACTER SET utf8mb4;
SOURCE src/main/resources/sql/schema.sql;
SOURCE src/main/resources/sql/init_data.sql;
```

2. **修改配置**
```yaml
# application.yml
spring.datasource.password: 你的MySQL密码
```

3. **启动项目**
```bash
mvn spring-boot:run
```

4. **访问地址**
```
http://localhost:8013
```

## 📚 文档

详细文档请查看：[PROJECT_DOCUMENTATION.md](./PROJECT_DOCUMENTATION.md)

## 🔑 测试账户

| 用户名 | 密码 | 角色 |
|--------|------|------|
| admin | 123456 | 管理员 |
| test1 | 123456 | 普通用户 |
| test2 | 123456 | 服务提供者 |

## 🛠️ 技术栈

- Spring Boot 3.2.0
- MyBatis-Plus 3.5.5
- MySQL 8.0
- JWT认证
- BCrypt加密

## 📁 项目结构

```
src/main/java/com/xiaou/campusshare/
├── controller/      # 控制器层（10个）
├── service/         # 服务层（11个）
├── mapper/          # 数据访问层（16个）
├── entity/          # 实体类（16个）
├── config/          # 配置类
├── interceptor/     # 拦截器
└── util/            # 工具类
```

## 🌟 核心功能

- ✅ 用户注册登录（JWT认证）
- ✅ 实名认证系统
- ✅ 共享物品租借（单车/充电宝/雨伞）
- ✅ 闲置物品租赁
- ✅ 技能服务发布
- ✅ 订单管理
- ✅ 支付系统（押金/余额）
- ✅ 信用分体系
- ✅ 评价系统
- ✅ 消息通知
- ✅ 管理员后台

## 📡 API接口

Base URL: `http://localhost:8013/api`

### 主要接口

```
POST   /auth/register          # 注册
POST   /auth/login             # 登录
GET    /auth/info              # 获取用户信息

GET    /shared/nearby          # 获取附近共享物品
POST   /shared/rent            # 租借物品
POST   /shared/return          # 归还物品

POST   /idle/publish           # 发布闲置物品
GET    /idle/list              # 物品列表

POST   /skill/publish          # 发布技能服务
GET    /skill/list             # 服务列表

GET    /order/list             # 订单列表
PUT    /order/{id}/cancel      # 取消订单

POST   /payment/deposit/charge # 充值押金
POST   /payment/balance/charge # 充值余额
```

## 📊 数据库设计

16张核心数据表：
- user（用户表）
- user_auth（实名认证表）
- shared_item（共享物品表）
- idle_item（闲置物品表）
- skill_service（技能服务表）
- order_info（订单表）
- review（评价表）
- 等...

## 🔐 安全机制

- 密码BCrypt加密
- JWT Token认证（7天有效期）
- 接口权限拦截
- 信用分<50禁止租借
- 未实名认证禁止租借

## 📈 信用分规则

| 行为 | 分数变化 |
|------|---------|
| 完成实名认证 | +10 |
| 按时归还 | +2 |
| 获得好评 | +1 |
| 超时归还 | -5 |
| 损坏物品 | -10 |
| 违约不还 | -50 |

## 🎯 业务流程

### 共享物品租借流程
```
选择物品 → 检查认证和信用分 → 冻结押金 → 开始使用 → 归还物品 → 解冻押金 → 信用分+2
```

### 闲置物品发布流程
```
用户发布 → 管理员审核 → 审核通过上架 → 用户租借 → 线下交接 → 完成归还 → 双方互评
```

## 📦 初始化数据

- 10个测试用户
- 20个共享物品（单车10、充电宝5、雨伞5）
- 20个闲置物品
- 20个技能服务
- 5条订单记录

## 🐛 常见问题

### 数据库连接失败
```bash
# 检查MySQL是否启动
# 检查用户名密码
# 检查数据库是否存在
```

### 端口被占用
```bash
# Windows
netstat -ano | findstr :8013
taskkill /PID <进程ID> /F
```

## 📝 开发规范

### Git提交规范
```
feat: 新功能
fix: 修复bug
docs: 文档更新
style: 代码格式
refactor: 重构
```

## 🔄 未来优化

- [ ] Redis缓存实现
- [ ] 支付功能完善
- [ ] 文件上传（OSS）
- [ ] 地图服务集成
- [ ] WebSocket推送
- [ ] 接口文档（Swagger）
- [ ] Docker容器化

## 📞 联系方式

**项目路径：** `E:\graduation design\code\backend`  
**服务端口：** `8013`  
**数据库名：** `campus_share`

## 📄 许可证

本项目仅供学习交流使用。

---

**最后更新：** 2024年10月






