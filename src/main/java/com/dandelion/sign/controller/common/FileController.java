package com.dandelion.sign.controller.common;

import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.utils.AWSs3Utils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

/**
 * @author Nathan
 * create by wjk on 2023/3/2
 */
@Api(tags = "文件相关")
@RestController
@RequestMapping("/sign/file")
@Slf4j
public class FileController {

    /**
     * 上传图片
     *
     * @param file
     */
    // @RequestMapping(value = "uploadPicture", method = {RequestMethod.POST})
    @ApiOperation(value = "本地上传图片", notes = "")
    @RequestMapping(value = "upload", method = {RequestMethod.POST})
    public ResponseResult uploadPicture(@RequestParam(value = "file", required = false) MultipartFile file) throws IOException {
        ResponseResult responseData = new ResponseResult();
        if (null == file) {
            return responseData;
        }
        Map<String, Object> stringObjectMap = AWSs3Utils.uploadFileToS3(file);
        if (stringObjectMap != null) {
            responseData.setResults(stringObjectMap);
        }
        return responseData;
    }
}
