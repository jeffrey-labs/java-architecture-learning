package com.easy.javaarchitecturelearning.config;

import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {

    @Bean
    public RestTemplate restTemplate(){

        /*
         * 连接超时： 依赖操作系统 TCP 超时（通常 60~120 秒）
         * 读取超时： 永久堵塞
         * */

        // 1. 创建 HttpClient 连接管理器（可选：配置连接池）
        PoolingHttpClientConnectionManager connectionManager =
                new PoolingHttpClientConnectionManager();
        connectionManager.setMaxTotal(100);
        connectionManager.setDefaultMaxPerRoute(20);

        CloseableHttpClient httpClient = HttpClients.custom()
                .setConnectionManager(connectionManager)
                .build();

        HttpComponentsClientHttpRequestFactory factory =
                new HttpComponentsClientHttpRequestFactory(httpClient);

        factory.setConnectionRequestTimeout(5000);
        factory.setReadTimeout(10000);  // 读取超时：10秒

        return new RestTemplate();
    }



//    @Bean
//    public WebClient webClient() {
//        return WebClient.builder()
//                .clientConnector(new ReactorClientHttpConnector(
//                        HttpClient.create()
//                                .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 3000)
//                                .responseTimeout(Duration.ofSeconds(10))
//                ))
//                .build();
//    }
}
