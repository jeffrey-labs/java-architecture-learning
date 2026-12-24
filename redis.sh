
-- Test Redis connectivity
ping
-- Select database (Redis defaults to 0-15; configurable in redis.conf)
select 0
keys *
exists  keys
set 100000001 '字符串类型测试'
-- Rename key
RENAME 100000001 10003
-- Do nothing if the new key already exists
RENAMENX 旧key 新key
-- Get value of a key
get 10086
get 10000
-- Delete multiple keys
-- DEL key1 key2
-- NX: core of distributed lock — set only if key does not exist + with TTL (atomic operation)
set 119 '火警电话' nx ex 10
-- Remove key expiration
PERSIST 119

set 119 '火警电话' nx ex 100
-- Check key type

TYPE 119
get 119
-- Check if key exists: returns 1 if exists, 0 if not
exists  10000
-- scan 0 count 10 match key:  10000

-- Insert multiple key-value pairs
mset 10001 '淘宝订单' 10002 ‘京东订单’

-- Get multiple keys
mget 10000 10001

-- Check remaining TTL of a key: returns -1 (no expiry) / -2 (expired or not found) / seconds
ttl 119
-- Check remaining TTL of a key (in milliseconds)
PTTL 119

-- 1-String -- Most basic and widely used Redis key-value type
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





-- Get old value and set new value
getset 119 199199
get 119

mset 101 '101-value' 102 '102-value'
mget 101 102
-- Atomically increment numeric value by 1 (errors if non-numeric; initializes to 0 if key doesn't exist)
incr 1
-- Atomically increment numeric value by n (n is an integer, can be negative)
INCRBY key n
-- Atomically decrement numeric value by 1
decr key
-- Atomically decrement numeric value by n
decr key n
INCRBY key n
DECR key
-- Atomically decrement numeric value by n
DECRBY key n
-- Append string to the end of value; returns new string length
APPEND key str
-- Clear current database
FLUSHDB
--
FLUSHALL

select 3
-- 2-Hash -- Ideal for storing object data
HSET 101 id 101 name 'jeffery'
hget 101 id,name
-- hash key-value
HGETALL 101





-- 3-List -- Ordered, allows duplicates; ideal for queues / stacks
select 4
LPUSH 101 'test01' 'test02' 'test03'
lpop  101
LRANGE 101 0 -1
-- Pop element from tail of srcKey and push to head of destKey (atomic; suitable for reliable message queues)
RPOPLPUSH srcKey destKey

-- -> List: ["hello2","hello1"]
LPUSH msg:100 "hello1" "hello2"





-- 4-Set -- Unordered, unique; ideal for deduplication / set operations
select 5
-- Add elements to set (auto-deduplicated); returns count of newly added elements
SADD 1001 t1001 t1002
-- Get all elements of a set (⚠️ use with caution on large sets; consider SSCAN)
SMEMBERS 1001


-- 5-ZSet (Sorted Set) -- Ordered, unique; ideal for rankings / leaderboards
select 8
ping

keys *

-- Add elements with scores to sorted set (score is numeric); returns count of newly added elements
ZADD 1001  100 '商品A' 200  '商品B'
ZADD rank:sale 100 "商品A" 200 "商品B" 150 "商品C"
-- -> List all products and sales in ascending order
ZRANGE rank:sale 0 -1 WITHSCORES

-- Get elements in [start,end] ordered by ascending score; WITHSCORES also returns scores
ZRANGE key start end WITHSCORES

-- redis knowledge


select 11

-- Only if Not Exists: set only when the key does not exist
-- Expire: set key TTL in seconds, e.g., EX 10 -> expires in 10 seconds
SET lock:key 1 NX EX 过期时间


#
#Distributed lock: use SET lock:key 1 NX EX <ttl> (atomic operation, prevents deadlocks);
#Counter: use INCR/INCRBY (atomic, avoids concurrency issues);
#Object caching: use Hash (HSET/HGET) instead of multiple Strings to reduce key overhead;
#Leaderboard: use ZSet ZREVRANGE/ZINCRBY (real-time updates + score-based ranking);
#Unique counts: use Set SADD/SCARD (automatic deduplication and direct count);
#Avoid blocking: use SCAN instead of KEYS, BGSAVE instead of SAVE, and bound LRANGE results;
#Batch operations: use MSET/MGET/HMSET/HMGET instead of repeated single calls to reduce network I/O


;