package com.dandelion.sign.bean.parameterPM.customer;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 类描述：解密手机号需要的入参
 *
 * @author Shanice
 * @version 1.0
 * @date 2021/3/19 16:44
 */
@Data
public class DecryptMobileForm {

    @NotNull(message = "encryptedData 不能为空")
    @ApiModelProperty(value = "*包括敏感数据在内的完整用户信息的加密数据")
    private String encryptedData;

    @NotNull(message = "iv 不能为空不能为空")
    @ApiModelProperty(value = "*加密算法的初始向量")
    private String iv;

    @ApiModelProperty(value = "sessionKey（小程序不传）")
    String sessionKey;

}
