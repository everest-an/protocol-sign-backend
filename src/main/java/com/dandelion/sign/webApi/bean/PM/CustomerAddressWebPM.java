package com.dandelion.sign.webApi.bean.PM;

import io.swagger.annotations.ApiParam;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 入参id
 */
@Data
public class CustomerAddressWebPM {

    @NotNull(message = "accountAddress不能为空")
    @ApiParam(value = "账户地址")
    private String accountAddress;

}
