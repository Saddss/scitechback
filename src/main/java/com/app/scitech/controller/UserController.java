package com.app.scitech.controller;

import com.app.scitech.common.convention.result.Result;
import com.app.scitech.common.convention.result.Results;
import com.app.scitech.dao.dto.req.UserLoginReqDTO;
import com.app.scitech.dao.dto.req.UserRegisterReqDTO;
import com.app.scitech.dao.dto.req.UserUpdateReqDTO;
import com.app.scitech.dao.dto.req.UserQueryByUsernameReqDTO;
import com.app.scitech.dao.dto.req.UserQueryByIdReqDTO;
import com.app.scitech.dao.dto.req.UserDeleteReqDTO;
import com.app.scitech.dao.dto.resp.UserInfoRespDTO;
import com.app.scitech.dao.dto.resp.UserLoginRespDTO;
import com.app.scitech.service.UserService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 用户注册
     */
    @PostMapping("/register")
    public Result<UserInfoRespDTO> register(@Valid @RequestBody UserRegisterReqDTO param) {
        UserInfoRespDTO result = userService.register(param);
        return Results.success(result);
    }

    /**
     * 用户登录
     */
    @PostMapping("/login")
    public Result<UserLoginRespDTO> login(@Valid @RequestBody UserLoginReqDTO param) {
        UserLoginRespDTO result = userService.login(param);
        return Results.success(result);
    }

    /**
     * 根据用户名查询用户信息
     */
    @PostMapping("/queryByUsername")
    public Result<UserInfoRespDTO> getUserByUsername(@Valid @RequestBody UserQueryByUsernameReqDTO param) {
        UserInfoRespDTO result = userService.getUserByUsername(param);
        return Results.success(result);
    }

    /**
     * 根据用户ID查询用户信息
     */
    @PostMapping("/queryById")
    public Result<UserInfoRespDTO> getUserById(@Valid @RequestBody UserQueryByIdReqDTO param) {
        UserInfoRespDTO result = userService.getUserById(param);
        return Results.success(result);
    }

    /**
     * 更新用户信息
     */
    @PostMapping("/update")
    public Result<UserInfoRespDTO> updateUser(@Valid @RequestBody UserUpdateReqDTO param) {
        UserInfoRespDTO result = userService.updateUser(param);
        return Results.success(result);
    }

    /**
     * 删除用户
     */
    @PostMapping("/delete")
    public Result<Void> deleteUser(@Valid @RequestBody UserDeleteReqDTO param) {
        userService.deleteUser(param);
        return Results.success();
    }
}
