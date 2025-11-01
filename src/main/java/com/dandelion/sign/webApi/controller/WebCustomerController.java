package com.dandelion.sign.webApi.controller;

import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.service.ICustomerService;
import com.dandelion.sign.webApi.bean.PM.CustomerAddressWebPM;
import com.dandelion.sign.webApi.bean.PM.CustomerWebPM;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

/**
 * @author Nathan
 * create by wjk on 2023/4/18
 */
@RestController
@Api(tags = "客户端--用户信息")
@RequestMapping("/web/customer")
@Slf4j
public class WebCustomerController {
    @Autowired
    private ICustomerService customerService;

    @ApiOperation(value = "邮箱查询用户地址", notes = "返回不存在,进行添加")
    @RequestMapping(value = "/queryInfoByEmail", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult queryInfoByEmail(@Valid CustomerWebPM customerWebPM) {
        return customerService.queryInfoByEmail(customerWebPM);
    }

    @ApiOperation(value = "账户地址查询用户邮箱", notes = "如果返回不存在,直接提示,不进行添加")
    @RequestMapping(value = "/queryInfoByAccountAddress", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult queryInfoByAccountAddress(@Valid CustomerAddressWebPM customerWebPM) {
        return customerService.queryInfoByAccountAddress(customerWebPM);
    }


    @ApiOperation(value = "查询登录人信息", notes = "")
    @RequestMapping(value = "/queryInfo", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult queryInfo() {
        return customerService.queryInfo();
    }
}
