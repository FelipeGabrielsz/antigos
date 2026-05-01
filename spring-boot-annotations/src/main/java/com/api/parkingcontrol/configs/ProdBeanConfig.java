package com.api.parkingcontrol.configs;

import com.api.parkingcontrol.MyBean;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

//Anotando a nivel de CLASSE o ambiente em que será executado a classe.
@Profile("prod")
//É um bean de configuração que o Spring irá levar em conta.
@Configuration
public class ProdBeanConfig {

    //Especificando para qual embiente esse Bean será utilizado. A NIVEL DE METODO
//    @Profile("prod")
    @Bean
    public MyBean myBeanProdProfile(){
        System.out.println("Profile PROD Started");
        return new MyBean();
    }

    //Podemos declarar @Beans de classes externas também
    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }
}
