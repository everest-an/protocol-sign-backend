package com.dandelion.sign.filter;

import com.alibaba.fastjson.JSONObject;
import com.dandelion.sign.bean.parameterPM.customer.CustomerForm;
import com.dandelion.sign.bean.tableVO.CustomerVO;
import com.dandelion.sign.service.ICustomerService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class AuthenticationInterceptor implements HandlerInterceptor {


    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private JwtHelper jwtHelper;
    @Autowired
    private ICustomerService customerService;
    //小程序
    static List<String> MINILIST = new ArrayList<>();
    //后台
    static List<String> WEBURLLIST = new ArrayList<>();

    @Value("${interface.history}")
    private Boolean history;

    @Value("${security.enabled}")
    private Boolean security;

    static {
        MINILIST.add("/wx_minipro/wxlogin");//小程序登录

        MINILIST.add("/web/login/emailLogin");//登录

        MINILIST.add("/web/login/sendCode");//登录
    }

    @Override
    public boolean preHandle(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, Object object) throws Exception {
        String requestURI = httpServletRequest.getRequestURI();
        log.info("请求方法:==={}", requestURI);
        String token = httpServletRequest.getHeader("token");
        String isWeb = httpServletRequest.getHeader("isWeb");
        String url = httpServletRequest.getRequestURL().toString();//获得客户端发送请求的完整url
        String ip = httpServletRequest.getRemoteAddr();//返回发出请求的IP地址
        String ipAddress = getIpAddress(httpServletRequest);
        String params = httpServletRequest.getQueryString();//返回请求行中的参数部分
        log.info("请求入参token:==={}", token);

        if (!security) {
            return true;
        }
        //如果为空,走非确认客户端
        isWeb = (StringUtils.isEmpty(isWeb) ? "3" : isWeb);

        //客户端拦截
        if (Integer.parseInt(isWeb) == 0) {

            if (MINILIST.contains(requestURI)) {
                return true;
            } else {
                return isWebToken(token, httpServletResponse);
            }

        } else if (Integer.parseInt(isWeb) == 1) {
            //后台管理系统拦截
            if (WEBURLLIST.contains(requestURI)) {
                return true;
            } else {
                return isWebToken(token, httpServletResponse);
            }

        } else {

            log.info("进入非确认客户端,requestURI={}", requestURI);

            if (requestURI.indexOf("swagger") > -1 || requestURI.indexOf("doc.html") > -1 || requestURI.indexOf("/webjars/bycdao-ui") > -1) {
                log.info("进入swagger");
                return true;
            }
            return false;
        }
    }


    private boolean isToken(String token, HttpServletResponse httpServletResponse) throws IOException {
        try {
            if (StringUtils.isEmpty(token)) {
                resultWrite(httpServletResponse);
                return false;
            }
            String username = jwtHelper.getUsernameFromToken(token);
            if (StringUtils.isEmpty(username)) {
                resultWrite(httpServletResponse);
                return false;
            }

        } catch (IOException e) {
            resultWrite(httpServletResponse);
            return false;
        }
        return false;
    }

    private boolean isWebToken(String token, HttpServletResponse httpServletResponse) throws IOException {
        try {
            if (StringUtils.isEmpty(token)) {
                resultWrite(httpServletResponse);
                return false;
            }
            String username = jwtHelper.getUsernameFromToken(token);
            if (StringUtils.isEmpty(username)) {
                resultWrite(httpServletResponse);
                return false;
            }
            CustomerForm customerForm = new CustomerForm();
            customerForm.setAccountAddress(username);
            customerForm.setStatus(0);
            List<CustomerVO> customerVOList = customerService.selectAll(customerForm);
            CustomerVO loginInfo = null;
            // 这一步通常去数据库获取用户信息
            if (customerVOList != null && customerVOList.size() > 0) {
                loginInfo = customerVOList.get(0);
            }
            if (null == loginInfo || null == loginInfo.getId()) {
                resultWrite(httpServletResponse);
            } else {
                return true;
            }
        } catch (IOException e) {
            resultWrite(httpServletResponse);
            return false;
        }
        return true;
    }


    private void resultWrite(HttpServletResponse servletResponse) throws IOException {
        HttpServletResponse httpResponse = servletResponse;
        httpResponse.setCharacterEncoding("UTF-8");
        httpResponse.setContentType("application/json; charset=utf-8");
        httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

        ObjectMapper mapper = new ObjectMapper();
        JSONObject resultMsg = new JSONObject();
        resultMsg.put("result_code", 40002);
        resultMsg.put("msg", "不合法的凭证类型!");
        httpResponse.getWriter().write(mapper.writeValueAsString(resultMsg));
    }

    @Override
    public void postHandle(HttpServletRequest httpServletRequest,
                           HttpServletResponse httpServletResponse,
                           Object o, ModelAndView modelAndView) throws Exception {

    }

    @Override
    public void afterCompletion(HttpServletRequest httpServletRequest,
                                HttpServletResponse httpServletResponse,
                                Object o, Exception e) throws Exception {
    }


    public static String getIpAddress(HttpServletRequest request) {
        String ip = request.getHeader("x-forwarded-for");
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_CLIENT_IP");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_X_FORWARDED_FOR");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        return ip;
    }
}
