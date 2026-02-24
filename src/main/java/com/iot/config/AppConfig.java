package com.iot.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"com.iot.repository", "com.iot.service"})
public class AppConfig {
}
