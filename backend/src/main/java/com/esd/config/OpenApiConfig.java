package com.esd.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("Faculty Timetable Management System API")
                .version("1.0.0")
                .description("REST API for Faculty Timetable Management System. " +
                           "Allows faculty to login, view their timetable with courses, schedules, rooms, and specializations, " +
                           "and view students enrolled in their courses.")
                .contact(new Contact()
                    .name("ESD Project")
                    .email("support@university.edu"))
                .license(new License()
                    .name("Apache 2.0")
                    .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}

