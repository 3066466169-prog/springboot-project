# 📚 校园共享经济平台 - 后端项目文档

## 项目概述

这是一个**校园共享经济平台的后端系统**，基于 **Spring Boot 3** 构建，整合了物品共享、闲置租赁、技能共享等多场景功能，构建校园资源循环生态。

### 核心技术栈

- **Spring Boot** 3.2.0
- **Java** 17
- **MyBatis-Plus** 3.5.5（ORM框架）
- **MySQL** 8.0（数据存储）
- **Redis**（缓存，已配置未使用）
- **JWT**（用户认证，有效期7天）
- **BCrypt**（密码加密）
- **Hutool**（工具库）
- **Maven**（项目管理）

---

## 项目结构

```
backend/
├── pom.xml                          # Maven项目配置文件
├── ACCOUNTS.md                      # 测试账户文档
├── PRD/PRD.md                       # 产品需求文档
├── PROJECT_DOCUMENTATION.md         # 项目文档（本文件）
└── src/main/
    ├── java/com/xiaou/campusshare/
    │   ├── CampusShareApplication.java    # 主启动类
    │   ├── common/
    │   │   └── Result.java                # 统一返回结果封装
    │   ├── config/
    │   │   ├── JwtProperties.java         # JWT配置属性
    │   │   └── WebConfig.java             # Web配置（CORS+拦截器）
    │   ├── controller/                    # 控制器层（10个）
    │   │   ├── AuthController.java        # 认证接口（注册/登录）
    │   │   ├── UserController.java        # 用户接口
    │   │   ├── SharedItemController.java  # 共享物品接口
    │   │   ├── IdleItemController.java    # 闲置物品接口
    │   │   ├── SkillServiceController.java# 技能服务接口
    │   │   ├── OrderController.java       # 订单接口
    │   │   ├── PaymentController.java     # 支付接口
    │   │   ├── ReviewController.java      # 评价接口
    │   │   ├── NotificationController.java# 通知接口
    │   │   └── AdminController.java       # 管理员接口
    │   ├── entity/                        # 实体类（16个）
    │   │   ├── User.java                  # 用户
    │   │   ├── UserAuth.java              # 实名认证
    │   │   ├── SharedItem.java            # 共享物品
    │   │   ├── IdleItem.java              # 闲置物品
    │   │   ├── SkillService.java          # 技能服务
    │   │   ├── OrderInfo.java             # 订单
    │   │   ├── Review.java                # 评价
    │   │   ├── PaymentRecord.java         # 支付记录
    │   │   ├── DepositRecord.java         # 押金记录
    │   │   ├── BalanceRecord.java         # 余额记录
    │   │   ├── Notification.java          # 通知
    │   │   ├── CreditLog.java             # 信用记录
    │   │   ├── Favorite.java              # 收藏
    │   │   ├── Withdrawal.java            # 提现
    │   │   ├── LocationTrack.java         # 位置轨迹
    │   │   └── Complaint.java             # 投诉举报
    │   ├── interceptor/
    │   │   └── AuthInterceptor.java       # JWT认证拦截器
    │   ├── mapper/                        # 数据访问层（16个Mapper）
    │   │   ├── UserMapper.java
    │   │   ├── UserAuthMapper.java
    │   │   ├── SharedItemMapper.java
    │   │   ├── IdleItemMapper.java
    │   │   ├── SkillServiceMapper.java
    │   │   ├── OrderInfoMapper.java
    │   │   ├── ReviewMapper.java
    │   │   ├── PaymentRecordMapper.java
    │   │   ├── DepositRecordMapper.java
    │   │   ├── BalanceRecordMapper.java
    │   │   ├── NotificationMapper.java
    │   │   ├── CreditLogMapper.java
    │   │   ├── FavoriteMapper.java
    │   │   ├── WithdrawalMapper.java
    │   │   ├── LocationTrackMapper.java
    │   │   └── ComplaintMapper.java
    │   ├── service/                       # 业务逻辑层（11个）
    │   │   ├── AuthService.java           # 认证服务
    │   │   ├── UserService.java           # 用户服务
    │   │   ├── SharedItemService.java     # 共享物品服务
    │   │   ├── IdleItemService.java       # 闲置物品服务
    │   │   ├── SkillServiceService.java   # 技能服务服务
    │   │   ├── OrderService.java          # 订单服务
    │   │   ├── PaymentService.java        # 支付服务
    │   │   ├── ReviewService.java         # 评价服务
    │   │   ├── NotificationService.java   # 通知服务
    │   │   ├── CreditService.java         # 信用服务
    │   │   └── DepositRecordService.java  # 押金记录服务
    │   └── util/
    │       └── JwtUtil.java               # JWT工具类
    └── resources/
        ├── application.yml                # 应用配置
        └── sql/
            ├── schema.sql                 # 数据库表结构
            └── init_data.sql              # 初始化数据
```

