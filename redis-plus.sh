ping

select 10

keys *
-- → 列表：["hello2","hello1"]
LPUSH msg:100 "hello1" "hello2"

-- 查看 Redis详细状态信息（分模块：server、memory、stats 等）
INFO

-- 查看 Redis所有客户端连接（地址、端口、db 编号、空闲时间等）
CLIENT LIST

MONITOR

select 11

-- Only if Not Exists，仅当 key 不存在时才设置成功
-- Expire，设置 key 的过期时间（单位：秒），如 EX 10 → 10 秒过期
-- SET 命令的 NX+EX 参数是原子操作（Redis 单线程保证）
SET lock:1001 '1001-order-value' NX EX 1000
get 1001



# 生成唯一值（示例：UUID）
uuid=$(uuidgen)
# 加锁：lock:order:1000是锁key，$uuid是唯一value，NX=不存在才加锁，EX=10秒过期
SET lock:order:1000 $uuid NX EX 10
# 返回OK → 加锁成功；返回nil → 加锁失败（锁已被占用）






-- 解锁Lua脚本：KEYS[1]是锁key，ARGV[1]是加锁时的唯一value
if redis.call('GET', KEYS[1]) == ARGV[1] then
    return redis.call('DEL', KEYS[1])
else
    return 0
end


--  redis set 集合操作指令
set 1001 'this is animal'
get 1001


-- redis常用操作命令：
-- 验证 Redis 连接是否正常，正常返回PONG
ping
-- 选择指定的数据库 0-15默认 16个数据库 必要redis.conf修改
SELECT 0
-- KEYS 匹配规则
keys *
keys '*00*'
keys '*000*'

set id:1001 'this is animal'
keys id:*
keys *
keys id:*

-- EXISTS user:100 1-存在 0-不存在
EXISTS id:1001

--删除指定 key（支持批量），返回删除成功的数量
DEL key1 key2
type id:1001
-- 查看 key 的剩余过期时间，返回 - 1（永不过期）/-2（已过期 / 不存在）/ 秒数
ttl id:1001

-- 查看 key 的剩余过期时间（单位：毫秒）
pttl id:1001
-- 移除 key 的过期时间，变为永不过期
PERSIST key

-- 清空当前数据库（如 db0）的所有 key
FLUSHDB
-- 清空Redis 所有数据库的所有 key（⚠️ 生产极度慎用）
FLUSHALL


-- 非阻塞查询 key（替代 KEYS，生产推荐
-- SCAN 0 COUNT 20 MATCH order:* → 分批查 order: 前缀 key
SCAN 0 COUNT 10 MATCH '1000'

-- SCAN 0 COUNT 10 MATCH 规则

mset order:100001 'this is order 1' order:100002 'this is order 2'

mset order:100003 'this is order 1' order:100004 'this is order 2'  order:100005 'this is order 1' order:100006 'this is order 2'  order:100007 'this is order 1' order:100008 'this is order 2'

mget order:100001  order:100002

-- SCAN 0 COUNT 20 MATCH order:* → 分批查 order: 前缀 key
scan 0 count 5 match order:1000*

keys *

--  核心 5 种数据类型命令

-- 1.string类型操作 ｜ 适用场景：普通缓存（如用户信息、配置）、计数器（如文章阅读量、接口访问量）、分布式锁
select 12

-- 设置 key-value，覆盖已有 key
set id:001 '淘宝订单商品'
set id:002 '京东商品订单'
mget id:001 id:002

-- 分布式锁核心：key 不存在才设置 + 带过期时间（原子操作）
-- SET lock:order 1 NX EX 10 → 10 秒过期的分布式锁
set lock:id:003 '微信小程序订单'  nx ex 10000
get lock:id:003
ttl lock:id:003


-- 先获取旧 value，再设置新 value（原子操作，适合计数器重置）
GETSET lock:1001:003 '微信小程序订单 001'
get lock:1001:003

