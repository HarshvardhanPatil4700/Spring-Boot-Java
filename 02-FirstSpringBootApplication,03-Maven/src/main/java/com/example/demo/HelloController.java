package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController { // this class will handle http request-response cycle
    @GetMapping("hello") // or use- @GetMapping("/hello")
    public String hello() {
        return "<h1>Hello World</h1>";
    }

    @GetMapping("/employees")
    public String getEmployee(@RequestParam String name) {
        return "Employee Name: " + name;
    }
}
/*
@RestController : it is an annotation in Spring Framework used to create RESTful web controllers that handle HTTP requests and return data directly, usually in JSON format.
If we write as: @RestController("/demo") then we must write every endpoint's prefix as "/demo"
Eg: http://localhost:8080/demo/hello

@GetMapping is a Spring MVC annotation used to handle HTTP GET requests and retrieve data from the server. It is commonly used inside a class annotated with @RestController.
Types / Ways of Using @GetMapping:
1. Simple GetMapping - Retrieves data using a fixed URL.
@GetMapping("/employees")
public String getEmployees() {
    return "All Employees";
}

2. GetMapping with PathVariable - Retrieves data using a variable in the URL.
@GetMapping("/employees/{id}")
public String getEmployee(@PathVariable int id) {
    return "Employee ID: " + id;
}
URL: http://localhost:8080/employees/101

3. GetMapping with RequestParam - Retrieves data using query parameters.
@GetMapping("/employees")
public String getEmployee(@RequestParam String name) {
    return "Employee: " + name;
}
URL: http://localhost:8080/employees?name=Harsh

4. GetMapping with Multiple RequestParams - Retrieves data using multiple query parameters.
@GetMapping("/employees")
public String getEmployee(
        @RequestParam String name,
        @RequestParam int id) {
    return name + " " + id;
}
URL: http://localhost:8080/employees?name=Harsh&id=101

5. GetMapping with Optional RequestParam - Allows a query parameter to be optional.
@GetMapping("/employees")
public String getEmployee(
        @RequestParam(required = false) String name) {
    return name == null ? "All Employees" : name;
}
 */
