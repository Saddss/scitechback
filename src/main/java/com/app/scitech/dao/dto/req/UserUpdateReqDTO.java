package com.app.scitech.dao.dto.req;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.NoArgsConstructor;

/**
 * 用户信息更新请求DTO
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserUpdateReqDTO {

    /**
     * 用户ID
     */
    private Integer id;

    /**
     * 手机号
     */
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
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
     * 性别：0-女，1-男
     */
    private Integer sex;

    /**
     * 生日
     */
    private String birthday;
}
