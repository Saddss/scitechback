package com.app.scitech.common.interceptor;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.data.redis.core.script.RedisScript;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;
import java.util.Collections;

@Component
public class IpRateLimiter implements HandlerInterceptor {

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    // 时间窗口，单位：秒
    private static final String TIME_WINDOW = "5";
    // 最大请求次数
    private static final String MAX_REQUESTS = "30";

    // 定义 Lua 脚本
    private static final String LUA_SCRIPT =
            "local current = redis.call('get', KEYS[1]) " +
                    "if current then " +
                    "    current = tonumber(current) " +
                    "    if current + 1 > tonumber(ARGV[1]) then " +
                    "        return 0 " +
                    "    else " +
                    "        redis.call('incr', KEYS[1]) " +
                    "        return 1 " +
                    "    end " +
                    "else " +
                    "    redis.call('setex', KEYS[1], tonumber(ARGV[2]), 1) " +
                    "    return 1 " +
                    "end";

    // 将 redisScript 设置为实例属性
    private RedisScript<Long> redisScript;

    // 初始化方法，使用 @PostConstruct 注解，在 Bean 初始化完成后执行
    @PostConstruct
    public void init() {
        redisScript = new DefaultRedisScript<>(LUA_SCRIPT, Long.class);
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws IOException {
        // 获取客户端 IP 地址
        String ip = request.getRemoteAddr();
        // 构建 Redis 键
        String key = "ip_rate_limit:" + ip;

        // 执行 Lua 脚本
        Long result = redisTemplate.execute(redisScript, Collections.singletonList(key), MAX_REQUESTS, TIME_WINDOW);

        // 根据结果判断是否允许请求
        if (result != null && result == 0) {
            // 超过限制，返回 429 状态码
            response.setStatus(429);
            response.getWriter().write("Too many requests, please try again later.");
            return false;
        }
        System.out.println(ip +  " rate: " + redisTemplate.opsForValue().get(key));
        return true;
    }
}
