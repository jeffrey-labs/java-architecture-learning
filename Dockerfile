## 使用官方 Eclipse Temurin JDK 21 运行时镜像（轻量、安全、开源）
#FROM openjdk:21-jre-slim
#
## 设置工作目录
#WORKDIR /app
#
## 复制 Gradle 构建生成的 JAR 文件
#COPY build/libs/app.jar app.jar
#
## 声明应用端口（Spring Boot 默认 8080）
#EXPOSE 8080
#
## 启动应用
#ENTRYPOINT ["java", "-jar", "/app/app.jar"]