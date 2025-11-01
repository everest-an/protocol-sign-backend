package com.dandelion.sign.bean.parameterPM.common;

import io.swagger.annotations.ApiParam;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 入参id
 */
@Data
public class MiniProIdPM {
    @NotNull(message = "小程序id不能为空")
    @ApiParam(value = "*小程序id")
    private Integer miniProId;
}
