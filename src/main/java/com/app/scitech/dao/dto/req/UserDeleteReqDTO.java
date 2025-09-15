package com.app.scitech.dao.dto.req;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotNull;

/**
 * 删除用户请求DTO
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDeleteReqDTO {

    /**
     * 用户ID
     */
    @NotNull(message = "用户ID不能为空")
    private Integer id;
}
