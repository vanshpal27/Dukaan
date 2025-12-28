package com.pro.Dukaan.Springbootmajor1.Configurations;

import io.swagger.v3.oas.annotations.OpenAPI31;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;


import java.util.ArrayList;

import static java.awt.SystemColor.info;


@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Dukaan API",
                description = "This is an Dukaan backend project",
                contact = @Contact(
                        name = "Vansh Pal",
                        email = "vanshpal272727@gmail.com"
                ),
               version = "1.0",
                license = @License(name = "Apache1.0")

        )
)
@SecurityScheme(
        name = "bearerScheme",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        scheme = "bearer"
)

public class SwaggerConfig {

    String schemaName = "bearerSchema";
//    @Bean
//    public  OpenAPI openAPI() {
//        // this is first method
////        return new OpenAPI()
////                .addSecurityItem(new SecurityRequirement().addList(schemaName))
////                .components(new Components()
////                        .addSecuritySchemes(schemaName,new SecurityScheme()
////                                .name(schemaName)
////                                .type(SecurityScheme.Type.HTTP)
////                                .bearerFormat("JPA")
////                                .scheme("bearer")
////
////                        ))
////                .info(new Info().title("Dukaan API")
////                        .description("This is an Dukaan backend project developed by Vansh Pal")
////                        .contact(new Contact().name("Vansh Pal").email("vanshpal272727@gmail.com"))
////                        .version("1.0")
////                        .license(new License().name("Apache1.0")));
//
//        //}
//
//
//        // This  configuration  for springfox
////    @Bean
////    public Docket docket()
////    {
////        Docket  docket1  = new Docket(DocumentationType.SWAGGER_2);
////        docket1.apiInfo(getApiInfo());
////        return  docket1;
////    }
////
////    public ApiInfo getApiInfo() {
////        ApiInfo api = new ApiInfo("Dukan",
////                "this is backend project",
////                "1.0.v",
////                "www.learning.com",
////                new Contact("Vansh Pal", "http://www.instagram.com/vanshleenapal", "vanshpal27272@gmail.com"),
////                "License of Api",
////                "www.learning.com", new ArrayList<>());
////        return api;
////    }
//

}
