// Switch to the admin database (default database for user storage)
const adminDb = db.getSiblingDB('admin');

// Explicitly specify SCRAM-SHA-256 as the authentication mechanism when creating the user
adminDb.createUser({
    user: "admin",
    pwd: "123456",
    roles: [{ role: "root", db: "admin" }],
    mechanisms: ["SCRAM-SHA-256"]  // Enforce this auth mechanism regardless of default settings
});

print("✅ 用户创建成功，认证协议：SCRAM-SHA-256");
print("✅ 未创建任何集合，可后续动态创建");