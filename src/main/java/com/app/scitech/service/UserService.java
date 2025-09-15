package com.app.scitech.service;

import com.app.scitech.dto.req.UserLoginReqDTO;
import com.app.scitech.dto.req.UserRegisterReqDTO;
import com.app.scitech.dto.req.UserUpdateReqDTO;
import com.app.scitech.dto.req.UserQueryByUsernameReqDTO;
import com.app.scitech.dto.req.UserQueryByIdReqDTO;
import com.app.scitech.dto.req.UserDeleteReqDTO;
import com.app.scitech.dto.resp.UserInfoRespDTO;
import com.app.scitech.dto.resp.UserLoginRespDTO;
import com.baomidou.mybatisplus.extension.service.IService;
import com.app.scitech.dao.entity.UserInfo;

public interface UserService extends IService<UserInfo> {

    /**
     * 用户注册
     */
    UserInfoRespDTO register(UserRegisterReqDTO requestParam);

    /**
     * 用户登录
     */
    UserLoginRespDTO login(UserLoginReqDTO requestParam);

    /**
     * 根据用户名查询用户信息
     */
    UserInfoRespDTO getUserByUsername(UserQueryByUsernameReqDTO requestParam);

    /**
     * 更新用户信息
     */
    UserInfoRespDTO updateUser(UserUpdateReqDTO requestParam);

    /**
     * 根据用户ID查询用户信息
     */
    UserInfoRespDTO getUserById(UserQueryByIdReqDTO requestParam);

    /**
     * 删除用户
     */
    void deleteUser(UserDeleteReqDTO requestParam);
}
