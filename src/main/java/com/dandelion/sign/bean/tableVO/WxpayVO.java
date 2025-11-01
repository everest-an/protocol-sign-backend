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
    * WxpayVO对象
    * </p>
*
* @author Nathan
* @since 2020-12-13
*/
    @Data
@JsonIgnoreProperties(ignoreUnknown = true)
    @ApiModel(value="Wxpay对象", description="用于拉取微信支付")
public class WxpayVO implements Serializable {
private static final long serialVersionUID = 1L;
            @TableId(value = "id", type = IdType.AUTO)
        private Integer id;
            @ApiModelProperty(value = "微信订单号orderNum")
        private String orderNum;
            @ApiModelProperty(value = "支付内容")
        private String payParams;
        @JsonFormat(shape=JsonFormat.Shape.STRING,pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
        private Date createTime;
        @TableLogic
        @TableField(select = false)
        private Integer isDelete;


}