---

## 核心功能模块

### 1. 用户系统 (User System)

#### 功能特性
- **用户注册**：手机号/用户名注册，密码BCrypt加密
- **用户登录**：JWT Token认证，有效期7天
- **个人信息**：头像、昵称、学校、学院等
- **实名认证**：身份证、学生证照片上传，管理员审核
- **信用体系**：初始信用分100，范围0-150

#### 信用分规则
| 行为 | 分数变化 | 说明 |
|------|---------|------|
| 完成实名认证 | +10 | 一次性奖励 |
| 按时归还 | +2 | 每次按时归还 |
| 获得好评 | +1 | 每次好评 |
| 超时归还 | -5 | 每次超时 |
| 损坏物品 | -10 | 每次损坏 |
| 违约不还 | -50 | 严重违约 |

#### 信用等级
- **优秀（90-100分）**：享受押金减免
- **良好（70-89分）**：正常使用
- **一般（50-69分）**：限制部分功能
- **差（0-49分）**：禁止租借

---

### 2. 共享物品 (Shared Items)

#### 物品类型
1. **共享单车 (BIKE)**
   - 收费标准：2元/小时，封顶20元/天
   - 押金：99元
   - 特点：位置追踪、电量显示

2. **共享充电宝 (CHARGER)**
   - 收费标准：1元/小时，封顶10元/天
   - 押金：免押金
   - 特点：柜机归还、电量显示

3. **共享雨伞 (UMBRELLA)**
   - 收费标准：0.5元/小时，封顶5元/天
   - 押金：10元
   - 特点：多点位归还

#### 租借流程
```
1. 查找附近物品（地图/列表）
2. 扫码/点击租借
3. 系统检查：
   - 是否实名认证（未认证→引导认证）
   - 信用分是否≥50（<50→禁止租借）
   - 押金是否充足（不足→引导充值）
4. 冻结押金
5. 开始计费
6. 使用物品
7. 扫码归还
8. 结算费用
9. 解冻押金
10. 信用分+2
```

---

### 3. 闲置物品租赁 (Idle Items)

#### 物品分类
- **数码设备**：相机、镜头、平板、无人机、笔记本
- **乐器**：吉他、尤克里里、电子琴
- **投影设备**：投影仪、幕布、音响
- **运动器材**：滑板、羽毛球拍、帐篷
- **服装道具**：汉服、Cosplay服装
- **图书教材**：考研资料、专业书籍

#### 发布流程
```
1. 用户发布物品
   - 填写标题、描述、分类
   - 上传图片（最多9张）
   - 设置价格（时租/日租/周租）
   - 设置押金
   - 选择取货方式（上门/自取）
2. 状态：待审核(0)
3. 管理员审核
   - 通过：已上架(1)
   - 拒绝：审核拒绝(3)
4. 买家租借
5. 线下交接
6. 归还验收
7. 双方互评
```

#### 物品状态
- **0 - 待审核**：刚发布，等待管理员审核
- **1 - 已上架**：审核通过，可供租借
- **2 - 已下架**：用户主动下架
- **3 - 审核拒绝**：不符合要求

---

### 4. 技能服务 (Skill Services)

