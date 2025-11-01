package com.dandelion.sign.bean.parameterPM.verifycode;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * <p>
 * VerifyCodeForm对象
 * </p>
 *
 * @author Nathan
 * @since 2023-04-17
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@ApiModel(value = "VerifyCode对象", description = "验证码")
public class VerifyCodePageForm extends Page {
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    @ApiModelProperty(value = "邮箱地址")
    private String emailAddress;
    private String code;
    @ApiModelProperty(value = "内容")
    private String content;
    @ApiModelProperty(value = "手机号")
    private String phone;
    @ApiModelProperty(value = "类型 0默认小程序 1 H5 2 H5授权")
    private Integer type;
    @ApiModelProperty(value = "创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    @ApiModelProperty(value = "逻辑删除")
    @TableLogic
    @TableField(select = false)
    private Integer deleted;
}