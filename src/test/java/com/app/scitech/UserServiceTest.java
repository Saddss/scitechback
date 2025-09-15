package com.app.scitech;

import com.app.scitech.dao.dto.req.UserLoginReqDTO;
import com.app.scitech.dao.dto.req.UserRegisterReqDTO;
import com.app.scitech.dao.dto.resp.UserLoginRespDTO;
import com.app.scitech.dao.dto.resp.UserInfoRespDTO;
import com.app.scitech.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 用户服务测试类
 */
@SpringBootTest
public class UserServiceTest {

    @Autowired
    private UserService userService;

    @Test
    public void testUserRegister() {
        UserRegisterReqDTO registerReq = new UserRegisterReqDTO();
        registerReq.setUsername("testuser");
        registerReq.setPassword("123456");
        registerReq.setPhone("13800138000");
        registerReq.setSex(1);

        UserInfoRespDTO result = userService.register(registerReq);
        assertNotNull(result);
        assertEquals("testuser", result.getUsername());
        assertEquals("13800138000", result.getPhone());
    }

    @Test
    public void testUserLogin() {
        UserLoginReqDTO loginReq = new UserLoginReqDTO();
        loginReq.setUsername("testuser");
        loginReq.setPassword("123456");

        UserLoginRespDTO result = userService.login(loginReq);
        assertNotNull(result);
        assertEquals("testuser", result.getUsername());
        assertNotNull(result.getToken());
    }
}