#### 服务分类
- **学业辅导**：高数、英语、专业课、考研辅导、编程
- **设计服务**：平面设计、UI设计、PPT制作、视频剪辑
- **摄影服务**：证件照、写真、活动摄影、后期修图
- **音乐教学**：乐器教学、声乐指导
- **健身指导**：减脂、增肌、瑜伽
- **代做服务**：代购、代取、代排队、文档整理

#### 服务流程
```
1. 服务者发布技能
   - 标题、描述、分类
   - 展示图片、作品集
   - 设置价格、服务时长
   - 可预约时间段
   - 服务地点（上门/指定地点/线上）
2. 自动上架（无需审核）
3. 用户浏览预约
4. 支付订金（30%）
5. 联系服务者，确认时间地点
6. 服务进行中
7. 完成服务
8. 支付尾款（70%）
9. 平台扣除服务费（10%）
10. 双方互评
```

---

### 5. 订单管理 (Order Management)

#### 订单类型
- **SHARED**：共享物品订单（单车/充电宝/雨伞）
- **IDLE**：闲置物品租赁订单
- **SKILL**：技能服务订单

#### 订单状态
| 状态码 | 状态名称 | 说明 |
|-------|---------|------|
| 0 | 待支付 | 订单已创建，等待支付 |
| 1 | 进行中 | 已支付，服务进行中 |
| 2 | 待归还 | 等待归还物品 |
| 3 | 待评价 | 已完成，等待评价 |
| 4 | 已完成 | 订单正常完成 |
| 5 | 已取消 | 用户取消订单 |
| 6 | 异常 | 超时/损坏/纠纷 |

#### 订单信息
- 订单编号（雪花算法生成）
- 订单类型、用户ID、服务提供者ID
- 物品/服务信息
- 开始时间、结束时间
- 计划时长、实际时长
- 租金/服务费、押金、平台费
- 支付状态、押金状态
- 取货地址、归还地址

---

### 6. 支付系统 (Payment System)

#### 押金管理
```java
// 押金操作类型
CHARGE    - 充值押金
FREEZE    - 冻结押金（租借时）
UNFREEZE  - 解冻押金（归还后）
DEDUCT    - 扣除押金（损坏/违约）
REFUND    - 退还押金
```

#### 余额管理
```java
// 余额操作类型
CHARGE    - 充值余额
PAY       - 支付订单
REFUND    - 退款
INCOME    - 收益到账
WITHDRAW  - 提现
```

#### 费用计算
```java
// 计费规则
1. 按小时计费：向上取整（使用65分钟 = 2小时）
2. 封顶价格：超过封顶价按封顶价计算
3. 平台服务费：交易金额的10%
4. 提现手续费：提现金额的2%
```

---

### 7. 评价系统 (Review System)

#### 评价类型
- **ITEM**：物品评价（质量、描述相符度）
- **SERVICE**：服务评价（专业度、态度、效果）
- **USER**：用户评价（守时、爱护物品、沟通）

#### 评价内容
- 评分：1-5星
- 文字评价
- 图片上传
- 标签选择（好评/中评/差评标签）
- 匿名评价（可选）
- 追加评价（可选）

---

### 8. 消息通知 (Notifications)

#### 通知类型
- **ORDER**：订单通知（下单、开始、完成、超时）
- **PAYMENT**：支付通知（支付成功、退款到账）
- **AUDIT**：审核通知（认证审核、物品审核、提现审核）
- **APPOINTMENT**：预约通知（预约成功、服务提醒）
- **SYSTEM**：系统通知（公告、活动、违规警告）

#### 通知管理
- 消息列表（按时间倒序）
- 未读消息数
- 标记已读/全部已读
- 消息删除

---

### 9. 管理员后台 (Admin Panel)

#### 用户管理
- 用户列表（分页查询）
- 查看用户详情
- 修改用户状态（禁用/启用）
- 信用分管理

#### 实名认证审核
- 待审核列表
- 查看认证信息（身份证、学生证照片）
- 审核操作（通过/拒绝）
- 通过后：用户auth_status更新为2，信用分+10

#### 闲置物品审核
- 待审核物品列表
- 查看物品详情和图片
- 审核操作（通过/拒绝，填写原因）

