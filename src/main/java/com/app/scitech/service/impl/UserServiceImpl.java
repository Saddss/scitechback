package com.app.scitech.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.app.scitech.common.convention.exception.ClientException;
import com.app.scitech.common.convention.errorcode.BaseErrorCode;
import com.app.scitech.dao.entity.UserInfo;
import com.app.scitech.dao.mapper.UserInfoMapper;
import com.app.scitech.dao.dto.req.UserLoginReqDTO;
import com.app.scitech.dao.dto.req.UserRegisterReqDTO;
import com.app.scitech.dao.dto.req.UserUpdateReqDTO;
import com.app.scitech.dao.dto.req.UserQueryByUsernameReqDTO;
import com.app.scitech.dao.dto.req.UserQueryByIdReqDTO;
import com.app.scitech.dao.dto.req.UserDeleteReqDTO;
import com.app.scitech.dao.dto.resp.UserInfoRespDTO;
import com.app.scitech.dao.dto.resp.UserLoginRespDTO;
import com.app.scitech.service.UserService;
import com.app.scitech.util.JWTUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
@Slf4j
public class UserServiceImpl extends ServiceImpl<UserInfoMapper, UserInfo> implements UserService {

    @Override
    public UserInfoRespDTO register(UserRegisterReqDTO requestParam) {
        // 检查用户名是否已存在
        LambdaQueryWrapper<UserInfo> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(UserInfo::getUsername, requestParam.getUsername());
        UserInfo existUser = this.getOne(queryWrapper);
        if (existUser != null) {
            throw new ClientException(BaseErrorCode.USER_NAME_EXIST_ERROR);
        }

        // 检查手机号是否已存在
        queryWrapper.clear();
        queryWrapper.eq(UserInfo::getPhone, requestParam.getPhone());
        existUser = this.getOne(queryWrapper);
        if (existUser != null) {
            throw new ClientException(BaseErrorCode.PHONE_VERIFY_ERROR);
        }

        // 创建新用户
        UserInfo userInfo = BeanUtil.toBean(requestParam, UserInfo.class);
        userInfo.setActivate(1); // 默认激活
        if (StrUtil.isNotBlank(requestParam.getBirthday())) {
            userInfo.setBirthday(LocalDateTime.parse(requestParam.getBirthday() + " 00:00:00", 
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        }

        this.save(userInfo);
        return BeanUtil.toBean(userInfo, UserInfoRespDTO.class);
    }

    @Override
    public UserLoginRespDTO login(UserLoginReqDTO requestParam) {
        // 根据用户名查询用户
        LambdaQueryWrapper<UserInfo> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(UserInfo::getUsername, requestParam.getUsername());
        UserInfo userInfo = this.getOne(queryWrapper);
        
        if (userInfo == null) {
            throw new ClientException(BaseErrorCode.USER_NAME_VERIFY_ERROR);
        }

        // 验证密码（这里简化处理，实际应该加密比较）
        if (!userInfo.getPassword().equals(requestParam.getPassword())) {
            throw new ClientException(BaseErrorCode.PASSWORD_VERIFY_ERROR);
        }

        // 生成JWT token
        String token = JWTUtil.generateAccessToken(userInfo);
        
        UserLoginRespDTO loginRespDTO = new UserLoginRespDTO();
        loginRespDTO.setId(userInfo.getId());
        loginRespDTO.setUsername(userInfo.getUsername());
        loginRespDTO.setPhone(userInfo.getPhone());
        loginRespDTO.setToken(token);
        loginRespDTO.setExpireTime("24小时");

        return loginRespDTO;
    }

    @Override
    public UserInfoRespDTO getUserByUsername(UserQueryByUsernameReqDTO requestParam) {
        LambdaQueryWrapper<UserInfo> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(UserInfo::getUsername, requestParam.getUsername());
        UserInfo userInfo = this.getOne(queryWrapper);
        
        if (userInfo == null) {
            throw new ClientException(BaseErrorCode.USER_NAME_VERIFY_ERROR);
        }

        return BeanUtil.toBean(userInfo, UserInfoRespDTO.class);
    }

    @Override
    public UserInfoRespDTO updateUser(UserUpdateReqDTO requestParam) {
        UserInfo userInfo = this.getById(requestParam.getId());
        if (userInfo == null) {
            throw new ClientException(BaseErrorCode.USER_NAME_VERIFY_ERROR);
        }

        // 更新用户信息
        BeanUtil.copyProperties(requestParam, userInfo, "id", "username", "password");
        if (StrUtil.isNotBlank(requestParam.getBirthday())) {
            userInfo.setBirthday(LocalDateTime.parse(requestParam.getBirthday() + " 00:00:00", 
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        }

        this.updateById(userInfo);
        return BeanUtil.toBean(userInfo, UserInfoRespDTO.class);
    }

    @Override
    public UserInfoRespDTO getUserById(UserQueryByIdReqDTO requestParam) {
        UserInfo userInfo = this.getById(requestParam.getId());
        if (userInfo == null) {
            throw new ClientException(BaseErrorCode.USER_NAME_VERIFY_ERROR);
        }
        return BeanUtil.toBean(userInfo, UserInfoRespDTO.class);
    }

    @Override
    public void deleteUser(UserDeleteReqDTO requestParam) {
        UserInfo userInfo = this.getById(requestParam.getId());
        if (userInfo == null) {
            throw new ClientException(BaseErrorCode.USER_NAME_VERIFY_ERROR);
        }
        this.removeById(requestParam.getId());
    }
}
