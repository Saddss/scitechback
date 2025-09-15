package com.app.scitech.dao.dto.resp;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 用户信息响应DTO
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserInfoRespDTO {

    /**
     * 用户ID
     */
    private Integer id;

    /**
     * 用户名
     */
    private String username;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 省份
     */
    private String province;

    /**
     * 城市
     */
    private String city;

    /**
     * 区县
     */
    private String district;

    /**
     * 社区
     */
    private String community;

    /**
     * 住宅小区
     */
    private String residentialCommunity;

    /**
     * 详细地址
     */
    private String locationDetail;

    /**
     * 头像URL
     */
    private String avatarUrl;

    /**
     * 过期时间
     */
    private LocalDateTime expireDate;

    /**
     * 激活状态：0-未激活，1-已激活
     */
    private Integer activate;

    /**
     * 生日
     */
    private LocalDateTime birthday;

    /**
     * 性别：0-女，1-男
     */
    private Integer sex;
}
