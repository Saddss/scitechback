package com.app.scitech.dao.dto.req;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotNull;

/**
 * 根据用户ID查询用户请求DTO
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserQueryByIdReqDTO {

    /**
     * 用户ID
     */
    @NotNull(message = "用户ID不能为空")
    private Integer id;
}
