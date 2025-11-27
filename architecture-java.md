Java
SpringBoot/SpringCloud
    面向对象 编译型语言 
    IO密集型
同步阻塞模型： 请求->响应
    servlet api 同步
    netty 异步非阻塞
支持 Servlet 全规范（Filter、Listener、Session 等）
spring framework 从1.x内嵌tomcat
python内嵌cpython
nodejs内嵌v8

普通后台管理、API 服务（QPS < 1000）
秒杀、IM、实时推送（QPS > 1万  webflux+netty
QPS：
    tomcat：3000-5000
    netty：10000-20000
Netty：不支持Servlet/Filter//



