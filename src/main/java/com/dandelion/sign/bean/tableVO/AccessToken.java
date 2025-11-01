package com.dandelion.sign.bean.tableVO;

import lombok.Data;

@Data
public class AccessToken {
    private String AccessToken;
    private Long ExpiresIn;
    private String TokenType;
}
