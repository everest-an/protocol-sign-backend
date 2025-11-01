package com.dandelion.sign.bean.parameterPM.face;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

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
public class FaceAddForm {
    @ApiModelProperty(value = "用户编号")
    private String customerNumber;
    @ApiModelProperty(value = "ISO alpha 3 format of the country the ID card is issued.")
    private String issuingCountry;
    @ApiModelProperty(value = "email address of the KYC applicant")
    private String email;
    @ApiModelProperty(value = "passport, government_id, drivers_license, residence_permit, visa, vehicle_registration_certificate,aadhaar, pancard")
    private String idType;
    // @ApiModelProperty(value = "jpg, jpeg, png file format of the ID front image recommendation: 1mb,  limit: 2mb")
    // private File idImage;
}