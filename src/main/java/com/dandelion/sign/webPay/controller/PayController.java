package com.dandelion.sign.webPay.controller;

import com.alibaba.fastjson.JSONObject;
import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.enums.PayPaiPaymentIntent;
import com.dandelion.sign.bean.enums.PayPaiPaymentMethod;
import com.dandelion.sign.bean.parameterPM.customerpay.CustomerPayForm;
import com.dandelion.sign.bean.tableVO.CustomerVO;
import com.dandelion.sign.config.PayPaiProperties;
import com.dandelion.sign.exception.MyException;
import com.dandelion.sign.exception.ResultCode;
import com.dandelion.sign.service.ICustomerPayService;
import com.dandelion.sign.service.ICustomerService;
import com.dandelion.sign.service.IPayPaiService;
import com.dandelion.sign.utils.RandomUtils;
import com.dandelion.sign.webPay.bean.QueryPayPM;
import com.dandelion.sign.webPay.service.IPayService;
import com.paypal.api.payments.Links;
import com.paypal.api.payments.Payment;
import com.paypal.base.rest.PayPalRESTException;
import com.paypal.http.HttpResponse;
import com.paypal.http.exceptions.SerializeException;
import com.paypal.http.serializer.Json;
import com.paypal.orders.*;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.io.IOException;

/**
 * @author Nathan
 * create by wjk on 2023/5/24
 */
@RestController
@Api(tags = "客户端--支付相关")
@RequestMapping("/web/pay")
@Slf4j
public class PayController {

    @Autowired
    private PayPaiProperties payPaiProperties;

    @Autowired
    private IPayPaiService payPaiService;

    @Autowired
    private ICustomerPayService customerPayService;

    @Autowired
    private ICustomerService customerService;
    @Autowired
    private IPayService payService;

    private String CustomerNumber = null;

    @GetMapping("/payPai")
    public ResponseResult<String> v2PayPai(Double total, String currency, String description) {
        try {
            try {
                CustomerVO customerVO = customerService.selectCustomerToken();
                CustomerNumber = customerVO.getCustomerNumber();
            } catch (Exception e) {
                e.printStackTrace();
                throw new MyException(ResultCode.UNAUTHORIZED.getCode(), ResultCode.UNAUTHORIZED.getMsg(), "", "");
            }
            String outOrderId = RandomUtils.getTimeAndRandomNum(4);
            Payment payment = payPaiService.createPayment(outOrderId, total, currency, PayPaiPaymentMethod.paypal, PayPaiPaymentIntent.authorize, description);
            for (Links links : payment.getLinks()) {
                if (links.getRel().equals("approval_url")) {
                    // 客户付款登陆地址【判断币种CNY无法交易】
                    String paymentId = payment.getId();
                    log.info("创建支付订单返回paymentId : " + paymentId);
                    log.info("支付订单状态state : " + payment.getState());
                    log.info("支付订单创建时间create_time : " + payment.getCreateTime());
                    log.info("=========================================================================================");
                    return ResponseResult.success().setData(links.getHref() + "&useraction=commit");
                }
            }
        } catch (PayPalRESTException e) {
            log.error("调用失败：{}", e.getMessage(), e);
        }
        return ResponseResult.fail();
    }

    @GetMapping("/success")
    public String success(@RequestParam("PayerID") String payerId, @RequestParam("token") String orderNo) throws SerializeException {
        OrdersAuthorizeRequest request = new OrdersAuthorizeRequest(orderNo);
        request.requestBody(new OrderRequest());
        HttpResponse<Order> response = null;
        try {
            response = payPaiProperties.client().execute(request);
        } catch (IOException e1) {
            log.error("扣款失败：{}", e1.getMessage(), e1);
        }
        log.info("Status Code = {}, Status = {}, OrderID = {}", response.statusCode(), response.result().status(), response.result().id());
        for (LinkDescription link : response.result().links()) {
            log.info("Links-{}: {}    \tCall Type: {}", link.rel(), link.href(), link.method());
        }
        if ("COMPLETED".equals(response.result().status())) {
            for (PurchaseUnit purchaseUnit : response.result().purchaseUnits()) {
                for (com.paypal.orders.Authorization authorization : purchaseUnit.payments().authorizations()) {
                    log.info("=========================================================");
                    log.info("扣款成功");
                    log.info("authorize id: {}", authorization.id());
                    log.info("status: {}", authorization.status());
                    log.info("invoice_id: {}", authorization.invoiceId());
                    log.info("");
                }
            }
        }
        Payer buyer = response.result().payer();
        log.info("买家邮箱: {}", buyer.email());
        log.info("买家昵称: {} {}", buyer.name().givenName(), buyer.name().surname());
        log.info("买家ID: {}", payerId);
        log.info("订单号: {}", orderNo);
        String json = new JSONObject(new Json().serialize(response.result()).isEmpty()).toString();
        log.info("captureOrder response body: {}", json);
        log.info("=========================================================");
        CustomerPayForm param = new CustomerPayForm();
        param.setOderNo(orderNo);
        param.setPayStatus(2);
        param.setCustomerNumber(CustomerNumber);
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("买家id", payerId);
        jsonObject.put("订单号", orderNo);
        jsonObject.put("买家email", buyer.email());
        jsonObject.put("买家名称", buyer.name().givenName() + buyer.name().surname());
        param.setRespData(jsonObject.toJSONString());
        customerPayService.save(param);
        // return ResponseResult.success();
        return "Payment successful!";
    }


    @GetMapping("/cancel")
    public ResponseResult cancel(@RequestParam("token") String orderNo, @RequestParam String localOrderNo) {
        CustomerPayForm param = new CustomerPayForm();
        param.setOderNo(orderNo);
        param.setPayStatus(1);
        param.setRespData("支付取消");
        customerPayService.save(param);
        return ResponseResult.setData("paypai订单号: " + orderNo + "，订单号：" + localOrderNo + "    支付取消");
    }

    /**
     * 小狐狸查询支付结果
     *
     * @param queryPayPM
     * @return
     */
    @RequestMapping(value = "/queryMetaMaskPayStatus", method = {RequestMethod.POST})
    public ResponseResult queryMetaMask(@Valid QueryPayPM queryPayPM) {
        return payService.queryMetaMask(queryPayPM);
    }


}
