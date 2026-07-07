package com.pagos.compra.swagger;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration 
public class SwaggerConfig {
    @Bean
    public OpenAPI compraOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        
                       
                        .title("API de compra")

                        
                        .description("API REST para la gestión de compras ")

                        
                        .version("1.0")

                        
                        .contact(new Contact()
                                .name("Coreplay")
                                .email("soporte@coreplay.com")
                        )
                );
    }
}