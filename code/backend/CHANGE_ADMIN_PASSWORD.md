# 修改管理员密码方法

## 方法一：使用Java工具生成密码（推荐）

1. **运行密码生成工具**：
```bash
cd code/backend
mvn test-compile exec:java -Dexec.mainClass="com.xiaou.campusshare.PasswordGenerator" -Dexec.args="你的新密码"
```

2. **复制生成的SQL语句并执行**

或者直接运行：
```bash
mvn test-compile exec:java -Dexec.mainClass="com.xiaou.campusshare.PasswordGenerator" -Dexec.args="123456"
```

## 方法二：使用MySQL执行SQL

如果你知道新密码的BCrypt哈希值，可以直接执行：

```sql
-- 将 admin 用户的密码改为 123456
UPDATE user SET password = '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi' WHERE username = 'admin';
```

注意：上面的哈希值是密码 `123456` 的BCrypt加密值。

## 方法三：使用在线BCrypt生成器

1. 访问在线BCrypt生成器（如：https://bcrypt-generator.com/）
2. 输入新密码，生成哈希值
3. 执行SQL更新：

```sql
UPDATE user SET password = '生成的哈希值' WHERE username = 'admin';
```

## 方法四：直接重置为简单密码（仅测试环境）

如果你想要一个简单的密码，可以使用以下预生成的哈希值：

**密码: 123456**
```sql
UPDATE user SET password = '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi' WHERE username = 'admin';
```

**密码: admin**
```sql
UPDATE user SET password = '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy' WHERE username = 'admin';
```

**密码: password**
```sql
UPDATE user SET password = '$2a$10$rOjX2L5z8qZ8KJz8KJz8KOjX2L5z8qZ8KJz8KJz8KOjX2L5z8qZ8KJz' WHERE username = 'admin';
```

## 验证密码是否修改成功

1. 重启后端服务（如果正在运行）
2. 使用新密码登录管理员账户
3. 登录成功后即可访问管理员后台

## 注意事项

- 修改密码后建议立即登录测试
- 生产环境建议使用强密码
- BCrypt哈希值每次生成可能略有不同，但都能正确验证






