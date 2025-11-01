package com.dandelion.sign.bean.parameterPM.common;

import io.swagger.annotations.ApiParam;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 入参id(查询单条信息/详情用)
 */
@Data
public class IdPM {

    @NotNull(message = "id不能为空")
    @ApiParam(value = "*id")
    private Integer id;
}
