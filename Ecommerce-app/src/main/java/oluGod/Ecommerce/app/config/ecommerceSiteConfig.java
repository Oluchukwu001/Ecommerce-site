package oluGod.Ecommerce.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ui.ModelMap;
import org.modelmapper.ModelMapper;

@Configuration
public class ecommerceSiteConfig {

    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }
}