#### 数据统计
- 用户总数
- 闲置物品数量
- 订单统计
- 交易金额统计

---

## 数据库设计

### 表结构概览（16张表）

| 表名 | 说明 | 关键字段 |
|------|------|---------|
| user | 用户表 | username, phone, credit_score, deposit_balance, account_balance |
| user_auth | 实名认证表 | user_id, real_name, id_card, auth_status |
| credit_log | 信用记录表 | user_id, change_type, change_score |
| shared_item | 共享物品表 | item_no, item_type, latitude, longitude, status |
| idle_item | 闲置物品表 | user_id, category, title, status |
| skill_service | 技能服务表 | user_id, category, title, hourly_price |
| order_info | 订单表 | order_no, order_type, order_status |
| review | 评价表 | order_id, reviewer_id, reviewed_id, rating |
| payment_record | 支付记录表 | user_id, order_id, payment_type |
| deposit_record | 押金记录表 | user_id, order_id, record_type |
| balance_record | 余额记录表 | user_id, record_type |
| notification | 消息通知表 | user_id, type, is_read |
| withdrawal | 提现表 | user_id, amount, status |
| location_track | 位置轨迹表 | order_id, latitude, longitude |
| complaint | 投诉举报表 | order_id, complainant_id, status |
| favorite | 收藏表 | user_id, target_id, target_type |

### 核心表设计

#### user（用户表）
```sql
id                BIGINT          主键
username          VARCHAR(50)     用户名（唯一）
password          VARCHAR(100)    密码（BCrypt加密）
nickname          VARCHAR(50)     昵称
phone             VARCHAR(20)     手机号（唯一）
student_id        VARCHAR(30)     学号
school            VARCHAR(50)     学校
auth_status       TINYINT         认证状态（0未认证/1审核中/2已认证/3未通过）
credit_score      INT             信用分（初始100）
deposit_balance   DECIMAL(10,2)   押金余额
account_balance   DECIMAL(10,2)   账户余额
total_orders      INT             订单总数
total_income      DECIMAL(10,2)   累计收益
role              VARCHAR(20)     角色（USER/PROVIDER/OPERATOR/ADMIN）
status            TINYINT         状态（0禁用/1正常）
```

#### order_info（订单表）
```sql
id                BIGINT          主键
order_no          VARCHAR(50)     订单编号（雪花算法）
order_type        VARCHAR(20)     订单类型（SHARED/IDLE/SKILL）
user_id           BIGINT          租用者ID
provider_id       BIGINT          服务提供者ID
item_id           BIGINT          物品/服务ID
start_time        DATETIME        开始时间
end_time          DATETIME        结束时间
actual_duration   INT             实际时长（分钟）
rental_fee        DECIMAL(10,2)   租金/服务费
deposit_amount    DECIMAL(10,2)   押金
platform_fee      DECIMAL(10,2)   平台服务费（10%）
deposit_status    TINYINT         押金状态（0未支付/1已冻结/2已退还/3已扣除）
payment_status    TINYINT         支付状态（0待支付/1已支付/2已退款）
order_status      TINYINT         订单状态（0-6）
```

---

## API接口文档

### 基础信息
- **Base URL**: `http://localhost:8013/api`
- **认证方式**: Bearer Token
- **Content-Type**: application/json

### 请求头示例
```http
Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...
Content-Type: application/json
```

