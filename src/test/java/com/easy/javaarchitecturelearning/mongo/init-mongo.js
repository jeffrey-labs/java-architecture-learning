// 切换到admin数据库（用户存储的默认库）
const adminDb = db.getSiblingDB('admin');

// 创建用户时显式指定认证机制为SCRAM-SHA-256（核心保障）
adminDb.createUser({
    user: "admin",
    pwd: "123456",
    roles: [{ role: "root", db: "admin" }],
    mechanisms: ["SCRAM-SHA-256"]  // 强制用户使用该协议，不受默认配置影响
});

print("✅ 用户创建成功，认证协议：SCRAM-SHA-256");
print("✅ 未创建任何集合，可后续动态创建");