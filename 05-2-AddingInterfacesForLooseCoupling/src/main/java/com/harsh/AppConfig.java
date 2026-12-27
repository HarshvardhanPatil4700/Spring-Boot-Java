package com.harsh;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.harsh")
public class AppConfig {
    // Spring is unable to create the User Bean because it cannot resolve the values required by the constructor parameters (String name and int age). and also it is not able to handle the CartService as it is a class comes from an external library (bytecode) read only file (jar file imported through dependency). To resolve it:
    @Bean
    public User createUser() {
        return new User("Aditya", 30);
    }

    // we can also give custom name to Bean as:
    @Bean("myCart")
    public CartService createCart() {
        return new CartService();
    }
}

/*
1. @Bean is an annotation used inside a configuration class to manually create and register an object as a Spring Bean in the IoC Container so that the beans can be managed by Spring from Spring IoC container. Basically, for @Bean it is created manually but managed by Spring.
While reading teh configuration file (AppConfig.java) Spring calls the methods that are annotated with @Bean, it receives an object in return which is stored in the Spring IoC container (as it cannot be created directly by user Hence we create it and add it as bean in spring container to manage it)

2. We have 2 ways to create Beans : @Component and @Bean : (V.IMP)
@Component
1. Where used? – Applied at the class level.
2. Style – Automatic detection by Spring.
3. Best for – Our own application classes.
4. Requires component scanning? – Yes.
5. Bean name – Class name with the first letter lowercase by default (camelCase)
Simple explanation: @Component tells Spring to automatically detect the class and register it as a Bean.

@Bean
1. Where used? – Applied at the method level.
2. Style – Manual Bean registration (usually in configuration class)
3. Best for – External library classes(Eg:CartService.java) or custom object creation(Eg:User.java)
4. Requires component scanning? – No, but the configuration class must be loaded by Spring.
5. Bean name – Method name by default.
Simple explanation: @Bean tells Spring to register the object returned by the method as a Bean.
 */