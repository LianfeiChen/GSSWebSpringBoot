package com.getac.gss.config;

import java.io.File;

import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.view.InternalResourceViewResolver;
import org.springframework.web.servlet.view.JstlView;

@Configuration
public class JspViewConfiguration {

    private static final String WEB_CONTENT_ROOT = "WebContent";

    @Bean
    public ViewResolver explicitJspViewResolver() {
        InternalResourceViewResolver resolver = new InternalResourceViewResolver();
        resolver.setViewClass(JstlView.class);
        resolver.setPrefix("/");
        resolver.setSuffix("");
        resolver.setViewNames("*.jsp");
        resolver.setOrder(0);
        return resolver;
    }

    @Bean
    public ViewResolver jspViewResolver() {
        InternalResourceViewResolver resolver = new InternalResourceViewResolver();
        resolver.setViewClass(JstlView.class);
        resolver.setPrefix("/");
        resolver.setSuffix(".jsp");
        resolver.setOrder(1);
        return resolver;
    }

    @Bean
    public WebServerFactoryCustomizer<TomcatServletWebServerFactory> webContentDocumentRootCustomizer() {
        return factory -> {
            File webContent = new File(WEB_CONTENT_ROOT);
            if (webContent.isDirectory()) {
                factory.setDocumentRoot(webContent);
            }
        };
    }
}
