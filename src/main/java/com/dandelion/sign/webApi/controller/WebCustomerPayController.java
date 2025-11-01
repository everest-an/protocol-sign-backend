package com.dandelion.sign.webApi.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.parameterPM.common.IdStrPM;
import com.dandelion.sign.bean.parameterPM.customerpay.CustomerPayForm;
import com.dandelion.sign.bean.parameterPM.customerpay.CustomerPayPageForm;
import com.dandelion.sign.bean.parameterPM.customerpay.CustomerPayUpdateForm;
import com.dandelion.sign.bean.tableVO.CustomerPayVO;
import com.dandelion.sign.service.ICustomerPayService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

/**
 * <p>
 * CustomerPay前端控制器
 * </p>
 *
 * @author Nathan
 * @since 2023-05-29
 */

@RestController
@Api(tags = "客户端--订单表  CustomerPay")
@RequestMapping("/web/customer-pay")
public class WebCustomerPayController {
    @Autowired
    public ICustomerPayService customerPayService;

    /**
     * 保存单条
     *
     * @param param 保存参数
     * @return 是否添加成功
     */
    @ApiOperation(value = "保存", notes = "保存数据到CustomerPay")
    @RequestMapping(value = "/add", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult addCustomerPay(@Valid CustomerPayForm param) {
        Integer result = customerPayService.save(param);
        return new ResponseResult(result);
    }

    /**
     * 更新(根据主键id更新)
     *
     * @param param 修改参数
     * @return 是否更改成功
     */
    @ApiOperation(value = "更新数据", notes = "根据主键id更新CustomerPay数据")
    @RequestMapping(value = "/updateById", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult updateCustomerPayById(@Valid CustomerPayUpdateForm param) {
        Integer result = customerPayService.updateById(param);
        return new ResponseResult(result);
    }

    @ApiOperation(value = "更新用户number", notes = "根据主键id更新CustomerPay数据")
    @RequestMapping(value = "/updateCustomerNumber", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult updateCustomerNumber(@Valid CustomerPayUpdateForm param) {
        Integer result = customerPayService.updateById(param);
        return new ResponseResult(result);
    }

    /**
     * 删除(根据主键id伪删除)
     *
     * @param idPM 主键id
     * @return 是否删除成功
     */
    @ApiOperation(value = "删除数据", notes = "根据主键id伪删除CustomerPay数据")
    @RequestMapping(value = "/deleteById", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult deleteCustomerPayById(@Valid IdStrPM idPM) {
        Integer result = customerPayService.deleteById(idPM.getId());
        return new ResponseResult(result);
    }

    /**
     * 根据主键id查询单条
     *
     * @param idPM 主键id
     * @return 查询结果
     */
    @ApiOperation(value = "获取单条数据", notes = "根据主键id获取CustomerPay数据")
    @RequestMapping(value = "/getById", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult getCustomerPayById(@Valid IdStrPM idPM) {
        CustomerPayVO result = customerPayService.selectById(idPM.getId());
        return new ResponseResult(result);
    }

    /**
     * 查询全部
     *
     * @param param 查询条件
     * @return 查询结果
     */
    @ApiOperation(value = "全部查询", notes = "查询CustomerPay全部数据")
    @RequestMapping(value = "/queryAll", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult getCustomerPayAll(@Valid CustomerPayForm param) {
        List<CustomerPayVO> result = customerPayService.selectAll(param);
        return new ResponseResult(result);
    }

    /**
     * 分页查询
     *
     * @param param 查询条件
     * @return 查询结果
     */
    @ApiOperation(value = "分页查询", notes = "分页查询CustomerPay全部数据")
    @RequestMapping(value = "/queryPage", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult<IPage<CustomerPayVO>> getCustomerPayPage(@Valid CustomerPayPageForm param) {
        IPage<CustomerPayVO> result = customerPayService.selectPage(param);
        return new ResponseResult(result);
    }

}