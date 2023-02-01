package com.api.parkingcontrol.configs;

import com.api.parkingcontrol.MyBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

//É um bean de configuração que o Spring irá levar em conta.
@Configuration
public class BeanConfig {

    /*Declarando a classe como um @Bean que será enxergado pelo Spring no momento em que a classe for injetada
    * como outras do Stereotype*/
    @Bean
    public MyBean myBean(){
        return new MyBean();
    }
}
