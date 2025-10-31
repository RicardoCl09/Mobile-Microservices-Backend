package com.corrvaltxmob.auth_service.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableFeignClients(basePackages = "com.corrvaltxmob.auth_service.application.client")
public class FeignConfig {

}
