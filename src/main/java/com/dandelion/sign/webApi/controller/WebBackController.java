package com.dandelion.sign.webApi.controller;

import com.dandelion.sign.service.IAuthenticationService;
import com.dandelion.sign.service.ICustomerContractService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.nio.charset.StandardCharsets;

/**
 * @author Nathan
 * create by wjk on 2023/4/18
 */
@RestController
@Api(tags = "客户端--回调")
@RequestMapping("/web/callBack")
@Slf4j
public class WebBackController {
    @Autowired
    public ICustomerContractService customerContractService;
    @Autowired
    public IAuthenticationService authenticationService;


    @ApiOperation(value = "argosnotify", notes = "")
    @RequestMapping(value = "/argosnotify", method = {RequestMethod.GET, RequestMethod.POST})
    public ModelAndView argosnotify(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String notifyData = null;
        String method = request.getMethod();
        log.info("【argos回调】进入方法，请求方式：" + method);
        if (StringUtils.equalsAnyIgnoreCase("GET", method)) {
            log.info(request.getQueryString());
            notifyData = request.getQueryString();
        } else {
            notifyData = IOUtils.toString(request.getInputStream(), StandardCharsets.UTF_8);
        }

        log.info("【argos回调】回调数据：" + notifyData);


        response.getWriter().write("<xml><return_code><![CDATA[SUCCESS]]></return_code></xml>");
        return null;
    }

    /**
     * {"id":"b2d27fcd-a490-4ae8-b04c-5b6c2cdd82d3","attemptId":"d1cc592c-ae3d-476c-a8d1-c929a87eaf81","feature":"selfid","code":7001,"action":"started","vendorData":"1235456"}
     * <p>
     * {"id":"b2d27fcd-a490-4ae8-b04c-5b6c2cdd82d3","attemptId":"d1cc592c-ae3d-476c-a8d1-c929a87eaf81","feature":"selfid","code":7002,"action":"submitted","vendorData":"1235456"}
     * <p>
     * {"status":"success","verification":{"acceptanceTime":"2023-07-04T09:03:09.134090Z","decisionTime":"2023-07-04T11:18:32.025275Z","code":9001,"id":"3ac930f2-be89-4849-8fa8-ef31b24f2b5e","vendorData":"456789","status":"approved","reason":null,"reasonCode":null,"person":{"firstName":"王","lastName":"健康","citizenship":null,"idNumber":null,"gender":null,"dateOfBirth":null,"yearOfBirth":null,"placeOfBirth":null,"nationality":null,"pepSanctionMatch":null},"document":{"number":null,"type":"PASSPORT","country":"CN","validFrom":null,"validUntil":null},"comments":[],"additionalVerifiedData":{}},"technicalData":{"ip":"111.162.20.172"}}
     *
     * @param request
     * @param response
     * @return
     * @throws Exception
     */
    @ApiOperation(value = "veriff回调", notes = "")
    @RequestMapping(value = "/veriffNotify", method = {RequestMethod.GET, RequestMethod.POST})
    public ModelAndView veriffNotify(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String notifyData = null;
        String method = request.getMethod();
        log.info("【veriff回调】进入方法，请求方式：" + method);
        if (StringUtils.equalsAnyIgnoreCase("GET", method)) {
            log.info(request.getQueryString());
            notifyData = request.getQueryString();
        } else {
            notifyData = IOUtils.toString(request.getInputStream(), StandardCharsets.UTF_8);
        }
        log.info("【veriff回调】回调数据：" + notifyData);

        String str = authenticationService.callBack(notifyData);
        // response.getWriter().write("<xml><return_code><![CDATA[SUCCESS]]></return_code></xml>");
        return null;
    }
}
