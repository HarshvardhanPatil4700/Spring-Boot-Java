package com.harsh;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class AppConfig {

}

/*
1. @Configuration annotation contains the @Component annotation
Hence, AppConfig bean is created and managed by Spring IoC container
 */