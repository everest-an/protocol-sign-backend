package com.dandelion.sign.bean.parameterPM.common;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiParam;
import lombok.Data;

/**
 * <p>
 * CouponForm对象
 * </p>
 *
 * @author kevin
 * @since 2019-12-19
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@ApiModel(value = "名称分页查询", description = "")
public class NamePageCoupon extends PagingPM {
    @ApiParam(value = "名称")
    private String name;

}