package com.dandelion.sign.bean.parameterPM.face;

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
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * <p>
 * FaceForm对象
 * </p>
 *
 * @author Nathan
 * @since 2023-06-16
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@ApiModel(value = "Face对象", description = "人脸身份")
public class FacePageForm extends Page {
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    @ApiModelProperty(value = "用户编号")
    private String customerNumber;
    @ApiModelProperty(value = "ISO alpha 3 format of the country the ID card is issued.")
    private String issuingCountry;
    @ApiModelProperty(value = "email address of the KYC applicant")
    private String email;
    @ApiModelProperty(value = "passport, government_id, drivers_license, residence_permit, visa, vehicle_registration_certificate,aadhaar, pancard")
    private String idType;
    @ApiModelProperty(value = "jpg, jpeg, png file format of the ID front image recommendation: 1mb,  limit: 2mb")
    private String idImage;
    @ApiModelProperty(value = "jpg, jpeg, png file format of the ID back image recommendation: 1mb,  limit: 2mb")
    private String idBackImage;
    @ApiModelProperty(value = "Needed for retry.")
    private String submissionId;
    @ApiModelProperty(value = "Unique Id needed for retry")
    private String submissionId2;
    @ApiModelProperty(value = "custom optional unique identifier of the user")
    private Integer userid;
    @ApiModelProperty(value = "custom optional field")
    private String cf1;
    @ApiModelProperty(value = "custom optional field")
    private String cf2;
    @ApiModelProperty(value = "custom optional field")
    private String cf3;
    @ApiModelProperty(value = "OCR object that contains ID card information. If OCR fails, this parameter is not returned.")
    private String reviewOcrData;
    @ApiModelProperty(value = "Whether the ID has specific information or not. documentnumber, expireDate, gender, identityNumber, issueDate, nationality: true/false")
    private String documentFields;
    private String missingFields;
    @ApiModelProperty(value = "true if the ID card front image is successfully received. false otherwise.")
    private String fileUpload;
    @ApiModelProperty(value = "true if the ID card back image is successfully received. false otherwise.")
    private String fileBackUpload;
    private String acceptedFullIdInfo;
    private String retry;
    private String retryCount;
    private String kycStatus;
    @ApiModelProperty(value = "逻辑删除 0正常")
    @TableLogic
    @TableField(select = false)
    private Integer deleted;
    @ApiModelProperty(value = "创建时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    @ApiModelProperty(value = "更新时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;
}