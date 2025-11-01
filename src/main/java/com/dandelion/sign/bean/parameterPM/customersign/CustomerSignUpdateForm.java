package com.dandelion.sign.bean.parameterPM.customersign;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * <p>
 * CustomerSignForm对象
 * </p>
 *
 * @author Nathan
 * @since 2023-04-19
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@ApiModel(value = "CustomerSign对象", description = "用户签署合同")
public class CustomerSignUpdateForm {
    @TableId(value = "id", type = IdType.AUTO)

    private Integer id;
    @ApiModelProperty(value = "用户编号")

    private String customerNumber;
    @ApiModelProperty(value = "文件编码")

    private String fileCode;
    @ApiModelProperty(value = "文件名称")

    private String fileName;
    @ApiModelProperty(value = "签署状态0未签署 1已签署 2等待其他人")

    private Integer signState;
    @ApiModelProperty(value = "签署时间")

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date signTime;
}