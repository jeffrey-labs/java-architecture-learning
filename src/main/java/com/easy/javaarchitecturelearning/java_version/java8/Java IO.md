Java IO BIO NIO Netty：
    BIO：并发能力 CPU核数 * 2 连接数 延迟高
    NIO：并发能力 处理数千连接数  延迟低
        SpringCloud Gateway底层实现Netty IO 单机QPS 10w
        传统网关： 基于Tomcat  BIO QPS超过5000 瓶颈
    SpringBoot/SpringCloud：优先使用NIO/Netty：
        场景一 开发高并发TCP/UDP服务 自定义协议
        场景二 SpringBoot开发WebSocket长连接服务
        场景三 SpringCloud高性能代理
    微服务：SpringCloud： 网关 基于Http +Tomcat BIO  
    RPC Dubbo：网关  基于TCP+ Netty NIO 支持长连接，自定义二进制协议，调用延迟<5ms (Netty的ChannelPool可复用长连接 减少TCP三次握手协议)

高并发场景需要考虑问题：
    微服务的应用并发数
    Tomcat的并发数
    数据库连接的并发数 IO请求
    网络带宽
    Nginx服务器并发数

    
    
    
