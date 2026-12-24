ping

select 10

keys *
-- -> List: ["hello2","hello1"]
LPUSH msg:100 "hello1" "hello2"

-- View detailed Redis status info (by section: server, memory, stats, etc.)
INFO

-- View all Redis client connections (address, port, db index, idle time, etc.)
CLIENT LIST

MONITOR

select 11

-- Only if Not Exists: set only when the key does not exist
-- Expire: set key TTL in seconds, e.g., EX 10 -> expires in 10 seconds
-- SET with NX+EX is atomic (guaranteed by Redis single-threaded execution)
SET lock:1001 '1001-order-value' NX EX 1000
get 1001



# Generate a unique value (e.g., UUID)
uuid=$(uuidgen)
# Acquire lock: lock:order:1000 is the lock key, $uuid is the unique value, NX = set only if absent, EX = 10s TTL
SET lock:order:1000 $uuid NX EX 10
# Returns OK -> lock acquired; returns nil -> lock failed (already held)






-- Unlock Lua script: KEYS[1] is the lock key, ARGV[1] is the unique value set when acquiring the lock
if redis.call('GET', KEYS[1]) == ARGV[1] then
    return redis.call('DEL', KEYS[1])
else
    return 0
end


-- Redis set commands
set 1001 'this is animal'
get 1001


-- Common Redis commands:
-- Check if Redis connection is alive; returns PONG if healthy
ping
-- Select database (0-15 by default, 16 databases; configurable in redis.conf)
SELECT 0
-- KEYS pattern matching
keys *
keys '*00*'
keys '*000*'

set id:1001 'this is animal'
keys id:*
keys *
keys id:*

-- EXISTS user:100: 1 if exists, 0 if not
EXISTS id:1001

-- Delete specified keys (supports batch); returns count of deleted keys
DEL key1 key2
type id:1001
-- Check remaining TTL of a key: returns -1 (no expiry) / -2 (expired or not found) / seconds
ttl id:1001

-- Check remaining TTL of a key (in milliseconds)
pttl id:1001
-- Remove key expiration so it never expires
PERSIST key

-- Clear all keys in the current database (e.g., db0)
FLUSHDB
-- Clear all keys in all Redis databases (⚠️ use with extreme caution in production)
FLUSHALL


-- Non-blocking key scan (replaces KEYS; recommended in production)
-- SCAN 0 COUNT 20 MATCH order:* -> scan keys with order: prefix in batches
SCAN 0 COUNT 10 MATCH '1000'

-- SCAN 0 COUNT 10 MATCH pattern

mset order:100001 'this is order 1' order:100002 'this is order 2'

mset order:100003 'this is order 1' order:100004 'this is order 2'  order:100005 'this is order 1' order:100006 'this is order 2'  order:100007 'this is order 1' order:100008 'this is order 2'

mget order:100001  order:100002

-- SCAN 0 COUNT 20 MATCH order:* -> scan keys with order: prefix in batches
scan 0 count 5 match order:1000*

keys *

-- 5 Core Data Type Commands

-- 1. String operations | Use cases: general caching (user info, config), counters (page views, API hits), distributed locks
select 12

-- Set key-value, overwriting existing key
set id:001 '淘宝订单商品'
set id:002 '京东商品订单'
mget id:001 id:002

-- Core of distributed lock: set only if absent + with TTL (atomic operation)
-- SET lock:order 1 NX EX 10 -> distributed lock with 10s expiration
set lock:id:003 '微信小程序订单'  nx ex 10000
get lock:id:003
ttl lock:id:003


-- Get old value and set new value atomically (useful for resetting counters)
GETSET lock:1001:003 '微信小程序订单 001'
get lock:1001:003

-- Batch set key-values; more efficient than multiple SET calls
MSET orderNo:101 'order-101' orderNo:102 'order-102'
mget orderNo:101 orderNo:102

