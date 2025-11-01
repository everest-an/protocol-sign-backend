package com.dandelion.sign.webPay.service.serviceImpl;

import com.alibaba.fastjson.JSONObject;
import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.enums.CodeEnum;
import com.dandelion.sign.utils.HttpClientUtil;
import com.dandelion.sign.webPay.bean.QueryPayPM;
import com.dandelion.sign.webPay.service.IPayService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;

/**
 * @author Nathan
 * create by wjk on 2023/6/30
 */
@Service
@Slf4j
public class PayServiceImpl implements IPayService {

    @Override
    public ResponseResult queryMetaMask(QueryPayPM queryPayPM) {
        ResponseResult<Object> objectResponseResult = new ResponseResult<>();
        String result = null;
        switch (queryPayPM.getChainId()) {
            //BNB
            //开发文档 https://docs.bscscan.com/v/bscscan-testnet/api-endpoints/stats
            //注册网页 https://bscscan.com/myaccount
            case 97:
                //测试链
                if (Integer.valueOf("0").equals(queryPayPM.getNet())) {
                    String url = "https://api-testnet.bscscan.com/api";
                    HashMap<String, String> objectObjectHashMap = new HashMap<>();
                    objectObjectHashMap.put("module", "transaction");
                    objectObjectHashMap.put("action", "gettxreceiptstatus");
                    objectObjectHashMap.put("apikey", "F8SI5AWBTEUH9SUQGIMJ9SXS7H4PDIZ3YB");
                    objectObjectHashMap.put("txhash", queryPayPM.getTxhash());
                    result = HttpClientUtil.doGet(url, objectObjectHashMap);
                    JSONObject jsonObject = JSONObject.parseObject(result);
                    objectResponseResult.setResults(jsonObject);
                }
                //正式链
                if (Integer.valueOf("1").equals(queryPayPM.getNet())) {
                    String url = "https://api.bscscan.com/api";
                    HashMap<String, String> objectObjectHashMap = new HashMap<>();
                    objectObjectHashMap.put("module", "transaction");
                    objectObjectHashMap.put("action", "getstatus");
                    objectObjectHashMap.put("apikey", "F8SI5AWBTEUH9SUQGIMJ9SXS7H4PDIZ3YB");
                    objectObjectHashMap.put("txhash", queryPayPM.getTxhash());
                    result = HttpClientUtil.doGet(url, objectObjectHashMap);
                    JSONObject jsonObject = JSONObject.parseObject(result);
                    objectResponseResult.setResults(jsonObject);
                }
                /**
                 * {
                 *     "status": "1",
                 *     "message": "OK",
                 *     "result": {
                 *         "status": "1"
                 *     }
                 * }
                 */
                break;

            default:
                break;
        }


        objectResponseResult.setCodeEnum(CodeEnum.SUCCESS);
        return objectResponseResult;
    }
}
