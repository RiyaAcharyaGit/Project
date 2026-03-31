/**
 * 
 */
package com.mj.user;

import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.thymeleaf.spring6.templateresolver.SpringResourceTemplateResolver;
import org.thymeleaf.templatemode.TemplateMode;
import org.thymeleaf.templateresolver.FileTemplateResolver;

import com.mj.repo.propertybeans.InfraBeanRepo;

/**
 * @author Abhijit.Pal
 *
 */
@Configuration
public class SOITemplateResolver {
	
	@Autowired
	InfraBeanRepo beanRepo;

	 
	    
	    @Bean
	    public FileTemplateResolver fileTemplateResolver() {
	    	
	        FileTemplateResolver fileTemplateResolver = new FileTemplateResolver();
	        String templateServerPath = beanRepo.getQuerybyFieldName("usrRegSOIPath");
	        //access templates from server path
	        fileTemplateResolver.setPrefix(templateServerPath);
	        fileTemplateResolver.setSuffix(".html");
	        fileTemplateResolver.setTemplateMode(TemplateMode.HTML);
	        fileTemplateResolver.setCharacterEncoding(StandardCharsets.UTF_8.name());
	        fileTemplateResolver.setCacheable(false);
	        
	        return fileTemplateResolver;
	    }
}
