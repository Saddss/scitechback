package com.app.scitech.common.filter;

import com.app.scitech.common.UserInfoContext;
import com.app.scitech.dao.entity.UserInfo;
import com.app.scitech.dao.mapper.UserInfoMapper;
import com.app.scitech.util.JWTUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import java.io.IOException;
import java.util.List;

@Slf4j
@WebFilter(urlPatterns = "/*")
public class RequestFilter implements Filter {

    private UserInfoMapper userInfoMapper;

    private static final List<String> EXCLUDE_URI = List.of(
            "/user/login"
    );

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
        ServletContext servletContext = filterConfig.getServletContext();
        WebApplicationContext webApplicationContext = WebApplicationContextUtils.getWebApplicationContext(servletContext);

        if (webApplicationContext != null) {
            userInfoMapper = webApplicationContext.getBean(UserInfoMapper.class);
        }

    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        log.info("web filter in");
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        // 放行 OPTIONS 预检请求
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            filterChain.doFilter(servletRequest, servletResponse);
            return;
        }

        log.info("web filter in");
        if (EXCLUDE_URI.contains(request.getRequestURI())) {
            filterChain.doFilter(servletRequest, servletResponse);
            return;
        }

        String token = request.getHeader("token");
        System.out.println("token:" + token);
        if (token == null || !isValidToken(token)) {
            // 手动添加跨域头
            response.setHeader("Access-Control-Allow-Origin", "*");
            response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE");
            response.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write("{\"message\": \"Token is invalid or missing, please log in again.\"}");
            return;
        }

        filterChain.doFilter(servletRequest, servletResponse);

    }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }

    private boolean isValidToken(String token) {
        UserInfo userDO = JWTUtil.parseJwtToken(token);
        if (userDO != null && userDO.getUsername() != null && userDO.getPhone() != null) {
            QueryWrapper<UserInfo> eq = new QueryWrapper<UserInfo>()
                    .eq("username", userDO.getUsername())
                    .eq("phone", userDO.getPhone());
            UserInfo userDO1 = userInfoMapper.selectOne(eq);
            if (userDO1 != null) {
                UserInfoContext.set("username", userDO1.getUsername());
                UserInfoContext.set("phone", userDO1.getPhone());
                UserInfoContext.set("id", String.valueOf(userDO1.getId()));
                return true;
            }
        }
        return false;
    }
}