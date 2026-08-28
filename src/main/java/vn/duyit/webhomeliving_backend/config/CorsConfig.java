package vn.duyit.webhomeliving_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {

            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**") // Đổi từ /api/** thành /** để áp dụng cho toàn bộ endpoint
                        .allowedOriginPatterns(
                                "http://localhost:3000",
                                "http://192.168.1.5:3000",
                                "http://127.0.0.1:3000"
                        ) // Dùng allowedOriginPatterns hỗ trợ allowCredentials(true) với nhiều domain/IP
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS")
                        .allowedHeaders("*")
                        .allowCredentials(true);
            }
        };
    }
}