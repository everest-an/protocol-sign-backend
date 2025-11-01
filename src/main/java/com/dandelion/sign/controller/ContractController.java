package com.dandelion.sign.controller;

import com.alibaba.fastjson.JSONObject;
import com.dandelion.sign.bean.ResponseResult;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfStamper;
import com.itextpdf.text.pdf.PdfWriter;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import org.apache.commons.io.FileUtils;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.UUID;


@Api(tags = "客户端-工具使用(不要用)")
@RequestMapping("/sign/contract")
@Slf4j
public class ContractController {


    /**
     * arweave上传服务器宝塔配置
     * 同位素账号 aws 东京区ec2
     * 外网面板地址: https://43.207.144.143:23164/08966ad4
     * 内网面板地址: https://172.31.13.29:23164/08966ad4
     * username: eeuuq7nl
     * password: 81585e28
     *
     * @param file
     * @param request
     * @return
     * @throws Exception
     */
    @ApiOperation(value = "本地上传PDF文件到arweave", notes = "")
    @RequestMapping(value = "uploadPdf", method = {RequestMethod.POST})
    public ResponseResult uploadPdf(@RequestParam(value = "file", required = true) MultipartFile file, HttpServletRequest request,String sf) throws Exception {
        String publicKey = "0x9F285C6a9470c7CBa4cfBd3ef268DBE81aaB9805";//测试地址
        String privateKey = "264d1dbd1ee854ae37809500d9b6fdc3c94fe9451b4cec48f26bfbe0a9734bd7";//测试私钥
        ResponseResult<Object> objectResponseResult = new ResponseResult<>();
        if (null == file) {
            return objectResponseResult;
        }
        String resultMessage = "";
        String fileName = file.getOriginalFilename();// 获取文件名
        String contentType = file.getContentType();// 内容类型
        System.out.println("fileName:" + fileName);
        System.out.println("contentType:" + contentType);
        // 获取文件后缀
        String prefix = fileName.substring(fileName.lastIndexOf("."));
        System.out.println("prefix:" + prefix);

        // 用uuid作为文件名，防止生成的临时文件重复
        File pdfFile = File.createTempFile(UUID.randomUUID().toString(), prefix);
        //对pdfFile进行加密
        PdfReader pdfReader = new PdfReader(file.getInputStream());
        int pdfPage = pdfReader.getNumberOfPages();
        System.out.println("pdfPage:" + pdfPage);//pdf页数
        PdfStamper stamper = new PdfStamper(pdfReader, new FileOutputStream(pdfFile));
        stamper.setEncryption(publicKey.getBytes(), privateKey.getBytes(),
                PdfWriter.ALLOW_SCREENREADERS, PdfWriter.ENCRYPTION_AES_256);//userpassword,ownerPassword
        stamper.close();
        pdfReader.close();
        System.out.println("exportFile path:" + pdfFile.getAbsolutePath() + ",fileName:" + fileName);

        // 读取PDF文件
        byte[] pdfBytes = FileUtils.readFileToByteArray(pdfFile);
        // 将PDF文件转换为Base64字符串
        String base64String = Base64.getEncoder().encodeToString(pdfBytes);
        // 创建JSON对象并将Base64字符串存储到JSON对象中
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("data", base64String);
        // 将JSON对象写入文件
        File jsonFile = new File("test.json");
        FileUtils.writeStringToFile(jsonFile, jsonObject.toString(), StandardCharsets.UTF_8);
        OkHttpClient client = new OkHttpClient().newBuilder().build();
        RequestBody body = new MultipartBody.Builder().setType(MultipartBody.FORM)
                .addFormDataPart("fileUploader", "test.json",
                        RequestBody.create(MediaType.parse("application/json"), jsonFile))
                .build();
        Request req = new Request.Builder()
                .url("http://43.207.144.143:4000/api/uploadFile")
                .method("POST", body)
                .build();
        Response response = client.newCall(req).execute();
        resultMessage = response.body().string();
        System.out.println(resultMessage);

        if (pdfFile.exists()) {
            pdfFile.delete();
        }

        if (jsonFile.exists()) {
            jsonFile.delete();
        }

        objectResponseResult.setResults(resultMessage);
        return objectResponseResult;
    }

//     @SneakyThrows
//     @ApiOperation(value = "接收Pdf数据", notes = "")
//     @RequestMapping(value = "/loadPdfFile", method = RequestMethod.GET, produces = {"application/json;charset=UTF-8"})
//     public ResponseEntity<byte[]> loadPdfFile(String itemId) {
//         // 从Arweave下载JSON,此处需要改为动态修改
//         String jsonUrl = "https://arweave.net/" + itemId;
//         //String jsonUrl = "C:/Users/Admin/Desktop/test.json";
//         String jsonData = FilesUtils.readFileToString(new File(jsonUrl), StandardCharsets.UTF_8);
//
//         // 解析JSON并从Base64字符串创建PDF文件
//         JSONObject jsonObject = JSONObject.parseObject(jsonData);
//         String base64Data = jsonObject.getString("data");
//         byte[] pdfData = Base64.getDecoder().decode(base64Data);
//
//         File pdfFile = new File("downloaded.pdf");
//         FileOutputStream fileOutputStream = new FileOutputStream(pdfFile);
//         fileOutputStream.write(pdfData);
//         fileOutputStream.close();
//
//         // 将PDF文件作为响应返回给前端
//         byte[] pdfBytes = FilesUtils.readFileToByteArray(pdfFile);
//         HttpHeaders headers = new HttpHeaders();
//         headers.setContentType(org.springframework.http.MediaType.APPLICATION_PDF);
//         headers.setContentDisposition(ContentDisposition.builder("inline").filename("downloaded.pdf").build());
//         ResponseEntity<byte[]> response = new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
//         return response;
// //        // 读取JSON文件
// //        File jsonFile = new File("example.json");
// //        String jsonString = FilesUtils.readFileToString(jsonFile, StandardCharsets.UTF_8);
// //        // 创建JSON对象并从中获取Base64字符串
// //        JSONObject jsonObject =  JSONObject.parseObject(jsonString);
// //        String base64String = jsonObject.getString("data");
// //        // 将Base64字符串解码为二进制数据
// //        byte[] pdfBytes = Base64.getDecoder().decode(base64String);
// //        // 将二进制数据写入PDF文件
// //        File pdfFile = new File("restored.pdf");
// //        FilesUtils.writeByteArrayToFile(pdfFile, pdfBytes);
// //        return null;
//
//     }
    @SneakyThrows
    @ApiOperation(value = "接收Pdf数据", notes = "")
    @RequestMapping(value = "/loadPdfFile", method = RequestMethod.GET, produces = {"application/json;charset=UTF-8"})
    public ResponseEntity<byte[]> loadPdfFile(String itemId) {
        // 从Arweave下载JSON,此处需要改为动态修改
        String jsonUrl = "https://arweave.net/" + itemId;
        //String jsonUrl = "C:/Users/Admin/Desktop/test.json";
        String jsonData = FileUtils.readFileToString(new File(jsonUrl), StandardCharsets.UTF_8);

        // 解析JSON并从Base64字符串创建PDF文件
        JSONObject jsonObject = JSONObject.parseObject(jsonData);
        String base64Data = jsonObject.getString("data");
        byte[] pdfData = Base64.getDecoder().decode(base64Data);

        File pdfFile = new File("downloaded.pdf");
        FileOutputStream fileOutputStream = new FileOutputStream(pdfFile);
        fileOutputStream.write(pdfData);
        fileOutputStream.close();


        String publicKey = "0x9F285C6a9470c7CBa4cfBd3ef268DBE81aaB9805";//测试地址
        String privateKey = "264d1dbd1ee854ae37809500d9b6fdc3c94fe9451b4cec48f26bfbe0a9734bd7";//测试私钥
        //对pdfFile进行解密
        // 创建PdfReader对象
        PdfReader reader = new PdfReader(pdfFile.getPath(), privateKey.getBytes());//第二个参数传加密时密码（publicKey/privateKey都可以，权限略有不同）
        // 创建PdfStamper对象
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfStamper stamper = new PdfStamper(reader, baos);
        stamper.close();
        // 关闭PdfReader对象
        reader.close();
        // 将解密后的PDF文件读入字节数组中
        byte[] encodePdfBytes = baos.toByteArray();
        File encodePdfFile = new File("encode.pdf");
        FileOutputStream encodeOutputStream = new FileOutputStream(encodePdfFile);
        encodeOutputStream.write(encodePdfBytes);
        encodeOutputStream.close();
        // 将解密的PDF文件作为响应返回给前端，此处待优化-因为上面的encodePdfBytes就时解密后的 byte[]，encode.pdf这个文件不一定需要生成
        byte[] pdfBytes = FileUtils.readFileToByteArray(encodePdfFile);


        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(org.springframework.http.MediaType.APPLICATION_PDF);
        headers.setContentDisposition(ContentDisposition.builder("inline").filename("downloaded.pdf").build());
        ResponseEntity<byte[]> response = new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
        return response;
//        // 读取JSON文件
//        File jsonFile = new File("example.json");
//        String jsonString = FilesUtils.readFileToString(jsonFile, StandardCharsets.UTF_8);
//        // 创建JSON对象并从中获取Base64字符串
//        JSONObject jsonObject =  JSONObject.parseObject(jsonString);
//        String base64String = jsonObject.getString("data");
//        // 将Base64字符串解码为二进制数据
//        byte[] pdfBytes = Base64.getDecoder().decode(base64String);
//        // 将二进制数据写入PDF文件
//        File pdfFile = new File("restored.pdf");
//        FilesUtils.writeByteArrayToFile(pdfFile, pdfBytes);
//        return null;

    }

}


