package zzy.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//@SpringBootApplication 注解是一个组合注解，
//包含了 @Configuration、@EnableAutoConfiguration 和 @ComponentScan 注解。
//它告诉 Spring Boot 这是一个 Spring Boot 应用程序，并启用自动配置和组件扫描。
//启动类是 Spring Boot 应用程序的入口点，包含 main 方法。
//SpringApplication.run() 方法会启动 Spring Boot 应用程序，创建 Spring 应用上下文，并启动嵌入式服务器（如 Tomcat）。
@SpringBootApplication
public class SpringbootWebStartApplication {

  public static void main(String[] args) {
    SpringApplication.run(SpringbootWebStartApplication.class, args);
  }

}
