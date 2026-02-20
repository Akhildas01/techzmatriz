package com.Techzmatrix.Website;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan({
    "com.Techzmatrix.Website",
    "com.Techzmatrix.Website.config",
    "com.Techzmatrix.Website.controller",
    "com.Techzmatrix.Website.dto",
    "com.Techzmatrix.Website.exception",
    "com.Techzmatrix.Website.Security",
    "com.Techzmatrix.Website.Service",
    "com.Techzmatrix.Website.Util"
})
@EnableJpaRepositories("com.Techzmatrix.Website.Repository")
@EntityScan("com.Techzmatrix.Website.entity")
public class TechzmatrixWebsiteApplication {

    public static void main(String[] args) {
        SpringApplication.run(TechzmatrixWebsiteApplication.class, args);
    }

}