### 响应格式
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {}
}
```

---

### 1. 认证接口 (Auth)

#### 1.1 用户注册
```http
POST /api/auth/register
```

**请求体：**
```json
{
  "username": "test123",
  "password": "123456",
  "nickname": "测试用户",
  "phone": "13800138000",
  "school": "校园大学"
}
```

**响应：**
```json
{
  "code": 200,
  "msg": "注册成功",
  "data": null
}
```

#### 1.2 用户登录
```http
POST /api/auth/login
```

**请求体：**
```json
{
  "username": "test1",
  "password": "123456"
}
```

**响应：**
```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {
    "success": true,
    "message": "登录成功",
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "user": {
      "id": 3,
      "username": "test1",
      "nickname": "张三",
      "creditScore": 100,
      "authStatus": 2
    }
  }
}
```

#### 1.3 获取当前用户信息
```http
GET /api/auth/info
Headers: Authorization: Bearer {token}
```

#### 1.4 登出
```http
POST /api/auth/logout
```

---

### 2. 用户接口 (User)

#### 2.1 获取个人信息
```http
GET /api/user/profile
```

#### 2.2 更新个人信息
```http
PUT /api/user/profile
```

**请求体：**
```json
{
  "nickname": "新昵称",
  "avatar": "https://example.com/avatar.jpg",
  "school": "校园大学",
  "college": "计算机学院"
}
```

#### 2.3 提交实名认证
```http
POST /api/user/auth/submit
```

**请求体：**
```json
{
  "realName": "张三",
  "idCard": "110101199001011234",
  "studentCardImg": "https://example.com/student_card.jpg",
  "faceImg": "https://example.com/face.jpg"
}
```

#### 2.4 获取认证状态
```http
GET /api/user/auth/status
```

#### 2.5 获取信用信息
```http
GET /api/user/credit
```

#### 2.6 获取信用记录
```http
GET /api/user/credit/log
```

---

### 3. 共享物品接口 (Shared Items)

#### 3.1 获取附近物品
```http
GET /api/shared/nearby?latitude=39.915119&longitude=116.403963&itemType=BIKE
```

**参数：**
- `latitude`: 纬度（可选）
- `longitude`: 经度（可选）
- `itemType`: 物品类型（可选，BIKE/CHARGER/UMBRELLA）

#### 3.2 获取物品详情
```http
GET /api/shared/{id}
```

#### 3.3 扫码获取物品信息
```http
POST /api/shared/scan
```

**请求体：**
```json
{
  "itemNo": "BIKE001"
}
```

#### 3.4 租借物品
```http
POST /api/shared/rent
```

**请求体：**
```json
{
  "itemId": 1,
  "orderType": "SHARED"
}
```

#### 3.5 归还物品
```http
POST /api/shared/return
```

**请求体：**
```json
{
  "orderId": 1
}
```

#### 3.6 获取附近单车
```http
GET /api/shared/bikes?latitude=39.915119&longitude=116.403963
```

#### 3.7 获取附近充电宝
```http
GET /api/shared/chargers?latitude=39.915119&longitude=116.403963
```

#### 3.8 获取附近雨伞
```http
GET /api/shared/umbrellas?latitude=39.915119&longitude=116.403963
```

---

### 4. 闲置物品接口 (Idle Items)

#### 4.1 发布闲置物品
```http
POST /api/idle/publish
```

**请求体：**
```json
{
  "category": "数码设备",
  "title": "Canon EOS R6 相机",
  "description": "九成新佳能专业相机",
  "images": "[\"https://example.com/img1.jpg\"]",
  "conditionLevel": 4,
  "originalPrice": 18999.00,
  "dailyPrice": 150.00,
  "weeklyPrice": 800.00,
  "depositAmount": 1000.00,
  "pickupMethod": 2,
  "pickupAddress": "计算机学院宿舍楼",
  "contactPhone": "13800138003"
}
```

#### 4.2 获取物品列表
```http
GET /api/idle/list?page=1&size=10&category=数码设备&keyword=相机
```

**参数：**
- `page`: 页码（默认1）
- `size`: 每页数量（默认10）
- `category`: 分类（可选）
- `keyword`: 关键词（可选）

#### 4.3 获取物品详情
```http
GET /api/idle/{id}
```

#### 4.4 更新物品
```http
PUT /api/idle/{id}
```

#### 4.5 删除物品
```http
DELETE /api/idle/{id}
```

#### 4.6 获取我的发布
```http
GET /api/idle/my?page=1&size=10
```

#### 4.7 搜索物品
```http
GET /api/idle/search?page=1&size=10&keyword=相机
```

---

### 5. 技能服务接口 (Skill Services)

#### 5.1 发布技能服务
```http
POST /api/skill/publish
```

**请求体：**
```json
{
  "category": "学业辅导",
  "title": "高数一对一辅导",
  "description": "计算机专业研究生，高数成绩优异",
  "images": "[\"https://example.com/tutor.jpg\"]",
  "serviceDuration": 120,
  "hourlyPrice": 80.00,
  "serviceLocation": "图书馆或线上",
  "locationType": 2,
  "introduction": "本人计算机专业研二学生"
}
```

#### 5.2 获取服务列表
```http
GET /api/skill/list?page=1&size=10&category=学业辅导
```

#### 5.3 获取服务详情
```http
GET /api/skill/{id}
```

#### 5.4 更新服务
```http
PUT /api/skill/{id}
```

#### 5.5 删除服务
```http
DELETE /api/skill/{id}
```

#### 5.6 获取我的服务
```http
GET /api/skill/my?page=1&size=10
```

#### 5.7 搜索服务
```http
GET /api/skill/search?keyword=辅导
```

---

### 6. 订单接口 (Orders)

#### 6.1 获取订单列表
```http
GET /api/order/list?status=1
```

**参数：**
- `status`: 订单状态（可选，0-6）

#### 6.2 获取订单详情
```http
GET /api/order/{id}
```

#### 6.3 取消订单
```http
PUT /api/order/{id}/cancel
```

#### 6.4 获取进行中订单
```http
GET /api/order/ongoing
```

#### 6.5 获取历史订单
```http
GET /api/order/history
```

---

### 7. 支付接口 (Payment)

#### 7.1 充值押金
```http
POST /api/payment/deposit/charge
```

**请求体：**
```json
{
  "amount": "100.00"
}
```

#### 7.2 充值余额
```http
POST /api/payment/balance/charge
```

**请求体：**
```json
{
  "amount": "100.00"
}
```

#### 7.3 获取押金记录
```http
GET /api/deposit/record
```

#### 7.4 获取余额记录
```http
GET /api/balance/record
```

---

### 8. 评价接口 (Reviews)

#### 8.1 提交评价
```http
POST /api/review/submit
```

**请求体：**
```json
{
  "orderId": 1,
  "reviewedId": 4,
  "reviewType": "ITEM",
  "rating": 5,
  "content": "物品很好，推荐！",
  "tags": "质量好,态度好",
  "isAnonymous": 0
}
```

#### 8.2 获取评价列表
```http
GET /api/review/list?targetId=1&reviewType=ITEM
```

---

### 9. 通知接口 (Notifications)

#### 9.1 获取通知列表
```http
GET /api/notification/list
```

#### 9.2 获取未读数量
```http
GET /api/notification/unread-count
```

#### 9.3 标记已读
```http
PUT /api/notification/{id}/read
```

#### 9.4 全部标记已读
```http
PUT /api/notification/read-all
```

---

### 10. 管理员接口 (Admin)

#### 10.1 获取用户列表
```http
GET /api/admin/user/list?page=1&size=10
```

#### 10.2 修改用户状态
```http
PUT /api/admin/user/{id}/status
```

**请求体：**
```json
{
  "status": 0
}
```

#### 10.3 获取待审核认证列表
```http
GET /api/admin/auth/list?page=1&size=10
```

#### 10.4 审核实名认证
```http
PUT /api/admin/auth/{id}/audit
```

**请求体：**
```json
{
  "status": 1,
  "rejectReason": ""
}
```

#### 10.5 获取待审核物品列表
```http
GET /api/admin/idle/list?page=1&size=10
```

#### 10.6 审核闲置物品
```http
PUT /api/admin/idle/{id}/audit
```

**请求体：**
```json
{
  "status": 1,
  "auditReason": ""
}
```

#### 10.7 数据概览
```http
GET /api/admin/stats/overview
```

---

## 配置说明

### application.yml

```yaml
server:
  port: 8013                           # 服务端口

