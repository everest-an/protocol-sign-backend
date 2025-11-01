package com.dandelion.sign.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.parameterPM.common.IdStrPM;
import com.dandelion.sign.bean.parameterPM.face.FaceForm;
import com.dandelion.sign.bean.parameterPM.face.FacePageForm;
import com.dandelion.sign.bean.parameterPM.face.FaceUpdateForm;
import com.dandelion.sign.bean.tableVO.FaceVO;
import com.dandelion.sign.service.IFaceService;
import com.dandelion.sign.utils.EmailUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * <p>
 * Face前端控制器
 * </p>
 *
 * @author Nathan
 * @since 2023-06-16
 */

@RestController
@Api(tags = "人脸身份  Face")
@RequestMapping("/sign/face")
@Slf4j
public class FaceController {
    @Autowired
    public IFaceService faceService;
    // private static final Logger log = LoggerFactory.getLogger(FaceController.class);

    /**
     * 保存单条
     *
     * @param param 保存参数
     * @return 是否添加成功
     */
    // @ApiOperation(value = "保存", notes = "保存数据到Face")
    // @RequestMapping(value = "/add", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    // public ResponseResult addFace(@Valid FaceForm param) {
    //     Integer result = faceService.save(param);
    //     return new ResponseResult(result);
    // }
    // @ApiOperation(value = "上传证件", notes = "保存数据到Face")
    // @RequestMapping(value = "/add", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    // public ResponseResult addFace(@Valid FaceAddForm param, @RequestParam(value = "idImage", required = false) MultipartFile idImage) {
    //     ResponseResult result = faceService.faceAdd(param, idImage);
    //     return result;
    // }

    // @ApiResponses(value = {
    //         @ApiResponse(code = 200, message = "成功", response = Object.class)})
    // @RequestMapping(value = "/v3/submission/step1",
    //         produces = {"application/json"},
    //         consumes = {"multipart/form-data"},
    //         method = RequestMethod.POST)
    // ResponseResult<Object> v3SubmissionStep1Post(FaceAddForm param,
    //                                              @Valid @RequestPart(value = "idImage") MultipartFile idImage) {
    //     ResponseResult result = faceService.faceAdd(param, idImage);
    //     return result;
    //
    // }

    /**
     * 更新(根据主键id更新)
     *
     * @param param 修改参数
     * @return 是否更改成功
     */
    @ApiOperation(value = "更新数据", notes = "根据主键id更新Face数据")
    @RequestMapping(value = "/updateById", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult updateFaceById(@Valid FaceUpdateForm param) {
        Integer result = faceService.updateById(param);
        return new ResponseResult(result);
    }

    /**
     * 删除(根据主键id伪删除)
     *
     * @param idPM 主键id
     * @return 是否删除成功
     */
    @ApiOperation(value = "删除数据", notes = "根据主键id伪删除Face数据")
    @RequestMapping(value = "/deleteById", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult deleteFaceById(@Valid IdStrPM idPM) {
        Integer result = faceService.deleteById(idPM.getId());
        return new ResponseResult(result);
    }

    /**
     * 根据主键id查询单条
     *
     * @param idPM 主键id
     * @return 查询结果
     */
    @ApiOperation(value = "获取单条数据", notes = "根据主键id获取Face数据")
    @RequestMapping(value = "/getById", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult getFaceById(@Valid IdStrPM idPM) {
        FaceVO result = faceService.selectById(idPM.getId());
        return new ResponseResult(result);
    }

    /**
     * 查询全部
     *
     * @param param 查询条件
     * @return 查询结果
     */
    @ApiOperation(value = "全部查询", notes = "查询Face全部数据")
    @RequestMapping(value = "/queryAll", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult getFaceAll(@Valid FaceForm param) {
        List<FaceVO> result = faceService.selectAll(param);
        return new ResponseResult(result);
    }

    /**
     * 分页查询
     *
     * @param param 查询条件
     * @return 查询结果
     */
    @ApiOperation(value = "分页查询", notes = "分页查询Face全部数据")
    @RequestMapping(value = "/queryPage", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult<IPage<FaceVO>> getFacePage(@Valid FacePageForm param) {
        IPage<FaceVO> result = faceService.selectPage(param);
        return new ResponseResult(result);
    }

    @ApiOperation(value = "分页213123查询", notes = "分页查询Face全部数据")
    @RequestMapping(value = "/queryPag1312", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult<IPage<FaceVO>> getFace234Page(@Valid FacePageForm param) {
        EmailUtil.sendMail("wjkcool@gmail.com", "1234");
        return new ResponseResult();
    }

    @ApiOperation(value = "argos回调", notes = "")
    @RequestMapping(value = "/argosnotify", method = {RequestMethod.GET, RequestMethod.POST})
    public ModelAndView wxnotify(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String notifyData = null;
        String method = request.getMethod();
        log.info("【人脸回调】进入方法，请求方式：" + method);
        if (StringUtils.equalsAnyIgnoreCase("GET", method)) {
            log.info(request.getQueryString());
            notifyData = request.getQueryString();
        } else {
            notifyData = IOUtils.toString(request.getInputStream(), StandardCharsets.UTF_8);
        }

        log.info("【人脸回调】回调数据：" + notifyData);


        response.getWriter().write("<xml><return_code><![CDATA[SUCCESS]]></return_code></xml>");
        return null;
    }
}

