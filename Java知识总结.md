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
        
            
    
    
    