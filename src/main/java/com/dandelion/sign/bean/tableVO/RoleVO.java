package com.dandelion.sign.bean.tableVO;

import com.baomidou.mybatisplus.annotation.IdType;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;

import java.io.Serializable;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * <p>
 * RoleVO对象
 * </p>
 *
 * @author Nathan
 * @since 2021-05-14
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@ApiModel(value = "Role对象", description = "")
public class RoleVO implements Serializable {
    private static final long serialVersionUID = 1L;
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    private String roleName;
    @ApiModelProperty(value = "1 管理员 2 电商客户 3其它客户")
    private Integer type;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    @ApiModelProperty(value = "组件")
    private String components;
    @ApiModelProperty("菜单")
    private String menus;
    @TableLogic
    @TableField(select = false)
    private Integer deleted;


}