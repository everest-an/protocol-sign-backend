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
 * Customer对象
 * </p>
 *
 * @author Nathan
 * @since 2023-04-17
 */
@Data
@TableName(value = "tbl_customer", resultMap = "BaseResultMap")
@JsonIgnoreProperties(ignoreUnknown = true)
@ApiModel(value = "Customer对象", description = "")
public class Customer extends Model<Customer> {

    private static final long serialVersionUID = 1L;
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    @ApiModelProperty(value = "用户编号")
    private String customerNumber;
    @ApiModelProperty(value = "昵称")
    private String nickName;
    @ApiModelProperty(value = "头像")
    private String avatar;
    @ApiModelProperty(value = "手机号")
    private String phone;
    @ApiModelProperty(value = "邮箱地址")
    private String emailAddress;
    @ApiModelProperty(value = "授权信息")
    private String auth;
    @ApiModelProperty(value = "密码")
    private String password;
    @ApiModelProperty(value = "账户地址")
    private String accountAddress;
    @ApiModelProperty(value = "手机号是否注册 是：1 否：0")
    private Integer phoneStatus;
    @ApiModelProperty(value = "身份证姓名")
    private String idCardName;
    @ApiModelProperty(value = "身份证号")
    private String idCardNum;
    @ApiModelProperty(value = "是否实名注册 是：1 否：0")
    private Integer idCardStatus;
    @ApiModelProperty(value = "密码最后更新时间")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date pwdUpdateDate;
    @ApiModelProperty(value = "免费状态 0(默认免费一次)  1付费")
    private Integer freeState;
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
    @ApiModelProperty(value = "帐号状态（0正常 1停用）")
    private Integer status;
    @ApiModelProperty(value = "身份状态 0未验证 1已验证")
    private Integer identityStatus;
    @ApiModelProperty(value = "来源:0系统内部 1 H5授权")
    private Integer source;

    @Override
    protected Serializable pkVal() {
        return this.id;
    }
}