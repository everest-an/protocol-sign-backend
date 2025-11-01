package com.dandelion.sign.bean.tableVO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * MiniProVO对象
 * </p>
 *
 * @author Nathan
 * @since 2020-12-15
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@ApiModel(value = "MiniPro对象", description = "小程序表")
public class MiniProVO implements Serializable {
    private static final long serialVersionUID = 1L;
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    @ApiModelProperty(value = "小程序名称")
    private String name;
    @ApiModelProperty(value = "公司ID")
    private Integer companyId;
    @ApiModelProperty(value = "logo")
    private String logoUrl;
    @ApiModelProperty(value = "小程序描述")
    private String description;
    @ApiModelProperty(value = "版本")
    private String version;
    @ApiModelProperty(value = "主体信息")
    private String companyInfo;
    @ApiModelProperty(value = "微信服务号")
    private String wechatOfficeAccount;
    @ApiModelProperty(value = "商户号")
    private String merchantNumber;
    @ApiModelProperty(value = "小程序appid (微信")
    private String appId;
    @ApiModelProperty(value = "小程序secret key (微信")
    private String secretKey;
    @ApiModelProperty(value = "微信支付merchant_id")
    private String wxMerchantId;
    @ApiModelProperty(value = "微信支付mchkey")
    private String wxMchkey;
    @ApiModelProperty(value = "微信支付证书路径")
    private String keyPath;
    @ApiModelProperty(value = "回调路径")
    private String notifyUrl;
    @ApiModelProperty(value = "支付宝appid")
    @TableField("alipay_appId")
    private String alipayAppid;
    @ApiModelProperty(value = "支付宝私钥")
    private String alipayPrivateKey;
    @ApiModelProperty(value = "支付宝公钥")
    private String alipayPublicKey;
    @ApiModelProperty(value = "百度appid")
    @TableField("bd_appId")
    private String bdAppid;
    @ApiModelProperty(value = "百度secret key")
    private String bdSecretKey;
    @ApiModelProperty(value = "头条appid")
    @TableField("tt_appId")
    private String ttAppid;
    @ApiModelProperty(value = "头条secret key")
    private String ttSecretKey;
    @ApiModelProperty(value = "钱方appid")
    private String qianfangAppId;
    @ApiModelProperty(value = "钱方secret")
    private String qianfangSecret;
    @ApiModelProperty(value = "钱方merchant_id")
    private String qianfangMerchantId;
    @ApiModelProperty(value = "univa pay key")
    private String univaPayKey;
    @ApiModelProperty(value = "univa pay merchant id")
    private String univaPayMerchantId;
    @ApiModelProperty(value = "创建时间")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    @ApiModelProperty(value = "创建用户id")
    private String createUserId;
    @ApiModelProperty(value = "是否删除")
    private Integer deleted;
    @ApiModelProperty(value = "上下架状态")
    private Integer status;
    @ApiModelProperty(value = "支付类型 0 微信 1 钱方")
    private Integer payType;
    @ApiModelProperty(value = "访客数")
    private Integer visitsNumbers;
    @ApiModelProperty(value = "浏览数")
    private Integer browseNumbers;
    @ApiModelProperty(value = "公司名称")
    private String companyName;
    @ApiModelProperty(value = "公司ID")
    private Integer miniProId = companyId;
    @ApiModelProperty(value = "核销码")
    private String writeOffCode;
    @ApiModelProperty(value = "已核销数量")
    private Integer writeOffCount;
    @ApiModelProperty(value = "邮件通知")
    private String emailNotification;

    @ApiModelProperty(value = "微信支付最低金额（元）")
    private BigDecimal wxMinPay;
    @ApiModelProperty(value = "钱方最低支付金额（日元）")
    private BigDecimal qianfangMinPay;

    @ApiModelProperty(value = "支付类型：0 微信；1 钱方；")
    private String payTypeTips;
    @ApiModelProperty(value = "汇率类型：1 人民币兑日元；2 人民币兑其他；")
    private Integer rateType;
    @ApiModelProperty(value = "汇率类型：1 人民币兑日元；2 人民币兑其他；")
    private String rateTypeTips;
    @ApiModelProperty(value = "汇率")
    private BigDecimal rate;
}
