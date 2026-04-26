//package org.example.tliasutils.Interceptor;
//
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.example.tliasutils.util.JWTUtil;
//import org.springframework.lang.NonNull;
//import org.springframework.stereotype.Component;
//import org.springframework.web.servlet.HandlerInterceptor;
//
//@Component
//public class LoginInterceptor implements HandlerInterceptor {
//
//    @Override
//    public boolean preHandle(HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull Object handler) throws Exception {
//        // 1. 从请求头获取 token
//        String token = request.getHeader("token");
//
//        // 2. 判断 token 是否为空
//        if (token == null || token.isEmpty()) {
//            response.setStatus(401);
//            return false; // 不放行
//        }
//
//        // 3. 解析 token（用你之前写的 JwtUtil）
//        try {
//            JWTUtil.parseToken(token);
//        } catch (Exception e) {
//            response.setStatus(401);
//            return false;
//        }
//
//        // 4. 放行
//        return true;
//    }
//}