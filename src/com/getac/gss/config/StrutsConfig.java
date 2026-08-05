package com.getac.gss.config;

//import org.apache.struts.action.ActionServlet;
//import org.springframework.boot.web.servlet.ServletRegistrationBean;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import java.util.HashMap;
//import java.util.Map;

//@Configuration
public class StrutsConfig {

//    @Bean
//    public ServletRegistrationBean<ActionServlet> strutsActionServlet() {
//        ActionServlet servlet = new ActionServlet();
//        ServletRegistrationBean<ActionServlet> registration = new ServletRegistrationBean<>(servlet, "*.do");
//
//        // Define init parameters (previously in web.xml)
//        Map<String, String> initParams = new HashMap<>();
//        initParams.put("config", "/WEB-INF/struts-config.xml");
//        registration.setInitParameters(initParams);
//
//        // Critical: Enforce load-on-startup so mappings/beans initialize instantly
//        registration.setLoadOnStartup(1);
//
//        return registration;
//    }
}
