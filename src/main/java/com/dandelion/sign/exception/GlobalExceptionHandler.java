package com.dandelion.sign.exception;

import com.dandelion.sign.bean.ResponseResult;
import org.springframework.validation.BindException;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import java.util.List;


/**
 * Created by jyf on 2019/11/27.
 */
@ControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(BindException.class)
    @ResponseBody
    ResponseResult handleControllerException(HttpServletRequest request, Throwable ex) {
        ResponseResult responseResult = new ResponseResult();
        if (ex instanceof BindException) {
            BindException bindException = BindException.class.cast(ex);
            List<ObjectError> errors = bindException.getBindingResult().getAllErrors();
            responseResult.setCode(ResponseResult.PARAMETER_ERROR);
            responseResult.setMsg(errors.get(0).getDefaultMessage());
        }
        return responseResult;
    }

}
