package com.dandelion.sign.bean.parameterPM.chaininfo;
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
    * ChainInfoForm对象
    * </p>
*
* @author Nathan
* @since 2023-04-18
*/
    @Data
@JsonIgnoreProperties(ignoreUnknown = true)
    @ApiModel(value="ChainInfo对象", description="")
public class ChainInfoPageForm extends Page {
            @TableId(value = "id", type = IdType.AUTO)
        private Integer id;
            @ApiModelProperty(value = "用户编号")
        private String customerNumber;
            @ApiModelProperty(value = "账户地址")
        private String accountAddress;
            @ApiModelProperty(value = "私钥")
        private String privateKey;
            @ApiModelProperty(value = "公钥")
        private String publicKey;
            @ApiModelProperty(value = "助记词")
        private String mnemonic;
            @ApiModelProperty(value = "创建时间")
        @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
        @JsonFormat(shape=JsonFormat.Shape.STRING,pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
        private Date createTime;
}