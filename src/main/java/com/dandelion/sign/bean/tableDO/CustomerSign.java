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
 * CustomerSign对象
 * </p>
 *
 * @author Nathan
 * @since 2023-04-19
 */
@Data
@TableName(value = "tbl_customer_sign", resultMap = "BaseResultMap")
@JsonIgnoreProperties(ignoreUnknown = true)
@ApiModel(value = "CustomerSign对象", description = "用户签署合同")
public class CustomerSign extends Model<CustomerSign> {

    private static final long serialVersionUID = 1L;
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    @ApiModelProperty(value = "用户编号")
    private String customerNumber;
    @ApiModelProperty(value = "文件编码")
    private String fileCode;
    @ApiModelProperty(value = "文件名称")
    private String fileName;
    @ApiModelProperty(value = "签署状态0未签署 1已签署 2等待其他人签署")
    private Integer signState;
    @ApiModelProperty(value = "签署时间")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date signTime;
    @ApiModelProperty(value = "逻辑删除 0正常")
    @TableLogic
    @TableField(select = false)
    private Integer deleted;
    @ApiModelProperty(value = "创建时间")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @Override
    protected Serializable pkVal() {
        return this.id;
    }
}