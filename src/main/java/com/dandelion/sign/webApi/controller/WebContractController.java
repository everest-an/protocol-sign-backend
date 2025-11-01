package com.dandelion.sign.webApi.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.enums.CodeEnum;
import com.dandelion.sign.bean.tableVO.CustomerContractVO;
import com.dandelion.sign.bean.tableVO.CustomerPayVO;
import com.dandelion.sign.service.ICustomerContractService;
import com.dandelion.sign.service.ICustomerPayService;
import com.dandelion.sign.service.ICustomerSignService;
import com.dandelion.sign.webApi.bean.PM.*;
import com.dandelion.sign.webApi.bean.VO.ContractWebVO;
import com.itextpdf.text.DocumentException;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

/**
 * @author Nathan
 * create by wjk on 2023/4/18
 */
@RestController
@Api(tags = "客户端--合同相关")
@RequestMapping("/web/contract")
public class WebContractController {
    @Autowired
    public ICustomerContractService customerContractService;
    @Autowired
    private ICustomerPayService customerPayService;
    @Autowired
    private ICustomerSignService customerSignService;

    @ApiOperation(value = "发起人分页查询", notes = "分页查询CustomerContract全部数据")
    @RequestMapping(value = "/queryPageByAuthor", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult<IPage<CustomerContractVO>> getCustomerContractPage(@Valid CustomerContractPageWebForm param) throws Exception {
        IPage<CustomerContractVO> result = customerContractService.selectPageForWeb(param);
        return new ResponseResult(result);
    }

    @ApiOperation(value = "签署人分页查询", notes = "分页查询CustomerContract全部数据")
    @RequestMapping(value = "/queryPageBySign", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult<IPage<ContractWebVO>> getCustomerSignPage(@Valid CustomerContractPageSignWebForm param) throws Exception {
        IPage<ContractWebVO> result = customerSignService.selectPageForWeb(param);
        return new ResponseResult(result);
    }

    @ApiOperation(value = "发起人发送保存", notes = "")
    @RequestMapping(value = "/addContractByAuthor", method = RequestMethod.POST)
    public ResponseResult addContractByAuthor(@RequestParam(value = "file", required = true) MultipartFile file, @Valid CustomerContractByAuthorForm param) throws Exception {
        ResponseResult result = customerContractService.saveForWeb(file, param);
        return result;
    }

    @ApiOperation(value = "签署人发送保存", notes = "")
    @RequestMapping(value = "/addContractByUser", method = RequestMethod.POST)
    public ResponseResult addCustomerContract(@RequestParam(value = "file", required = true) MultipartFile file, @Valid CustomerContractSignForm param) throws Exception {
        ResponseResult result = customerContractService.saveForWebByUser(file, param);
        return result;
    }

    @ApiOperation(value = "下载合同", notes = "")
    @RequestMapping(value = "/loadContract", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseEntity<byte[]> loadContract(@Valid LoadContractForm param) throws IOException, DocumentException {
        ResponseEntity result = customerContractService.loadContract(param);
        return result;
    }

    @ApiOperation(value = "下载合同2", notes = "")
    @RequestMapping(value = "/loadContractUrl", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult loadContractUrl(@Valid LoadContractForm param) throws IOException, DocumentException {
        ResponseResult result = customerContractService.loadContractUrl(param);
        return result;
    }

    @ApiOperation(value = "查询支付状态", notes = "")
    @RequestMapping(value = "/queryPayStatus", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult queryPayStatusByCustomerNumber() {
        ResponseResult<CustomerPayVO> customerPayVOResponseResult = new ResponseResult<>();
        List<CustomerPayVO> result = customerPayService.queryPayStatus();
        if (result.size() == 0) {
            customerPayVOResponseResult.setCodeEnum(CodeEnum.CODE_9999);
            return customerPayVOResponseResult;
        } else {
            return new ResponseResult(result);
        }
    }
}
