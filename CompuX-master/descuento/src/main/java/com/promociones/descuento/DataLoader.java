package com.promociones.descuento;

    import java.time.LocalDateTime;
    
    import org.springframework.boot.CommandLineRunner;
    import org.springframework.context.annotation.Bean;
    import org.springframework.context.annotation.Configuration;

import com.promociones.descuento.Model.DescuentoModel;
import com.promociones.descuento.Repository.DescuentoRepository;

    @Configuration
    public class DataLoader {
        @Bean
        CommandLineRunner init(DescuentoRepository repository){
            return args -> {
                if(repository.count() == 0 ){
                    repository.save(new DescuentoModel(null,1,"Descuento por apertura", "PORCENTAJE", 0.5, LocalDateTime.now().minusDays(1), 
                    LocalDateTime.now().plusDays(10), true ));
                }
            };
        }

    }