spring:
  application:
    name: campus-share
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    url: jdbc:mysql://localhost:3306/campus_share?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true
    username: root
    password: 1234                     # 修改为你的MySQL密码
  data:
    redis:
      host: localhost
      port: 6379
      database: 0
  jackson:
    time-zone: GMT+8
    date-format: yyyy-MM-dd HH:mm:ss
    default-property-inclusion: non_null

mybatis-plus:
  configuration:
    map-underscore-to-camel-case: true # 驼峰命名转换
    log-impl: org.apache.ibatis.logging.stdout.StdOutImpl  # SQL日志
  global-config:
    db-config:
      id-type: auto                    # 主键自增
      logic-delete-field: isDeleted    # 逻辑删除字段
      logic-delete-value: 1
      logic-not-delete-value: 0

jwt:
  secret: campus-share-secret-key-2024-xiaou-graduation-project
  expiration: 604800000                # 7天（毫秒）
```

---

## 测试账户

### 管理员账户

| 用户名 | 密码 | 角色 | 说明 |
|--------|------|------|------|
| admin | 123456 | 系统管理员 | 拥有所有权限 |
| operator | 123456 | 运营人员 | 可管理共享物品 |

### 普通用户账户

| 用户名 | 密码 | 昵称 | 角色 | 实名认证 | 信用分 | 说明 |
|--------|------|------|------|----------|--------|------|
| test1 | 123456 | 张三 | 普通用户 | 已认证 | 100 | 已充值押金200元，余额100元 |
| test2 | 123456 | 李四 | 服务提供者 | 已认证 | 98 | 已发布闲置物品（相机） |
| test3 | 123456 | 王五 | 服务提供者 | 已认证 | 105 | 已发布闲置物品和技能服务 |
| test4 | 123456 | 赵六 | 普通用户 | 未认证 | 100 | 待实名认证的新用户 |
| test5 | 123456 | 钱七 | 服务提供者 | 已认证 | 92 | 已发布多个物品和服务 |
| test6 | 123456 | 孙八 | 服务提供者 | 已认证 | 110 | 已发布投影仪等物品 |
| test7 | 123456 | 周九 | 普通用户 | 审核中 | 100 | 实名认证审核中 |
| test8 | 123456 | 吴十 | 服务提供者 | 已认证 | 95 | 已发布多个物品和服务 |

**注意：** 所有密码都是 `123456`，使用BCrypt加密存储。

---

## 初始化数据

### 共享物品
- **共享单车**：10辆（BIKE001-BIKE010）
- **共享充电宝**：5个（CHARGER001-CHARGER005）
- **共享雨伞**：5把（UMBRELLA001-UMBRELLA005）

### 闲置物品
- 20个闲置物品（相机、吉他、投影仪、iPad、滑板等）
- 涵盖数码设备、乐器、投影设备、运动器材等分类

### 技能服务
- 20个技能服务
- 包括学业辅导、设计服务、摄影服务、音乐教学等

### 订单记录
- 5条订单记录（已完成和进行中）
- 涵盖三种类型订单

### 评价记录
- 4条评价记录

---

## 部署指南

### 1. 环境要求
- **JDK**: 17+
- **Maven**: 3.6+
- **MySQL**: 8.0+
- **Redis**: 6.0+（可选）

### 2. 数据库初始化

```sql
-- 1. 创建数据库
CREATE DATABASE IF NOT EXISTS campus_share CHARACTER SET utf8mb4;

