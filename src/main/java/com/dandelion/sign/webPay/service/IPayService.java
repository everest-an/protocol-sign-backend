package com.dandelion.sign.webPay.service;

import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.webPay.bean.QueryPayPM;

/**
 * @author Nathan
 * create by wjk on 2023/6/30
 */
public interface IPayService {
    ResponseResult queryMetaMask(QueryPayPM queryPayPM);
}
