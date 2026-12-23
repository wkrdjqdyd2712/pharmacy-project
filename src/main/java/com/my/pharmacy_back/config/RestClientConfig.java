package com.my.pharmacy_back.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {
    @Bean
    public RestClient restClient(){
        // PostMan 하고 같은 역할을 수행
        return RestClient.create();
    }
}
