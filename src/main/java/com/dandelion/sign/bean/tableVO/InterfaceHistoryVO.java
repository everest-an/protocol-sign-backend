package com.dandelion.sign.bean.tableVO;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * InterfaceHistoryVO对象
 * </p>
 *
 * @author Nathan
 * @since 2020-01-03
 */
@Data
@ApiModel(value="InterfaceHistory对象", description="接口访问记录")
public class InterfaceHistoryVO implements Serializable {

    private static final long serialVersionUID = 1L;

                                                                        private Integer id;

        @ApiModelProperty(value = "路径")
                        private String url;

        @ApiModelProperty(value = "IP地址")
                        private String ipAddress;

        @ApiModelProperty(value = "状态0成功  -1 ")
                        private String state;

        @ApiModelProperty(value = "0小程序 1 后台 ")
                        private String isWeb;

        @ApiModelProperty(value = "小程序id")
                        private Integer miniProId;

        @ApiModelProperty(value = "小程序 则是openid  ,后台则是数据库用户id")
                        private String userId;

        @ApiModelProperty(value = "参数")
                        private String params;

        @ApiModelProperty(value = "时间")
                    @JsonFormat(shape=JsonFormat.Shape.STRING,pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date createTime;


}