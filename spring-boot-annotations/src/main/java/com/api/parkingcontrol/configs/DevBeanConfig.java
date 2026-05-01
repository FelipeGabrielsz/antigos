package com.api.parkingcontrol.configs;

import com.api.parkingcontrol.MyBean;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

//Anotando a nivel de CLASSE o ambiente em que será executado a classe.
@Profile("dev")
//É um bean de configuração que o Spring irá levar em conta.
@Configuration
public class DevBeanConfig {

    //Especificando para qual embiente esse Bean será utilizado. A NIVEL DE METODO
    /*Para o spring saber em qual ambientes estamos, no arquivo application.properties, temos que defini-lo
    exemplo: spring.profiles.active=dev */
//    @Profile("dev")
    /*Declarando a classe como um @Bean que será enxergado pelo Spring no momento em que a classe for injetada
    * como outras do Stereotype*/
    @Bean
    public MyBean myBeanDevProfile(){
        System.out.println("Profile DEV Started");
        return new MyBean();
    }


    //Podemos declarar @Beans de classes externas também
    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }
}
