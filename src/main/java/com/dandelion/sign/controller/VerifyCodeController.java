package com.dandelion.sign.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.parameterPM.common.IdStrPM;
import com.dandelion.sign.bean.parameterPM.verifycode.VerifyCodeForm;
import com.dandelion.sign.bean.parameterPM.verifycode.VerifyCodePageForm;
import com.dandelion.sign.bean.parameterPM.verifycode.VerifyCodeUpdateForm;
import com.dandelion.sign.bean.tableVO.VerifyCodeVO;
import com.dandelion.sign.service.IVerifyCodeService;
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
 * VerifyCode前端控制器
 * </p>
 *
 * @author Nathan
 * @since 2023-04-17
 */

@RestController
@Api(tags = "验证码  VerifyCode")
@RequestMapping("/sign/verify-code")
public class VerifyCodeController {
    @Autowired
    public IVerifyCodeService verifyCodeService;

    /**
     * 保存单条
     *
     * @param param 保存参数
     * @return 是否添加成功
     */
    @ApiOperation(value = "保存", notes = "保存数据到VerifyCode")
    @RequestMapping(value = "/add", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult addVerifyCode(@Valid VerifyCodeForm param) {
        Integer result = verifyCodeService.save(param);
        return new ResponseResult(result);
    }

    /**
     * 更新(根据主键id更新)
     *
     * @param param 修改参数
     * @return 是否更改成功
     */
    @ApiOperation(value = "更新数据", notes = "根据主键id更新VerifyCode数据")
    @RequestMapping(value = "/updateById", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult updateVerifyCodeById(@Valid VerifyCodeUpdateForm param) {
        Integer result = verifyCodeService.updateById(param);
        return new ResponseResult(result);
    }

    /**
     * 删除(根据主键id伪删除)
     *
     * @param idPM 主键id
     * @return 是否删除成功
     */
    @ApiOperation(value = "删除数据", notes = "根据主键id伪删除VerifyCode数据")
    @RequestMapping(value = "/deleteById", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult deleteVerifyCodeById(@Valid IdStrPM idPM) {
        Integer result = verifyCodeService.deleteById(idPM.getId());
        return new ResponseResult(result);
    }

    /**
     * 根据主键id查询单条
     *
     * @param idPM 主键id
     * @return 查询结果
     */
    @ApiOperation(value = "获取单条数据", notes = "根据主键id获取VerifyCode数据")
    @RequestMapping(value = "/getById", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult getVerifyCodeById(@Valid IdStrPM idPM) {
        VerifyCodeVO result = verifyCodeService.selectById(idPM.getId());
        return new ResponseResult(result);
    }

    /**
     * 查询全部
     *
     * @param param 查询条件
     * @return 查询结果
     */
    @ApiOperation(value = "全部查询", notes = "查询VerifyCode全部数据")
    @RequestMapping(value = "/queryAll", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult getVerifyCodeAll(@Valid VerifyCodeForm param) {
        List<VerifyCodeVO> result = verifyCodeService.selectAll(param);
        return new ResponseResult(result);
    }

    /**
     * 分页查询
     *
     * @param param 查询条件
     * @return 查询结果
     */
    @ApiOperation(value = "分页查询", notes = "分页查询VerifyCode全部数据")
    @RequestMapping(value = "/queryPage", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult<IPage<VerifyCodeVO>> getVerifyCodePage(@Valid VerifyCodePageForm param) {
        IPage<VerifyCodeVO> result = verifyCodeService.selectPage(param);
        return new ResponseResult(result);
    }

}

