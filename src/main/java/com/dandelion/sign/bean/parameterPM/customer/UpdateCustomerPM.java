package com.dandelion.sign.bean.parameterPM.customer;

import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiParam;
import lombok.Data;
import org.hibernate.validator.constraints.Range;

/**
 * Author: Shanice
 * Date: 2019/12/30 17:44
 * Content:
 */
@Data
public class UpdateCustomerPM {

    @ApiParam(value = "客户名称")
    private String name;

    @ApiParam(value = "头像")
    private String avatar;

    @ApiParam(value = "昵称")
    private String nickName;

    @ApiParam(value = "手机号")
    private String mobile;

    @ApiModelProperty(value = "邮箱")
    private String email;

    @Range(min = 0, max = 2, message = "性别只能是0或1")
    @ApiParam(value = "性别；1男 0女 2其他")
    private Integer gender;

    @ApiParam(value = "生日（格式2020-01-01 00:00:00）")
    private String birthday;

    @ApiParam(value = "国家")
    private String country;

    @ApiParam(value = "州/省")
    private String state;

    @ApiParam(value = "标签；多个以竖线分隔")
    private String tags;

    @ApiParam(value = "默认地址")
    private String defaultAddress;

}
