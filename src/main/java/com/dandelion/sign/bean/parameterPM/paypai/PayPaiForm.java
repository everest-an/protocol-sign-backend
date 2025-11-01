package com.dandelion.sign.bean.parameterPM.paypai;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@ApiModel(value="PayPaiForm对象", description="")
public class PayPaiForm {
   private String localOrderNo;

   private String price;

   private String description;
}
