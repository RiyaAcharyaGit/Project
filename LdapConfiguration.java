package com.mj.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
//import org.springframework.ldap.core.LdapTemplate;
//import org.springframework.ldap.core.support.LdapContextSource;
import org.springframework.ldap.core.LdapTemplate;
import org.springframework.ldap.core.support.LdapContextSource;

import com.mj.utility.propertybeans.InfraBean;

@Configuration
public class LdapConfiguration {
	@Autowired
	InfraBean infraRepo; 	


	 @Bean
	    public LdapContextSource contextSource(){			
	        LdapContextSource contextSource = new LdapContextSource();
	        contextSource.setUrl(infraRepo.getQuerybyFieldName("ldapUrl"));
	        contextSource.setUserDn(infraRepo.getQuerybyFieldName("ldapUser"));
	        contextSource.setPassword(infraRepo.getQuerybyFieldName("userPass"));
	        return contextSource;
	    }

	    @Bean
	    public LdapTemplate ldapTemplate(){
	        LdapTemplate template = new LdapTemplate(contextSource());
	        return template;
	    }

}
