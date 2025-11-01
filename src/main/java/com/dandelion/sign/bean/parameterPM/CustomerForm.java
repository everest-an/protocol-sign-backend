package com.dandelion.sign.bean.parameterPM;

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

import java.util.Date;
import java.util.List;

/**
 * <p>
 * CustomerForm对象
 * </p>
 *
 * @author kevin
 * @since 2019-12-21
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@ApiModel(value = "Customer对象", description = "顾客表")
public class CustomerForm extends Page {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "小程序ID")
    private Integer miniProId;

    @ApiModelProperty(value = "微信id")
    private String openId;

    private String sessionKey;

    @ApiModelProperty(value = "客户名称")
    private String name;

    @ApiModelProperty(value = "头像")
    private String avatar;

    @ApiModelProperty(value = "昵称")
    private String nickName;

    @ApiModelProperty(value = "手机号")
    private String mobile;

    @ApiModelProperty(value = "邮箱")
    private String email;

    @ApiModelProperty(value = "性别；1男 0女 其他")
    private Integer gender;

    @ApiModelProperty(value = "生日")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date birthday;

    @ApiModelProperty(value = "国家")
    private String country;

    @ApiModelProperty(value = "州/省")
    private String state;

    @ApiModelProperty(value = "标签；多个以竖线分隔")
    private String tags;

    private String defaultAddress;

    @ApiModelProperty(value = "逻辑删除")
    @TableLogic
    @TableField(select = false)
    private Integer deleted;

    @ApiModelProperty(value = "修改时间")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    @ApiModelProperty(value = "创建时间")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;


    private List<String> time;
    private Integer selectPosition;
    private String keyWords;

    @ApiModelProperty(value = "用户编号")
    private String customerNo;

}
