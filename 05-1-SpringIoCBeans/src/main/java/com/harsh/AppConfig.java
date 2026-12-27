package com.harsh;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration // It tells Spring that a class contains Spring configuration instructions.It marks a class as a source of bean definitions.
@ComponentScan("com.harsh") // When Spring starts, it needs to know where to search for classes marked with annotations like @Component. It searches for classes annotated with  @Component,@Service,@Repository,@Controller,etc. in com.harsh package and its sub-packages
public class AppConfig {
    // empty
}

/*
1. @Configuration : It tells Spring that a class contains Spring configuration instructions.It marks a class as a source of bean definitions.
2. @ComponentScan("com.harsh") : When Spring starts, it needs to know where to search for classes marked with annotations like @Component. It searches for classes annotated with  @Component,@Service,@Repository,@Controller,etc. in com.harsh package and its sub-packages. This tells Spring: Start scanning from com.harsh , Also scan its sub-packages, Find classes marked with @Component, @Service, @Repository, @Controller, etc. Register them as beans.

3. @ComponentScan Declaration types:
1. @ComponentScan() – Scans the package containing the configuration class and all its subpackages automatically.
2. @ComponentScan(basePackages = "com.example") or @ComponentScan("com.example") – Scans the specified package (com.example) and all its subpackages.
3. @ComponentScan(basePackageClasses = Student.class) – Scans the package containing the Student class and all its subpackages.
*/