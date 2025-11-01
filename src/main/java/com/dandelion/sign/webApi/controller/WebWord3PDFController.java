package com.dandelion.sign.webApi.controller;

import com.documents4j.api.DocumentType;
import com.documents4j.api.IConverter;
import com.documents4j.job.LocalConverter;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;

/**
 * @author Nathan
 * create by wjk on 2023/4/17
 */
@RestController
@Api(tags = "客户端--Word转PDF")
@RequestMapping("/web/Word3PDF")
@Slf4j
public class WebWord3PDFController {

    /**
     * 通过documents4j 实现word转pdf
     *
     * @param sourcePath 源文件地址 如 /root/example.doc
     * @param targetPath 目标文件地址 如 /root/example.pdf
     */
    @ApiOperation(value = "Word转换PDF", notes = "")
    @RequestMapping(value = "/documents4jWordToPdf", method = RequestMethod.POST, produces = {"application/json;charset=UTF-8"})
    public void documents4jWordToPdf(@RequestParam MultipartFile idImage,@RequestParam String sourcePath, @RequestParam String targetPath) throws IOException {
        //转化为file文件
        String fileName = idImage.getOriginalFilename();//获取文件名加后缀
        // File newFile = new File(fileName);
        // FileOutputStream os = new FileOutputStream(newFile);
        // os.write(idImage.getBytes());
        // os.close();
        // idImage.transferTo(newFile);

        File file = new File(fileName);
        //将multipartFile转为file
        idImage.transferTo(file);
        File inputWord = new File(sourcePath);
        File outputFile = new File(targetPath);
        try  {
            InputStream docxInputStream = new FileInputStream(inputWord);
            OutputStream outputStream = new FileOutputStream(outputFile);
            IConverter converter = LocalConverter.builder().build();
            converter.convert(docxInputStream)
                    .as(DocumentType.DOC)
                    .to(outputStream)
                    .as(DocumentType.PDF).execute();
            outputStream.close();
        } catch (Exception e) {
            log.error("[documents4J] word转pdf失败:{}", e.toString());
        }
    }
}
