package com.app.scitech.dao.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
/**
 *
 * @author shenhongcan
 * @date 2025/3/6
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@TableName("user_info")
public class UserInfo {
    @TableId(type = IdType.AUTO)
    private Integer id;

    private String username;

    private String password;

    private String phone;

    private String province;

    private String city;

    private String district;

    private String community;

    private String residentialCommunity;

    private String locationDetail;

    private String avatarUrl;

    private LocalDateTime expireDate;

    private Integer activate;

    private LocalDateTime birthday;

    private Integer sex;

}
