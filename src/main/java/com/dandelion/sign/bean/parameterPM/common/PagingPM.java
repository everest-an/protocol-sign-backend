package com.dandelion.sign.bean.parameterPM.common;

import io.swagger.annotations.ApiParam;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 分页入参
 */
@Data
public class PagingPM {

    @NotNull(message = "页码不能为空")
    @ApiParam(value = "*页码")
    private Integer pageNum = 1;

    @NotNull(message = "页数量不能为空")
    @ApiParam(value = "*页数量")
    private Integer pageSize = 20;

    private Integer orderStatus;
    private List<String> orderTime;
    private String orderNo;
    private String code;
    private Integer id;
    private Integer customerId;
    private List<String> time;
}
