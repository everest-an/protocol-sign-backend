package com.dandelion.sign.bean.parameterPM.contracthistory;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * <p>
 * ContractHistoryForm对象
 * </p>
 *
 * @author Nathan
 * @since 2023-04-19
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@ApiModel(value = "ContractHistory对象", description = "合约链上记录")
public class ContractHistoryUpdateForm {
    @TableId(value = "id", type = IdType.AUTO)

    private Integer id;
    @ApiModelProperty(value = "用户编号")

    private String customerNumber;
    @ApiModelProperty(value = "ar的id")
    @TableField("itemId")

    private String itemId;
    @ApiModelProperty(value = "ar的全路径")

    private String url;
    @ApiModelProperty(value = "base64")

    private String base64;
    @ApiModelProperty(value = "文件编码")

    private String fileCode;
    @ApiModelProperty(value = "文件编码新")

    private String fileCodeNew;
    @ApiModelProperty(value = "备注")

    private String remark;
}