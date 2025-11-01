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
public class CustomerContractSignForm {
    @NotNull(message = "fileCode不能为空")
    @ApiModelProperty(value = "文件编码")
    private String fileCode;
}