package com.dandelion.sign.service.impl;

import com.dandelion.sign.bean.enums.PayPaiPaymentIntent;
import com.dandelion.sign.bean.enums.PayPaiPaymentMethod;
import com.dandelion.sign.config.PayPaiProperties;
import com.dandelion.sign.config.constant.PayPalConstant;
import com.dandelion.sign.service.IPayPaiService;
import com.paypal.api.payments.*;
import com.paypal.api.payments.Payer;
import com.paypal.base.rest.APIContext;
import com.paypal.base.rest.PayPalRESTException;
import com.paypal.orders.*;
import com.paypal.orders.Item;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class PayPaiServiceImpl implements IPayPaiService {

    @Autowired
    private PayPaiProperties payPaiProperties;

    @Autowired
    private APIContext apiContext;

    @Override
    public Payment createPayment(String localOrderNo, Double total, String currency, PayPaiPaymentMethod method, PayPaiPaymentIntent intent, String description) throws PayPalRESTException {
        // 设置金额和单位对象
        Amount amount = new Amount();
        amount.setCurrency(currency);
        amount.setTotal(String.format("%.2f", total));
        // 设置具体的交易对象
        Transaction transaction = new Transaction();
        transaction.setDescription(description);
        transaction.setAmount(amount);
        transaction.setCustom(localOrderNo);
        // 交易集合-可以添加多个交易对象
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(transaction);

        Payer payer = new Payer();
        payer.setPaymentMethod(method.toString());//设置交易方式

        Payment payment = new Payment();
        payment.setIntent(intent.toString());//设置意图
        payment.setPayer(payer);
        payment.setTransactions(transactions);
        // 设置反馈url
        RedirectUrls redirectUrls = new RedirectUrls();
        redirectUrls.setCancelUrl(payPaiProperties.getDomain() + PayPalConstant.CANCEL_URL + "?localOrderNo=" + localOrderNo);
        redirectUrls.setReturnUrl(payPaiProperties.getDomain() + PayPalConstant.RETURN_URL);
        // 加入反馈对象
        payment.setRedirectUrls(redirectUrls);
        // 加入认证并创建交易
        return payment.create(apiContext);
    }
}
