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
 * Authentication对象
 * </p>
 *
 * @author Nathan
 * @since 2023-07-04
 */
@Data
@TableName(value = "tbl_authentication", resultMap = "BaseResultMap")
@JsonIgnoreProperties(ignoreUnknown = true)
@ApiModel(value = "Authentication对象", description = "身份验证")
public class Authentication extends Model<Authentication> {

    private static final long serialVersionUID = 1L;
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    @ApiModelProperty(value = "用户编号")
    private String customerNumber;
    @ApiModelProperty(value = "邮箱地址")
    private String emailAddress;
    @ApiModelProperty(value = "账户地址")
    private String accountAddress;
    @ApiModelProperty(value = "文件编码")
    private String fileCode;
    @ApiModelProperty(value = "订单编号")
    private String oderCode;
    @ApiModelProperty(value = "类型 0  1 开始提交 2结束提交 3校验结果")
    private Integer type;
    @ApiModelProperty(value = "UUID v4，用于标识地址会话证明")
    private String veriffId;
    @ApiModelProperty(value = "UUID v4，用于标识地址会话尝试的证明。例如用于获取上传的媒体")
    @TableField("addressId")
    private String addressId;
    @ApiModelProperty(value = "触发事件的功能（selfid 指最终用户流）")
    private String feature;
    @ApiModelProperty(value = "事件代码（7001,7002,7004、7005 之一）")
    private String code;
    @ApiModelProperty(value = "对应的动作描述（已启动、已提交之一）")
    private String action;
    @ApiModelProperty(value = "客户端特定的数据字符串")
    @TableField("vendorData")
    private String vendorData;
    @ApiModelProperty(value = "校验结果")
    private String authResult;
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