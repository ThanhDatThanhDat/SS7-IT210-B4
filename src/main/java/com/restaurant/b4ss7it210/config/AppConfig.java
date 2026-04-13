package com.restaurant.b4ss7it210.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.multipart.support.StandardServletMultipartResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.templateresolver.SpringResourceTemplateResolver;
import org.thymeleaf.spring6.view.ThymeleafViewResolver;

@Configuration
@EnableWebMvc
@ComponentScan(basePackages = "com.restaurant.b4ss7it210")
public class AppConfig implements WebMvcConfigurer
{
    // 1. Cấu hình Template Resolver: Xác định nơi chứa các file HTML
    @Bean
    public SpringResourceTemplateResolver templateResolver()
    {
        SpringResourceTemplateResolver resolver = new SpringResourceTemplateResolver();
        resolver.setPrefix("/WEB-INF/views/"); // Thư mục chứa view
        resolver.setSuffix(".html");           // Đuôi file
        resolver.setTemplateMode("HTML");
        resolver.setCharacterEncoding("UTF-8"); // Hỗ trợ tiếng Việt
        resolver.setCacheable(false);           // Tắt cache để cập nhật giao diện ngay lập tức khi sửa
        return resolver;
    }

    // 2. Cấu hình Template Engine: Bộ máy xử lý các cú pháp th: của Thymeleaf
    @Bean
    public SpringTemplateEngine templateEngine()
    {
        SpringTemplateEngine engine = new SpringTemplateEngine();
        engine.setTemplateResolver(templateResolver());
        return engine;
    }

    // 3. Cấu hình View Resolver: Cầu nối giữa Spring MVC và Thymeleaf
    @Bean
    public ThymeleafViewResolver viewResolver()
    {
        ThymeleafViewResolver resolver = new ThymeleafViewResolver();
        resolver.setTemplateEngine(templateEngine());
        resolver.setCharacterEncoding("UTF-8"); // Hỗ trợ tiếng Việt khi render ra trình duyệt
        resolver.setContentType("text/html; charset=UTF-8");
        return resolver;
    }

    // 4. Cấu hình Multipart Resolver: Bắt buộc để xử lý việc upload file (MultipartFile)
    @Bean
    public StandardServletMultipartResolver multipartResolver()
    {
        return new StandardServletMultipartResolver();
    }
}