package com.dandelion.sign.bean.tableDO;

import lombok.Data;

/**
 * Created by jyf
 * 微信Bean
 */
@Data
public class WXLoginDO {
    private String openid;
    private String session_key;
    private String message;

    public String getOpenid() {
        return openid;
    }

    public void setOpenid(String openid) {
        this.openid = openid;
    }

    public String getSession_key() {
        return session_key;
    }

    public void setSession_key(String session_key) {
        this.session_key = session_key;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