-- Atomically increment numeric value by n (errors if non-numeric; initializes to 0 if key doesn't exist)
INCRBY read:1000001 0

-- Atomically increment numeric value by 1 (errors if non-numeric; initializes to 0 if key doesn't exist)
INCR read:1000001

INCRBY read:1000002  -100
INCR read:1000002
-- Atomically decrement numeric value by n | Atomically decrement numeric value by 1
DECRBY read:1000003 -100
DECR read:1000003

DECRBY count 3

-- Append string to the end of value; returns new string length
APPEND read:text001 'to be or not to be, this is a '
get read:text001
APPEND read:text001 'question'


-- 2. Hash | Ideal for storing object data | Store structured objects like users, products, orders (replaces multiple Strings to reduce key overhead)

-- Set field-value pairs on a hash key; supports batching (HSET k f1 v1 f2 v2)
hset order:001 id:1 '订单001' id:2 '订单002' id:3 '订单003'
hget order:001 id:2

HSET user:100 id 100 name "zhangsan" age 20
HSET user:101 id 101 name "wangwu" age 21
HSET user:102 id 102 name "zhaoliu" age 19

-- Set field only if it does not exist to avoid overwriting
hsetnx user:106 id 106
-- HSETNX user:107 id 107 gender "test"
-- hget user:104 id 105
HSETNX user:999 gender "male"
HSETNX key field value

-- Batch set hash field-values (since Redis 5.0, HSET can be used directly for batching)
HMSET key f1 v1 f2 v2
HMSET user:202 id 101 name "lisi" age 22

-- Batch get hash field-values; returns an array of values
HMGET user:202 id name

-- Get all fields and values in a hash (field1, value1, field2, value2...)
HGETALL user:202


-- Check if a field exists in a hash; returns 1 or 0
HEXISTS user:202 id

 -- 	Delete specified fields from a hash (supports batch)
HDEL user:202 id age

--
HGETALL user:202

-- Atomically increment numeric value of a hash field by n (can be negative)
-- Atomic operation
HINCRBY user:203 auto_id 1
--
HINCRBY user:100 age 1


-- 3. List -- Ordered, allows duplicates; ideal for queues / stacks
-- Use cases: simple message queues (MQ alternative), latest activity feeds, stack/queue implementations
-- Key traits: backed by doubly linked list; fast operations at both ends (head/tail), slow in the middle; ordered, allows duplicates


-- Insert elements at the head of the list (left push); returns list length
lpush list:001 'hello1' 'hello2' 'hello3'

-- Insert elements at the tail of the list (right push); returns list length
rpush list:001 'hello4'  'hello5' 'hello6'

-- Remove and return element from the head of the list (left pop); returns nil if empty
LPOP list:001

-- Remove and return element from the tail of the list (right pop)
rpop list:001

-- LRANGE key start end
-- Get elements in range **[start,end]**; 0 = first element, -1 = last element
LRANGE list:001 0 4

-- Get the number of elements in the list
LLEN list:001

-- Trim list to keep only elements in [start,end] (⚠️ deletes all other elements)
LTRIM list:001 0 4

-- Pop element from tail of srcKey and push to head of destKey (atomic; suitable for reliable message queues)
RPOPLPUSH list:001 list:001



-- 4. Set -- Unordered, unique; ideal for deduplication / set operations
-- Use cases: user tags (e.g., hobbies), raffles (random selection), mutual friends/followers (intersection), unique counts
-- Key traits: unordered, unique elements (auto-deduplicated); supports intersection, union, difference operations

-- Add elements to set (auto-deduplicated); returns count of newly added elements
sadd order:101 'llama-index' 'langchain' 'langgraph'
-- Get all elements of a set (⚠️ use with caution on large sets; consider SSCAN)
SMEMBERS order:101
-- Check if an element is in the set; returns 1 or 0
    SISMEMBER order:101 langchain1

-- Get the number of elements in the set (cardinality)
SCARD order:101

SISMEMBER order:101 langchain

scard order:101

-- Add elements to set (auto-deduplicated); returns count of newly added elements
sadd order:102 'pytorch' 'tensflow' 'c++'

-- Randomly retrieve n elements from the set without removing them (default n = 1)
SRANDMEMBER order:101 2

-- Randomly remove and return n elements from the set (useful for raffles)
SPOP order:101 2

-- Get the union of k1 and k2 (all unique elements)
SUNION order:101 order:102

-- Get the difference of k1 relative to k2 (in k1, not in k2)
SDIFF order:101 order:102
-- Store the intersection of k1 and k2 into dest set (avoids returning large results directly)
SINTERSTORE dest order:101 order:102








-- 5. ZSet (Sorted Set) -- Ordered, unique; ideal for rankings / leaderboards
-- Use cases: leaderboards (sales, points, popularity), weighted message queues
-- Key traits: unique elements like Set; each element has a numeric score for ascending/descending ordering; scores may repeat

-- Add elements with scores to sorted set (score is numeric); returns count of newly added elements
ZADD rank:sale 100 "商品A" 200 "商品B" 150 "商品C"


-- Get elements in [start,end] ordered by ascending score; WITHSCORES also returns scores
ZRANGE rank:sale 0 5 WITHSCORES


-- Get elements in [start,end] ordered by descending score (core for leaderboards) | -> top 5 products by sales
ZREVRANGE rank:sale 0 4 WITHSCORES

-- Get the number of elements in the sorted set
ZCARD rank:sale

ZREM key v1 v2

ZREVRANK key value

ZRANK key value



-- Mainly used for checking Redis status, persistence, shutting down server, and viewing connections

-- View detailed Redis status info (by section: server, memory, stats, etc.)
INFO

-- View all Redis client connections (address, port, db index, idle time, etc.)
CLIENT LIST

--
DBSIZE
--
BGREWRITEAOF
--
SHUTDOWN
--
MONITOR



#String	set/get/incr/decr/append	Caching user info, counters, verification codes
#Hash	hset/hget/hmset/hgetall/hdel	Storing objects (e.g., user info, product info)
#List	lpush/rpush/lpop/rpop/lrange	Message queues, latest message lists
#Set	sadd/smembers/sismember/sinter	Deduplication, mutual friends, raffles
#ZSet	zadd/zrange/zscore/zrank	Leaderboards, delayed tasks


#RDB: principles (scheduled snapshots), triggers (manual save/bgsave, auto-trigger), pros/cons, configuration;
#AOF: principles (logging write commands), sync policies (always/everysec/no), rewrite mechanism (bgrewriteaof), pros/cons;
#RDB vs AOF: use-case comparison, hybrid persistence (supported since Redis 4.0)



#Master-Replica Replication: principles (full sync + incremental sync), configuration, data sync flow;
#Sentinel: roles (monitoring, automatic failover, notification), configuration, Sentinel cluster deployment;
#Redis Cluster: core principles (slot sharding, 16384 slots), node communication, master-replica sharding, failover.



#Caching scenarios: cache penetration (null-value caching + Bloom filter), cache breakdown (mutex lock + never-expiring hot data), cache avalanche (randomized TTL + cluster deployment + circuit breaker);
#Distributed locks: based on setnx + expiration, Redlock algorithm, Lettuce distributed lock implementation;
#Rate limiting: token bucket / leaky bucket via ZSet, fixed-window rate limiting via INCR;
#Other scenarios: delayed queues (ZSet + periodic polling), distributed counters, session sharing










