package com.mj.user;

import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Properties;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.templatemode.TemplateMode;
import org.thymeleaf.templateresolver.FileTemplateResolver;
import org.thymeleaf.templateresolver.ITemplateResolver;

import com.mj.repo.propertybeans.InfraBeanRepo;
import com.mj.repo.propertybeans.SMSMailBeanRepo;

import jakarta.annotation.Resource;

@Configuration
public class ThymeleafConfig {
	
	@Autowired
	SMSMailBeanRepo smsMailBeanRepo;
	
	@Autowired
	InfraBeanRepo infra;
	
	
	@Qualifier(value ="mailTemplateorOTP")
	@Bean
    public SpringTemplateEngine mailTemplateorOTP() {
        SpringTemplateEngine templateEnginee = new SpringTemplateEngine();
        Set<ITemplateResolver> templateResolverss = new HashSet<ITemplateResolver>();
        
        //add templateResolvers
        templateResolverss.add(otpFileTmpltResolver());
        //templateResolvers.add(catalogTemplateResolver());
        //set templateResolvers
        templateEnginee.setTemplateResolvers( templateResolverss );

        return templateEnginee;
		
    }
	
    
    @Bean(value = "otpFileTmpltResolver")
    public FileTemplateResolver otpFileTmpltResolver() {
    	
        FileTemplateResolver otpFileTmpltResolver = new FileTemplateResolver();
        String mailtemplateServerPath = infra.getQuerybyFieldName("mailtemplateServerPath");
    	System.out.println("mailtemplateServerPath :: "+mailtemplateServerPath);
        //access templates from server path
        otpFileTmpltResolver.setPrefix(mailtemplateServerPath);
        otpFileTmpltResolver.setSuffix(".html");
        otpFileTmpltResolver.setTemplateMode(TemplateMode.HTML);
        otpFileTmpltResolver.setCharacterEncoding(StandardCharsets.UTF_8.name());
        otpFileTmpltResolver.setCacheable(false);
        
        return otpFileTmpltResolver;
    }
    
   
  
    @Bean
    public JavaMailSender javaMailSender() {
    	
    	JavaMailSenderImpl javaMailSender = new JavaMailSenderImpl();
    	
    	//mail server configuration for javaMailSender
    	String mailServerHost = infra.getQuerybyFieldName("mailServerHost");
    	String mailServerPort = infra.getQuerybyFieldName("mailServerPort");
    	String username = infra.getQuerybyFieldName("username");
    	String password = infra.getQuerybyFieldName("password");
    	
    	javaMailSender.setHost(mailServerHost);
    	javaMailSender.setPort(Integer.parseInt(mailServerPort));
    	javaMailSender.setUsername(username);
    	javaMailSender.setPassword(password);
    	
    	Properties pros = new Properties();
    	pros.setProperty("mail.smtp.auth", "true");
        pros.setProperty("mail.smtp.timeout", "1200000");
        pros.setProperty("mail.transport.protocol", "smtp");
        pros.setProperty("mail.smtp.starttls.enable", "false");
        pros.setProperty("mail.debug", "false");
        
    	javaMailSender.setJavaMailProperties(pros);

    	return javaMailSender;
    }

}
