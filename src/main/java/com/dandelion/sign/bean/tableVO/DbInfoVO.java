package com.dandelion.sign.bean.tableVO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * DbInfoVO对象
 * </p>
 *
 * @author Shanice
 * @since 2021-01-05
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@ApiModel(value = "DbInfo对象", description = "数据库信息")
public class DbInfoVO implements Serializable {

    private static final long serialVersionUID = 1L;
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    @ApiModelProperty(value = "小程序ID")
    private Integer miniProId;
    @ApiModelProperty(value = "操作类型")
    private Integer type;
    @ApiModelProperty(value = "数据库名")
    private String dbName;
    @ApiModelProperty(value = "逻辑删除：0正常；1删除；")
    @TableLogic
    @TableField(select = false)
    private Integer deleted;

}
