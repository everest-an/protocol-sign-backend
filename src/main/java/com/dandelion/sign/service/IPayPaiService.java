package com.dandelion.sign.service;

import com.dandelion.sign.bean.enums.PayPaiPaymentIntent;
import com.dandelion.sign.bean.enums.PayPaiPaymentMethod;
import com.paypal.api.payments.Payment;
import com.paypal.base.rest.PayPalRESTException;
import com.paypal.orders.OrderRequest;

public interface IPayPaiService {
    /**
     * 生成订单主体信息
     *
     */
    Payment createPayment(String localOrderNo, Double total, String currency, PayPaiPaymentMethod method, PayPaiPaymentIntent intent, String description) throws PayPalRESTException;
}
