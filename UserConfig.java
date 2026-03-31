package com.mj.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.mj.repo.interceptor.GenericHandlerInterceptor;

@Configuration
@EnableWebMvc
@EnableDiscoveryClient
@ComponentScan({"com.mj.repo*","com.mj.utility*","com.mj.workflow*"})
public class UserConfig implements WebMvcConfigurer  {
	@Autowired
	GenericHandlerInterceptor userHandlerInterceptor;
	
	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		registry.addInterceptor(userHandlerInterceptor).addPathPatterns("/usrmgmt/post-login/**").order(0);
	}
}
