package com.app.backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegister;  
import org.springframework.web.servlet.config.annotation.WebMvConfigurer;  


@Configuration
public class WebConfig implements WebMvConfigurer{

    @Override
    public void addCorsMappings(CorsRegister registry) {
        registry.addMapping("/api/**")
        .allowedOrigins("*")
        .allowedMethods("GET", "POST", "DELETE", "PUT", "OPTIONS")
        .allowedHeaders("*")
        .allowedCredentials(true);

    }
}
