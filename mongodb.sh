// # Local passwordless connection (default port 27017)
// mongosh

db

// -- Check version
version()

// -- List all databases (only shows databases with data)
show collections

// -- Switch to a database/collection
use mongo

// -- Create collection
db.createCollection("admin")
db.admin.insertOne({name:"张三", age:25})
db.admin.insertOne({name:"李四", age:25})

db.admin.findOne({name:"李四"})

db.createCollection("test")

// -- Query data operations
db.admin.find()
db.test.find()

// Insert statement
db.test.insertOne({id:1, name:"测试", age:22, address:"shanghai",info:{id:1, name:"jeff", age:18}})


// Conditional query
db.test.find({age:{$gt:20}}, {name:1, age:1, _id:0})


// Count matching documents
db.test.countDocuments({address:"shanghai"})

// Insert multiple documents
db.test.insertMany([
    {id:2, name:"测试2", age:22, address:"shanghai",info:{id:2, name:"test", age:20}},
    {id:3, name:"测试3", age:33, address:"shanghai",info:{id:3, name:"tom", age:19}},
    {id:4, name:"测试4", age:44, address:"shanghai",info:{id:4, name:"axin", age:17}},
    {id:5, name:"测试4", age:44, address:"shanghai",info:{id:4, name:"axin", age:17}}])

db.test.find()

db.test.updateOne({id:1, name: "赵六"})

// Update document
db.test.updateOne({id:1}, {$set:{age:28}})

// Update multiple documents (+1)
db.test.updateMany({id:1}, {$inc:{age:1}})

// Replace a single document (full replacement)
db.test.replaceOne({name:"张三"}, {name:"张三", age:26, gender:"male"})



// Delete a single document
db.test.deleteOne({id: 5})
db.test.find()

// Delete documents by condition
db.test.deleteMany({age:{$lt:18}})

// Legacy-compatible delete (batch by default; add {justOne:true} for single document)
db.test.remove({name:"测试4"}, {justOne:true})



db.createCollection('user')

db.user.find()

// Switch to test database (replace with your application database)
// use test_db;

// Insert test user data (including age, createTime, etc.)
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

// Query operation
// age: -1,
db.user.find()
    .sort({ createTime: -1})
    .limit(7);  // Fetch directly without skip

// Create index
db.user.createIndex({age: -1, createTime: -1});

// List indexes
db.user.getIndexes();












