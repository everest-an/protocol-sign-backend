package com.dandelion.sign.webApi.controller;

import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.parameterPM.face.FaceAddForm;
import com.dandelion.sign.service.IFaceService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.Valid;

/**
 * <p>
 * Face前端控制器
 * </p>
 *
 * @author Nathan
 * @since 2023-06-16
 */

@RestController
@Api(tags = "客户端 人脸身份  ")
@RequestMapping("/web/face")
@Slf4j
public class WebFaceController {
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
    @ApiOperation(value = "上传证件", notes = "保存数据到Face")
    @RequestMapping(value = "/add", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public ResponseResult addFace(@Valid FaceAddForm param, @RequestParam(value = "idImage", required = false) MultipartFile idImage) throws Exception {
        //转化为file文件
        // String fileName = idImage.getOriginalFilename();//获取文件名加后缀
        // // File newFile = new File(fileName);
        // // FileOutputStream os = new FileOutputStream(newFile);
        // // os.write(idImage.getBytes());
        // // os.close();
        // // idImage.transferTo(newFile);
        //
        // File file = new File(fileName);
        // //将multipartFile转为file
        // idImage.transferTo(file);


        // 文件名称
        // String fileName = idImage.getOriginalFilename();//获取文件名加后缀
        // String fileF = fileName.substring(fileName.lastIndexOf("."), fileName.length());//文件后缀
        // //新的文件名
        // String newFileName = System.currentTimeMillis() + "_" + new Random().nextInt(1000) + fileF;
        // //时间
        // SimpleDateFormat format = new SimpleDateFormat("yyyyMMdd");
        // String dateStr = format.format(new Date());
        // //最终文件路径
        // String putFileName = dateStr + "/" + newFileName;
        // //转化为file文件
        // File newFile = new File("");
        // FileOutputStream os = new FileOutputStream(newFile);
        // os.write(idImage.getBytes());
        // os.close();
        // idImage.transferTo(newFile);
        ResponseResult result = faceService.faceAdd(param, idImage);
        return result;
    }


}

