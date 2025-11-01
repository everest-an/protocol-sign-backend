package com.dandelion.sign.webApi.bean.PM;

import io.swagger.annotations.ApiParam;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 入参id
 */
@Data
public class EmailLoginPM {

    @NotNull(message = "验证码不能为空")
    @ApiParam(value = "验证码")
    private String code;
    @NotNull(message = "邮箱不能为空")
    @ApiParam(value = "邮箱")
    private String emailAddress;

}
