package com.dandelion.sign.bean.parameterPM.common;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 类描述：
 *
 * @author Shanice
 * @version 1.0
 * @date 2021/3/1 13:25
 */
@Data
public class BatchIdsForm {
    @ApiModelProperty(value = "批量ID（传参示例：[1,2,3]）")
    private String ids;
}
