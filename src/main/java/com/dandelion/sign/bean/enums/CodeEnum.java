package com.dandelion.sign.bean.enums;

/**
 * <p>
 * 服务端响应结果码
 * </p>
 *
 * @author Nathan
 * @since 2019-12-25
 */
public enum CodeEnum {

    /**
     * 系统用
     */
    SUCCESS(0, "success", "成功"),
    FAIL(-1, "operation failed", "失败"),
    CODEFAIL(-2, "Verification code error", "验证码错误"),
    NULL_ID(-3, "ID不能为空", ""),
    NOEXIST(-4, "Data that does not exist", "不存在的数据"),
    PARAMFAIL(-4, "parameter error", "参数错误"),
    PARAMNULL(-5, "Parameter cannot be empty", "参数不能为空"),
    FAIL_PHONE(-6, "Email error or verification code error", "邮箱错误或者验证码错误"),
    FAIL_CHAIN(-7, "On chain failure", "上链失败"),
    LOGINFAIL(401, "Login failed, please log in again", "登录失效,请重新登录"),

    CODE_10000(-10000, "end"),
    CODE_9999(-9999, "当前用户没有支付");


    private int code;
    private String message;
    private String jpMessage;

    private CodeEnum(int code, String message) {
        this.code = code;
        this.message = message;
        this.message = message;
    }

    private CodeEnum(int code, String message, String jpMessage) {
        this.code = code;
        this.message = message;
        this.jpMessage = jpMessage;
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getJpMessage() {
        return jpMessage;
    }

    public void setJpMessage(String jpMessage) {
        this.jpMessage = jpMessage;
    }
}