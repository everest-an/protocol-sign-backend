package com.dandelion.sign.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.parameterPM.common.IdStrPM;
import com.dandelion.sign.bean.parameterPM.customercontract.CustomerContractForm;
import com.dandelion.sign.bean.parameterPM.customercontract.CustomerContractPageForm;
import com.dandelion.sign.bean.parameterPM.customercontract.CustomerContractUpdateForm;
import com.dandelion.sign.bean.tableVO.CustomerContractVO;
import com.dandelion.sign.service.ICustomerContractService;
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
 * CustomerContract前端控制器
 * </p>
 *
 * @author Nathan
 * @since 2023-04-18
 */

@RestController
@Api(tags = "用户合同  CustomerContract")
@RequestMapping("/sign/customer-contract")
public class CustomerContractController {
    @Autowired
    public ICustomerContractService customerContractService;

    /**
     * 保存单条
     *
     * @param param 保存参数
     * @return 是否添加成功
     */
    @ApiOperation(value = "保存", notes = "保存数据到CustomerContract")
    @RequestMapping(value = "/add", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult addCustomerContract(@Valid CustomerContractForm param) {
        Integer result = customerContractService.save(param);
        return new ResponseResult(result);
    }

    /**
     * 更新(根据主键id更新)
     *
     * @param param 修改参数
     * @return 是否更改成功
     */
    @ApiOperation(value = "更新数据", notes = "根据主键id更新CustomerContract数据")
    @RequestMapping(value = "/updateById", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult updateCustomerContractById(@Valid CustomerContractUpdateForm param) {
        Integer result = customerContractService.updateById(param);
        return new ResponseResult(result);
    }

    /**
     * 删除(根据主键id伪删除)
     *
     * @param idPM 主键id
     * @return 是否删除成功
     */
    @ApiOperation(value = "删除数据", notes = "根据主键id伪删除CustomerContract数据")
    @RequestMapping(value = "/deleteById", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult deleteCustomerContractById(@Valid IdStrPM idPM) {
        Integer result = customerContractService.deleteById(idPM.getId());
        return new ResponseResult(result);
    }

    /**
     * 根据主键id查询单条
     *
     * @param idPM 主键id
     * @return 查询结果
     */
    @ApiOperation(value = "获取单条数据", notes = "根据主键id获取CustomerContract数据")
    @RequestMapping(value = "/getById", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult getCustomerContractById(@Valid IdStrPM idPM) {
        CustomerContractVO result = customerContractService.selectById(idPM.getId());
        return new ResponseResult(result);
    }

    /**
     * 查询全部
     *
     * @param param 查询条件
     * @return 查询结果
     */
    @ApiOperation(value = "全部查询", notes = "查询CustomerContract全部数据")
    @RequestMapping(value = "/queryAll", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult getCustomerContractAll(@Valid CustomerContractForm param) {
        List<CustomerContractVO> result = customerContractService.selectAll(param);
        return new ResponseResult(result);
    }

    /**
     * 分页查询
     *
     * @param param 查询条件
     * @return 查询结果
     */
    @ApiOperation(value = "分页查询", notes = "分页查询CustomerContract全部数据")
    @RequestMapping(value = "/queryPage", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult<IPage<CustomerContractVO>> getCustomerContractPage(@Valid CustomerContractPageForm param) {
        IPage<CustomerContractVO> result = customerContractService.selectPage(param);
        return new ResponseResult(result);
    }
}

