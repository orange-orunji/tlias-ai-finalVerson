package org.example;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@SpringBootApplication(scanBasePackages = "org.example")
@ServletComponentScan("org.example.tliasutils")
@MapperScan("org.example.tliasmapper")
public class TliasControllerApplication {

    public static void main(String[] args) {
        SpringApplication.run(TliasControllerApplication.class, args);
    }

}
