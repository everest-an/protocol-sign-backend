package com.dandelion.sign.bean.parameterPM.common;

import io.swagger.annotations.ApiParam;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 类描述：
 *
 * @author Shanice
 * @version 1.0
 * @date 2021/5/20 17:11
 */
@Data
public class PageForm {

    @NotNull(message = "页码不能为空")
    @ApiParam(value = "*页码")
    private Integer pageNum = 1;

    @NotNull(message = "页数量不能为空")
    @ApiParam(value = "*页数量")
    private Integer pageSize = 20;

}
