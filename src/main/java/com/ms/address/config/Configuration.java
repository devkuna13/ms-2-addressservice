package com.ms.address.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;

@org.springframework.context.annotation.Configuration
public class Configuration {

    @Bean
    ModelMapper getmodelMapper()
	{
		return new ModelMapper();
	}
	
}
