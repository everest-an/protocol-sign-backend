package com.dandelion.sign.bean.tableVO;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * CompanyUserAccountVO对象
 * </p>
 *
 * @author kevin
 * @since 2019-12-21
 */
@Data
@ApiModel(value = "CompanyUserAccount对象", description = "平台用户账号表")
public class CompanyUserAccountVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    @ApiModelProperty(value = "公司ID")
    private Integer commpanyId;

    @ApiModelProperty(value = "系统登录账号")
    private String account;

    @ApiModelProperty(value = "登录密码")
    private String password;

    @ApiModelProperty(value = "数据库名")
    private String dbName;

    @ApiModelProperty(value = "用户姓名")
    private String name;

    @ApiModelProperty(value = "头像")
    private String photoUrl;

    @ApiModelProperty(value = "职务")
    private String title;

    @ApiModelProperty(value = "移动电话")
    private String mobilePhone;

    @ApiModelProperty(value = "组件权限")
    private Integer componentAuth;

    @ApiModelProperty(value = "创建时间")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @ApiModelProperty(value = "逻辑删除")
    private Integer deleted;

    @ApiModelProperty(value = "小程序ID")
    private Integer miniProId;

    //小程序0  后台 1
    private String isWeb;

    @ApiModelProperty(value = "权限ID")
    private Integer roleId;
}