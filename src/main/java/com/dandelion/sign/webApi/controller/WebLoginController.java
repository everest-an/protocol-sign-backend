package com.dandelion.sign.webApi.controller;

import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.enums.CodeEnum;
import com.dandelion.sign.bean.parameterPM.customer.CustomerForm;
import com.dandelion.sign.bean.tableVO.AccessToken;
import com.dandelion.sign.bean.tableVO.CustomerVO;
import com.dandelion.sign.filter.JwtHelper;
import com.dandelion.sign.service.ICustomerService;
import com.dandelion.sign.service.IVerifyCodeService;
import com.dandelion.sign.webApi.bean.PM.AuthLoginPM;
import com.dandelion.sign.webApi.bean.PM.EmailLoginPM;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.mail.MessagingException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/**
 * @author Nathan
 * create by wjk on 2023/4/17
 */
@RestController
@Api(tags = "客户端--登陆相关")
@RequestMapping("/web/login")
@Slf4j
public class WebLoginController {

    @Autowired
    private IVerifyCodeService verifyCodeService;
    @Autowired
    private JwtHelper jwtHelper;
    @Autowired
    private ICustomerService customerService;

    @ApiOperation(value = "发送验证码 done", notes = "")
    @RequestMapping(value = "/sendCode", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult sendEmailCode(@RequestParam String emailAddress) throws MessagingException {
        return verifyCodeService.sendEmailCode(emailAddress.trim());
    }


    @ApiOperation(value = "客户端邮箱登录", notes = "")
    @RequestMapping(value = "/emailLogin", method = {RequestMethod.POST})
    public ResponseResult emaillogin(HttpServletResponse response, @Valid EmailLoginPM emailLoginPM) {
        ResponseResult responseResult = new ResponseResult();

        String code = emailLoginPM.getCode();
        String emailAddress = emailLoginPM.getEmailAddress();
        try {
            String nickName = null;
            //先判断验证码是否正确
            String codePhone = verifyCodeService.queryCodeByPhone(emailAddress);
            if (StringUtils.isEmpty(codePhone)) {
                responseResult.setCodeEnum(CodeEnum.FAIL_PHONE);
                return responseResult;
            }
            if (!codePhone.equals(code)) {
                responseResult.setCodeEnum(CodeEnum.CODEFAIL);
                return responseResult;
            }
            String accountAddress = null;
            synchronized (this) {
                // 查看手机号是否存在,存在直接返回token.不存在创建返回 token
                CustomerForm userForm = new CustomerForm();
                userForm.setEmailAddress(emailAddress);
                List<CustomerVO> userVOS = customerService.selectAll(userForm);
                if (CollectionUtils.isEmpty(userVOS)) {
                    userForm.setNickName("账户1");
                    userForm.setEmailAddress(emailAddress);
                    String address = customerService.insertForWeb(userForm);
                    if (Objects.isNull(address)) {
                        responseResult.setCodeEnum(CodeEnum.FAIL);
                        return responseResult;
                    }
                    accountAddress = address;
                } else {
                    accountAddress = userVOS.get(0).getAccountAddress();
                }
            }
            if (StringUtils.isBlank(accountAddress)) {
                responseResult.setCodeEnum(CodeEnum.FAIL);
                return responseResult;
            }
            //拼装accessToken
            String accessToken = jwtHelper.createJWT(accountAddress, "");

            //返回accessToken
            AccessToken accessTokenEntity = new AccessToken();
            accessTokenEntity.setAccessToken(accessToken);
            accessTokenEntity.setExpiresIn(jwtHelper.getExpiration());
            accessTokenEntity.setTokenType("bearer");

            HashMap<String, Object> resultMsg = new HashMap<>();
            resultMsg.put("token", accessToken);
            resultMsg.put("accountAddress", accountAddress);
            log.info("登录生成token----" + accessToken);

            responseResult.setCodeEnum(CodeEnum.SUCCESS);
            responseResult.setResults(resultMsg);

            //设置cookie
            Cookie cookie = new Cookie("token", accessToken);
            cookie.setHttpOnly(true);
            //注：Domain为设置Cookie的有效域，Path限制有效路径
            //1、必须是1-9、a-z、A-Z、. 、- （注意是-不是_）这几个字符组成
            //2、必须是数字或字母开头
            //3、必须是数字或字母结尾
            //cookie.setDomain("jwt");
            response.addCookie(cookie);
            return responseResult;
        } catch (Exception ex) {
            ex.printStackTrace();
            responseResult.setCodeEnum(CodeEnum.FAIL);
            return responseResult;
        }
    }

    @ApiOperation(value = "客户端授权登录", notes = "")
    @RequestMapping(value = "/authLogin", method = {RequestMethod.POST})
    public ResponseResult authLogin(HttpServletResponse response, @Valid AuthLoginPM authLoginPM) {
        ResponseResult responseResult = new ResponseResult();

        String accountAddress1 = authLoginPM.getAccountAddress();
        try {

            String accountAddress = null;
            synchronized (this) {
                // 查看手机号是否存在,存在直接返回token.不存在创建返回 token
                CustomerForm userForm = new CustomerForm();
                userForm.setAccountAddress(accountAddress1);
                List<CustomerVO> userVOS = customerService.selectAll(userForm);
                if (CollectionUtils.isEmpty(userVOS)) {
                    userForm.setNickName("账户1");
                    userForm.setAccountAddress(accountAddress1);
                    String address = customerService.insertAuthForWeb(userForm);
                    if (Objects.isNull(address)) {
                        responseResult.setCodeEnum(CodeEnum.FAIL);
                        return responseResult;
                    }
                    accountAddress = address;
                } else {
                    accountAddress = userVOS.get(0).getAccountAddress();
                }
            }
            if (StringUtils.isBlank(accountAddress)) {
                responseResult.setCodeEnum(CodeEnum.FAIL);
                return responseResult;
            }
            //拼装accessToken
            String accessToken = jwtHelper.createJWT(accountAddress, "");

            //返回accessToken
            AccessToken accessTokenEntity = new AccessToken();
            accessTokenEntity.setAccessToken(accessToken);
            accessTokenEntity.setExpiresIn(jwtHelper.getExpiration());
            accessTokenEntity.setTokenType("bearer");

            HashMap<String, Object> resultMsg = new HashMap<>();
            resultMsg.put("token", accessToken);
            log.info("登录生成token----" + accessToken);

            responseResult.setCodeEnum(CodeEnum.SUCCESS);
            responseResult.setResults(resultMsg);

            //设置cookie
            Cookie cookie = new Cookie("token", accessToken);
            cookie.setHttpOnly(true);
            //注：Domain为设置Cookie的有效域，Path限制有效路径
            //1、必须是1-9、a-z、A-Z、. 、- （注意是-不是_）这几个字符组成
            //2、必须是数字或字母开头
            //3、必须是数字或字母结尾
            //cookie.setDomain("jwt");
            response.addCookie(cookie);
            return responseResult;
        } catch (Exception ex) {
            ex.printStackTrace();
            responseResult.setCodeEnum(CodeEnum.FAIL);
            return responseResult;
        }
    }
}
