//package org.example.tliasutils.Configuration;
//
//import org.example.tliasutils.Interceptor.LoginInterceptor;
//import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
//
//public class WebMvcConfigurer {
//    private final LoginInterceptor loginInterceptor;
//
//    public WebConfig(LoginInterceptor loginInterceptor) {
//        this.loginInterceptor = loginInterceptor;
//    }
//
//    @Override
//    public void addInterceptors(InterceptorRegistry registry) {
//        registry.addInterceptor(loginInterceptor)
//                .addPathPatterns("/**") // 拦截所有请求
//                .excludePathPatterns("/login"); // 放行登录接口
//    }
//}
