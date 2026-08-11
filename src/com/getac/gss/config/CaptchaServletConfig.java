package com.getac.gss.config;

import java.util.HashMap;
import java.util.Map;

import com.getac.gss.web.misc.CustomCaptchaServlet;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CaptchaServletConfig {

    @Bean
    public ServletRegistrationBean<CustomCaptchaServlet> captchaServletRegistration() {
        ServletRegistrationBean<CustomCaptchaServlet> registration =
                new ServletRegistrationBean<>(new CustomCaptchaServlet(), "/getacCaptcha.png");

        Map<String, String> initParams = new HashMap<>();
        initParams.put("width", "200");
        initParams.put("height", "50");
        initParams.put("ttl", "10000");

        registration.setName("StickyCaptcha");
        registration.setInitParameters(initParams);
        registration.setLoadOnStartup(1);
        return registration;
    }
}

