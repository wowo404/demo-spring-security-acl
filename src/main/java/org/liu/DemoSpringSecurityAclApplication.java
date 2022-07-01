package org.liu;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan({"org.liu.mapper"})
@SpringBootApplication
public class DemoSpringSecurityAclApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoSpringSecurityAclApplication.class, args);
    }

}
