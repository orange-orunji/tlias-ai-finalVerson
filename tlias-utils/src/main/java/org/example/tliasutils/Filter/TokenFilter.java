package org.example.tliasutils.Filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.tliasutils.util.JWTUtil;

import java.io.IOException;

// 拦截所有请求
@WebFilter("/*")
public class TokenFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        // 1. 获取请求地址
        String uri = req.getRequestURI();
        System.out.println("请求路径：" + uri);

        // ==============================================
        // 【唯一放行：只有登录接口】
        // ==============================================
        if (uri.endsWith("/login")) {
            chain.doFilter(request, response); // 放行
            return;
        }

        // ==============================================
        // 【其他所有请求 → 必须校验 token】
        // ==============================================
        String token = req.getHeader("token");

        // 没有 token
        if (token == null || token.trim().isEmpty()) {
            System.out.println("token 为空");
            resp.setStatus(401);
            return;
        }

        // 解析 token
        try {
            JWTUtil.parseToken(token);
            System.out.println("✅ token 校验通过");
        } catch (Exception e) {
            System.out.println("❌ token 解析失败：" + e.getMessage());
            resp.setStatus(401);
            return;
        }

        // 全部校验通过 → 放行
        chain.doFilter(request, response);
    }
}