-- 批量设置 key-value，效率高于多次 SET
MSET orderNo:101 'order-101' orderNo:102 'order-102'
mget orderNo:101 orderNo:102

-- 数字 value原子自增 1，非数字返回错误，key 不存在则初始化为 0 再自增
INCRBY read:1000001 0

-- 数字 value原子自增 1，非数字返回错误，key 不存在则初始化为 0 再自增
INCR read:1000001

INCRBY read:1000002  -100
INCR read:1000002
-- 数字 value原子自减 n | 数字 value原子自减 1
DECRBY read:1000003 -100
DECR read:1000003

DECRBY count 3

-- 向 value 末尾追加字符串，返回新字符串长度
APPEND read:text001 'to be or not to be, this is a '
get read:text001
APPEND read:text001 'question'


-- 2 Hash算法 ｜  适合存储对象数据 ｜ 存储用户、商品、订单等结构化对象（替代多个 String，减少 key 冗余）

-- 为哈希 key 设置 field-value，支持批量（HSET k f1 v1 f2 v2）
hset order:001 id:1 '订单001' id:2 '订单002' id:3 '订单003'
hget order:001 id:2

HSET user:100 id 100 name "zhangsan" age 20
HSET user:101 id 101 name "wangwu" age 21
HSET user:102 id 102 name "zhaoliu" age 19

-- field 不存在时才设置，避免覆盖
hsetnx user:106 id 106
-- HSETNX user:107 id 107 gender "test"
-- hget user:104 id 105
HSETNX user:999 gender "male"
HSETNX key field value

-- 批量设置哈希的 field-value（Redis5.0 后可直接用 HSET 批量）
HMSET key f1 v1 f2 v2
HMSET user:202 id 101 name "lisi" age 22

-- 批量获取哈希的 field-value，返回值数组
HMGET user:202 id name

-- 获取哈希的所有 field 和 value（field1,value1,field2,value2...）
HGETALL user:202


-- 判断哈希中是否存在指定 field，返回 1/0
HEXISTS user:202 id

 -- 	删除哈希中指定 field，支持批量
HDEL user:202 id age

--
HGETALL user:202

-- 哈希中 field 的数字值原子自增 n（可负）
-- 原子性操作
HINCRBY user:203 auto_id 1
--
HINCRBY user:100 age 1


-- 3 list ｜ . List（列表）—— 有序、可重复，适合队列 / 栈
-- 适用场景：消息队列（简单场景，替代 MQ）、最新消息列表（如朋友圈动态）、栈 / 队列实现
-- 核心特点：基于双向链表实现，两端操作（头 / 尾）效率高，中间操作效率低；元素有序、可重复


-- 从列表头部插入元素（左推），返回列表长度
lpush list:001 'hello1' 'hello2' 'hello3'

-- 从列表尾部插入元素（右推），返回列表长度
rpush list:001 'hello4'  'hello5' 'hello6'

-- 从列表头部删除并返回元素（左弹），空列表返回 nil
LPOP list:001

-- 从列表尾部删除并返回元素（右弹）
rpop list:001

-- LRANGE key start end
-- 获取列表中 **[start,end]** 的元素，0 = 第一个，-1 = 最后一个
LRANGE list:001 0 4

-- 获取列表的元素数量
LLEN list:001

-- 裁剪列表，仅保留 [start,end] 的元素（⚠️ 会删除其他元素）
LTRIM list:001 0 4

-- 从 srcKey 尾部弹元素，推到 destKey 头部（原子操作，适合可靠消息队列）
RPOPLPUSH list:001 list:001



-- 4.Set（集合）—— 无序、唯一，适合去重 / 交集并集
-- 适用场景：用户标签（如爱好）、抽奖（随机选元素）、共同好友 / 粉丝（交集）、去重统计
-- 核心特点：元素无序、唯一（自动去重）；支持交集、并集、差集等集合运算

-- 向集合添加元素，自动去重，返回新增元素数量
sadd order:101 'llama-index' 'langchain' 'langgraph'
-- 获取集合的所有元素（⚠️ 大集合慎用，可迭代）
SMEMBERS order:101
-- 判断元素是否在集合中，返回 1/0
    SISMEMBER order:101 langchain1