-- 2. 执行表结构脚本
SOURCE /path/to/schema.sql;

-- 3. 执行初始化数据脚本
SOURCE /path/to/init_data.sql;
```

### 3. 配置修改

修改 `src/main/resources/application.yml`：
```yaml
spring:
  datasource:
    username: root          # 修改为你的MySQL用户名
    password: your_password # 修改为你的MySQL密码
```

### 4. 编译打包

```bash
# 清理并编译
mvn clean compile

# 打包（跳过测试）
mvn clean package -DskipTests
```

### 5. 运行项目

**方式一：Maven运行**
```bash
mvn spring-boot:run
```

**方式二：JAR包运行**
```bash
java -jar target/013-backend-1.0-SNAPSHOT.jar
```

### 6. 验证启动

访问：`http://localhost:8013`

测试登录接口：
```bash
curl -X POST http://localhost:8013/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"test1","password":"123456"}'
```

---

## 开发规范

### 1. 代码规范

- **命名规范**：驼峰命名法
- **注释规范**：类、方法添加注释
- **日志规范**：使用Lombok的@Slf4j

### 2. Git提交规范

```
feat: 新功能
fix: 修复bug
docs: 文档更新
style: 代码格式调整
refactor: 重构
test: 测试
chore: 构建/工具变动
```

