package com.dandelion.sign.bean.parameterPM.customerpay;
    import com.baomidou.mybatisplus.annotation.TableName;
    import com.baomidou.mybatisplus.annotation.IdType;
    import com.baomidou.mybatisplus.extension.activerecord.Model;
    import java.util.Date;
    import com.baomidou.mybatisplus.annotation.TableId;
    import java.io.Serializable;

    import io.swagger.annotations.ApiModel;
    import io.swagger.annotations.ApiModelProperty;
    import lombok.Data;
import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;
/**
* <p>
    * CustomerPayForm对象
    * </p>
*
* @author Nathan
* @since 2023-05-29
*/
    @Data
@JsonIgnoreProperties(ignoreUnknown = true)
    @ApiModel(value="CustomerPay对象", description="订单表")
public class CustomerPayPageForm extends Page {
            @TableId(value = "id", type = IdType.AUTO)
        private Integer id;
            @ApiModelProperty(value = "用户编号")
        private String customerNumber;
            @ApiModelProperty(value = "合同表id")
        private Integer contractId;
            @ApiModelProperty(value = "订单号")
        private String oderNo;
            @ApiModelProperty(value = "支付状态 0初始化 1 支付取消  2支付成功")
        private Integer payStatus;
            @ApiModelProperty(value = "回调数据")
        private String respData;
            @ApiModelProperty(value = "创建时间")
        @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
        @JsonFormat(shape=JsonFormat.Shape.STRING,pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
        private Date createTime;
            @ApiModelProperty(value = "更新时间")
        @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
        @JsonFormat(shape=JsonFormat.Shape.STRING,pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
        private Date updateTime;
}