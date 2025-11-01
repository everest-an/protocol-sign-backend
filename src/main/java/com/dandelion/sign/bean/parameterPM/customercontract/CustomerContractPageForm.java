package com.dandelion.sign.bean.parameterPM.customercontract;
    import com.baomidou.mybatisplus.annotation.TableName;
    import com.baomidou.mybatisplus.annotation.IdType;
    import com.baomidou.mybatisplus.extension.activerecord.Model;
    import java.util.Date;
    import com.baomidou.mybatisplus.annotation.TableId;
    import com.baomidou.mybatisplus.annotation.TableLogic;
    import com.baomidou.mybatisplus.annotation.TableField;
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
    * CustomerContractForm对象
    * </p>
*
* @author Nathan
* @since 2023-04-18
*/
    @Data
@JsonIgnoreProperties(ignoreUnknown = true)
    @ApiModel(value="CustomerContract对象", description="用户合同")
public class CustomerContractPageForm extends Page {
            @TableId(value = "id", type = IdType.AUTO)
        private Integer id;
            @ApiModelProperty(value = "用户编号")
        private String customerNumber;
            @ApiModelProperty(value = "账户地址")
        private String accountAddress;
            @ApiModelProperty(value = "接收方邮箱(数组)")
        private String receiverEmail;
            @ApiModelProperty(value = "文件编码")
        private String fileCode;
            @ApiModelProperty(value = "文件名称")
        private String fileName;
            @ApiModelProperty(value = "身份验证 0不要求  1要求")
        private Integer authentication;
            @ApiModelProperty(value = "位置标记")
        private String placeMark;
            @ApiModelProperty(value = "状态 0等待中 1 签署中 2完成")
        private Integer status;
            @ApiModelProperty(value = "是否签名状态 0不是 1是")
        private Integer signStatus;
            @ApiModelProperty(value = "ar的id")
        @TableField("arweave_itemId")
        private String arweaveItemid;
            @ApiModelProperty(value = "ar的全路径")
        private String arweaveUrl;
            @ApiModelProperty(value = "发起方 0不是  1是")
        private Integer initiator;
            @ApiModelProperty(value = "base64")
        private String base64;
            @ApiModelProperty(value = "逻辑删除 0正常")
        @TableLogic
        @TableField(select = false)
        private Integer deleted;
            @ApiModelProperty(value = "创建时间")
        @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
        @JsonFormat(shape=JsonFormat.Shape.STRING,pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
        private Date createTime;
            @ApiModelProperty(value = "更新时间")
        @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
        @JsonFormat(shape=JsonFormat.Shape.STRING,pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
        private Date updateTime;
}