### 3. 分支管理

- `main`: 主分支，稳定版本
- `develop`: 开发分支
- `feature/*`: 功能分支
- `hotfix/*`: 紧急修复分支

---

## 常见问题

### 1. 数据库连接失败

**问题：** `Communications link failure`

**解决：**
- 检查MySQL是否启动
- 检查用户名密码是否正确
- 检查数据库是否存在

### 2. JWT Token过期

**问题：** `401 Unauthorized`

**解决：**
- 重新登录获取新Token
- 检查Token是否正确添加到请求头

### 3. 端口被占用

**问题：** `Port 8013 was already in use`

**解决：**
```bash
# Windows
netstat -ano | findstr :8013
taskkill /PID <进程ID> /F

# Linux/Mac
lsof -i :8013
kill -9 <进程ID>
```

### 4. Maven依赖下载失败

**解决：**
- 配置阿里云镜像
- 检查网络连接
- 删除 `.m2/repository` 重新下载

---

## 技术亮点

### 1. 统一结果封装
```java
Result.success(data);      // 成功
Result.error("错误信息");   // 失败
```

### 2. JWT认证拦截器
- 自动验证Token
- 提取userId放入request
- 排除登录注册接口

### 3. MyBatis-Plus增强
- LambdaQueryWrapper链式查询
- 分页插件
- 逻辑删除
- 自动填充

### 4. 事务管理
```java
@Transactional  // 方法级事务
```

### 5. 雪花算法
```java
IdUtil.getSnowflakeNextIdStr()  // 生成唯一订单号
```

### 6. BCrypt密码加密
```java
BCrypt.hashpw(password)         // 加密
BCrypt.checkpw(password, hash)  // 验证
```

---

## 未来优化方向

### 功能优化
- [ ] 实现Redis缓存（Token缓存、热点数据缓存）
- [ ] 完善支付功能（接入支付宝/微信支付）
- [ ] 实现文件上传（OSS存储）
- [ ] 集成地图服务（高德/百度地图API）
- [ ] WebSocket消息推送
- [ ] 提现功能完善
- [ ] 投诉举报流程

### 性能优化
- [ ] SQL查询优化
- [ ] 添加索引
- [ ] 接口缓存
- [ ] 异步处理（订单、通知）
- [ ] 分库分表

### 安全优化
- [ ] 接口限流
- [ ] 防止SQL注入
- [ ] XSS防护
- [ ] 敏感信息脱敏

### 监控运维
- [ ] 日志收集（ELK）
- [ ] 性能监控（Prometheus）
- [ ] 接口文档（Swagger）
- [ ] 单元测试
- [ ] Docker容器化

---

## 项目总结

### 项目特点
✅ **功能完整**：涵盖用户、物品、订单、支付、评价等核心模块  
✅ **架构清晰**：标准三层架构，分层明确  
✅ **技术主流**：Spring Boot 3 + MyBatis-Plus + JWT  
✅ **安全可靠**：密码加密、Token认证、权限校验  
✅ **易于扩展**：模块化设计，便于功能扩展  

### 适用场景
- 毕业设计项目
- 校园共享经济平台
- Spring Boot学习案例
- 后端开发练手项目

---

## 联系方式

**项目地址：** `E:\graduation design\code\backend`

**数据库名：** `campus_share`

**服务端口：** `8013`

---

## 版本历史

- **v1.0.0** (2024-01) - 初始版本，核心功能完成
  - 用户系统
  - 共享物品
  - 闲置物品
  - 技能服务
  - 订单管理
  - 支付系统
  - 信用体系
  - 管理员后台

---

**最后更新时间：** 2024年10月

**文档版本：** v1.0






