package com.restaurant.b4ss7it210.config;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class WebInit extends AbstractAnnotationConfigDispatcherServletInitializer
{
    @Override
    protected Class<?>[] getRootConfigClasses() { return new Class[0]; }

    @Override
    protected Class<?>[] getServletConfigClasses() { return new Class[]{AppConfig.class}; }

    @Override
    protected String[] getServletMappings() { return new String[]{"/"}; }

    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration)
    {
        // Bài 4: Giới hạn 2MB cho file và toàn bộ request
        long maxFileSize = 2 * 1024 * 1024;
        long maxRequestSize = 2 * 1024 * 1024;

        MultipartConfigElement multipartConfigElement = new MultipartConfigElement(
                null, maxFileSize, maxRequestSize, 0);
        registration.setMultipartConfig(multipartConfigElement);
    }
}