package com.dandelion.sign.bean.parameterPM.facehistory;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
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
 * FaceHistoryForm对象
 * </p>
 *
 * @author Nathan
 * @since 2023-06-16
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@ApiModel(value = "FaceHistory对象", description = "识别记录")
public class FaceHistoryUpdateForm {
    @TableId(value = "id", type = IdType.AUTO)

    private Integer id;
    @ApiModelProperty(value = "用户编号")

    private String customerNumber;
    @ApiModelProperty(value = "Needed for retry.")

    private String submissionId;
    @TableField("faceImage")

    private String faceImage;

    private String name;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date dateOfBirth;
    @ApiModelProperty(value = "<pending, approved, rejected, incomplete>          data and step 2retry is recommended until kycStatus returns'pending', 'approved'or'rejected'.")

    private String kycStatus;

    private String faceSimilarityScore;

    private String livenessScore;

    private String verificationResult;

    private String retryCount;

    private String retry;

    private String remark;
}