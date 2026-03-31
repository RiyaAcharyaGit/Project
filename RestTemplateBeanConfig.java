package com.mj.user;

import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateBeanConfig {
	
	
	@Bean
    RestTemplate getRestTemplate(RestTemplateBuilder restTemplateBuilder) {
                   return restTemplateBuilder.build();
    }

}
