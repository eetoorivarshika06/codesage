package com.codesage;

import com.codesage.config.CodeSageProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(CodeSageProperties.class)
public class CodeSageApplication {

    public static void main(String[] args) {
        SpringApplication.run(CodeSageApplication.class, args);
    }
}
