package com.dandelion.sign.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.parameterPM.common.IdStrPM;
import com.dandelion.sign.bean.parameterPM.facehistory.FaceHistoryForm;
import com.dandelion.sign.bean.parameterPM.facehistory.FaceHistoryPageForm;
import com.dandelion.sign.bean.parameterPM.facehistory.FaceHistoryUpdateForm;
import com.dandelion.sign.bean.tableVO.FaceHistoryVO;
import com.dandelion.sign.service.IFaceHistoryService;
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
 * FaceHistory前端控制器
 * </p>
 *
 * @author Nathan
 * @since 2023-06-16
 */

@RestController
@Api(tags = "识别记录  FaceHistory")
@RequestMapping("/sign/face-history")
public class FaceHistoryController {
    @Autowired
    public IFaceHistoryService faceHistoryService;

    /**
     * 保存单条
     *
     * @param param 保存参数
     * @return 是否添加成功
     */
    @ApiOperation(value = "保存", notes = "保存数据到FaceHistory")
    @RequestMapping(value = "/add", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult addFaceHistory(@Valid FaceHistoryForm param) {
        Integer result = faceHistoryService.save(param);
        return new ResponseResult(result);
    }

    /**
     * 更新(根据主键id更新)
     *
     * @param param 修改参数
     * @return 是否更改成功
     */
    @ApiOperation(value = "更新数据", notes = "根据主键id更新FaceHistory数据")
    @RequestMapping(value = "/updateById", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult updateFaceHistoryById(@Valid FaceHistoryUpdateForm param) {
        Integer result = faceHistoryService.updateById(param);
        return new ResponseResult(result);
    }

    /**
     * 删除(根据主键id伪删除)
     *
     * @param idPM 主键id
     * @return 是否删除成功
     */
    @ApiOperation(value = "删除数据", notes = "根据主键id伪删除FaceHistory数据")
    @RequestMapping(value = "/deleteById", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult deleteFaceHistoryById(@Valid IdStrPM idPM) {
        Integer result = faceHistoryService.deleteById(idPM.getId());
        return new ResponseResult(result);
    }

    /**
     * 根据主键id查询单条
     *
     * @param idPM 主键id
     * @return 查询结果
     */
    @ApiOperation(value = "获取单条数据", notes = "根据主键id获取FaceHistory数据")
    @RequestMapping(value = "/getById", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult getFaceHistoryById(@Valid IdStrPM idPM) {
        FaceHistoryVO result = faceHistoryService.selectById(idPM.getId());
        return new ResponseResult(result);
    }

    /**
     * 查询全部
     *
     * @param param 查询条件
     * @return 查询结果
     */
    @ApiOperation(value = "全部查询", notes = "查询FaceHistory全部数据")
    @RequestMapping(value = "/queryAll", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult getFaceHistoryAll(@Valid FaceHistoryForm param) {
        List<FaceHistoryVO> result = faceHistoryService.selectAll(param);
        return new ResponseResult(result);
    }

    /**
     * 分页查询
     *
     * @param param 查询条件
     * @return 查询结果
     */
    @ApiOperation(value = "分页查询", notes = "分页查询FaceHistory全部数据")
    @RequestMapping(value = "/queryPage", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult<IPage<FaceHistoryVO>> getFaceHistoryPage(@Valid FaceHistoryPageForm param) {
        IPage<FaceHistoryVO> result = faceHistoryService.selectPage(param);
        return new ResponseResult(result);
    }
}

