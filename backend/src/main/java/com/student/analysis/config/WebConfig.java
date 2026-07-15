package com.student.analysis.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Map all standard request paths to the external frontend directory
        registry.addResourceHandler("/**")
                .addResourceLocations("file:../frontend/");
        
        // Map uploads requests to the external uploads directory
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:../uploads/");
    }

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // Redirect the root path to splash screen html
        registry.addRedirectViewController("/", "/splash.html");
    }

    @Override
    public void addCorsMappings(org.springframework.web.servlet.config.annotation.CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("http://127.0.0.1:5502", "http://localhost:5502")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowCredentials(true);
    }
}
