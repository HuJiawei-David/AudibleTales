// package org.example.springboot_1.common;

package org.example.springboot_1.common;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurationSupport;

@Configuration
public class InterceptorConfig extends WebMvcConfigurationSupport {
    @Override
    protected void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(jwtInterceptor()) // 配置 JWT 拦截器规则
                .addPathPatterns("/**") // 拦截所有的请求路径
                .excludePathPatterns("/login", "/register", "/", "/file/upload", "/file/download/**"); // 排除 /login, /register 和根路径及文件上传下载
        super.addInterceptors(registry);
    }

    @Bean
    public JwtInterceptor jwtInterceptor() {
        return new JwtInterceptor();
    }
}
