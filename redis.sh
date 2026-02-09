
-- 测试redis是否可以连接
ping
--  选择数据库 redis默认0 -15 redis.conf配置可修改
select 0
keys *
exists  keys
set 100000001 '字符串类型测试'
-- 修改key名
RENAME 100000001 10003
-- 存在则不执行
RENAMENX 旧key 新key
-- 获取某个key的数据
get 10086
get 10000
-- 删除多个key
-- DEL key1 key2
-- nx。分布式锁核心：key 不存在才设置 + 带过期时间（原子操作） not exist
set 119 '火警电话' nx ex 10
-- 移除key的过期时间
PERSIST 119

set 119 '火警电话' nx ex 100
-- key类型

TYPE 119
get 119
-- 查看key是否存在  存在返回1 不存在返回0
exists  10000
-- scan 0 count 10 match key:  10000

-- 插入多个k-v
mset 10001 '淘宝订单' 10002 ‘京东订单’

-- 获取多个key
mget 10000 10001

-- 查看 key 的剩余过期时间，返回 - 1（永不过期）/-2（已过期 / 不存在）/ 秒数
ttl 119
-- 查看 key 的剩余过期时间（单位：毫秒）
PTTL 119

-- 1-String（字符串）—— 最基础、使用最广 操作redis key value的用法
select 2
set 1001 '1001的字符串数值'
set 1002 '1-0-0-1' nx ex 10000
get 1001

keys *
set 1003 '1003 value is 1003'
get 1003

getset 1003 '1003 value is 1003 getset'
get 1003

mset 1004 '1004 value' 1005 '1005 value'
mget 1004 1005





-- 获取key的旧值 新值
getset 119 199199
get 119

mset 101 '101-value' 102 '102-value'
mget 101 102
-- 数字 value原子自增 1，非数字返回错误，key 不存在则初始化为 0 再自增
incr 1
-- 数字 value原子自增 n（n 为整数，可负）
INCRBY key n
-- 数字 value原子自减 1
decr key
-- 数字 value原子自减 n
decr key n
INCRBY key n
DECR key
-- 数字 value原子自减 n
DECRBY key n
-- 向 value 末尾追加字符串，返回新字符串长度
APPEND key str
-- 清空当前数据库
FLUSHDB
--
FLUSHALL

select 3
-- 2-Hash（哈希 / 散列）—— 适合存储对象数据
HSET 101 id 101 name 'jeffery'
hget 101 id,name
-- hash key-value
HGETALL 101





-- 3-List（列表）—— 有序、可重复，适合队列 / 栈
select 4
LPUSH 101 'test01' 'test02' 'test03'
lpop  101
LRANGE 101 0 -1
-- 从 srcKey 尾部弹元素，推到 destKey 头部（原子操作，适合可靠消息队列）
RPOPLPUSH srcKey destKey

-- → 列表：["hello2","hello1"]
LPUSH msg:100 "hello1" "hello2"





-- 4-Set（集合）—— 无序、唯一，适合去重 / 交集并集
select 5
-- 向集合添加元素，自动去重，返回新增元素数量
SADD 1001 t1001 t1002
-- 获取集合的所有元素（⚠️ 大集合慎用，可迭代）
SMEMBERS 1001


-- 5-ZSet（有序集合）—— 有序、唯一，适合排名 / 排行榜
select 8
ping

keys *

-- 向有序集合添加元素（score - 元素），score 为数字，返回新增数量
ZADD 1001  100 '商品A' 200  '商品B'
ZADD rank:sale 100 "商品A" 200 "商品B" 150 "商品C"
-- → 升序列出所有商品 + 销量
ZRANGE rank:sale 0 -1 WITHSCORES

-- 按score 升序获取 [start,end] 元素，WITHSCORES 同时返回分数
ZRANGE key start end WITHSCORES

-- redis knowledge


select 11

-- Only if Not Exists，仅当 key 不存在时才设置成功
-- Expire，设置 key 的过期时间（单位：秒），如 EX 10 → 10 秒过期
SET lock:key 1 NX EX 过期时间


#
#分布式锁：用SET lock:key 1 NX EX 过期时间（原子操作，避免死锁）；
#计数器：用INCR/INCRBY（原子性，避免并发问题）；
#对象缓存：用 Hash（HSET/HGET）替代多个 String，减少 key 冗余；
#排行榜：用 ZSet 的ZREVRANGE/ZINCRBY（实时更新 + 按分数排名）；
#去重统计：用 Set 的SADD/SCARD（自动去重，直接统计数量）；
#避免阻塞：用SCAN替代KEYS，用BGSAVE替代SAVE，用LRANGE限制返回数量；
#批量操作：用MSET/MGET/HMSET/HMGET替代多次单操作，减少网络 IO


;