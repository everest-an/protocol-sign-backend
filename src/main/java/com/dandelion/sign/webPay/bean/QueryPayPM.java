package com.dandelion.sign.webPay.bean;

import io.swagger.annotations.ApiParam;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 入参id
 */
@Data
public class QueryPayPM {


    @NotNull(message = "txhash不能为空")
    @ApiParam(value = "交易hash")
    private String txhash;
    @NotNull(message = "链ID不能为空")
    @ApiParam(value = "链ID")
    private Integer chainId;
    @NotNull(message = "net不能为空")
    @ApiParam(value = "net网络(0正式 1测试(默认) )")
    private Integer net = 1;

}
