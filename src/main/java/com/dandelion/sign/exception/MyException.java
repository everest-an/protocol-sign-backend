package com.dandelion.sign.exception;

/**
 * create by wjk on 2021/4/1
 */
public class MyException extends RuntimeException{

    private int code;  //异常状态码

    private String msg;  //异常信息

    private String method;   //发生的方法，位置等

    private String descinfo;   //描述

    public MyException(int code, String msg, String method, String descinfo) {
        this.code=code;
        this.msg=msg;
        this.method=method;
        this.descinfo=descinfo;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getDescinfo() {
        return descinfo;
    }

    public void setDescinfo(String descinfo) {
        this.descinfo = descinfo;
    }
}