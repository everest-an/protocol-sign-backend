package com.dandelion.sign.webApi.bean.PM;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * <p>
 * CustomerContractForm对象
 * </p>
 *
 * @author Nathan
 * @since 2023-04-18
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@ApiModel(value = "CustomerContract对象", description = "用户合同")
public class CustomerContractByAuthorForm {
    @NotNull(message = "receiverEmail不能为空")
    @ApiModelProperty(value = "接收方邮箱(数组)")
    private String receiverEmail;
    @NotNull(message = "fileName不能为空")
    @ApiModelProperty(value = "文件名称")
    private String fileName;
    @NotNull(message = "authentication不能为空")
    @ApiModelProperty(value = "身份验证 0不要求  1要求")
    private Integer authentication;
    @NotNull(message = "placeMark不能为空")
    @ApiModelProperty(value = "位置标记")
    private String placeMark;
}