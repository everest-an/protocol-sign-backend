package com.dandelion.sign.bean.tableDO;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * ContractHistory对象
 * </p>
 *
 * @author Nathan
 * @since 2023-04-19
 */
@Data
@TableName(value = "tbl_contract_history", resultMap = "BaseResultMap")
@JsonIgnoreProperties(ignoreUnknown = true)
@ApiModel(value = "ContractHistory对象", description = "合约链上记录")
public class ContractHistory extends Model<ContractHistory> {

    private static final long serialVersionUID = 1L;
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
    @ApiModelProperty(value = "逻辑删除 0正常")
    @TableLogic
    @TableField(select = false)
    private Integer deleted;
    @ApiModelProperty(value = "创建时间")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    @ApiModelProperty(value = "更新时间")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    @Override
    protected Serializable pkVal() {
        return this.id;
    }
}