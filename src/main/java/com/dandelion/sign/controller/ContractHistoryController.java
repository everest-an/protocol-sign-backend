package com.dandelion.sign.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.parameterPM.common.IdStrPM;
import com.dandelion.sign.bean.parameterPM.contracthistory.ContractHistoryForm;
import com.dandelion.sign.bean.parameterPM.contracthistory.ContractHistoryPageForm;
import com.dandelion.sign.bean.parameterPM.contracthistory.ContractHistoryUpdateForm;
import com.dandelion.sign.bean.tableVO.ContractHistoryVO;
import com.dandelion.sign.service.IContractHistoryService;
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
 * ContractHistory前端控制器
 * </p>
 *
 * @author Nathan
 * @since 2023-04-19
 */

@RestController
@Api(tags = "合约链上记录  ContractHistory")
@RequestMapping("/sign/contract-history")
public class ContractHistoryController {
    @Autowired
    public IContractHistoryService contractHistoryService;

    /**
     * 保存单条
     *
     * @param param 保存参数
     * @return 是否添加成功
     */
    @ApiOperation(value = "保存", notes = "保存数据到ContractHistory")
    @RequestMapping(value = "/add", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult addContractHistory(@Valid ContractHistoryForm param) {
        Integer result = contractHistoryService.save(param);
        return new ResponseResult(result);
    }

    /**
     * 更新(根据主键id更新)
     *
     * @param param 修改参数
     * @return 是否更改成功
     */
    @ApiOperation(value = "更新数据", notes = "根据主键id更新ContractHistory数据")
    @RequestMapping(value = "/updateById", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult updateContractHistoryById(@Valid ContractHistoryUpdateForm param) {
        Integer result = contractHistoryService.updateById(param);
        return new ResponseResult(result);
    }

    /**
     * 删除(根据主键id伪删除)
     *
     * @param idPM 主键id
     * @return 是否删除成功
     */
    @ApiOperation(value = "删除数据", notes = "根据主键id伪删除ContractHistory数据")
    @RequestMapping(value = "/deleteById", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult deleteContractHistoryById(@Valid IdStrPM idPM) {
        Integer result = contractHistoryService.deleteById(idPM.getId());
        return new ResponseResult(result);
    }

    /**
     * 根据主键id查询单条
     *
     * @param idPM 主键id
     * @return 查询结果
     */
    @ApiOperation(value = "获取单条数据", notes = "根据主键id获取ContractHistory数据")
    @RequestMapping(value = "/getById", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult getContractHistoryById(@Valid IdStrPM idPM) {
        ContractHistoryVO result = contractHistoryService.selectById(idPM.getId());
        return new ResponseResult(result);
    }

    /**
     * 查询全部
     *
     * @param param 查询条件
     * @return 查询结果
     */
    @ApiOperation(value = "全部查询", notes = "查询ContractHistory全部数据")
    @RequestMapping(value = "/queryAll", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult getContractHistoryAll(@Valid ContractHistoryForm param) {
        List<ContractHistoryVO> result = contractHistoryService.selectAll(param);
        return new ResponseResult(result);
    }

    /**
     * 分页查询
     *
     * @param param 查询条件
     * @return 查询结果
     */
    @ApiOperation(value = "分页查询", notes = "分页查询ContractHistory全部数据")
    @RequestMapping(value = "/queryPage", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult<IPage<ContractHistoryVO>> getContractHistoryPage(@Valid ContractHistoryPageForm param) {
        IPage<ContractHistoryVO> result = contractHistoryService.selectPage(param);
        return new ResponseResult(result);
    }
}

