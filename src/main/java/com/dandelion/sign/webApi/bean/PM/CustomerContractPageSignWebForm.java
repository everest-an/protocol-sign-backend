package com.dandelion.sign.webApi.bean.PM;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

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
@ApiModel(value = "CustomerContract对象", description = "")
public class CustomerContractPageSignWebForm extends Page {
    @ApiModelProperty(value = "文件名称")
    private String fileName;
    @ApiModelProperty(value = "状态 签署状态0未签署 1已签署")
    private Integer status;

}