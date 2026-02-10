// # 本地无密码连接（默认端口27017）
// mongosh

db

// -- 查看版本
version()

// -- 查看所有数据库（仅显示有数据的库）
show collections

// -- 使用某个集合
use mongo

// -- 创建集合
db.createCollection("admin")
db.admin.insertOne({name:"张三", age:25})
db.admin.insertOne({name:"李四", age:25})

db.admin.findOne({name:"李四"})

db.createCollection("test")

// -- 查询数据操作
db.admin.find()
db.test.find()

// 插入语句
db.test.insertOne({id:1, name:"测试", age:22, address:"shanghai",info:{id:1, name:"jeff", age:18}})


// 按照条件 查询条件
db.test.find({age:{$gt:20}}, {name:1, age:1, _id:0})


// 统计匹配文档数
db.test.countDocuments({address:"shanghai"})

// 插入多条数据
db.test.insertMany([
    {id:2, name:"测试2", age:22, address:"shanghai",info:{id:2, name:"test", age:20}},
    {id:3, name:"测试3", age:33, address:"shanghai",info:{id:3, name:"tom", age:19}},
    {id:4, name:"测试4", age:44, address:"shanghai",info:{id:4, name:"axin", age:17}},
    {id:5, name:"测试4", age:44, address:"shanghai",info:{id:4, name:"axin", age:17}}])

db.test.find()

db.test.updateOne({id:1, name: "赵六"})

// 修改数据
db.test.updateOne({id:1}, {$set:{age:28}})

// 修改多条数据 +1
db.test.updateMany({id:1}, {$inc:{age:1}})

// 替换单条文档（全量替换
db.test.replaceOne({name:"张三"}, {name:"张三", age:26, gender:"male"})



// 删除某条数据
db.test.deleteOne({id: 5})
db.test.find()

// 根据条件查询数据
db.test.deleteMany({age:{$lt:18}})

// 兼容旧版本删除（默认批量，加 {justOne:true} 单条）
db.test.remove({name:"测试4"}, {justOne:true})



db.createCollection('user')

db.user.find()

// 切换到测试数据库（可替换为你的业务库）
// use test_db;

// 插入测试用户数据（包含age、createTime等字段）
db.user.insertOne({name: "张三", age: 25, createTime: ISODate("2026-02-02T09:00:00Z")})

// createTime: ISODate("2026-02-02T09:00:00Z")

db.user.insertMany([
    {name: "张三", age: 25,  createTime: ISODate("2026-02-02T09:00:00Z")},
    {name: "李四", age: 28,  createTime: ISODate("2026-02-02T00:00:00Z")},
    {name: "王五", age: 25,  createTime: ISODate("2026-02-02T10:00:00Z")},
    {name: "赵六", age: 30,  createTime: ISODate("2026-02-02T08:00:00Z")},
    {name: "钱七", age: 28,  createTime: ISODate("2026-02-02T04:00:00Z")},
    {name: "孙八", age: 22,  createTime: ISODate("2026-02-02T06:00:00Z")},
    {name: "周九", age: 25,  createTime: ISODate("2026-02-02T01:00:00Z")}
])

// 查询操作
// age: -1,
db.user.find()
    .sort({ createTime: -1})
    .limit(7);  // 直接取3条，无需skip

// 创建索引
db.user.createIndex({age: -1, createTime: -1});

// 查询索引
db.user.getIndexes();