-- 获取集合的元素数量（基数
SCARD order:101

SISMEMBER order:101 langchain

scard order:101

-- 向集合添加元素，自动去重，返回新增元素数量
sadd order:102 'pytorch' 'tensflow' 'c++'

-- 从集合随机获取 n 个元素（不删除，n 默认 1）
SRANDMEMBER order:101 2

-- 从集合随机删除并返回 n 个元素（适合抽奖）
SPOP order:101 2

-- 获取 k1 和 k2 的并集（所有元素，去重）
SUNION order:101 order:102

-- 获取 k1 相对于 k2 的差集（k1 有，k2 无）
SDIFF order:101 order:102
-- 将 k1 和 k2 的交集保存到 dest 集合（替代直接返回，适合大集合）
SINTERSTORE dest order:101 order:102








-- 5. ZSet（有序集合）—— 有序、唯一，适合排名 / 排行榜
-- 适用场景：各种排行榜（如销量、积分、热度）、带权重的消息队列
-- 核心特点：基于 Set 实现，元素唯一；每个元素关联一个分数（score），按 score升序 / 降序排序；score 可重复

-- 向有序集合添加元素（score - 元素），score 为数字，返回新增数量
ZADD rank:sale 100 "商品A" 200 "商品B" 150 "商品C"


-- 按score 升序获取 [start,end] 元素，WITHSCORES 同时返回分数
ZRANGE rank:sale 0 5 WITHSCORES


-- 按score 降序获取 [start,end] 元素（排行榜核心） | → 销量前 5 商品
ZREVRANGE rank:sale 0 4 WITHSCORES

-- 获取有序集合的元素数量
ZCARD rank:sale

ZREM key v1 v2

ZREVRANK key value

ZRANK key value



--  主要用于查看 Redis 状态、持久化、关闭服务、查看连接

-- 查看 Redis详细状态信息（分模块：server、memory、stats 等）
INFO

-- 查看 Redis所有客户端连接（地址、端口、db 编号、空闲时间等）
CLIENT LIST

--
DBSIZE
--
BGREWRITEAOF
--
SHUTDOWN
--
MONITOR



#字符串 (String)	set/get/incr/decr/append	缓存用户信息、计数器、验证码
#哈希 (Hash)	hset/hget/hmset/hgetall/hdel	存储对象（如用户信息、商品信息）
#列表 (List)	lpush/rpush/lpop/rpop/lrange	消息队列、最新消息列表
#集合 (Set)	sadd/smembers/sismember/sinter	去重、共同好友、抽奖
#有序集合 (ZSet)	zadd/zrange/zscore/zrank	排行榜、延时任务


#RDB：原理（定时快照）、触发方式（手动save/bgsave、自动触发）、优缺点、配置；
#AOF：原理（记录写命令）、同步策略（always/everysec/no）、重写机制（bgrewriteaof）、优缺点；
#RDB vs AOF：适用场景对比，混合持久化（Redis 4.0 + 支持）



#主从复制：原理（全量同步 + 增量同步）、配置方式、数据同步流程；
#哨兵（Sentinel）：作用（监控、自动故障切换、通知）、配置、哨兵集群部署；
#Redis Cluster（集群）：核心原理（槽位分片、16384 个槽）、节点通信、主从分片、故障转移。



#缓存场景：缓存穿透（空值缓存 + 布隆过滤器）、缓存击穿（互斥锁 + 热点数据永不过期）、缓存雪崩（过期时间随机 + 集群部署 + 熔断）；
#分布式锁：基于setnx+ 过期时间、Redlock 算法、Lettuce 实现分布式锁；
#限流场景：基于 ZSet 实现令牌桶 / 漏桶限流、基于incr实现固定窗口限流；
#其他场景：延时队列（ZSet + 定时扫描）、分布式计数器、会话共享










