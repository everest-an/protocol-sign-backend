package com.dandelion.sign.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.parameterPM.authentication.AuthenticationForm;
import com.dandelion.sign.bean.parameterPM.authentication.AuthenticationPageForm;
import com.dandelion.sign.bean.parameterPM.authentication.AuthenticationUpdateForm;
import com.dandelion.sign.bean.parameterPM.common.IdStrPM;
import com.dandelion.sign.bean.tableVO.AuthenticationVO;
import com.dandelion.sign.service.IAuthenticationService;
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
 * Authentication前端控制器
 * </p>
 *
 * @author Nathan
 * @since 2023-07-04
 */

@RestController
@Api(tags = "身份验证  Authentication")
@RequestMapping("/sign/authentication")
public class AuthenticationController {
    @Autowired
    public IAuthenticationService authenticationService;

    /**
     * 保存单条
     *
     * @param param 保存参数
     * @return 是否添加成功
     */
    @ApiOperation(value = "保存", notes = "保存数据到Authentication")
    @RequestMapping(value = "/add", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult addAuthentication(@Valid AuthenticationForm param) {
        Integer result = authenticationService.save(param);
        return new ResponseResult(result);
    }

    /**
     * 更新(根据主键id更新)
     *
     * @param param 修改参数
     * @return 是否更改成功
     */
    @ApiOperation(value = "更新数据", notes = "根据主键id更新Authentication数据")
    @RequestMapping(value = "/updateById", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult updateAuthenticationById(@Valid AuthenticationUpdateForm param) {
        Integer result = authenticationService.updateById(param);
        return new ResponseResult(result);
    }

    /**
     * 删除(根据主键id伪删除)
     *
     * @param idPM 主键id
     * @return 是否删除成功
     */
    @ApiOperation(value = "删除数据", notes = "根据主键id伪删除Authentication数据")
    @RequestMapping(value = "/deleteById", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult deleteAuthenticationById(@Valid IdStrPM idPM) {
        Integer result = authenticationService.deleteById(idPM.getId());
        return new ResponseResult(result);
    }

    /**
     * 根据主键id查询单条
     *
     * @param idPM 主键id
     * @return 查询结果
     */
    @ApiOperation(value = "获取单条数据", notes = "根据主键id获取Authentication数据")
    @RequestMapping(value = "/getById", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult getAuthenticationById(@Valid IdStrPM idPM) {
        AuthenticationVO result = authenticationService.selectById(idPM.getId());
        return new ResponseResult(result);
    }

    /**
     * 查询全部
     *
     * @param param 查询条件
     * @return 查询结果
     */
    @ApiOperation(value = "全部查询", notes = "查询Authentication全部数据")
    @RequestMapping(value = "/queryAll", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult getAuthenticationAll(@Valid AuthenticationForm param) {
        List<AuthenticationVO> result = authenticationService.selectAll(param);
        return new ResponseResult(result);
    }

    /**
     * 分页查询
     *
     * @param param 查询条件
     * @return 查询结果
     */
    @ApiOperation(value = "分页查询", notes = "分页查询Authentication全部数据")
    @RequestMapping(value = "/queryPage", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult<IPage<AuthenticationVO>> getAuthenticationPage(@Valid AuthenticationPageForm param) {
        IPage<AuthenticationVO> result = authenticationService.selectPage(param);
        return new ResponseResult(result);
    }
}

