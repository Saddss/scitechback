package com.app.scitech.dao.dto.req;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;

/**
 * 根据用户名查询用户请求DTO
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserQueryByUsernameReqDTO {

    /**
     * 用户名
     */
    @NotBlank(message = "用户名不能为空")
    private String username;
}
