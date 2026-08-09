package com.estore;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

@SpringBootApplication
public class EStoreBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(EStoreBackendApplication.class, args);
    }

    @Bean
    CommandLineRunner endpoints(RequestMappingHandlerMapping mapping) {
        return args -> {
            System.out.println("========== REGISTERED ENDPOINTS ==========");
            mapping.getHandlerMethods().forEach((info, method) -> {
                System.out.println(info + " ---> " + method);
            });
        };
    }
}