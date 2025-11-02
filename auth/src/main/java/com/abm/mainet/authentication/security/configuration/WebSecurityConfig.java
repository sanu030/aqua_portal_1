package com.abm.mainet.authentication.security.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {

    @Override
    protected void configure(final HttpSecurity http) throws Exception {
    	
    	http.csrf()
        		//.requireCsrfProtectionMatcher(csrfRequestMatcher)
        		//removed CitizenHome.html from list. Issue was raised as part of security testing for edit profile. 
                .ignoringAntMatchers("/PaymentController.html", "/CitizenLogin.html",
                        "/ServiceApplicationStatus.html","/WaterBillPayment.html", "/ResponsePage.html") //Added for Mobile Integration Payment
                .and()
                .authorizeRequests().anyRequest().permitAll()
                .and().sessionManagement().maximumSessions(1).and().invalidSessionUrl("/CitizenHome.html")
                .and().headers().frameOptions().deny()
                .contentSecurityPolicy("frame-ancestors 'self'").and().xssProtection().block(true).and()
                .httpStrictTransportSecurity();

    }

}
