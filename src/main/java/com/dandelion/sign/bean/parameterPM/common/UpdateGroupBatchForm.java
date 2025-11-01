package com.dandelion.sign.bean.parameterPM.common;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 类描述：
 *
 * @author Shanice
 * @version 1.0
 * @date 2021/4/23 15:45
 */
@Data
public class UpdateGroupBatchForm {

    @NotNull(message = "批量ID 不能为空")
    @ApiModelProperty(value = "*批量ID（传参示例：[1,2,3]）")
    private String ids;

    @NotNull(message = "分组ID 不能为空")
    @ApiModelProperty(value = "*分组ID")
    private Integer groupId;

}
