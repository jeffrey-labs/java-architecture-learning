Java知识总结:
    Java基本数据结构
        Java8 -> SpringBoot2.x
        java17-> SpringBoot3.x
    Java集合
        Set/List/Map/LinkedList/ArrayList/
        Collections/
TCP/IP层：
    应用层
    传输层
    网络层
    网络接口层
OSI七层网络协议
    应用层，表示层，会话层： 应用层
    传输层： 传输层
    网络层： 网络层
    数据链路层，物理层： 网络接口层

HTTP vs HTTPS vs WebSocket vs TCP

微服务框架技术栈选型：
    注册中心：
        常用开源免费注册中心：
            Nacos，Consul，Zookeeper，Eureka，Etcd，
        云原生注册方案：
            K8s Service + Endpoints
            CoreDNS
            KubeSphere/ OpenShift ECS
        商业版本注册中心：
            Etcdv3， Skywalking Service， Custom Registry
    配置中心：
        Nacos：配置+注册双核心中间件 支持动态配置发布，多格式（json，yml，xml，propetries），本地存储+集群同步，轻量级部署， 推送模式（拉取和推送模型）毫秒级
        Apollo：专业配置中心 
            配置能力极致，增加配置发布审核流程，权限精细化，按照角色/权限分配读写权限，配置灰度发布，配置监控，配置热加载
            高可用：部署无状态，
            推送模式：
        SpringCloud-Alibaba Config：
            springcloud-bus
        Consul：异构
        Etcd： 
        云原生配置中心：
            存储格式：支持键值对，整文件，环境变量注入，配置propeties，xml，json，yml
            挂载方式：支持卷挂载，环境变量注入，多pod实例共享configmap
            环境隔离：基于k8s命名空间隔离
    负载均衡器：
        软件负载均衡：
            Nginx / Traefik / Envoy / Apache HTTP Server / HAProxy /
            ribbon
            loadbalance
        硬件负载均衡：（特点： 主打高吞吐、低延迟、硬件级容灾）
            F5-BIG-IP
            深信服 AD
            Array APV
            华为 USG/ADC
            锐捷 RG-ADC
        Springcloud-Ribbon负载均衡算法：
            客户端IP哈希算法：
            区域规避算法
            可过滤算法
        轮询算法：
            权重轮询，最少活跃，重试，可用过滤，
            默认轮询算法，随机算法，权重轮询，最少活跃算法，重试机制，
            轮询算法，随机算法，
                轮询：com.netflix.loadbalancer.RoundRobinRule（默认）
                随机：com.netflix.loadbalancer.RandomRule
                权重轮询：com.netflix.loadbalancer.WeightedResponseTimeRule
                最少活跃：com.netflix.loadbalancer.BestAvailableRule
                重试：com.netflix.loadbalancer.RetryRule
    网关：
        springcloud gateway
        apisix
        kong
    声明式调用：
        openfeign
    云原生产品：
    APM监控工具：链路追踪
        skywalking
        itrs
        cat
        pingpoint
    定时任务平台：
        xxl-job
        quarz，
    日志工具：
        elk，efk，plg stack，loki，
        云原生：
            阿里云日志服务 SLS / 腾讯云日志服务 CLS / 华为云日志服务 LTS/百度智能云日志服务/京东云日志服务
            AWS CloudWatch Logs / GCP Cloud Logging / Azure Monitor Logs
        商业日志平台：
            Elastic Cloud / Splunk / Sumo Logic
    数据库：
        oracle/mysql/mssql/redis/mongodb/couchbase/ignite/es/
        chroma/milvus/faiis
    远程调用方式：
        （httpclient）resttemplate/openfeign/webclient  http/ dubbo/motan/dangdang rpc rpc/  grpc
    Message Queue：
        kafka/rocketmq/rabbitmq/ibmq/confluent/activatemq/redis stream/aws sqs/
    分布式事务/锁：
        XP/2PC  ，AT ， TCC， SAGA， 事务消息 ， Seata AT/TCC
        优先选择最终一致方案：除金融核心业务（如转账）外，绝大多数微服务场景可接受最终一致，优先选Seata AT 模式（零侵入）或RocketMQ 事务消息（解耦 + 事务一体化）；
        高并发场景选 TCC：秒杀 / 库存扣减等性能敏感场景，优先选Seata TCC或Hmily，避免长事务锁；
        长事务选 SAGA：订单履约 / 供应链协同等跨小时级流程，优先选Seata SAGA或DTM SAGA，支持状态机可视化编排；
        分库分表场景选 ShardingSphere：避免额外部署事务中间件，利用 ShardingSphere 内置事务能力；
        多语言场景选 DTM：Go/Python/Java 混合技术栈，DTM 的多语言支持与零依赖部署优势明显；
        上云选托管版：阿里云 Seata / 腾讯云 DTM 等托管服务，减少运维成本，提供企业级 SLA。
    分布式锁：
        Redis/ Zookeeper
    工作流：
        JBPM/BPM/ Flowable/Activity 
        Camunda/Activiti/ 
        dify/n8n
        apache airflow
        temporal
        Kissflow
        Java 微服务复杂流程：优先选Flowable（轻量高性能）或Camunda（企业级特性）；
        多语言 / SaaS 集成 / DevOps：优先选n8n（开源全能）或Apache Airflow（数据管道）；
        业务团队快速落地 OA / 审批：优先选轻流 / 氚云（无代码 / 低代码）；
        企业级复杂流程 / 合规要求高：优先选炎黄盈动 / Bonita（商业 BPM 平台）；
        AI 应用 / 大模型流程：优先选Dify/Flowise（AI 工作流平台）。
    规则引擎：
        drools /  Easy Rules /  Drools + LiteFlow + Aviator
    大数据库组件：
        hadoop/flink/spark/clickhouse/kylin/mapreduce/ 
    AI组件：
        llama-index
        LangChain/ LangGraph / 
        chroma/milvus/faais/
    
        
                
        
            
    
    
    